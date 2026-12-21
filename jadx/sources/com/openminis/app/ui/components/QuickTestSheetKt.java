package com.openminis.app.ui.components;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CancelKt;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.PlayArrowKt;
import androidx.compose.material.icons.outlined.BoltKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.ContentScale;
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
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.mibot.core.verify.Verifier;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.data.model.LLMMediaAttachment;
import com.openminis.app.data.model.LLMMessage;
import com.openminis.app.data.model.LLMModel;
import com.openminis.app.data.model.LLMModelKt;
import com.openminis.app.data.model.LLMResponse;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.provider.LLMProvider;
import com.openminis.app.provider.ProviderFactory;
import com.openminis.app.provider.openai.OpenAIProvider;
import com.openminis.app.provider.voice.VoiceInputRequest;
import com.openminis.app.provider.voice.VoiceInputResponse;
import com.openminis.app.provider.voice.VoiceOutputRequest;
import com.openminis.app.provider.voice.VoiceProvider;
import com.openminis.app.provider.voice.VoiceProviderFactory;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.speech.correction.VoiceCorrectionDb;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutKt;
import org.tukaani.xz.LZMA2Options;

/* JADX INFO: compiled from: QuickTestSheet.kt */
/* JADX INFO: loaded from: classes31.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u001a\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u001a+\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0002\u0010\r\u001a\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0003¢\u0006\u0002\u0010\u0017\u001a6\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00100\u001eH\u0002\u001a.\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cH\u0080@¢\u0006\u0002\u0010\"\u001a \u0010#\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0001H\u0082@¢\u0006\u0002\u0010%\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006&²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020(X\u008a\u008e\u0002"}, d2 = {"TAG", "", "applicableKinds", "", "Lcom/openminis/app/ui/components/QuickTestKind;", "entry", "Lcom/openminis/app/data/model/ModelEntry;", "QuickTestSheet", "", "providerRepository", "Lcom/openminis/app/data/repository/ProviderRepository;", "onDismiss", "Lkotlin/Function0;", "(Lcom/openminis/app/data/model/ModelEntry;Lcom/openminis/app/data/repository/ProviderRepository;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TestCard", "run", "Lcom/openminis/app/ui/components/QuickTestRun;", "(Lcom/openminis/app/ui/components/QuickTestRun;Landroidx/compose/runtime/Composer;I)V", "StatusBadge", "TestContent", "AudioReplyContent", "data", "", "([BLandroidx/compose/runtime/Composer;I)V", "runAll", "scope", "Lkotlinx/coroutines/CoroutineScope;", "context", "Landroid/content/Context;", "runs", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "performTest", "Lcom/openminis/app/ui/components/QuickTestState;", "kind", "(Lcom/openminis/app/ui/components/QuickTestKind;Lcom/openminis/app/data/model/ModelEntry;Lcom/openminis/app/data/repository/ProviderRepository;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "synthesizeTestClip", "text", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_githubDebug", "isRunning", "", "isPlaying"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class QuickTestSheetKt {
    private static final String TAG = "QuickTest";

    /* JADX INFO: renamed from: com.openminis.app.ui.components.QuickTestSheetKt$synthesizeTestClip$1, reason: invalid class name */
    /* JADX INFO: compiled from: QuickTestSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.QuickTestSheetKt", f = "QuickTestSheet.kt", i = {0}, l = {591}, m = "synthesizeTestClip", n = {"file"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return QuickTestSheetKt.synthesizeTestClip(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AudioReplyContent$lambda$37(byte[] bArr, int i, Composer composer, int i2) {
        AudioReplyContent(bArr, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QuickTestSheet$lambda$10(ModelEntry modelEntry, ProviderRepository providerRepository, Function0 function0, int i, Composer composer, int i2) {
        QuickTestSheet(modelEntry, providerRepository, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusBadge$lambda$15(QuickTestRun quickTestRun, int i, Composer composer, int i2) {
        StatusBadge(quickTestRun, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestCard$lambda$13(QuickTestRun quickTestRun, int i, Composer composer, int i2) {
        TestCard(quickTestRun, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TestContent$lambda$18(QuickTestRun quickTestRun, int i, Composer composer, int i2) {
        TestContent(quickTestRun, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final List<QuickTestKind> applicableKinds(ModelEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        LLMModel model = entry.getModel();
        Iterable outputModalities = model.getOutputModalities();
        if (outputModalities == null) {
            outputModalities = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv = outputModalities;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(LLMModelKt.normalizeModalityName(it));
        }
        List outputs = (List) destination$iv$iv;
        Iterable inputModalities = model.getInputModalities();
        if (inputModalities == null) {
            inputModalities = CollectionsKt.emptyList();
        }
        Iterable $this$map$iv2 = inputModalities;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it2 = (String) item$iv$iv2;
            destination$iv$iv2.add(LLMModelKt.normalizeModalityName(it2));
        }
        List inputs = (List) destination$iv$iv2;
        List kinds = new ArrayList();
        if (outputs.contains(Verifier.IMAGE)) {
            kinds.add(QuickTestKind.IMAGE_GEN);
        }
        if (outputs.contains("audio")) {
            kinds.add(QuickTestKind.SPEECH_OUT);
        }
        if (inputs.contains("audio")) {
            kinds.add(QuickTestKind.TRANSCRIPTION);
        }
        if (outputs.isEmpty() || outputs.contains("text")) {
            kinds.add(QuickTestKind.TEXT);
        }
        if (kinds.isEmpty()) {
            kinds.add(QuickTestKind.TEXT);
        }
        return CollectionsKt.take(kinds, 3);
    }

    public static final void QuickTestSheet(final ModelEntry entry, final ProviderRepository providerRepository, Function0<Unit> onDismiss, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(providerRepository, "providerRepository");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer $composer3 = $composer.startRestartGroup(1740550126);
        ComposerKt.sourceInformation($composer3, "C(QuickTestSheet)P(!1,2)150@6460L7,151@6484L24,152@6524L156,157@6702L79,160@6895L71,160@6870L96,166@7049L59,167@7116L2781,164@6972L2925:QuickTestSheet.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(providerRepository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onDismiss) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function0 = onDismiss;
            $composer2 = $composer3;
            i = $changed;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1740550126, $dirty2, -1, "com.openminis.app.ui.components.QuickTestSheet (QuickTestSheet.kt:149)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            String id = entry.getId();
            $composer3.startReplaceGroup(-1420176016);
            ComposerKt.sourceInformation($composer3, "CC(remember):QuickTestSheet.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(id);
            int $i$f$cache = 0;
            Object it$iv = $composer3.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                SnapshotStateList $this$QuickTestSheet_u24lambda_u244_u24lambda_u243 = SnapshotStateKt.mutableStateListOf();
                Iterable $this$forEach$iv = applicableKinds(entry);
                for (Object element$iv : $this$forEach$iv) {
                    boolean invalid$iv2 = invalid$iv;
                    QuickTestKind it = (QuickTestKind) element$iv;
                    $this$QuickTestSheet_u24lambda_u244_u24lambda_u243.add(new QuickTestRun(it));
                    invalid$iv = invalid$iv2;
                    $i$f$cache = $i$f$cache;
                }
                $composer3.updateRememberedValue($this$QuickTestSheet_u24lambda_u244_u24lambda_u243);
                it$iv = $this$QuickTestSheet_u24lambda_u244_u24lambda_u243;
            }
            final SnapshotStateList runs = (SnapshotStateList) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(-1420170397);
            ComposerKt.sourceInformation($composer3, "CC(remember):QuickTestSheet.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(QuickTestSheetKt.QuickTestSheet$lambda$7$lambda$6(runs));
                    }
                });
                $composer3.updateRememberedValue(value$iv);
                it$iv2 = value$iv;
            }
            State isRunning$delegate = (State) it$iv2;
            $composer3.endReplaceGroup();
            String id2 = entry.getId();
            $composer3.startReplaceGroup(-1420164229);
            ComposerKt.sourceInformation($composer3, "CC(remember):QuickTestSheet.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changedInstance(scope) | $composer3.changedInstance(context) | $composer3.changedInstance(entry) | $composer3.changedInstance(providerRepository) | $composer3.changed(runs);
            Object value$iv2 = $composer3.rememberedValue();
            if (invalid$iv3 || value$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new QuickTestSheetKt$QuickTestSheet$1$1(scope, context, entry, providerRepository, runs, null);
                $composer3.updateRememberedValue(value$iv2);
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(id2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv2, $composer3, 0);
            $composer2 = $composer3;
            i = $changed;
            function0 = onDismiss;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso(onDismiss, null, ModalBottomSheetKt.rememberModalBottomSheetState(true, null, $composer3, 6, 2), 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(1573644081, true, new AnonymousClass2(runs, scope, context, entry, providerRepository, onDismiss, isRunning$delegate), $composer3, 54), $composer2, ($dirty2 >> 6) & 14, 384, 4090);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickTestSheetKt.QuickTestSheet$lambda$10(entry, providerRepository, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean QuickTestSheet$lambda$7$lambda$6(SnapshotStateList $runs) {
        SnapshotStateList $this$any$iv = $runs;
        if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            QuickTestRun it = (QuickTestRun) element$iv;
            if (it.getState() instanceof QuickTestState.Running) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean QuickTestSheet$lambda$8(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.QuickTestSheetKt$QuickTestSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: QuickTestSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ModelEntry $entry;
        final /* synthetic */ State<Boolean> $isRunning$delegate;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ ProviderRepository $providerRepository;
        final /* synthetic */ SnapshotStateList<QuickTestRun> $runs;
        final /* synthetic */ CoroutineScope $scope;

        AnonymousClass2(SnapshotStateList<QuickTestRun> snapshotStateList, CoroutineScope coroutineScope, Context context, ModelEntry modelEntry, ProviderRepository providerRepository, Function0<Unit> function0, State<Boolean> state) {
            this.$runs = snapshotStateList;
            this.$scope = coroutineScope;
            this.$context = context;
            this.$entry = modelEntry;
            this.$providerRepository = providerRepository;
            this.$onDismiss = function0;
            this.$isRunning$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:100:0x0931  */
        /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:51:0x048a  */
        /* JADX WARN: Code duplicated, block: B:54:0x0496  */
        /* JADX WARN: Code duplicated, block: B:55:0x049c  */
        /* JADX WARN: Code duplicated, block: B:66:0x05e3  */
        /* JADX WARN: Code duplicated, block: B:69:0x05ef  */
        /* JADX WARN: Code duplicated, block: B:70:0x05f5  */
        /* JADX WARN: Code duplicated, block: B:81:0x075e  */
        /* JADX WARN: Code duplicated, block: B:84:0x076a  */
        /* JADX WARN: Code duplicated, block: B:85:0x0770  */
        /* JADX WARN: Code duplicated, block: B:97:0x08ed A[LOOP:0: B:95:0x08e7->B:97:0x08ed, LOOP_END] */
        public final void invoke(ColumnScope ModalBottomSheet, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            MeasurePolicy measurePolicy$iv;
            boolean invalid$iv;
            Object value$iv;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function2;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            int compositeKeyHash$iv$iv2;
            Function0<ComposeUiNode> constructor2;
            Function0<ComposeUiNode> function3;
            Composer $this$Layout_u24lambda_u240$iv$iv2;
            int compositeKeyHash$iv$iv3;
            Function0<ComposeUiNode> constructor3;
            Function0<ComposeUiNode> function4;
            Composer $this$Layout_u24lambda_u240$iv$iv3;
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            ComposerKt.sourceInformation($composer, "C173@7316L21,168@7126L2765:QuickTestSheet.kt#dpus3e");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1573644081, $changed, -1, "com.openminis.app.ui.components.QuickTestSheet.<anonymous> (QuickTestSheet.kt:168)");
                }
                Modifier modifier$iv = ScrollKt.verticalScroll$default(PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), 0.0f, 2, null), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(24), 7, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
                final SnapshotStateList<QuickTestRun> snapshotStateList = this.$runs;
                final CoroutineScope coroutineScope = this.$scope;
                final Context context = this.$context;
                final ModelEntry modelEntry = this.$entry;
                final ProviderRepository providerRepository = this.$providerRepository;
                Function0<Unit> function5 = this.$onDismiss;
                State<Boolean> state = this.$isRunning$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function0 = constructor4;
                    $composer.createNode(function0);
                } else {
                    function0 = constructor4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 802219634, "C176@7418L978,200@8410L29,203@8494L1217,234@9725L30:QuickTestSheet.kt#dpus3e");
                Modifier modifier$iv2 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(4), 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function1 = constructor5;
                    $composer.createNode(function1);
                } else {
                    function1 = constructor5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    measurePolicy$iv = measurePolicy$iv3;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i4 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u247_u24lambda_u242 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer, -926280192, "C181@7629L40,182@7713L10,180@7596L263,187@7918L59,186@7876L367,195@8260L122:QuickTestSheet.kt#dpus3e");
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.quicktest_title, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65500);
                    $composer.startReplaceGroup(1355602892);
                    ComposerKt.sourceInformation($composer, "CC(remember):QuickTestSheet.kt#9igjgp");
                    invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(modelEntry) | $composer.changedInstance(providerRepository) | $composer.changed(snapshotStateList);
                    Object it$iv = $composer.rememberedValue();
                    if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$QuickTestSheet$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return QuickTestSheetKt.AnonymousClass2.invoke$lambda$7$lambda$2$lambda$1$lambda$0(coroutineScope, context, modelEntry, providerRepository, snapshotStateList);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceGroup();
                    IconButtonKt.IconButton((Function0) value$iv, null, !QuickTestSheetKt.QuickTestSheet$lambda$8(state), null, null, ComposableSingletons$QuickTestSheetKt.INSTANCE.m11077getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                    MinisButtonKt.MinisTextButton(function5, null, false, null, null, null, null, null, null, ComposableSingletons$QuickTestSheetKt.INSTANCE.m11078getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv3 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv3 = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function2 = constructor;
                        $composer.createNode(function2);
                    } else {
                        function2 = constructor;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                    int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i6 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -925309179, "C208@8725L11,204@8564L644,220@9225L29,221@9271L426:QuickTestSheet.kt#dpus3e");
                    Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(34));
                    long primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                    Modifier modifier$iv4 = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, Color.m5201copywmQWz5c(primary, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv5 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer, modifier$iv4);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function3 = constructor2;
                        $composer.createNode(function3);
                    } else {
                        function3 = constructor2;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                    int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i8 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 575814525, "C216@9091L11,213@8944L246:QuickTestSheet.kt#dpus3e");
                    IconKt.m2682Iconww6aTOc(BoltKt.getBolt(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 432, 0);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    $composer.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    ComposerKt.sourceInformationMarkerEnd($composer);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv5 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv5 = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer, modifier$iv5);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer.startReusableNode();
                    if ($composer.getInserting()) {
                        function4 = constructor3;
                        $composer.createNode(function4);
                    } else {
                        function4 = constructor3;
                        $composer.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
                    int i9 = ($changed$iv$iv$iv5 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 576171800, "C224@9401L10,222@9300L146,228@9559L10,229@9628L11,226@9467L212:QuickTestSheet.kt#dpus3e");
                    TextKt.m3225Text4IGK_g(modelEntry.getModel().getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 65534);
                    TextKt.m3225Text4IGK_g(modelEntry.getModel().getId(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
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
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                    $composer.startReplaceGroup(441593085);
                    ComposerKt.sourceInformation($composer, "*237@9807L13,238@9837L30");
                    SnapshotStateList<QuickTestRun> $this$forEach$iv = snapshotStateList;
                    for (Object element$iv : $this$forEach$iv) {
                        QuickTestRun run = (QuickTestRun) element$iv;
                        QuickTestSheetKt.TestCard(run, $composer, 0);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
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
                        return;
                    }
                    return;
                }
                measurePolicy$iv = measurePolicy$iv3;
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv5, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i11 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u247_u24lambda_u243 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -926280192, "C181@7629L40,182@7713L10,180@7596L263,187@7918L59,186@7876L367,195@8260L122:QuickTestSheet.kt#dpus3e");
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.quicktest_title, $composer, 0), RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65500);
                $composer.startReplaceGroup(1355602892);
                ComposerKt.sourceInformation($composer, "CC(remember):QuickTestSheet.kt#9igjgp");
                invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(context) | $composer.changedInstance(modelEntry) | $composer.changedInstance(providerRepository) | $composer.changed(snapshotStateList);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv) {
                }
                value$iv = new Function0() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$QuickTestSheet$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuickTestSheetKt.AnonymousClass2.invoke$lambda$7$lambda$2$lambda$1$lambda$0(coroutineScope, context, modelEntry, providerRepository, snapshotStateList);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                $composer.endReplaceGroup();
                IconButtonKt.IconButton((Function0) value$iv, null, !QuickTestSheetKt.QuickTestSheet$lambda$8(state), null, null, ComposableSingletons$QuickTestSheetKt.INSTANCE.m11077getLambda1$app_githubDebug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
                MinisButtonKt.MinisTextButton(function5, null, false, null, null, null, null, null, null, ComposableSingletons$QuickTestSheetKt.INSTANCE.m11078getLambda2$app_githubDebug(), $composer, LZMA2Options.DICT_SIZE_MAX, 510);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv6 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv7 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv6 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv6 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer, modifier$iv6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
                int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i14 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -925309179, "C208@8725L11,204@8564L644,220@9225L29,221@9271L426:QuickTestSheet.kt#dpus3e");
                Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(34));
                long primary2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                Modifier modifier$iv7 = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs2, Color.m5201copywmQWz5c(primary2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(primary2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(primary2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(primary2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(primary2) : 0.0f), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8)));
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv8 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
                int $changed$iv$iv7 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv7 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer, modifier$iv7);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor2;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
                int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i16 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 575814525, "C216@9091L11,213@8944L246:QuickTestSheet.kt#dpus3e");
                IconKt.m2682Iconww6aTOc(BoltKt.getBolt(Icons.Outlined.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary(), $composer, 432, 0);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv8 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv8 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv8 = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv8 = ComposedModifierKt.materializeModifier($composer, modifier$iv8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor3;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv8, ComposeUiNode.INSTANCE.getSetModifier());
                int i17 = ($changed$iv$iv$iv8 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                int i18 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 576171800, "C224@9401L10,222@9300L146,228@9559L10,229@9628L11,226@9467L212:QuickTestSheet.kt#dpus3e");
                TextKt.m3225Text4IGK_g(modelEntry.getModel().getDisplayName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), $composer, 0, 0, 65534);
                TextKt.m3225Text4IGK_g(modelEntry.getModel().getId(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), $composer, 0, 0, 65530);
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
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer, 6);
                $composer.startReplaceGroup(441593085);
                ComposerKt.sourceInformation($composer, "*237@9807L13,238@9837L30");
                SnapshotStateList<QuickTestRun> $this$forEach$iv2 = snapshotStateList;
                while (r2.hasNext()) {
                    QuickTestRun run2 = (QuickTestRun) element$iv;
                    QuickTestSheetKt.TestCard(run2, $composer, 0);
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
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
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$2$lambda$1$lambda$0(CoroutineScope $scope, Context $context, ModelEntry $entry, ProviderRepository $providerRepository, SnapshotStateList $runs) {
            QuickTestSheetKt.runAll($scope, $context, $entry, $providerRepository, $runs);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TestCard(final QuickTestRun run, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Composer $composer2 = $composer.startRestartGroup(1540933186);
        ComposerKt.sourceInformation($composer2, "C(TestCard)250@10078L11,246@9959L939:QuickTestSheet.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(run) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1540933186, $dirty, -1, "com.openminis.app.ui.components.TestCard (QuickTestSheet.kt:245)");
            }
            Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(BackgroundKt.m259backgroundbw27NRU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainerLow(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), Dp.m7946constructorimpl(12));
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1463486019, "C255@10241L588,271@10838L29,272@10876L16:QuickTestSheet.kt#dpus3e");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            int $changed$iv$iv2 = ((384 >> 3) & 14) | ((384 >> 3) & 112);
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, $changed$iv$iv2);
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv3 << 6) & 896) | 6;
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
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$TestCard_u24lambda_u2412_u24lambda_u2411 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -693437809, "C259@10424L11,256@10307L200,262@10520L28,264@10583L33,265@10656L10,263@10561L229,269@10803L16:QuickTestSheet.kt#dpus3e");
            IconKt.m2682Iconww6aTOc(run.getKind().getIcon(), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), $composer2, 432, 0);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(run.getKind().getTitleRes(), $composer2, 0), RowScope.weight$default($this$TestCard_u24lambda_u2412_u24lambda_u2411, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65500);
            StatusBadge(run, $composer2, $dirty & 14);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer2, 6);
            TestContent(run, $composer2, $dirty & 14);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickTestSheetKt.TestCard$lambda$13(run, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void StatusBadge(final QuickTestRun run, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(2053853487);
        ComposerKt.sourceInformation($composer2, "C(StatusBadge):QuickTestSheet.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(run) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2053853487, $dirty2, -1, "com.openminis.app.ui.components.StatusBadge (QuickTestSheet.kt:277)");
            }
            QuickTestState s = run.getState();
            if (s instanceof QuickTestState.Running) {
                $composer2.startReplaceGroup(1304365326);
                ComposerKt.sourceInformation($composer2, "279@11027L113");
                ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer2, 390, 26);
                $composer2.endReplaceGroup();
            } else if (s instanceof QuickTestState.Failure) {
                $composer2.startReplaceGroup(1780771437);
                ComposerKt.sourceInformation($composer2, "286@11289L11,283@11178L184");
                IconKt.m2682Iconww6aTOc(CancelKt.getCancel(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getError(), $composer2, 432, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(1304377105);
                ComposerKt.sourceInformation($composer2, "289@11379L628");
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv = (384 << 3) & 112;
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
                int i2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -2123783425, "C293@11573L11,290@11445L211:QuickTestSheet.kt#dpus3e");
                IconKt.m2682Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getPrimary(), $composer2, 432, 0);
                $composer2.startReplaceGroup(-1315428188);
                ComposerKt.sourceInformation($composer2, "297@11710L28,300@11871L10,301@11936L11,298@11755L228");
                if (run.getElapsedMs() > 0) {
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer2, 6);
                    StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                    String str = String.format("%.1fs", Arrays.copyOf(new Object[]{Double.valueOf(run.getElapsedMs() / 1000.0d)}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getLabelSmall(), $composer2, 0, 0, 65530);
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
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickTestSheetKt.StatusBadge$lambda$15(run, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TestContent(final QuickTestRun run, Composer $composer, final int $changed) {
        Composer $composer2;
        Object objM13175constructorimpl;
        Composer $composer3 = $composer.startRestartGroup(-787989447);
        ComposerKt.sourceInformation($composer3, "C(TestContent):QuickTestSheet.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(run) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-787989447, $dirty2, -1, "com.openminis.app.ui.components.TestContent (QuickTestSheet.kt:309)");
            }
            QuickTestState s = run.getState();
            if (s instanceof QuickTestState.Running) {
                $composer3.startReplaceGroup(-1621122480);
                ComposerKt.sourceInformation($composer3, "312@12160L42,313@12238L10,314@12294L11,311@12142L191");
                $composer2 = $composer3;
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.quicktest_testing, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                $composer2.endReplaceGroup();
            } else {
                $composer2 = $composer3;
                if (s instanceof QuickTestState.TextReply) {
                    $composer2.startReplaceGroup(-467928977);
                    ComposerKt.sourceInformation($composer2, "318@12433L10,316@12373L92");
                    TextKt.m3225Text4IGK_g(((QuickTestState.TextReply) s).getText(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 0, 65534);
                    $composer2.endReplaceGroup();
                } else if (!(s instanceof QuickTestState.ImageReply)) {
                    if (s instanceof QuickTestState.AudioReply) {
                        $composer2.startReplaceGroup(-467891668);
                        ComposerKt.sourceInformation($composer2, "345@13541L25");
                        AudioReplyContent(((QuickTestState.AudioReply) s).getData(), $composer2, 0);
                        $composer2.endReplaceGroup();
                    } else {
                        if (!(s instanceof QuickTestState.Failure)) {
                            $composer2.startReplaceGroup(-467936819);
                            $composer2.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        $composer2.startReplaceGroup(-1619673199);
                        ComposerKt.sourceInformation($composer2, "348@13667L10,349@13723L11,346@13604L158");
                        String message = ((QuickTestState.Failure) s).getMessage();
                        TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
                        long onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer2 = $composer2;
                        TextKt.m3225Text4IGK_g(message, (Modifier) null, onSurfaceVariant, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall, $composer2, 0, 0, 65530);
                        $composer2.endReplaceGroup();
                    }
                } else {
                    $composer2.startReplaceGroup(-1620736499);
                    ComposerKt.sourceInformation($composer2, "321@12530L130");
                    byte[] data = ((QuickTestState.ImageReply) s).getData();
                    $composer2.startReplaceGroup(-467923915);
                    ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
                    boolean invalid$iv = $composer2.changed(data);
                    Object it$iv = $composer2.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(BitmapFactory.decodeByteArray(((QuickTestState.ImageReply) s).getData(), 0, ((QuickTestState.ImageReply) s).getData().length));
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        Object value$iv = (Bitmap) objM13175constructorimpl;
                        $composer2.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    Bitmap bmp = (Bitmap) it$iv;
                    $composer2.endReplaceGroup();
                    if (bmp != null) {
                        $composer2.startReplaceGroup(-1620568541);
                        ComposerKt.sourceInformation($composer2, "333@13072L11,325@12708L492");
                        ImageKt.m326Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bmp), null, BackgroundKt.m259backgroundbw27NRU(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7946constructorimpl(220), 1, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getSurfaceContainer(), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(8))), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, $composer2, 24624, 232);
                        $composer2.endReplaceGroup();
                        $composer2 = $composer2;
                    } else {
                        $composer2.startReplaceGroup(-1620050655);
                        ComposerKt.sourceInformation($composer2, "340@13365L10,341@13429L11,338@13238L238");
                        String str = "Received " + ((QuickTestState.ImageReply) s).getData().length + " bytes (couldn't decode preview)";
                        TextStyle bodySmall2 = MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall();
                        long onSurfaceVariant2 = MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant();
                        $composer2 = $composer2;
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, onSurfaceVariant2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, bodySmall2, $composer2, 0, 0, 65530);
                        $composer2.endReplaceGroup();
                    }
                    $composer2.endReplaceGroup();
                }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickTestSheetKt.TestContent$lambda$18(run, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void AudioReplyContent(final byte[] data, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-631385122);
        ComposerKt.sourceInformation($composer2, "C(AudioReplyContent)361@14090L7,362@14119L34,363@14171L40,364@14227L150,384@14853L10,384@14832L31,385@14916L124,385@14893L147,392@15046L672:QuickTestSheet.kt#dpus3e");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(data) ? 4 : 2;
        }
        if (($dirty & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-631385122, $dirty, -1, "com.openminis.app.ui.components.AudioReplyContent (QuickTestSheet.kt:360)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(1588408211);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState isPlaying$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1588409881);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new MediaPlayer();
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MediaPlayer player = (MediaPlayer) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1588411783);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(data);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                File $this$AudioReplyContent_u24lambda_u2424_u24lambda_u2423 = new File(context.getCacheDir(), "quicktest-audio-" + data.hashCode() + ".bin");
                FilesKt.writeBytes($this$AudioReplyContent_u24lambda_u2424_u24lambda_u2423, data);
                $composer2.updateRememberedValue($this$AudioReplyContent_u24lambda_u2424_u24lambda_u2423);
                it$iv3 = $this$AudioReplyContent_u24lambda_u2424_u24lambda_u2423;
            }
            final File file = (File) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1588431675);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(player) | $composer2.changedInstance(file);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new QuickTestSheetKt$AudioReplyContent$1$1(player, file, isPlaying$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(file, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer2, 0);
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(1588433805);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(player) | $composer2.changedInstance(file);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return QuickTestSheetKt.AudioReplyContent$lambda$33$lambda$32(player, file, (DisposableEffectScope) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv5, $composer2, 6);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv = (384 << 3) & 112;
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
            int i2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -2111496297, "C393@15129L26,393@15157L361,393@15108L410,404@15617L10,405@15673L11,402@15527L185:QuickTestSheet.kt#dpus3e");
            $composer2.startReplaceGroup(-206660022);
            ComposerKt.sourceInformation($composer2, "CC(remember):QuickTestSheet.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(player) | $composer2.changedInstance(file);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QuickTestSheetKt.AudioReplyContent$lambda$36$lambda$35$lambda$34(isPlaying$delegate, player, file);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            }
            $composer2.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv6, null, false, null, null, ComposableLambdaKt.rememberComposableLambda(21415455, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$AudioReplyContent$3$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C396@15299L136,399@15474L11,394@15171L337:QuickTestSheet.kt#dpus3e");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(21415455, $changed2, -1, "com.openminis.app.ui.components.AudioReplyContent.<anonymous>.<anonymous> (QuickTestSheet.kt:394)");
                        }
                        IconKt.m2682Iconww6aTOc(QuickTestSheetKt.AudioReplyContent$lambda$20(isPlaying$delegate) ? GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE) : PlayArrowKt.getPlayArrow(Icons.Filled.INSTANCE), StringResources_androidKt.stringResource(QuickTestSheetKt.AudioReplyContent$lambda$20(isPlaying$delegate) ? R.string.quicktest_audio_play : R.string.quicktest_audio_replay, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary(), $composer3, 0, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }, $composer2, 54), $composer2, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 30);
            String str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(((double) data.length) / 1024.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            TextKt.m3225Text4IGK_g(str, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return QuickTestSheetKt.AudioReplyContent$lambda$37(data, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AudioReplyContent$lambda$20(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AudioReplyContent$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AudioReplyContent$play(MediaPlayer player, File file, final MutableState<Boolean> mutableState) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            player.reset();
            player.setDataSource(file.getAbsolutePath());
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    QuickTestSheetKt.AudioReplyContent$lambda$21(mutableState, false);
                }
            });
            player.prepare();
            player.start();
            AudioReplyContent$lambda$21(mutableState, true);
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "[QuickTest] audio playback failed: " + it.getMessage());
            AudioReplyContent$lambda$21(mutableState, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult AudioReplyContent$lambda$33$lambda$32(final MediaPlayer $player, final File $file, final DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$AudioReplyContent$lambda$33$lambda$32$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                DisposableEffectScope disposableEffectScope = DisposableEffect;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    $player.release();
                    Result.m13175constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                DisposableEffectScope disposableEffectScope2 = DisposableEffect;
                try {
                    Result.Companion companion3 = Result.INSTANCE;
                    Result.m13175constructorimpl(Boolean.valueOf($file.delete()));
                } catch (Throwable th2) {
                    Result.Companion companion4 = Result.INSTANCE;
                    Result.m13175constructorimpl(ResultKt.createFailure(th2));
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AudioReplyContent$lambda$36$lambda$35$lambda$34(MutableState $isPlaying$delegate, MediaPlayer $player, File $file) {
        if (!AudioReplyContent$lambda$20($isPlaying$delegate)) {
            AudioReplyContent$play($player, $file, $isPlaying$delegate);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void runAll(CoroutineScope scope, Context context, ModelEntry entry, ProviderRepository providerRepository, SnapshotStateList<QuickTestRun> snapshotStateList) {
        SnapshotStateList<QuickTestRun> $this$forEach$iv = snapshotStateList;
        for (Object element$iv : $this$forEach$iv) {
            QuickTestRun it = (QuickTestRun) element$iv;
            it.setState(QuickTestState.Running.INSTANCE);
            it.setElapsedMs(0L);
        }
        SnapshotStateList<QuickTestRun> $this$forEach$iv2 = snapshotStateList;
        for (Object element$iv2 : $this$forEach$iv2) {
            QuickTestRun run = (QuickTestRun) element$iv2;
            AppLogger.INSTANCE.info(TAG, "[QuickTest] start model=" + entry.getModel().getId() + " kind=" + run.getKind());
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new QuickTestSheetKt$runAll$2$1(run, entry, providerRepository, context, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.QuickTestSheetKt$performTest$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuickTestSheet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/components/QuickTestState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.QuickTestSheetKt$performTest$2", f = "QuickTestSheet.kt", i = {0, 0, 2, 2, 2, 3}, l = {462, 481, 502, 505, 539, 561}, m = "invokeSuspend", n = {"$this$withContext", "instance", "$this$withContext", VoiceCorrectionDb.SOURCE_VOICE, "spoken", "spoken"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$0"})
    static final class C18852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QuickTestState>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ModelEntry $entry;
        final /* synthetic */ QuickTestKind $kind;
        final /* synthetic */ ProviderRepository $providerRepository;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.openminis.app.ui.components.QuickTestSheetKt$performTest$2$WhenMappings */
        /* JADX INFO: compiled from: QuickTestSheet.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[QuickTestKind.values().length];
                try {
                    iArr[QuickTestKind.SPEECH_OUT.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[QuickTestKind.TEXT.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[QuickTestKind.IMAGE_GEN.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[QuickTestKind.TRANSCRIPTION.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18852(ProviderRepository providerRepository, ModelEntry modelEntry, QuickTestKind quickTestKind, Context context, Continuation<? super C18852> continuation) {
            super(2, continuation);
            this.$providerRepository = providerRepository;
            this.$entry = modelEntry;
            this.$kind = quickTestKind;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18852 c18852 = new C18852(this.$providerRepository, this.$entry, this.$kind, this.$context, continuation);
            c18852.L$0 = obj;
            return c18852;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super QuickTestState> continuation) {
            return ((C18852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0242  */
        /* JADX WARN: Code duplicated, block: B:103:0x0243  */
        /* JADX WARN: Code duplicated, block: B:105:0x0246 A[Catch: all -> 0x025d, TryCatch #8 {all -> 0x025d, blocks: (B:100:0x0227, B:105:0x0246, B:106:0x0250, B:96:0x01e1), top: B:213:0x01e1 }] */
        /* JADX WARN: Code duplicated, block: B:114:0x0273  */
        /* JADX WARN: Code duplicated, block: B:116:0x027b  */
        /* JADX WARN: Code duplicated, block: B:129:0x02b1  */
        /* JADX WARN: Code duplicated, block: B:131:0x02c1  */
        /* JADX WARN: Code duplicated, block: B:133:0x02ce  */
        /* JADX WARN: Code duplicated, block: B:135:0x02d4  */
        /* JADX WARN: Code duplicated, block: B:136:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:139:0x0322 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:140:0x0323  */
        /* JADX WARN: Code duplicated, block: B:143:0x032b  */
        /* JADX WARN: Code duplicated, block: B:144:0x032c  */
        /* JADX WARN: Code duplicated, block: B:146:0x032f A[Catch: all -> 0x034d, TryCatch #6 {all -> 0x034d, blocks: (B:141:0x0326, B:146:0x032f, B:148:0x0347, B:147:0x033f, B:137:0x02eb), top: B:209:0x02eb }] */
        /* JADX WARN: Code duplicated, block: B:147:0x033f A[Catch: all -> 0x034d, TryCatch #6 {all -> 0x034d, blocks: (B:141:0x0326, B:146:0x032f, B:148:0x0347, B:147:0x033f, B:137:0x02eb), top: B:209:0x02eb }] */
        /* JADX WARN: Code duplicated, block: B:156:0x0363  */
        /* JADX WARN: Code duplicated, block: B:158:0x036b  */
        /* JADX WARN: Code duplicated, block: B:161:0x0377  */
        /* JADX WARN: Code duplicated, block: B:163:0x037d  */
        /* JADX WARN: Code duplicated, block: B:164:0x0390  */
        /* JADX WARN: Code duplicated, block: B:166:0x03a6 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:167:0x03a7  */
        /* JADX WARN: Code duplicated, block: B:170:0x03b2  */
        /* JADX WARN: Code duplicated, block: B:172:0x03c2  */
        /* JADX WARN: Code duplicated, block: B:175:0x03f8 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:176:0x03f9  */
        /* JADX WARN: Code duplicated, block: B:179:0x0415  */
        /* JADX WARN: Code duplicated, block: B:180:0x0416  */
        /* JADX WARN: Code duplicated, block: B:182:0x0419  */
        /* JADX WARN: Code duplicated, block: B:191:0x044e  */
        /* JADX WARN: Code duplicated, block: B:193:0x0456  */
        /* JADX WARN: Code duplicated, block: B:216:0x018c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:219:? A[LOOP:0: B:69:0x0171->B:219:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:38:0x00c2  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:71:0x0177 A[Catch: all -> 0x01b5, TryCatch #1 {all -> 0x01b5, blocks: (B:68:0x0163, B:69:0x0171, B:71:0x0177, B:78:0x018f, B:80:0x0193, B:82:0x01b0, B:81:0x01a3, B:64:0x013f), top: B:199:0x013f }] */
        /* JADX WARN: Code duplicated, block: B:73:0x0187  */
        /* JADX WARN: Code duplicated, block: B:74:0x0189  */
        /* JADX WARN: Code duplicated, block: B:80:0x0193 A[Catch: all -> 0x01b5, TryCatch #1 {all -> 0x01b5, blocks: (B:68:0x0163, B:69:0x0171, B:71:0x0177, B:78:0x018f, B:80:0x0193, B:82:0x01b0, B:81:0x01a3, B:64:0x013f), top: B:199:0x013f }] */
        /* JADX WARN: Code duplicated, block: B:81:0x01a3 A[Catch: all -> 0x01b5, TryCatch #1 {all -> 0x01b5, blocks: (B:68:0x0163, B:69:0x0171, B:71:0x0177, B:78:0x018f, B:80:0x0193, B:82:0x01b0, B:81:0x01a3, B:64:0x013f), top: B:199:0x013f }] */
        /* JADX WARN: Code duplicated, block: B:90:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:92:0x01d3  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v51 */
        /* JADX WARN: Type inference failed for: r1v53, types: [int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            ?? length;
            QuickTestState.Failure failureM13175constructorimpl;
            Throwable it;
            String message;
            ProviderInstance instance;
            Object $result2;
            CoroutineScope $this$withContext;
            Object $result3;
            String apiKey;
            VoiceProvider voiceProviderMake;
            VoiceProvider voice;
            Object objSynthesizeTestClip;
            String spoken;
            Object $result4;
            Object $result5;
            Context context;
            Object objSynthesize;
            Context context2;
            Object $result6;
            Object objM13175constructorimpl;
            Object $result7;
            Context context3;
            Object $result8;
            Context context4;
            Throwable th;
            QuickTestState.Failure failureM13175constructorimpl2;
            Throwable it2;
            String message2;
            String str;
            byte[] data;
            QuickTestState.Failure audioReply;
            byte[] bArr;
            Context context5;
            Object objTranscribe;
            Object $result9;
            Object $result10;
            String spoken2;
            String string;
            Throwable th2;
            QuickTestState.Failure failureM13175constructorimpl3;
            Throwable it3;
            String message3;
            String string2;
            Throwable th3;
            QuickTestState.Failure failureM13175constructorimpl4;
            Throwable it4;
            String message4;
            LLMMediaAttachment img;
            QuickTestState.Failure imageReply;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj = null;
            boolean z2 = true;
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$withContext2 = (CoroutineScope) this.L$0;
                        instance = this.$providerRepository.instance(this.$entry.getProviderInstanceId());
                        if (instance == null) {
                            return invokeSuspend$failure("Provider instance not found.");
                        }
                        this.L$0 = $this$withContext2;
                        this.L$1 = instance;
                        this.label = 1;
                        Object objRequestCredential = this.$providerRepository.requestCredential(instance, this);
                        if (objRequestCredential == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $this$withContext = $this$withContext2;
                        $result3 = objRequestCredential;
                        apiKey = (String) $result3;
                        if (apiKey == null) {
                            return invokeSuspend$failure("No API key configured for this provider.");
                        }
                        if (this.$kind == QuickTestKind.SPEECH_OUT && this.$kind != QuickTestKind.TRANSCRIPTION) {
                            ModelEntry modelEntry = this.$entry;
                            Context context6 = this.$context;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ProviderFactory.INSTANCE.create(instance, apiKey, modelEntry.getModel(), context6, ProviderFactory.INSTANCE.oneOffSessionId(), modelEntry.getOverrides()));
                            } catch (Throwable th4) {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th4));
                            }
                            Throwable it5 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                            if (it5 != null) {
                                String message5 = it5.getMessage();
                                if (message5 == null) {
                                    message5 = "Couldn't create provider.";
                                }
                                return invokeSuspend$failure(message5);
                            }
                            LLMProvider provider = (LLMProvider) objM13175constructorimpl;
                            switch (WhenMappings.$EnumSwitchMapping$0[this.$kind.ordinal()]) {
                                case 1:
                                case 4:
                                    String string3 = this.$context.getString(R.string.quicktest_speech_unavailable);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    return invokeSuspend$failure(string3);
                                case 2:
                                    Context context7 = this.$context;
                                    try {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        List listListOf = CollectionsKt.listOf(new LLMMessage(LLMMessage.Role.USER, "Hi! I'm setting you up in Minis. Say hello back in one short, friendly sentence.", null, null, null, null, null, ConfigOffloadHandler.EXIT_TIMEOUT, null));
                                        this.L$0 = context7;
                                        this.L$1 = null;
                                        this.label = 5;
                                        $result7 = LLMProvider.DefaultImpls.sendMessage$default(provider, listListOf, null, 128, null, null, null, null, this, 112, null);
                                        if ($result7 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        context3 = context7;
                                        LLMResponse resp = (LLMResponse) $result7;
                                        String text = StringsKt.trim((CharSequence) resp.getText()).toString();
                                        string2 = text;
                                        if (string2.length() == 0) {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            string2 = context3.getString(R.string.quicktest_empty_reply);
                                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                        }
                                        failureM13175constructorimpl3 = Result.m13175constructorimpl(new QuickTestState.TextReply(string2));
                                        it3 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl3);
                                        if (it3 != null) {
                                            message3 = it3.getMessage();
                                            if (message3 == null) {
                                                message3 = "Request failed.";
                                            }
                                            failureM13175constructorimpl3 = invokeSuspend$failure(message3);
                                        }
                                        return (QuickTestState) failureM13175constructorimpl3;
                                    } catch (Throwable th5) {
                                        th2 = th5;
                                        $result7 = $result2;
                                        Result.Companion companion4 = Result.INSTANCE;
                                        failureM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    break;
                                case 3:
                                    OpenAIProvider openAIProvider = provider instanceof OpenAIProvider ? (OpenAIProvider) provider : null;
                                    if (openAIProvider == null) {
                                        String string4 = this.$context.getString(R.string.quicktest_image_unsupported);
                                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                        return invokeSuspend$failure(string4);
                                    }
                                    Context context8 = this.$context;
                                    try {
                                        Result.Companion companion5 = Result.INSTANCE;
                                        this.L$0 = context8;
                                        this.L$1 = null;
                                        this.label = 6;
                                        $result8 = OpenAIProvider.generateImage$default(openAIProvider, "A friendly cute mascot logo for an app called Omega, minimalist, centered, soft colors", 1, "1024x1024", null, null, this, 16, null);
                                        if ($result8 == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        context4 = context8;
                                        LLMResponse resp2 = (LLMResponse) $result8;
                                        Iterable $this$firstOrNull$iv = resp2.getMediaAttachments();
                                        for (Object element$iv : $this$firstOrNull$iv) {
                                            if (((LLMMediaAttachment) element$iv).getType() == LLMMediaAttachment.MediaType.IMAGE) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                obj = element$iv;
                                                img = (LLMMediaAttachment) obj;
                                                if (img == null) {
                                                    String string5 = context4.getString(R.string.quicktest_no_image);
                                                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                                    imageReply = invokeSuspend$failure(string5);
                                                } else {
                                                    imageReply = new QuickTestState.ImageReply(img.getData());
                                                }
                                                failureM13175constructorimpl4 = Result.m13175constructorimpl(imageReply);
                                                it4 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl4);
                                                if (it4 != null) {
                                                    message4 = it4.getMessage();
                                                    if (message4 == null) {
                                                        message4 = "Image request failed.";
                                                    }
                                                    failureM13175constructorimpl4 = invokeSuspend$failure(message4);
                                                }
                                                return (QuickTestState) failureM13175constructorimpl4;
                                            }
                                        }
                                        img = (LLMMediaAttachment) obj;
                                        if (img == null) {
                                            String string6 = context4.getString(R.string.quicktest_no_image);
                                            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                            imageReply = invokeSuspend$failure(string6);
                                        } else {
                                            imageReply = new QuickTestState.ImageReply(img.getData());
                                        }
                                        failureM13175constructorimpl4 = Result.m13175constructorimpl(imageReply);
                                        it4 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl4);
                                        if (it4 != null) {
                                            message4 = it4.getMessage();
                                            if (message4 == null) {
                                                message4 = "Image request failed.";
                                            }
                                            failureM13175constructorimpl4 = invokeSuspend$failure(message4);
                                        }
                                        return (QuickTestState) failureM13175constructorimpl4;
                                    } catch (Throwable th6) {
                                        th3 = th6;
                                        $result8 = $result2;
                                        Result.Companion companion6 = Result.INSTANCE;
                                        failureM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                                    }
                                    break;
                                default:
                                    throw new NoWhenBranchMatchedException();
                            }
                            break;
                        } else {
                            voiceProviderMake = VoiceProviderFactory.INSTANCE.make(instance, apiKey);
                            if (voiceProviderMake == null) {
                                String string7 = this.$context.getString(R.string.quicktest_voice_unsupported);
                                Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                                return invokeSuspend$failure(string7);
                            }
                            voice = voiceProviderMake;
                            if (WhenMappings.$EnumSwitchMapping$0[this.$kind.ordinal()] != 1) {
                                if (!voice.getSupportsVoiceInput()) {
                                    String string8 = this.$context.getString(R.string.quicktest_voice_unsupported);
                                    Intrinsics.checkNotNullExpressionValue(string8, str);
                                    return invokeSuspend$failure(string8);
                                }
                                this.L$0 = $this$withContext;
                                this.L$1 = voice;
                                this.L$2 = "Hello from Omega, testing speech to text.";
                                this.label = 3;
                                objSynthesizeTestClip = QuickTestSheetKt.synthesizeTestClip(this.$context, "Hello from Omega, testing speech to text.", this);
                                if (objSynthesizeTestClip == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                spoken = "Hello from Omega, testing speech to text.";
                                $result4 = objSynthesizeTestClip;
                                $result5 = $result2;
                                bArr = (byte[]) $result4;
                                if (bArr == null) {
                                    String string9 = this.$context.getString(R.string.quicktest_clip_failed);
                                    Intrinsics.checkNotNullExpressionValue(string9, str);
                                    return invokeSuspend$failure(string9);
                                }
                                ModelEntry modelEntry2 = this.$entry;
                                context5 = this.$context;
                                Result.Companion companion7 = Result.INSTANCE;
                                VoiceInputRequest voiceInputRequest = new VoiceInputRequest(bArr, modelEntry2.getBaseModel().getId(), "en", null, null, modelEntry2.getModel(), 24, null);
                                this.L$0 = spoken;
                                this.L$1 = context5;
                                this.L$2 = null;
                                this.label = 4;
                                objTranscribe = voice.transcribe(voiceInputRequest, this);
                                if (objTranscribe == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result9 = $result5;
                                $result10 = objTranscribe;
                                spoken2 = spoken;
                                try {
                                    VoiceInputResponse resp3 = (VoiceInputResponse) $result10;
                                    string = StringsKt.trim((CharSequence) resp3.getText()).toString();
                                    length = string.length();
                                    if (length == 0) {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        string = "(empty transcription)";
                                    }
                                    String heard = string;
                                    String spoken3 = context5.getString(R.string.quicktest_transcript_result, spoken2, heard);
                                    Intrinsics.checkNotNullExpressionValue(spoken3, str);
                                    failureM13175constructorimpl = Result.m13175constructorimpl(new QuickTestState.TextReply(spoken3));
                                } catch (Throwable th7) {
                                    th = th7;
                                    length = $result9;
                                    Object $result11 = Result.INSTANCE;
                                    failureM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                                it = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl);
                                if (it != null) {
                                    message = it.getMessage();
                                    if (message == null) {
                                        message = "Transcription request failed.";
                                    }
                                    failureM13175constructorimpl = invokeSuspend$failure(message);
                                }
                                return (QuickTestState) failureM13175constructorimpl;
                            }
                            if (!voice.getSupportsVoiceOutput()) {
                                String string10 = this.$context.getString(R.string.quicktest_voice_unsupported);
                                Intrinsics.checkNotNullExpressionValue(string10, str);
                                return invokeSuspend$failure(string10);
                            }
                            ModelEntry modelEntry3 = this.$entry;
                            context = this.$context;
                            try {
                                Result.Companion companion8 = Result.INSTANCE;
                                VoiceOutputRequest voiceOutputRequest = new VoiceOutputRequest("Hi! This is Omega testing text to speech.", modelEntry3.getModel().getId(), modelEntry3.getModel().getId(), null, null, modelEntry3.getModel(), 24, null);
                                this.L$0 = context;
                                this.L$1 = null;
                                this.label = 2;
                                objSynthesize = voice.synthesize(voiceOutputRequest, this);
                                if (objSynthesize == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                context2 = context;
                                $result6 = objSynthesize;
                                data = (byte[]) $result6;
                                if (data.length != 0) {
                                    z2 = false;
                                }
                                if (z2) {
                                    String string11 = context2.getString(R.string.quicktest_no_audio);
                                    Intrinsics.checkNotNullExpressionValue(string11, str);
                                    audioReply = invokeSuspend$failure(string11);
                                } else {
                                    audioReply = new QuickTestState.AudioReply(data);
                                }
                                failureM13175constructorimpl2 = Result.m13175constructorimpl(audioReply);
                                it2 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl2);
                                if (it2 != null) {
                                    message2 = it2.getMessage();
                                    if (message2 == null) {
                                        message2 = "Speech request failed.";
                                    }
                                    failureM13175constructorimpl2 = invokeSuspend$failure(message2);
                                }
                                return (QuickTestState) failureM13175constructorimpl2;
                            } catch (Throwable th8) {
                                th = th8;
                                $result6 = $result2;
                                Result.Companion companion9 = Result.INSTANCE;
                                failureM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        break;
                    case 1:
                        $result3 = $result;
                        ProviderInstance instance2 = (ProviderInstance) this.L$1;
                        CoroutineScope $this$withContext3 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure($result3);
                        $result2 = $result3;
                        $this$withContext = $this$withContext3;
                        instance = instance2;
                        apiKey = (String) $result3;
                        if (apiKey == null) {
                            return invokeSuspend$failure("No API key configured for this provider.");
                        }
                        if (this.$kind == QuickTestKind.SPEECH_OUT) {
                        }
                        voiceProviderMake = VoiceProviderFactory.INSTANCE.make(instance, apiKey);
                        if (voiceProviderMake == null) {
                            String string12 = this.$context.getString(R.string.quicktest_voice_unsupported);
                            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                            return invokeSuspend$failure(string12);
                        }
                        voice = voiceProviderMake;
                        if (WhenMappings.$EnumSwitchMapping$0[this.$kind.ordinal()] != 1) {
                            if (!voice.getSupportsVoiceOutput()) {
                                String string13 = this.$context.getString(R.string.quicktest_voice_unsupported);
                                Intrinsics.checkNotNullExpressionValue(string13, str);
                                return invokeSuspend$failure(string13);
                            }
                            ModelEntry modelEntry4 = this.$entry;
                            context = this.$context;
                            Result.Companion companion10 = Result.INSTANCE;
                            VoiceOutputRequest voiceOutputRequest2 = new VoiceOutputRequest("Hi! This is Omega testing text to speech.", modelEntry4.getModel().getId(), modelEntry4.getModel().getId(), null, null, modelEntry4.getModel(), 24, null);
                            this.L$0 = context;
                            this.L$1 = null;
                            this.label = 2;
                            objSynthesize = voice.synthesize(voiceOutputRequest2, this);
                            if (objSynthesize == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context2 = context;
                            $result6 = objSynthesize;
                            data = (byte[]) $result6;
                            if (data.length != 0) {
                                z2 = false;
                            }
                            if (z2) {
                                String string14 = context2.getString(R.string.quicktest_no_audio);
                                Intrinsics.checkNotNullExpressionValue(string14, str);
                                audioReply = invokeSuspend$failure(string14);
                            } else {
                                audioReply = new QuickTestState.AudioReply(data);
                            }
                            failureM13175constructorimpl2 = Result.m13175constructorimpl(audioReply);
                            it2 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl2);
                            if (it2 != null) {
                                message2 = it2.getMessage();
                                if (message2 == null) {
                                    message2 = "Speech request failed.";
                                }
                                failureM13175constructorimpl2 = invokeSuspend$failure(message2);
                            }
                            return (QuickTestState) failureM13175constructorimpl2;
                        }
                        if (!voice.getSupportsVoiceInput()) {
                            String string15 = this.$context.getString(R.string.quicktest_voice_unsupported);
                            Intrinsics.checkNotNullExpressionValue(string15, str);
                            return invokeSuspend$failure(string15);
                        }
                        this.L$0 = $this$withContext;
                        this.L$1 = voice;
                        this.L$2 = "Hello from Omega, testing speech to text.";
                        this.label = 3;
                        objSynthesizeTestClip = QuickTestSheetKt.synthesizeTestClip(this.$context, "Hello from Omega, testing speech to text.", this);
                        if (objSynthesizeTestClip == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        spoken = "Hello from Omega, testing speech to text.";
                        $result4 = objSynthesizeTestClip;
                        $result5 = $result2;
                        bArr = (byte[]) $result4;
                        if (bArr == null) {
                            String string16 = this.$context.getString(R.string.quicktest_clip_failed);
                            Intrinsics.checkNotNullExpressionValue(string16, str);
                            return invokeSuspend$failure(string16);
                        }
                        ModelEntry modelEntry5 = this.$entry;
                        context5 = this.$context;
                        Result.Companion companion11 = Result.INSTANCE;
                        VoiceInputRequest voiceInputRequest2 = new VoiceInputRequest(bArr, modelEntry5.getBaseModel().getId(), "en", null, null, modelEntry5.getModel(), 24, null);
                        this.L$0 = spoken;
                        this.L$1 = context5;
                        this.L$2 = null;
                        this.label = 4;
                        objTranscribe = voice.transcribe(voiceInputRequest2, this);
                        if (objTranscribe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result9 = $result5;
                        $result10 = objTranscribe;
                        spoken2 = spoken;
                        VoiceInputResponse resp4 = (VoiceInputResponse) $result10;
                        string = StringsKt.trim((CharSequence) resp4.getText()).toString();
                        length = string.length();
                        if (length == 0) {
                            z2 = false;
                        }
                        if (z2) {
                            string = "(empty transcription)";
                        }
                        String heard2 = string;
                        String spoken4 = context5.getString(R.string.quicktest_transcript_result, spoken2, heard2);
                        Intrinsics.checkNotNullExpressionValue(spoken4, str);
                        failureM13175constructorimpl = Result.m13175constructorimpl(new QuickTestState.TextReply(spoken4));
                        it = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl);
                        if (it != null) {
                            message = it.getMessage();
                            if (message == null) {
                                message = "Transcription request failed.";
                            }
                            failureM13175constructorimpl = invokeSuspend$failure(message);
                        }
                        return (QuickTestState) failureM13175constructorimpl;
                    case 2:
                        $result6 = $result;
                        context2 = (Context) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result6);
                            $result2 = $result6;
                            str = "getString(...)";
                            data = (byte[]) $result6;
                            if (data.length != 0) {
                                z2 = false;
                            }
                            if (z2) {
                                String string17 = context2.getString(R.string.quicktest_no_audio);
                                Intrinsics.checkNotNullExpressionValue(string17, str);
                                audioReply = invokeSuspend$failure(string17);
                            } else {
                                audioReply = new QuickTestState.AudioReply(data);
                            }
                            failureM13175constructorimpl2 = Result.m13175constructorimpl(audioReply);
                            break;
                        } catch (Throwable th9) {
                            th = th9;
                            Result.Companion companion12 = Result.INSTANCE;
                            failureM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        it2 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl2);
                        if (it2 != null) {
                            message2 = it2.getMessage();
                            if (message2 == null) {
                                message2 = "Speech request failed.";
                            }
                            failureM13175constructorimpl2 = invokeSuspend$failure(message2);
                        }
                        return (QuickTestState) failureM13175constructorimpl2;
                    case 3:
                        $result4 = $result;
                        String spoken5 = (String) this.L$2;
                        voice = (VoiceProvider) this.L$1;
                        ResultKt.throwOnFailure($result4);
                        spoken = spoken5;
                        str = "getString(...)";
                        $result5 = $result4;
                        bArr = (byte[]) $result4;
                        if (bArr == null) {
                            String string18 = this.$context.getString(R.string.quicktest_clip_failed);
                            Intrinsics.checkNotNullExpressionValue(string18, str);
                            return invokeSuspend$failure(string18);
                        }
                        ModelEntry modelEntry6 = this.$entry;
                        context5 = this.$context;
                        Result.Companion companion13 = Result.INSTANCE;
                        VoiceInputRequest voiceInputRequest3 = new VoiceInputRequest(bArr, modelEntry6.getBaseModel().getId(), "en", null, null, modelEntry6.getModel(), 24, null);
                        this.L$0 = spoken;
                        this.L$1 = context5;
                        this.L$2 = null;
                        this.label = 4;
                        objTranscribe = voice.transcribe(voiceInputRequest3, this);
                        if (objTranscribe == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result9 = $result5;
                        $result10 = objTranscribe;
                        spoken2 = spoken;
                        VoiceInputResponse resp5 = (VoiceInputResponse) $result10;
                        string = StringsKt.trim((CharSequence) resp5.getText()).toString();
                        length = string.length();
                        if (length == 0) {
                            z2 = false;
                        }
                        if (z2) {
                            string = "(empty transcription)";
                        }
                        String heard3 = string;
                        String spoken6 = context5.getString(R.string.quicktest_transcript_result, spoken2, heard3);
                        Intrinsics.checkNotNullExpressionValue(spoken6, str);
                        failureM13175constructorimpl = Result.m13175constructorimpl(new QuickTestState.TextReply(spoken6));
                        it = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl);
                        if (it != null) {
                            message = it.getMessage();
                            if (message == null) {
                                message = "Transcription request failed.";
                            }
                            failureM13175constructorimpl = invokeSuspend$failure(message);
                        }
                        return (QuickTestState) failureM13175constructorimpl;
                    case 4:
                        $result10 = $result;
                        Context context9 = (Context) this.L$1;
                        spoken2 = (String) this.L$0;
                        ResultKt.throwOnFailure($result10);
                        context5 = context9;
                        str = "getString(...)";
                        $result9 = $result10;
                        VoiceInputResponse resp6 = (VoiceInputResponse) $result10;
                        string = StringsKt.trim((CharSequence) resp6.getText()).toString();
                        length = string.length();
                        if (length == 0) {
                            z2 = false;
                        }
                        if (z2) {
                            string = "(empty transcription)";
                        }
                        String heard4 = string;
                        String spoken7 = context5.getString(R.string.quicktest_transcript_result, spoken2, heard4);
                        Intrinsics.checkNotNullExpressionValue(spoken7, str);
                        failureM13175constructorimpl = Result.m13175constructorimpl(new QuickTestState.TextReply(spoken7));
                        it = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl);
                        if (it != null) {
                            message = it.getMessage();
                            if (message == null) {
                                message = "Transcription request failed.";
                            }
                            failureM13175constructorimpl = invokeSuspend$failure(message);
                        }
                        return (QuickTestState) failureM13175constructorimpl;
                    case 5:
                        $result7 = $result;
                        context3 = (Context) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result7);
                            $result2 = $result7;
                            LLMResponse resp7 = (LLMResponse) $result7;
                            String text2 = StringsKt.trim((CharSequence) resp7.getText()).toString();
                            string2 = text2;
                            if (string2.length() == 0) {
                                z2 = false;
                            }
                            if (z2) {
                                string2 = context3.getString(R.string.quicktest_empty_reply);
                                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            }
                            failureM13175constructorimpl3 = Result.m13175constructorimpl(new QuickTestState.TextReply(string2));
                            break;
                        } catch (Throwable th10) {
                            th2 = th10;
                            Result.Companion companion14 = Result.INSTANCE;
                            failureM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
                        }
                        it3 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl3);
                        if (it3 != null) {
                            message3 = it3.getMessage();
                            if (message3 == null) {
                                message3 = "Request failed.";
                            }
                            failureM13175constructorimpl3 = invokeSuspend$failure(message3);
                        }
                        return (QuickTestState) failureM13175constructorimpl3;
                    case 6:
                        $result8 = $result;
                        context4 = (Context) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result8);
                            $result2 = $result8;
                            LLMResponse resp8 = (LLMResponse) $result8;
                            Iterable $this$firstOrNull$iv2 = resp8.getMediaAttachments();
                            while (r4.hasNext()) {
                                if (((LLMMediaAttachment) element$iv).getType() == LLMMediaAttachment.MediaType.IMAGE) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    obj = element$iv;
                                    img = (LLMMediaAttachment) obj;
                                    if (img == null) {
                                        String string19 = context4.getString(R.string.quicktest_no_image);
                                        Intrinsics.checkNotNullExpressionValue(string19, "getString(...)");
                                        imageReply = invokeSuspend$failure(string19);
                                    } else {
                                        imageReply = new QuickTestState.ImageReply(img.getData());
                                    }
                                    failureM13175constructorimpl4 = Result.m13175constructorimpl(imageReply);
                                    it4 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl4);
                                    if (it4 != null) {
                                        message4 = it4.getMessage();
                                        if (message4 == null) {
                                            message4 = "Image request failed.";
                                        }
                                        failureM13175constructorimpl4 = invokeSuspend$failure(message4);
                                    }
                                    return (QuickTestState) failureM13175constructorimpl4;
                                }
                            }
                            img = (LLMMediaAttachment) obj;
                            if (img == null) {
                                String string110 = context4.getString(R.string.quicktest_no_image);
                                Intrinsics.checkNotNullExpressionValue(string110, "getString(...)");
                                imageReply = invokeSuspend$failure(string110);
                            } else {
                                imageReply = new QuickTestState.ImageReply(img.getData());
                            }
                            failureM13175constructorimpl4 = Result.m13175constructorimpl(imageReply);
                            break;
                        } catch (Throwable th11) {
                            th3 = th11;
                            Result.Companion companion15 = Result.INSTANCE;
                            failureM13175constructorimpl4 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                        }
                        it4 = Result.m13178exceptionOrNullimpl(failureM13175constructorimpl4);
                        if (it4 != null) {
                            message4 = it4.getMessage();
                            if (message4 == null) {
                                message4 = "Image request failed.";
                            }
                            failureM13175constructorimpl4 = invokeSuspend$failure(message4);
                        }
                        return (QuickTestState) failureM13175constructorimpl4;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th12) {
                th = th12;
            }
        }

        private static final QuickTestState.Failure invokeSuspend$failure(String msg) {
            return new QuickTestState.Failure(msg);
        }
    }

    public static final Object performTest(QuickTestKind kind, ModelEntry entry, ProviderRepository providerRepository, Context context, Continuation<? super QuickTestState> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C18852(providerRepository, entry, kind, context, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0082 A[Catch: all -> 0x0037, Exception -> 0x003a, TryCatch #1 {Exception -> 0x003a, blocks: (B:13:0x0032, B:24:0x007d, B:26:0x0082, B:34:0x0092), top: B:55:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:31:0x008d  */
    /* JADX WARN: Code duplicated, block: B:32:0x008e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[Catch: all -> 0x0037, Exception -> 0x003a, TRY_LEAVE, TryCatch #1 {Exception -> 0x003a, blocks: (B:13:0x0032, B:24:0x007d, B:26:0x0082, B:34:0x0092), top: B:55:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object synthesizeTestClip(Context context, String text, Continuation<? super byte[]> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        File file;
        Object objWithTimeoutOrNull;
        Boolean bool;
        boolean it;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        byte[] bytes = null;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                File file2 = new File(context.getCacheDir(), "quicktest-clip-" + System.currentTimeMillis() + ".wav");
                try {
                    C18862 c18862 = new C18862(context, text, file2, null);
                    anonymousClass1.L$0 = file2;
                    anonymousClass1.label = 1;
                    objWithTimeoutOrNull = TimeoutKt.withTimeoutOrNull(15000L, c18862, anonymousClass1);
                    if (objWithTimeoutOrNull == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file = file2;
                    bool = (Boolean) objWithTimeoutOrNull;
                    if (bool != null) {
                        it = bool.booleanValue();
                        if (it) {
                            z = false;
                        }
                        if (z) {
                            bool = null;
                        }
                        if (bool != null) {
                            bool.booleanValue();
                            bytes = FilesKt.readBytes(file);
                        }
                        break;
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                        break;
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    return bytes;
                } catch (Exception e) {
                    e = e;
                    file = file2;
                    AppLogger.INSTANCE.warning(TAG, "[QuickTest] test clip synthesis failed: " + e.getMessage());
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                    } catch (Throwable th2) {
                        th = th2;
                        Result.Companion companion4 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    file = file2;
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                        break;
                    } catch (Throwable th4) {
                        Result.Companion companion6 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th4));
                    }
                    throw th;
                }
                break;
            case 1:
                file = (File) anonymousClass1.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure($result);
                        objWithTimeoutOrNull = $result;
                        bool = (Boolean) objWithTimeoutOrNull;
                        if (bool != null) {
                            it = bool.booleanValue();
                            if (it) {
                                z = false;
                            }
                            if (z) {
                                bool = null;
                            }
                            if (bool != null) {
                                bool.booleanValue();
                                bytes = FilesKt.readBytes(file);
                            }
                        }
                        Result.Companion companion7 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                        break;
                    } catch (Exception e2) {
                        e = e2;
                        AppLogger.INSTANCE.warning(TAG, "[QuickTest] test clip synthesis failed: " + e.getMessage());
                        Result.Companion companion8 = Result.INSTANCE;
                        Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                        break;
                    }
                    return bytes;
                } catch (Throwable th5) {
                    th = th5;
                    Result.Companion companion9 = Result.INSTANCE;
                    Result.m13175constructorimpl(Boxing.boxBoolean(file.delete()));
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.components.QuickTestSheetKt$synthesizeTestClip$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: QuickTestSheet.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.components.QuickTestSheetKt$synthesizeTestClip$2", f = "QuickTestSheet.kt", i = {0}, l = {627}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
    static final class C18862 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ File $file;
        final /* synthetic */ String $text;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18862(Context context, String str, File file, Continuation<? super C18862> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$text = str;
            this.$file = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C18862 c18862 = new C18862(this.$context, this.$text, this.$file, continuation);
            c18862.L$0 = obj;
            return c18862;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C18862) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r8v1, types: [T, android.speech.tts.TextToSpeech] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    final CoroutineScope $this$withTimeoutOrNull = (CoroutineScope) this.L$0;
                    Context context = this.$context;
                    final String str = this.$text;
                    final File file = this.$file;
                    this.L$0 = $this$withTimeoutOrNull;
                    this.L$1 = context;
                    this.L$2 = str;
                    this.L$3 = file;
                    this.label = 1;
                    C18862 uCont$iv = this;
                    CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
                    cancellable$iv.initCancellability();
                    final CancellableContinuationImpl cont = cancellable$iv;
                    final Ref.ObjectRef tts = new Ref.ObjectRef();
                    tts.element = new TextToSpeech(context, new TextToSpeech.OnInitListener() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$synthesizeTestClip$2$1$1
                        @Override // android.speech.tts.TextToSpeech.OnInitListener
                        public final void onInit(int status) {
                            if (status != 0) {
                                QuickTestSheetKt.C18862.invokeSuspend$lambda$1$finish($this$withTimeoutOrNull, cont, tts, false);
                                return;
                            }
                            TextToSpeech textToSpeech = tts.element;
                            if (textToSpeech != null) {
                                textToSpeech.setLanguage(Locale.US);
                            }
                            TextToSpeech textToSpeech2 = tts.element;
                            if (textToSpeech2 != null) {
                                final CoroutineScope coroutineScope = $this$withTimeoutOrNull;
                                final CancellableContinuation<Boolean> cancellableContinuation = cont;
                                final Ref.ObjectRef<TextToSpeech> objectRef = tts;
                                textToSpeech2.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$synthesizeTestClip$2$1$1.1
                                    @Override // android.speech.tts.UtteranceProgressListener
                                    public void onStart(String utteranceId) {
                                    }

                                    @Override // android.speech.tts.UtteranceProgressListener
                                    public void onDone(String utteranceId) {
                                        QuickTestSheetKt.C18862.invokeSuspend$lambda$1$finish(coroutineScope, cancellableContinuation, objectRef, true);
                                    }

                                    @Override // android.speech.tts.UtteranceProgressListener
                                    @Deprecated(message = "Deprecated in Java")
                                    public void onError(String utteranceId) {
                                        QuickTestSheetKt.C18862.invokeSuspend$lambda$1$finish(coroutineScope, cancellableContinuation, objectRef, false);
                                    }

                                    @Override // android.speech.tts.UtteranceProgressListener
                                    public void onError(String utteranceId, int errorCode) {
                                        QuickTestSheetKt.C18862.invokeSuspend$lambda$1$finish(coroutineScope, cancellableContinuation, objectRef, false);
                                    }
                                });
                            }
                            TextToSpeech textToSpeech3 = tts.element;
                            Integer result = textToSpeech3 != null ? Integer.valueOf(textToSpeech3.synthesizeToFile(str, new Bundle(), file, "quicktest-clip")) : null;
                            if (result == null || result.intValue() != 0) {
                                QuickTestSheetKt.C18862.invokeSuspend$lambda$1$finish($this$withTimeoutOrNull, cont, tts, false);
                            }
                        }
                    });
                    cont.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.openminis.app.ui.components.QuickTestSheetKt$synthesizeTestClip$2$1$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            invoke2(th);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(Throwable it) {
                            Unit unit;
                            CoroutineScope coroutineScope = $this$withTimeoutOrNull;
                            Ref.ObjectRef<TextToSpeech> objectRef = tts;
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                TextToSpeech textToSpeech = objectRef.element;
                                if (textToSpeech != null) {
                                    textToSpeech.shutdown();
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m13175constructorimpl(unit);
                            } catch (Throwable th) {
                                Result.Companion companion2 = Result.INSTANCE;
                                Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                    Object result = cancellable$iv.getResult();
                    if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        DebugProbesKt.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return result;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$finish(CoroutineScope $this$withTimeoutOrNull, CancellableContinuation<? super Boolean> cancellableContinuation, Ref.ObjectRef<TextToSpeech> objectRef, boolean ok) {
            Unit unit;
            try {
                Result.Companion companion = Result.INSTANCE;
                TextToSpeech textToSpeech = objectRef.element;
                if (textToSpeech != null) {
                    textToSpeech.shutdown();
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m13175constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (cancellableContinuation.isActive()) {
                Result.Companion companion3 = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m13175constructorimpl(Boolean.valueOf(ok)));
            }
        }
    }
}
