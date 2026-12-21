package com.omegabot.ui;

import android.content.Context;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.omegabot.core.SandboxDoctor;
import com.openminis.app.sandbox.RootfsInstallState;
import com.openminis.app.sandbox.RootfsManager;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OmegaSandboxInstall.kt */
/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001c\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005\u001a1\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\fH\u0007¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0002X\u008a\u0084\u0002²\u0006\n\u0010\b\u001a\u00020\u0005X\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002"}, d2 = {"sandboxInstallStep", "Lkotlin/Pair;", "", "", "st", "Lcom/openminis/app/sandbox/RootfsInstallState;", "SandboxInstallProgress", "", "state", "modifier", "Landroidx/compose/ui/Modifier;", "onClose", "Lkotlin/Function0;", "(Lcom/openminis/app/sandbox/RootfsInstallState;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "OmegaSandboxInstallBanner", "(Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "busy", "dismissedFail"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OmegaSandboxInstallKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OmegaSandboxInstallBanner$lambda$23(int i, Composer composer, int i2) {
        OmegaSandboxInstallBanner(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxInstallProgress$lambda$11(RootfsInstallState rootfsInstallState, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        SandboxInstallProgress(rootfsInstallState, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final Pair<String, Float> sandboxInstallStep(RootfsInstallState st) {
        StringBuilder sbAppend;
        String str;
        Intrinsics.checkNotNullParameter(st, "st");
        if (st instanceof RootfsInstallState.Preparing) {
            return TuplesKt.to("第 1 步 / 3 · 准备安装…", null);
        }
        if (!(st instanceof RootfsInstallState.Downloading)) {
            if (st instanceof RootfsInstallState.Extracting) {
                return TuplesKt.to("第 2 步 / 3 · 解压系统镜像 " + ((int) (((RootfsInstallState.Extracting) st).getProgress() * 100)) + "%", Float.valueOf(((RootfsInstallState.Extracting) st).getProgress()));
            }
            if (st instanceof RootfsInstallState.Finalizing) {
                return TuplesKt.to("第 3 步 / 3 · 配置沙箱…", Float.valueOf(1.0f));
            }
            if (st instanceof RootfsInstallState.Installed) {
                return TuplesKt.to("沙箱已就绪", Float.valueOf(1.0f));
            }
            return st instanceof RootfsInstallState.Failed ? TuplesKt.to(((RootfsInstallState.Failed) st).getError(), null) : TuplesKt.to("沙箱未安装", null);
        }
        if (((RootfsInstallState.Downloading) st).getProgress() >= 0.0f) {
            sbAppend = new StringBuilder().append("第 1 步 / 3 · 下载系统镜像 ").append((int) (((RootfsInstallState.Downloading) st).getProgress() * 100)).append("%（").append(((RootfsInstallState.Downloading) st).getSource());
            str = "）";
        } else {
            sbAppend = new StringBuilder().append("第 1 步 / 3 · 下载系统镜像（").append(((RootfsInstallState.Downloading) st).getSource());
            str = "）…";
        }
        String string = sbAppend.append(str).toString();
        Float fValueOf = Float.valueOf(((RootfsInstallState.Downloading) st).getProgress());
        float it = fValueOf.floatValue();
        return TuplesKt.to(string, (it > 0.0f ? 1 : (it == 0.0f ? 0 : -1)) >= 0 ? fValueOf : null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0375  */
    /* JADX WARN: Code duplicated, block: B:101:0x039d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0438  */
    /* JADX WARN: Code duplicated, block: B:107:0x0444  */
    /* JADX WARN: Code duplicated, block: B:108:0x044a  */
    /* JADX WARN: Code duplicated, block: B:111:0x047b  */
    /* JADX WARN: Code duplicated, block: B:114:0x048e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0491  */
    /* JADX WARN: Code duplicated, block: B:119:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:130:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:133:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:137:0x0654  */
    /* JADX WARN: Code duplicated, block: B:141:0x0660  */
    /* JADX WARN: Code duplicated, block: B:145:0x06ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:147:0x075c  */
    /* JADX WARN: Code duplicated, block: B:150:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0222  */
    /* JADX WARN: Code duplicated, block: B:78:0x0225  */
    /* JADX WARN: Code duplicated, block: B:81:0x0233  */
    /* JADX WARN: Code duplicated, block: B:82:0x0238  */
    /* JADX WARN: Code duplicated, block: B:85:0x0286  */
    /* JADX WARN: Code duplicated, block: B:86:0x028b  */
    /* JADX WARN: Code duplicated, block: B:89:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:91:0x0311  */
    public static final void SandboxInstallProgress(final RootfsInstallState state, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        Modifier modifier3;
        Function0<ComposeUiNode> function2;
        CompositionLocalMap localMap$iv$iv;
        Alignment.Horizontal horizontalAlignment$iv;
        String str;
        long jM9384getInk0d7_KjU;
        long jM9385getInk20d7_KjU;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Float frac;
        Composer $composer2;
        Function0<Unit> function4;
        boolean invalid$iv;
        Object it$iv;
        Modifier mod;
        boolean invalid$iv2;
        Object it$iv2;
        Intrinsics.checkNotNullParameter(state, "state");
        Composer $composer3 = $composer.startRestartGroup(-162169345);
        ComposerKt.sourceInformation($composer3, "C(SandboxInstallProgress)P(2)62@3013L7,63@3048L7,64@3091L16,68@3352L2039:OmegaSandboxInstall.kt#ekthvz");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(state) ? 4 : 2;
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
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer3.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            modifier3 = modifier2;
            function4 = function1;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            Function0<Unit> function5 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-162169345, $dirty2, -1, "com.omegabot.ui.SandboxInstallProgress (OmegaSandboxInstall.kt:61)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final Context ctx = (Context) objConsume;
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            OmegaSkin s = (OmegaSkin) objConsume2;
            State busy$delegate = SnapshotStateKt.collectAsState(SandboxDoctor.INSTANCE.getBusy(), null, $composer3, 0, 1);
            Pair<String, Float> pairSandboxInstallStep = sandboxInstallStep(state);
            String text = pairSandboxInstallStep.component1();
            final Float frac2 = pairSandboxInstallStep.component2();
            boolean running = (state instanceof RootfsInstallState.Preparing) || (state instanceof RootfsInstallState.Downloading) || (state instanceof RootfsInstallState.Extracting) || (state instanceof RootfsInstallState.Finalizing);
            int $changed$iv = ($dirty2 >> 3) & 14;
            Modifier modifier$iv = modifier4;
            ComposerKt.sourceInformationMarkerStart($composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv2, $composer3, (($changed$iv >> 3) & 14) | (($changed$iv >> 3) & 112));
            int $changed$iv$iv = ($changed$iv << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            modifier3 = modifier4;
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                horizontalAlignment$iv = horizontalAlignment$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                horizontalAlignment$iv = horizontalAlignment$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i4 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i5 = (($changed$iv >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, 926550574, "C69@3379L157,70@3545L29,71@3583L104,78@4089L30,79@4128L1257:OmegaSandboxInstall.kt#ekthvz");
                if (state instanceof RootfsInstallState.Failed) {
                    str = "沙箱安装失败";
                } else {
                    str = "正在安装沙箱";
                }
                String str2 = str;
                TextStyle row = OmegaType.INSTANCE.getRow();
                if (state instanceof RootfsInstallState.Failed) {
                    jM9384getInk0d7_KjU = s.m9379getBad0d7_KjU();
                } else {
                    jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
                }
                TextKt.m3225Text4IGK_g(str2, (Modifier) null, jM9384getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row, $composer3, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
                TextStyle caption = OmegaType.INSTANCE.getCaption();
                if (state instanceof RootfsInstallState.Failed) {
                    jM9385getInk20d7_KjU = s.m9379getBad0d7_KjU();
                } else {
                    jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
                }
                TextKt.m3225Text4IGK_g(text, (Modifier) null, jM9385getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption, $composer3, 0, 0, 65530);
                $composer3.startReplaceGroup(999728575);
                ComposerKt.sourceInformation($composer3, "73@3723L29");
                if (running) {
                    SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                    mod = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(5)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(3)));
                    if (frac2 != null) {
                        $composer3.startReplaceGroup(999733955);
                        ComposerKt.sourceInformation($composer3, "75@3908L8,75@3873L100");
                        $composer3.startReplaceGroup(999734983);
                        ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                        invalid$iv2 = $composer3.changed(frac2);
                        it$iv2 = $composer3.rememberedValue();
                        if (!invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Float.valueOf(frac2.floatValue());
                                }
                            };
                            $composer3.updateRememberedValue(value$iv);
                            it$iv2 = value$iv;
                        }
                        $composer3.endReplaceGroup();
                        ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv2, mod, s.m9377getAccent0d7_KjU(), s.m9382getGlass0d7_KjU(), 0, 0.0f, null, $composer3, 0, 112);
                        $composer3.endReplaceGroup();
                    } else {
                        $composer3.startReplaceGroup(999737710);
                        ComposerKt.sourceInformation($composer3, "76@3991L79");
                        ProgressIndicatorKt.m2908LinearProgressIndicatorrIrjwxo(mod, s.m9377getAccent0d7_KjU(), s.m9382getGlass0d7_KjU(), 0, 0.0f, $composer3, 0, 24);
                        $composer3.endReplaceGroup();
                    }
                }
                $composer3.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
                ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier modifier$iv2 = Modifier.INSTANCE;
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv2 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer3, modifier$iv2);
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
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    frac = frac2;
                } else {
                    frac = frac2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                    int i6 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i7 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -2004181044, "C:OmegaSandboxInstall.kt#ekthvz");
                    $composer3.startReplaceGroup(489537540);
                    ComposerKt.sourceInformation($composer3, "83@4478L50,81@4272L302");
                    if (!running && !(state instanceof RootfsInstallState.Finalizing)) {
                        TextStyle row2 = OmegaType.INSTANCE.getRow();
                        long jM9379getBad0d7_KjU = s.m9379getBad0d7_KjU();
                        Modifier modifierClip = ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM()));
                        long jM9379getBad0d7_KjU2 = s.m9379getBad0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default = BackgroundKt.m260backgroundbw27NRU$default(modifierClip, Color.m5201copywmQWz5c(jM9379getBad0d7_KjU2, (14 & 1) != 0 ? Color.m5205getAlphaimpl(jM9379getBad0d7_KjU2) : 0.12f, (14 & 2) != 0 ? Color.m5209getRedimpl(jM9379getBad0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m5208getGreenimpl(jM9379getBad0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m5206getBlueimpl(jM9379getBad0d7_KjU2) : 0.0f), null, 2, null);
                        $composer3.startReplaceGroup(489546160);
                        ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                        boolean invalid$iv3 = $composer3.changedInstance(ctx);
                        Object it$iv3 = $composer3.rememberedValue();
                        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$5$lambda$4(ctx);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv2);
                            it$iv3 = value$iv2;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("取消", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default, false, false, (Function0) it$iv3, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(7)), jM9379getBad0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row2, $composer3, 6, 0, 65528);
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(489550489);
                    ComposerKt.sourceInformation($composer3, "88@4904L80,86@4675L355");
                    if ((state instanceof RootfsInstallState.Failed) && SandboxInstallProgress$lambda$1(busy$delegate) == null) {
                        TextStyle row3 = OmegaType.INSTANCE.getRow();
                        TextStyle textStyleM7406copyp1EtxEg = row3.m7406copyp1EtxEg((16777183 & 1) != 0 ? row3.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row3.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row3.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row3.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row3.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row3.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row3.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row3.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row3.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row3.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row3.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row3.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row3.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row3.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row3.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row3.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row3.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row3.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row3.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row3.platformStyle : null, (16777183 & 1048576) != 0 ? row3.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row3.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row3.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row3.paragraphStyle.getTextMotion() : null);
                        long jM9388getOnAccent0d7_KjU = s.m9388getOnAccent0d7_KjU();
                        Modifier modifierM260backgroundbw27NRU$default2 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9377getAccent0d7_KjU(), null, 2, null);
                        $composer3.startReplaceGroup(489559822);
                        ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                        invalid$iv = $composer3.changedInstance(ctx);
                        it$iv = $composer3.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                            it$iv = value$iv3;
                        }
                        $composer3.endReplaceGroup();
                        TextKt.m3225Text4IGK_g("重试", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default2, false, false, (Function0) it$iv, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(7)), jM9388getOnAccent0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg, $composer3, 6, 0, 65528);
                    }
                    $composer3.endReplaceGroup();
                    $composer3.startReplaceGroup(489564956);
                    ComposerKt.sourceInformation($composer3, "91@5108L253");
                    if (function5 != null || running) {
                        $composer2 = $composer3;
                    } else {
                        $composer2 = $composer3;
                        TextKt.m3225Text4IGK_g("关闭", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9382getGlass0d7_KjU(), null, 2, null), false, false, function5, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(7)), s.m9385getInk20d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, OmegaType.INSTANCE.getRow(), $composer2, 6, 0, 65528);
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    r10.endNode();
                    ComposerKt.sourceInformationMarkerEnd(r10);
                    ComposerKt.sourceInformationMarkerEnd(r10);
                    ComposerKt.sourceInformationMarkerEnd(r10);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function4 = function5;
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i8 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                int i9 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -2004181044, "C:OmegaSandboxInstall.kt#ekthvz");
                $composer3.startReplaceGroup(489537540);
                ComposerKt.sourceInformation($composer3, "83@4478L50,81@4272L302");
                if (!running) {
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(489550489);
                ComposerKt.sourceInformation($composer3, "88@4904L80,86@4675L355");
                if (state instanceof RootfsInstallState.Failed) {
                    TextStyle row4 = OmegaType.INSTANCE.getRow();
                    TextStyle textStyleM7406copyp1EtxEg2 = row4.m7406copyp1EtxEg((16777183 & 1) != 0 ? row4.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row4.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row4.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row4.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row4.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row4.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row4.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row4.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row4.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row4.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row4.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row4.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row4.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row4.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row4.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row4.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row4.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row4.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row4.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row4.platformStyle : null, (16777183 & 1048576) != 0 ? row4.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row4.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row4.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row4.paragraphStyle.getTextMotion() : null);
                    long jM9388getOnAccent0d7_KjU2 = s.m9388getOnAccent0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default3 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9377getAccent0d7_KjU(), null, 2, null);
                    $composer3.startReplaceGroup(489559822);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                    invalid$iv = $composer3.changedInstance(ctx);
                    it$iv = $composer3.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv4 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                        it$iv = value$iv4;
                    } else {
                        Object value$iv5 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                        it$iv = value$iv5;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("重试", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default3, false, false, (Function0) it$iv, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(7)), jM9388getOnAccent0d7_KjU2, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg2, $composer3, 6, 0, 65528);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(489564956);
                ComposerKt.sourceInformation($composer3, "91@5108L253");
                if (function5 != null) {
                    $composer2 = $composer3;
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r10.endNode();
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function5;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i10 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i11 = (($changed$iv >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 926550574, "C69@3379L157,70@3545L29,71@3583L104,78@4089L30,79@4128L1257:OmegaSandboxInstall.kt#ekthvz");
            if (state instanceof RootfsInstallState.Failed) {
                str = "沙箱安装失败";
            } else {
                str = "正在安装沙箱";
            }
            String str3 = str;
            TextStyle row5 = OmegaType.INSTANCE.getRow();
            if (state instanceof RootfsInstallState.Failed) {
                jM9384getInk0d7_KjU = s.m9379getBad0d7_KjU();
            } else {
                jM9384getInk0d7_KjU = s.m9384getInk0d7_KjU();
            }
            TextKt.m3225Text4IGK_g(str3, (Modifier) null, jM9384getInk0d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, row5, $composer3, 0, 0, 65530);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(4)), $composer3, 6);
            TextStyle caption2 = OmegaType.INSTANCE.getCaption();
            if (state instanceof RootfsInstallState.Failed) {
                jM9385getInk20d7_KjU = s.m9379getBad0d7_KjU();
            } else {
                jM9385getInk20d7_KjU = s.m9385getInk20d7_KjU();
            }
            TextKt.m3225Text4IGK_g(text, (Modifier) null, jM9385getInk20d7_KjU, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, caption2, $composer3, 0, 0, 65530);
            $composer3.startReplaceGroup(999728575);
            ComposerKt.sourceInformation($composer3, "73@3723L29");
            if (running) {
                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer3, 6);
                mod = ClipKt.clip(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(5)), RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(Dp.m7946constructorimpl(3)));
                if (frac2 != null) {
                    $composer3.startReplaceGroup(999733955);
                    ComposerKt.sourceInformation($composer3, "75@3908L8,75@3873L100");
                    $composer3.startReplaceGroup(999734983);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                    invalid$iv2 = $composer3.changed(frac2);
                    it$iv2 = $composer3.rememberedValue();
                    if (!invalid$iv2) {
                    }
                    Object value$iv6 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(frac2.floatValue());
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                    it$iv2 = value$iv6;
                    $composer3.endReplaceGroup();
                    ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv2, mod, s.m9377getAccent0d7_KjU(), s.m9382getGlass0d7_KjU(), 0, 0.0f, null, $composer3, 0, 112);
                    $composer3.endReplaceGroup();
                } else {
                    $composer3.startReplaceGroup(999737710);
                    ComposerKt.sourceInformation($composer3, "76@3991L79");
                    ProgressIndicatorKt.m2908LinearProgressIndicatorrIrjwxo(mod, s.m9377getAccent0d7_KjU(), s.m9382getGlass0d7_KjU(), 0, 0.0f, $composer3, 0, 24);
                    $composer3.endReplaceGroup();
                }
            }
            $composer3.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(8));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer3, modifier$iv3);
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
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                frac = frac2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i12 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                int i13 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -2004181044, "C:OmegaSandboxInstall.kt#ekthvz");
                $composer3.startReplaceGroup(489537540);
                ComposerKt.sourceInformation($composer3, "83@4478L50,81@4272L302");
                if (!running) {
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(489550489);
                ComposerKt.sourceInformation($composer3, "88@4904L80,86@4675L355");
                if (state instanceof RootfsInstallState.Failed) {
                    TextStyle row6 = OmegaType.INSTANCE.getRow();
                    TextStyle textStyleM7406copyp1EtxEg3 = row6.m7406copyp1EtxEg((16777183 & 1) != 0 ? row6.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row6.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row6.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row6.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row6.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row6.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row6.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row6.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row6.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row6.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row6.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row6.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row6.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row6.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row6.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row6.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row6.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row6.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row6.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row6.platformStyle : null, (16777183 & 1048576) != 0 ? row6.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row6.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row6.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row6.paragraphStyle.getTextMotion() : null);
                    long jM9388getOnAccent0d7_KjU3 = s.m9388getOnAccent0d7_KjU();
                    Modifier modifierM260backgroundbw27NRU$default4 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9377getAccent0d7_KjU(), null, 2, null);
                    $composer3.startReplaceGroup(489559822);
                    ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                    invalid$iv = $composer3.changedInstance(ctx);
                    it$iv = $composer3.rememberedValue();
                    if (invalid$iv) {
                        Object value$iv7 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv7);
                        it$iv = value$iv7;
                    } else {
                        Object value$iv8 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv8);
                        it$iv = value$iv8;
                    }
                    $composer3.endReplaceGroup();
                    TextKt.m3225Text4IGK_g("重试", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default4, false, false, (Function0) it$iv, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(7)), jM9388getOnAccent0d7_KjU3, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg3, $composer3, 6, 0, 65528);
                }
                $composer3.endReplaceGroup();
                $composer3.startReplaceGroup(489564956);
                ComposerKt.sourceInformation($composer3, "91@5108L253");
                if (function5 != null) {
                    $composer2 = $composer3;
                } else {
                    $composer2 = $composer3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                r10.endNode();
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd(r10);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function4 = function5;
            } else {
                frac = frac2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i14 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            int i15 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -2004181044, "C:OmegaSandboxInstall.kt#ekthvz");
            $composer3.startReplaceGroup(489537540);
            ComposerKt.sourceInformation($composer3, "83@4478L50,81@4272L302");
            if (!running) {
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(489550489);
            ComposerKt.sourceInformation($composer3, "88@4904L80,86@4675L355");
            if (state instanceof RootfsInstallState.Failed) {
                TextStyle row7 = OmegaType.INSTANCE.getRow();
                TextStyle textStyleM7406copyp1EtxEg4 = row7.m7406copyp1EtxEg((16777183 & 1) != 0 ? row7.spanStyle.m7321getColor0d7_KjU() : 0L, (16777183 & 2) != 0 ? row7.spanStyle.getFontSize() : 0L, (16777183 & 4) != 0 ? row7.spanStyle.getFontWeight() : FontWeight.INSTANCE.getBold(), (16777183 & 8) != 0 ? row7.spanStyle.getFontStyle() : null, (16777183 & 16) != 0 ? row7.spanStyle.getFontSynthesis() : null, (16777183 & 32) != 0 ? row7.spanStyle.getFontFamily() : null, (16777183 & 64) != 0 ? row7.spanStyle.getFontFeatureSettings() : null, (16777183 & 128) != 0 ? row7.spanStyle.getLetterSpacing() : 0L, (16777183 & 256) != 0 ? row7.spanStyle.getBaselineShift() : null, (16777183 & 512) != 0 ? row7.spanStyle.getTextGeometricTransform() : null, (16777183 & 1024) != 0 ? row7.spanStyle.getLocaleList() : null, (16777183 & 2048) != 0 ? row7.spanStyle.getBackground() : 0L, (16777183 & 4096) != 0 ? row7.spanStyle.getTextDecoration() : null, (16777183 & 8192) != 0 ? row7.spanStyle.getShadow() : null, (16777183 & 16384) != 0 ? row7.spanStyle.getDrawStyle() : null, (16777183 & 32768) != 0 ? row7.paragraphStyle.getTextAlign() : 0, (16777183 & 65536) != 0 ? row7.paragraphStyle.getTextDirection() : 0, (16777183 & 131072) != 0 ? row7.paragraphStyle.getLineHeight() : 0L, (16777183 & 262144) != 0 ? row7.paragraphStyle.getTextIndent() : null, (16777183 & 524288) != 0 ? row7.platformStyle : null, (16777183 & 1048576) != 0 ? row7.paragraphStyle.getLineHeightStyle() : null, (16777183 & 2097152) != 0 ? row7.paragraphStyle.getLineBreak() : 0, (16777183 & 4194304) != 0 ? row7.paragraphStyle.getHyphens() : 0, (16777183 & 8388608) != 0 ? row7.paragraphStyle.getTextMotion() : null);
                long jM9388getOnAccent0d7_KjU4 = s.m9388getOnAccent0d7_KjU();
                Modifier modifierM260backgroundbw27NRU$default5 = BackgroundKt.m260backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m1200RoundedCornerShape0680j_4(OmegaRadius.INSTANCE.m9282getSmallD9Ej5fM())), s.m9377getAccent0d7_KjU(), null, 2, null);
                $composer3.startReplaceGroup(489559822);
                ComposerKt.sourceInformation($composer3, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
                invalid$iv = $composer3.changedInstance(ctx);
                it$iv = $composer3.rememberedValue();
                if (invalid$iv) {
                    Object value$iv9 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv9);
                    it$iv = value$iv9;
                } else {
                    Object value$iv10 = new Function0() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(ctx);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv10);
                    it$iv = value$iv10;
                }
                $composer3.endReplaceGroup();
                TextKt.m3225Text4IGK_g("重试", PaddingKt.m836paddingVpY3zN4(OmegaMotionKt.pressable$default(modifierM260backgroundbw27NRU$default5, false, false, (Function0) it$iv, 3, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(7)), jM9388getOnAccent0d7_KjU4, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, textStyleM7406copyp1EtxEg4, $composer3, 6, 0, 65528);
            }
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(489564956);
            ComposerKt.sourceInformation($composer3, "91@5108L253");
            if (function5 != null) {
                $composer2 = $composer3;
            } else {
                $composer2 = $composer3;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            r10.endNode();
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd(r10);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function4 = function5;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Function0<Unit> function6 = function4;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$11(state, modifier5, function6, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String SandboxInstallProgress$lambda$1(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxInstallProgress$lambda$10$lambda$9$lambda$5$lambda$4(Context $ctx) {
        RootfsManager.INSTANCE.getInstance($ctx).cancelInstall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7(Context $ctx) {
        SandboxDoctor.INSTANCE.repair($ctx, false, new Function1() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OmegaSandboxInstallKt.SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6((SandboxDoctor.Report) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SandboxInstallProgress$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(SandboxDoctor.Report it) {
        Intrinsics.checkNotNullParameter(it, "it");
        OmegaToast.show$default(OmegaToast.INSTANCE, it.getSummary(), null, 2, null);
        return Unit.INSTANCE;
    }

    public static final void OmegaSandboxInstallBanner(Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Composer $composer2 = $composer.startRestartGroup(-422792901);
        ComposerKt.sourceInformation($composer2, "C(OmegaSandboxInstallBanner)102@5543L7,103@5565L62,104@5662L16,105@5704L54,109@6068L37,109@6044L61,110@6133L7,111@6145L852:OmegaSandboxInstall.kt#ekthvz");
        if ($changed != 0 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-422792901, $changed, -1, "com.omegabot.ui.OmegaSandboxInstallBanner (OmegaSandboxInstall.kt:101)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(-1290872320);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                RootfsManager.Companion companion = RootfsManager.INSTANCE;
                Context applicationContext = ctx.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                Object value$iv = companion.getInstance(applicationContext);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            RootfsManager mgr = (RootfsManager) it$iv;
            $composer2.endReplaceGroup();
            State state$delegate = SnapshotStateKt.collectAsState(mgr.getInstallState(), null, $composer2, 0, 1);
            $composer2.startReplaceGroup(-1290867880);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState dismissedFail$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            boolean running = (OmegaSandboxInstallBanner$lambda$13(state$delegate) instanceof RootfsInstallState.Preparing) || (OmegaSandboxInstallBanner$lambda$13(state$delegate) instanceof RootfsInstallState.Downloading) || (OmegaSandboxInstallBanner$lambda$13(state$delegate) instanceof RootfsInstallState.Extracting) || (OmegaSandboxInstallBanner$lambda$13(state$delegate) instanceof RootfsInstallState.Finalizing);
            boolean show = running || ((OmegaSandboxInstallBanner$lambda$13(state$delegate) instanceof RootfsInstallState.Failed) && OmegaSandboxInstallBanner$lambda$15(dismissedFail$delegate) != OmegaSandboxInstallBanner$lambda$13(state$delegate));
            Boolean boolValueOf = Boolean.valueOf(running);
            $composer2.startReplaceGroup(-1290856249);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(running);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new OmegaSandboxInstallKt$OmegaSandboxInstallBanner$1$1(running, dismissedFail$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, 0);
            ProvidableCompositionLocal<OmegaSkin> localOmegaSkin = OmegaSkinsKt.getLocalOmegaSkin();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localOmegaSkin);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            OmegaSkin s = (OmegaSkin) objConsume2;
            Modifier modifier$iv$iv = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getBottomCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
            int $changed$iv$iv = (54 << 3) & 112;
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
            int i2 = ((54 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1817017701, "C114@6314L6,115@6383L6,117@6494L497,112@6226L765:OmegaSandboxInstall.kt#ekthvz");
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(240, 0, null, 6, null);
            $composer2.startReplaceGroup(-79931801);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = new Function1() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(OmegaSandboxInstallKt.OmegaSandboxInstallBanner$lambda$22$lambda$19$lambda$18(((Integer) obj).intValue()));
                    }
                };
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer2.endReplaceGroup();
            EnterTransition enterTransitionPlus = EnterExitTransitionKt.slideInVertically(tweenSpecTween$default, (Function1) it$iv4).plus(EnterExitTransitionKt.fadeIn$default(null, 0.0f, 3, null));
            TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(200, 0, null, 6, null);
            $composer2.startReplaceGroup(-79929593);
            ComposerKt.sourceInformation($composer2, "CC(remember):OmegaSandboxInstall.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(OmegaSandboxInstallKt.OmegaSandboxInstallBanner$lambda$22$lambda$21$lambda$20(((Integer) obj).intValue()));
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            AnimatedVisibilityKt.AnimatedVisibility(show, PaddingKt.m839paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.INSTANCE), 0.0f, 0.0f, 0.0f, Dp.m7946constructorimpl(96), 7, null), enterTransitionPlus, EnterExitTransitionKt.slideOutVertically(tweenSpecTween$default2, (Function1) it$iv5).plus(EnterExitTransitionKt.fadeOut$default(null, 0.0f, 3, null)), (String) null, ComposableLambdaKt.rememberComposableLambda(1500778393, true, new OmegaSandboxInstallKt$OmegaSandboxInstallBanner$2$3(s, state$delegate, dismissedFail$delegate), $composer2, 54), $composer2, 200064, 16);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.omegabot.ui.OmegaSandboxInstallKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OmegaSandboxInstallKt.OmegaSandboxInstallBanner$lambda$23($changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RootfsInstallState OmegaSandboxInstallBanner$lambda$13(State<? extends RootfsInstallState> state) {
        Object thisObj$iv = state.getValue();
        return (RootfsInstallState) thisObj$iv;
    }

    private static final RootfsInstallState OmegaSandboxInstallBanner$lambda$15(MutableState<RootfsInstallState> mutableState) {
        MutableState<RootfsInstallState> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaSandboxInstallBanner$lambda$22$lambda$19$lambda$18(int it) {
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int OmegaSandboxInstallBanner$lambda$22$lambda$21$lambda$20(int it) {
        return it;
    }
}
