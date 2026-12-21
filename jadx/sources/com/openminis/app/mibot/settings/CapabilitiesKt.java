package com.openminis.app.mibot.settings;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Capabilities.kt */
/* JADX INFO: loaded from: classes26.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u008e\u0002²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002"}, d2 = {"CapabilitiesScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "tick", "", "max", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CapabilitiesKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CapabilitiesScreen$lambda$8(Function0 function0, int i, Composer composer, int i2) {
        CapabilitiesScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CapabilitiesScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-71713632);
        ComposerKt.sourceInformation($composer2, "C(CapabilitiesScreen)134@7209L7,135@7233L33,136@7282L50,137@7358L40,137@7337L61,138@7414L41,139@7509L2442,139@7460L2491:Capabilities.kt#3ndvb8");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-71713632, $dirty2, -1, "com.openminis.app.mibot.settings.CapabilitiesScreen (Capabilities.kt:133)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(777694485);
            ComposerKt.sourceInformation($composer2, "CC(remember):Capabilities.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableIntState tick$delegate = (MutableIntState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(777696070);
            ComposerKt.sourceInformation($composer2, "CC(remember):Capabilities.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(Automation.INSTANCE.isMax(ctx)), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState max$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            $composer2.startReplaceGroup(777698492);
            ComposerKt.sourceInformation($composer2, "CC(remember):Capabilities.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = (Function2) new CapabilitiesKt$CapabilitiesScreen$1$1(tick$delegate, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, 6);
            int iCapabilitiesScreen$lambda$1 = CapabilitiesScreen$lambda$1(tick$delegate);
            $composer2.startReplaceGroup(777700285);
            ComposerKt.sourceInformation($composer2, "CC(remember):Capabilities.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(iCapabilitiesScreen$lambda$1);
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = Capabilities.INSTANCE.list(ctx);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final List caps = (List) it$iv4;
            $composer2.endReplaceGroup();
            MibotUiKt.m9842MibotScaffoldWHejsw("权限与自动化", onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2143261567, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.CapabilitiesKt.CapabilitiesScreen.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.settings.CapabilitiesKt$CapabilitiesScreen$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Capabilities.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ Context $ctx;
                    final /* synthetic */ MutableState<Boolean> $max$delegate;

                    AnonymousClass1(Context context, MutableState<Boolean> mutableState) {
                        this.$ctx = context;
                        this.$max$delegate = mutableState;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        boolean z;
                        boolean z2;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C*143@7802L35,143@7764L696:Capabilities.kt#3ndvb8");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1877490140, $changed, -1, "com.openminis.app.mibot.settings.CapabilitiesScreen.<anonymous>.<anonymous> (Capabilities.kt:142)");
                        }
                        Iterable $this$forEachIndexed$iv = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(false, TuplesKt.to("标准", "发给真人的邮件先确认；验证码优先自动，拿不到就请你来")), TuplesKt.to(true, TuplesKt.to("最高", "已给到最高权限时选它：AI 邮箱全自动发信（有记录、限速、10 秒可撤销），本机短信验证码自动填，保活不受省电限制"))});
                        final Context context = this.$ctx;
                        final MutableState<Boolean> mutableState = this.$max$delegate;
                        int $i$f$forEachIndexed = 0;
                        int index$iv = 0;
                        Iterator it = $this$forEachIndexed$iv.iterator();
                        while (it.hasNext()) {
                            Object item$iv = it.next();
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            Pair pair = (Pair) item$iv;
                            final boolean v = ((Boolean) pair.component1()).booleanValue();
                            Pair label = (Pair) pair.component2();
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(1772326068);
                            ComposerKt.sourceInformation($composer, "CC(remember):Capabilities.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(v) | $composer.changedInstance(context);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.CapabilitiesKt$CapabilitiesScreen$2$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return CapabilitiesKt.AnonymousClass2.AnonymousClass1.invoke$lambda$4$lambda$1$lambda$0(v, context, mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(11));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Context context2 = context;
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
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
                            int i = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -41955124, "C144@7955L370,148@8346L28:Capabilities.kt#3ndvb8");
                            Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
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
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i4 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1072611470, "C145@8116L11,145@8009L129,146@8274L11,146@8163L140:Capabilities.kt#3ndvb8");
                            TextKt.m3225Text4IGK_g("自动化等级：" + label.getFirst(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            TextKt.m3225Text4IGK_g((String) label.getSecond(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                            $composer.startReplaceGroup(-1941002401);
                            ComposerKt.sourceInformation($composer, "149@8409L33");
                            if (CapabilitiesKt.CapabilitiesScreen$lambda$4(mutableState) == v) {
                                MibotUiKt.StatusChip("当前", ChipKind.ACCENT, $composer, 54);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(-1414821364);
                            ComposerKt.sourceInformation($composer, "151@8489L14");
                            if (index$iv == 0) {
                                z = true;
                                z2 = false;
                                MibotControlsKt.m9767MibotDividerkHDZbjc(0.0f, $composer, 0, 1);
                            } else {
                                z = true;
                                z2 = false;
                            }
                            $composer.endReplaceGroup();
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            context = context2;
                            it = it2;
                            index$iv = index$iv2;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$4$lambda$1$lambda$0(boolean $v, Context $ctx, MutableState $max$delegate) {
                        CapabilitiesKt.CapabilitiesScreen$lambda$5($max$delegate, $v);
                        Automation.INSTANCE.set($ctx, $v);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope MibotScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer3, "C140@7519L27,141@7565L962,141@7555L972,154@8536L48,155@8593L32,156@8644L1188,156@8634L1198,174@9841L104:Capabilities.kt#3ndvb8");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2143261567, $changed2, -1, "com.openminis.app.mibot.settings.CapabilitiesScreen.<anonymous> (Capabilities.kt:140)");
                        }
                        MibotUiKt.MibotSectionHeader("自动化等级", null, null, $composer3, 6, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1877490140, true, new AnonymousClass1(ctx, max$delegate), $composer3, 54), $composer3, 3072, 7);
                        MibotUiKt.MibotFootnote("任何等级下：验证码图形/滑块永远由你完成，不接第三方接码平台。", $composer3, 6);
                        MibotUiKt.MibotSectionHeader("已授予 · 实际用途", null, null, $composer3, 6, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-760240243, true, new C01972(caps, ctx), $composer3, 54), $composer3, 3072, 7);
                        MibotUiKt.MibotFootnote("未做：用无障碍自动操作第三方 App 的登录流程（各 App 界面不同、需逐个适配，本版未接入）。App 里登录的凭据 Omega 读不到，Key 一律走官方网页控制台获取。", $composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.mibot.settings.CapabilitiesKt$CapabilitiesScreen$2$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: Capabilities.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C01972 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ List<Capabilities.Cap> $caps;
                    final /* synthetic */ Context $ctx;

                    C01972(List<Capabilities.Cap> list, Context context) {
                        this.$caps = list;
                        this.$ctx = context;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:56:0x02bc  */
                    /* JADX WARN: Code duplicated, block: B:59:0x02c8  */
                    /* JADX WARN: Code duplicated, block: B:60:0x02ce  */
                    /* JADX WARN: Code duplicated, block: B:71:0x0428  */
                    /* JADX WARN: Code duplicated, block: B:72:0x043e  */
                    /* JADX WARN: Code duplicated, block: B:74:0x0449  */
                    /* JADX WARN: Code duplicated, block: B:76:0x045a  */
                    /* JADX WARN: Code duplicated, block: B:77:0x045d  */
                    /* JADX WARN: Code duplicated, block: B:79:0x046a A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:80:0x046c  */
                    /* JADX WARN: Code duplicated, block: B:83:0x04a9  */
                    /* JADX WARN: Code duplicated, block: B:92:0x04cc A[SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:94:0x04b6 A[SYNTHETIC] */
                    public final void invoke(ColumnScope $this$MibotCard, Composer $composer, int $changed) {
                        Modifier.Companion companionM300clickableoSLSa3U;
                        Function0<ComposeUiNode> function0;
                        int index$iv;
                        int compositeKeyHash$iv$iv;
                        Function0<ComposeUiNode> constructor;
                        Function0<ComposeUiNode> function1;
                        Composer $this$Layout_u24lambda_u240$iv$iv;
                        Boolean granted;
                        String str;
                        final ColumnScope MibotCard = $this$MibotCard;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C*158@8704L1036:Capabilities.kt#3ndvb8");
                        int $dirty = $changed;
                        if (($changed & 6) == 0) {
                            $dirty |= $composer.changed(MibotCard) ? 4 : 2;
                        }
                        if (($dirty & 19) == 18 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-760240243, $dirty, -1, "com.openminis.app.mibot.settings.CapabilitiesScreen.<anonymous>.<anonymous> (Capabilities.kt:157)");
                        }
                        Iterable $this$forEachIndexed$iv = this.$caps;
                        final Context context = this.$ctx;
                        List<Capabilities.Cap> list = this.$caps;
                        int $i$f$forEachIndexed = 0;
                        int index$iv2 = 0;
                        Iterator it = $this$forEachIndexed$iv.iterator();
                        while (it.hasNext()) {
                            Object item$iv = it.next();
                            int index$iv3 = index$iv2 + 1;
                            if (index$iv2 < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final Capabilities.Cap c = (Capabilities.Cap) item$iv;
                            Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(-1414812924);
                            ComposerKt.sourceInformation($composer, "158@8780L89");
                            if (c.getSettings() != null) {
                                Modifier.Companion companion = Modifier.INSTANCE;
                                $composer.startReplaceGroup(1772357418);
                                ComposerKt.sourceInformation($composer, "CC(remember):Capabilities.kt#9igjgp");
                                boolean invalid$iv = (($dirty & 14) == 4) | $composer.changedInstance(context) | $composer.changedInstance(c);
                                Object it$iv = $composer.rememberedValue();
                                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                    Object value$iv = new Function0() { // from class: com.openminis.app.mibot.settings.CapabilitiesKt$CapabilitiesScreen$2$2$$ExternalSyntheticLambda0
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return CapabilitiesKt.AnonymousClass2.C01972.invoke$lambda$5$lambda$2$lambda$1(MibotCard, context, c);
                                        }
                                    };
                                    $composer.updateRememberedValue(value$iv);
                                    it$iv = value$iv;
                                }
                                $composer.endReplaceGroup();
                                companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(companion, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
                            } else {
                                $dirty = $dirty;
                                companionM300clickableoSLSa3U = Modifier.INSTANCE;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                            Context context2 = context;
                            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                            Iterator it2 = it;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function0 = constructor2;
                                $composer.createNode(function0);
                            } else {
                                function0 = constructor2;
                                $composer.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                                index$iv = index$iv3;
                            } else {
                                index$iv = index$iv3;
                                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                                int i2 = ((384 >> 6) & 112) | 6;
                                RowScope $this$invoke_u24lambda_u245_u24lambda_u244 = RowScopeInstance.INSTANCE;
                                ComposerKt.sourceInformationMarkerStart($composer, -40889096, "C160@9023L353,164@9397L28:Capabilities.kt#3ndvb8");
                                Modifier modifier$iv$iv = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv2 = (0 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv);
                                constructor = ComposeUiNode.INSTANCE.getConstructor();
                                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                                if (!($composer.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer.startReusableNode();
                                if ($composer.getInserting()) {
                                    function1 = constructor;
                                    $composer.createNode(function1);
                                } else {
                                    function1 = constructor;
                                    $composer.useNode();
                                }
                                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                                }
                                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i4 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, 1073670399, "C161@9170L11,161@9077L115,162@9325L11,162@9217L137:Capabilities.kt#3ndvb8");
                                TextKt.m3225Text4IGK_g(c.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                                TextKt.m3225Text4IGK_g(c.getUsedFor(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                                granted = c.getGranted();
                                if (Intrinsics.areEqual((Object) granted, (Object) true)) {
                                    $composer.startReplaceGroup(-1940967154);
                                    ComposerKt.sourceInformation($composer, "166@9497L30");
                                    MibotUiKt.StatusChip("已授予", ChipKind.OK, $composer, 54);
                                    $composer.endReplaceGroup();
                                } else if (Intrinsics.areEqual((Object) granted, (Object) false)) {
                                    $composer.startReplaceGroup(-1940965065);
                                    ComposerKt.sourceInformation($composer, "167@9561L71");
                                    if (c.getSettings() != null) {
                                        str = "去授权";
                                    } else {
                                        str = "未检测到";
                                    }
                                    MibotUiKt.StatusChip(str, ChipKind.NEUTRAL, $composer, 48);
                                    $composer.endReplaceGroup();
                                } else {
                                    if (granted == null) {
                                        $composer.startReplaceGroup(-1940968540);
                                        $composer.endReplaceGroup();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    $composer.startReplaceGroup(-1940961773);
                                    ComposerKt.sourceInformation($composer, "168@9665L35");
                                    MibotUiKt.StatusChip("不适用", ChipKind.NEUTRAL, $composer, 54);
                                    $composer.endReplaceGroup();
                                }
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.startReplaceGroup(-1414780379);
                                ComposerKt.sourceInformation($composer, "171@9781L27");
                                if (index$iv2 < CollectionsKt.getLastIndex(list)) {
                                    MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), $composer, 6, 0);
                                }
                                $composer.endReplaceGroup();
                                MibotCard = $this$MibotCard;
                                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                                context = context2;
                                $dirty = $dirty;
                                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                                it = it2;
                                index$iv2 = index$iv;
                            }
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                            int i5 = ($changed$iv$iv$iv >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i6 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u245_u24lambda_u245 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -40889096, "C160@9023L353,164@9397L28:Capabilities.kt#3ndvb8");
                            Modifier modifier$iv$iv2 = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u245, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv3 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv$iv2);
                            constructor = ComposeUiNode.INSTANCE.getConstructor();
                            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!($composer.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer.startReusableNode();
                            if ($composer.getInserting()) {
                                function1 = constructor;
                                $composer.createNode(function1);
                            } else {
                                function1 = constructor;
                                $composer.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                            }
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                            int i7 = ($changed$iv$iv$iv3 >> 6) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            int i8 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, 1073670399, "C161@9170L11,161@9077L115,162@9325L11,162@9217L137:Capabilities.kt#3ndvb8");
                            TextKt.m3225Text4IGK_g(c.getName(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            TextKt.m3225Text4IGK_g(c.getUsedFor(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
                            granted = c.getGranted();
                            if (Intrinsics.areEqual((Object) granted, (Object) true)) {
                                $composer.startReplaceGroup(-1940967154);
                                ComposerKt.sourceInformation($composer, "166@9497L30");
                                MibotUiKt.StatusChip("已授予", ChipKind.OK, $composer, 54);
                                $composer.endReplaceGroup();
                            } else if (Intrinsics.areEqual((Object) granted, (Object) false)) {
                                $composer.startReplaceGroup(-1940965065);
                                ComposerKt.sourceInformation($composer, "167@9561L71");
                                if (c.getSettings() != null) {
                                    str = "去授权";
                                } else {
                                    str = "未检测到";
                                }
                                MibotUiKt.StatusChip(str, ChipKind.NEUTRAL, $composer, 48);
                                $composer.endReplaceGroup();
                            } else {
                                if (granted == null) {
                                    $composer.startReplaceGroup(-1940968540);
                                    $composer.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                $composer.startReplaceGroup(-1940961773);
                                ComposerKt.sourceInformation($composer, "168@9665L35");
                                MibotUiKt.StatusChip("不适用", ChipKind.NEUTRAL, $composer, 54);
                                $composer.endReplaceGroup();
                            }
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.startReplaceGroup(-1414780379);
                            ComposerKt.sourceInformation($composer, "171@9781L27");
                            if (index$iv2 < CollectionsKt.getLastIndex(list)) {
                                MibotControlsKt.m9767MibotDividerkHDZbjc(Dp.m7946constructorimpl(14), $composer, 6, 0);
                            }
                            $composer.endReplaceGroup();
                            MibotCard = $this$MibotCard;
                            $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                            context = context2;
                            $dirty = $dirty;
                            $i$f$forEachIndexed = $i$f$forEachIndexed2;
                            it = it2;
                            index$iv2 = index$iv;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$2$lambda$1(ColumnScope $this_MibotCard, Context $ctx, Capabilities.Cap $c) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            $ctx.startActivity($c.getSettings().addFlags(268435456));
                            Result.m13175constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.INSTANCE;
                            Result.m13175constructorimpl(ResultKt.createFailure(th));
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 196614, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.settings.CapabilitiesKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CapabilitiesKt.CapabilitiesScreen$lambda$8(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int CapabilitiesScreen$lambda$1(MutableIntState $tick$delegate) {
        MutableIntState $this$getValue$iv = $tick$delegate;
        return $this$getValue$iv.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean CapabilitiesScreen$lambda$4(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CapabilitiesScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }
}
