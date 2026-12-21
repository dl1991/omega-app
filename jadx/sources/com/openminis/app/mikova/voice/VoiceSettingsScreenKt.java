package com.openminis.app.mikova.voice;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: VoiceSettingsScreen.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\u001a7\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0003¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\u0016\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013X\u008a\u008e\u0002"}, d2 = {"VoiceSettingsScreen", "", "onBack", "Lkotlin/Function0;", "prefer", "Lcom/openminis/app/mikova/voice/VoiceEngineId;", "onPreferChange", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function0;Lcom/openminis/app/mikova/voice/VoiceEngineId;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ProgressBar", "percent", "", "(ILandroidx/compose/runtime/Composer;I)V", "app_githubDebug", NotificationCompat.CATEGORY_PROGRESS, "", "", "Lcom/openminis/app/mikova/voice/VoiceModelManager$DownloadState;", "installedIds", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class VoiceSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressBar$lambda$9(int i, int i2, Composer composer, int i3) {
        ProgressBar(i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSettingsScreen$lambda$7(Function0 function0, VoiceEngineId voiceEngineId, Function1 function1, int i, Composer composer, int i2) {
        VoiceSettingsScreen(function0, voiceEngineId, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void VoiceSettingsScreen(final Function0<Unit> onBack, final VoiceEngineId prefer, final Function1<? super VoiceEngineId, Unit> onPreferChange, Composer $composer, int $changed) {
        Composer $composer2;
        final int i;
        final VoiceEngineId voiceEngineId;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(prefer, "prefer");
        Intrinsics.checkNotNullParameter(onPreferChange, "onPreferChange");
        Composer $composer3 = $composer.startRestartGroup(-1431392717);
        ComposerKt.sourceInformation($composer3, "C(VoiceSettingsScreen)P(!1,2)59@2431L7,60@2455L24,61@2531L16,63@2595L83,68@2818L22,68@2797L43,70@2893L6320,70@2846L6367:VoiceSettingsScreen.kt#xrn5zv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(prefer) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onPreferChange) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
            i = $changed;
            voiceEngineId = prefer;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1431392717, $dirty2, -1, "com.openminis.app.mikova.voice.VoiceSettingsScreen (VoiceSettingsScreen.kt:58)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer3, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer3, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3);
                $composer3.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final State progress$delegate = SnapshotStateKt.collectAsState(VoiceModelManager.INSTANCE.getProgressFlow(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(-592102837);
            ComposerKt.sourceInformation($composer3, "CC(remember):VoiceSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Iterable $this$map$iv = VoiceModelManager.INSTANCE.installed(ctx);
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    VoiceModelInfo it = (VoiceModelInfo) item$iv$iv;
                    destination$iv$iv.add(it.getId());
                    $this$map$iv = $this$map$iv;
                }
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(CollectionsKt.toSet((List) destination$iv$iv), null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState installedIds$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(-592095762);
            ComposerKt.sourceInformation($composer3, "CC(remember):VoiceSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(ctx);
            Object it$iv2 = $composer3.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new VoiceSettingsScreenKt$VoiceSettingsScreen$1$1(ctx, installedIds$delegate, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv2, $composer3, 6);
            $composer2 = $composer3;
            i = $changed;
            voiceEngineId = prefer;
            MibotUiKt.m9842MibotScaffoldWHejsw("语音设置", onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2110710188, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.voice.VoiceSettingsScreenKt.VoiceSettingsScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.openminis.app.mikova.voice.VoiceSettingsScreenKt$VoiceSettingsScreen$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: VoiceSettingsScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Function1<VoiceEngineId, Unit> $onPreferChange;
                    final /* synthetic */ VoiceEngineId $prefer;

                    /* JADX WARN: Multi-variable type inference failed */
                    AnonymousClass1(VoiceEngineId voiceEngineId, Function1<? super VoiceEngineId, Unit> function1) {
                        this.$prefer = voiceEngineId;
                        this.$onPreferChange = function1;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Object value$iv;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C74@2978L718:VoiceSettingsScreen.kt#xrn5zv");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1113704265, $changed, -1, "com.openminis.app.mikova.voice.VoiceSettingsScreen.<anonymous>.<anonymous> (VoiceSettingsScreen.kt:74)");
                            }
                            Modifier modifier$iv = PaddingKt.m837paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, MibotSpace.INSTANCE.m9790getSD9Ej5fM(), 1, null);
                            VoiceEngineId voiceEngineId = this.$prefer;
                            final Function1<VoiceEngineId, Unit> function1 = this.$onPreferChange;
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                            int $changed$iv$iv = (6 << 3) & 112;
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
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i2 = ((6 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -936677678, "C79@3272L40,75@3046L325,86@3621L42,82@3388L294:VoiceSettingsScreen.kt#xrn5zv");
                            boolean z = voiceEngineId == VoiceEngineId.SHERPA;
                            $composer.startReplaceGroup(-2108418755);
                            ComposerKt.sourceInformation($composer, "CC(remember):VoiceSettingsScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(function1);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                value$iv = new Function0() { // from class: com.openminis.app.mikova.voice.VoiceSettingsScreenKt$VoiceSettingsScreen$2$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return VoiceSettingsScreenKt.AnonymousClass2.AnonymousClass1.invoke$lambda$4$lambda$1$lambda$0(function1);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                            } else {
                                value$iv = it$iv;
                            }
                            $composer.endReplaceGroup();
                            MibotControlsKt.MibotRadioRow("离线 sherpa-onnx(优先)", "本机识别 + 合成,不出网;需下载模型。不可用时自动落回系统识别。", z, (Function0) value$iv, true, $composer, 24630, 0);
                            boolean z2 = voiceEngineId == VoiceEngineId.PLATFORM;
                            $composer.startReplaceGroup(-2108407585);
                            ComposerKt.sourceInformation($composer, "CC(remember):VoiceSettingsScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changed(function1);
                            Object it$iv2 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function0() { // from class: com.openminis.app.mikova.voice.VoiceSettingsScreenKt$VoiceSettingsScreen$2$1$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return VoiceSettingsScreenKt.AnonymousClass2.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(function1);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            $composer.endReplaceGroup();
                            MibotControlsKt.MibotRadioRow("系统识别(兜底)", "用安卓 SpeechRecognizer / TextToSpeech;依赖系统服务,可能出网。", z2, (Function0) it$iv2, false, $composer, 54, 16);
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
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function1 $onPreferChange) {
                        $onPreferChange.invoke(VoiceEngineId.SHERPA);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function1 $onPreferChange) {
                        $onPreferChange.invoke(VoiceEngineId.PLATFORM);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope MibotScaffold, Composer $composer4, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer4, "C72@2919L26,73@2964L742,73@2954L752,90@3715L96,95@3837L37,96@3883L26,195@8970L37,196@9016L145,199@9170L37:VoiceSettingsScreen.kt#xrn5zv");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2110710188, $changed2, -1, "com.openminis.app.mikova.voice.VoiceSettingsScreen.<anonymous> (VoiceSettingsScreen.kt:72)");
                        }
                        MibotUiKt.MibotSectionHeader("识别引擎", null, null, $composer4, 6, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1113704265, true, new AnonymousClass1(prefer, onPreferChange), $composer4, 54), $composer4, 3072, 7);
                        MibotUiKt.MibotFootnote("选离线时,引擎不可用(native so 加载失败或模型缺失)会自动用系统识别,语音页顶部会显示降级 chip。", $composer4, 6);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer4, 6);
                        MibotUiKt.MibotSectionHeader("模型管理", null, null, $composer4, 6, 6);
                        $composer4.startReplaceGroup(-786197457);
                        ComposerKt.sourceInformation($composer4, "*100@4202L4698,100@4107L4793,192@8913L37");
                        Iterable $this$forEach$iv = VoiceModelManager.INSTANCE.getCATALOG();
                        MutableState<Set<String>> mutableState = installedIds$delegate;
                        State<Map<String, VoiceModelManager.DownloadState>> state = progress$delegate;
                        Context context = ctx;
                        CoroutineScope coroutineScope = scope;
                        for (Object element$iv : $this$forEach$iv) {
                            VoiceModelInfo info = (VoiceModelInfo) element$iv;
                            boolean isInstalled = VoiceSettingsScreenKt.VoiceSettingsScreen$lambda$3(mutableState).contains(info.getId());
                            VoiceModelManager.DownloadState.Idle idle = (VoiceModelManager.DownloadState) VoiceSettingsScreenKt.VoiceSettingsScreen$lambda$0(state).get(info.getId());
                            if (idle == null) {
                                idle = VoiceModelManager.DownloadState.Idle.INSTANCE;
                            }
                            VoiceModelManager.DownloadState st = idle;
                            MibotUiKt.MibotCard(null, null, PaddingKt.m830PaddingValuesYgX7TsA$default(0.0f, MibotSpace.INSTANCE.m9790getSD9Ej5fM(), 1, null), ComposableLambdaKt.rememberComposableLambda(1813984621, true, new VoiceSettingsScreenKt$VoiceSettingsScreen$2$2$1(info, st, isInstalled, context, coroutineScope, mutableState), $composer4, 54), $composer4, 3456, 3);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer4, 6);
                            context = context;
                            mutableState = mutableState;
                            coroutineScope = coroutineScope;
                            state = state;
                        }
                        $composer4.endReplaceGroup();
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer4, 6);
                        MibotUiKt.MibotFootnote("模型来自 k2-fsa/sherpa-onnx 官方 Releases(asr-models / tts-models 两个 tag),下载到本应用私有目录,卸载即清。首次下载约 160MB,建议 Wi-Fi。", $composer4, 6);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer4, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer2, (($dirty2 << 3) & 112) | 196614, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.voice.VoiceSettingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSettingsScreenKt.VoiceSettingsScreen$lambda$7(onBack, voiceEngineId, onPreferChange, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, VoiceModelManager.DownloadState> VoiceSettingsScreen$lambda$0(State<? extends Map<String, ? extends VoiceModelManager.DownloadState>> state) {
        Object thisObj$iv = state.getValue();
        return (Map) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> VoiceSettingsScreen$lambda$3(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void VoiceSettingsScreen$refreshInstalled(Context ctx, MutableState<Set<String>> mutableState) {
        Iterable $this$map$iv = VoiceModelManager.INSTANCE.installed(ctx);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            VoiceModelInfo it = (VoiceModelInfo) item$iv$iv;
            destination$iv$iv.add(it.getId());
        }
        mutableState.setValue(CollectionsKt.toSet((List) destination$iv$iv));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ProgressBar(final int percent, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(655908255);
        ComposerKt.sourceInformation($composer2, "C(ProgressBar)207@9340L645:VoiceSettingsScreen.kt#xrn5zv");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(percent) ? 4 : 2;
        }
        if (($dirty & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(655908255, $dirty, -1, "com.openminis.app.mikova.voice.ProgressBar (VoiceSettingsScreen.kt:205)");
            }
            float frac = RangesKt.coerceIn(percent, 0, 100) / 100.0f;
            Modifier modifier$iv = SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(6), 0.0f, 2, null);
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv = (390 << 3) & 112;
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
            int i2 = ((390 >> 6) & 112) | 6;
            RowScope $this$ProgressBar_u24lambda_u248 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1870605077, "C215@9656L7,215@9572L92,211@9471L204,221@9892L8,221@9808L93,217@9684L228,223@9921L58:VoiceSettingsScreen.kt#xrn5zv");
            BoxKt.Box(FrostKt.m11207frostedvM50KUM(SizeKt.m873height3ABfNKs(RowScope.weight$default($this$ProgressBar_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m7946constructorimpl(6)), RoundedCornerShapeKt.RoundedCornerShape(50), FrostLevel.Card, false, 0.0f, null, MibotTokens.INSTANCE.m9798fieldWaAFU9c($composer2, 6), $composer2, 3456, 24), $composer2, 0);
            BoxKt.Box(FrostKt.m11207frostedvM50KUM(SizeKt.m873height3ABfNKs(RowScope.weight$default($this$ProgressBar_u24lambda_u248, Modifier.INSTANCE, RangesKt.coerceAtLeast(frac, 0.01f), false, 2, null), Dp.m7946constructorimpl(6)), RoundedCornerShapeKt.RoundedCornerShape(50), FrostLevel.Card, false, 0.0f, null, MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6), $composer2, 3456, 24), $composer2, 0);
            SpacerKt.Spacer(RowScope.weight$default($this$ProgressBar_u24lambda_u248, Modifier.INSTANCE, RangesKt.coerceAtLeast(1.0f - frac, 0.001f), false, 2, null), $composer2, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.voice.VoiceSettingsScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VoiceSettingsScreenKt.ProgressBar$lambda$9(percent, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
