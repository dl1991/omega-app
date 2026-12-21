package com.openminis.app.mikova.selfhost;

import android.content.Context;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.google.common.net.HttpHeaders;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotControlsKt;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotRadius;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.glass.FrostKt;
import com.openminis.app.ui.glass.FrostLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: SelfHostScreen.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001b\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0002\u0010\u0006\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u0084\u0002²\u0006\n\u0010\n\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\n\u0010\u000b\u001a\u00020\u0001X\u008a\u008e\u0002²\u0006\f\u0010\f\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"DEPLOY_DOCKER", "", "SelfHostScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "state", "Lcom/openminis/app/mikova/selfhost/SelfHostState;", "serverUrl", "apiKey", "result", "Lcom/openminis/app/mikova/selfhost/SelfHostTestResult;", "testing", "", "guideOpen"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SelfHostScreenKt {
    private static final String DEPLOY_DOCKER = "docker run -d --name mibot-server \\\n  --restart unless-stopped \\\n  -p 8899:8899 \\\n  -v mibot-data:/data \\\n  -e MIBOT_API_KEY=<PH:YOUR_API_KEY> \\\n  ghcr.io/openminis/mibot-server:latest";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelfHostScreen$lambda$17(Function0 function0, int i, Composer composer, int i2) {
        SelfHostScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SelfHostScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(233083125);
        ComposerKt.sourceInformation($composer2, "C(SelfHostScreen)76@3187L7,77@3211L24,78@3300L7,79@3322L47,80@3398L16,82@3437L61,83@3517L31,84@3567L54,85@3641L34,86@3697L34,88@3759L26,88@3804L7027,88@3737L7094:SelfHostScreen.kt#d9oktd");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(233083125, $dirty2, -1, "com.openminis.app.mikova.selfhost.SelfHostScreen (SelfHostScreen.kt:75)");
            }
            ProvidableCompositionLocal<ClipboardManager> localClipboardManager = CompositionLocalsKt.getLocalClipboardManager();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localClipboardManager);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final ClipboardManager clipboard = (ClipboardManager) objConsume;
            ComposerKt.sourceInformationMarkerStart($composer2, 773894976, "CC(rememberCoroutineScope)N(getContext)608@27648L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart($composer2, 683737348, "CC(remember):Effects.kt#9igjgp");
            Object it$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv$iv = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2);
                $composer2.updateRememberedValue(value$iv$iv);
                it$iv$iv = value$iv$iv;
            }
            final CoroutineScope scope = (CoroutineScope) it$iv$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context selfHostCtx = (Context) objConsume2;
            $composer2.startReplaceGroup(1238798876);
            ComposerKt.sourceInformation($composer2, "CC(remember):SelfHostScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SelfHostConfig.INSTANCE.shared(selfHostCtx);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final SelfHostConfig cfg = (SelfHostConfig) it$iv;
            $composer2.endReplaceGroup();
            final State state$delegate = SnapshotStateKt.collectAsState(cfg.getConfig(), null, $composer2, 0, 1);
            String serverUrl = SelfHostScreen$lambda$1(state$delegate).getServerUrl();
            $composer2.startReplaceGroup(1238802570);
            ComposerKt.sourceInformation($composer2, "CC(remember):SelfHostScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(serverUrl);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SelfHostScreen$lambda$1(state$delegate).getServerUrl(), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final MutableState serverUrl$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1238805100);
            ComposerKt.sourceInformation($composer2, "CC(remember):SelfHostScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            final MutableState apiKey$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1238806723);
            ComposerKt.sourceInformation($composer2, "CC(remember):SelfHostScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState result$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1238809071);
            ComposerKt.sourceInformation($composer2, "CC(remember):SelfHostScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            final MutableState testing$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1238810863);
            ComposerKt.sourceInformation($composer2, "CC(remember):SelfHostScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                Object value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            final MutableState guideOpen$delegate = (MutableState) it$iv6;
            $composer2.endReplaceGroup();
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("数据自托管", "Self-hosting", $composer2, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-2050498316, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt.SelfHostScreen.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: SelfHostScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class C02041 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ SelfHostConfig $cfg;
                    final /* synthetic */ State<SelfHostState> $state$delegate;

                    C02041(SelfHostConfig selfHostConfig, State<SelfHostState> state) {
                        this.$cfg = selfHostConfig;
                        this.$state$delegate = state;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        String str;
                        String str2;
                        String str3;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C92@3964L1191:SelfHostScreen.kt#d9oktd");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-794999055, $changed, -1, "com.openminis.app.mikova.selfhost.SelfHostScreen.<anonymous>.<anonymous> (SelfHostScreen.kt:92)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            float arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                            float other$iv = Dp.m7946constructorimpl(2);
                            Modifier modifier$iv = PaddingKt.m836paddingVpY3zN4(modifierFillMaxWidth$default, Dp.m7946constructorimpl(arg0$iv + other$iv), MibotSpace.INSTANCE.m9790getSD9Ej5fM());
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            final SelfHostConfig selfHostConfig = this.$cfg;
                            State<SelfHostState> state = this.$state$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv = (390 << 3) & 112;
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1347640783, "C96@4173L873,112@5118L22,112@5063L78:SelfHostScreen.kt#d9oktd");
                            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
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
                            ComposerKt.sourceInformationMarkerStart($composer, 306126101, "C101@4488L11,97@4223L309,103@4553L38,109@4977L11,104@4612L416:SelfHostScreen.kt#d9oktd");
                            if (SelfHostScreenKt.SelfHostScreen$lambda$1(state).getEnabled()) {
                                $composer.startReplaceGroup(-1514144822);
                                ComposerKt.sourceInformation($composer, "98@4272L33");
                                str = "使用远程服务器";
                                str2 = "Use remote server";
                            } else {
                                $composer.startReplaceGroup(-1514143584);
                                ComposerKt.sourceInformation($composer, "98@4311L23");
                                str = "仅存本机";
                                str2 = "Local only";
                            }
                            String strT = LangKt.t(str, str2, $composer, 54);
                            $composer.endReplaceGroup();
                            TextKt.m3225Text4IGK_g(strT, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9794getXSD9Ej5fM()), $composer, 6);
                            if (SelfHostScreenKt.SelfHostScreen$lambda$1(state).getEnabled()) {
                                $composer.startReplaceGroup(-1514132340);
                                ComposerKt.sourceInformation($composer, "105@4661L67");
                                String strT2 = LangKt.t("数据与能力指向你自己的服务器", "Data & capabilities point to your own server", $composer, 54);
                                $composer.endReplaceGroup();
                                str3 = strT2;
                            } else {
                                $composer.startReplaceGroup(-1514129250);
                                ComposerKt.sourceInformation($composer, "106@4758L53");
                                String strT3 = LangKt.t("关闭后数据只保存在这台设备", "Off = data stays on this device", $composer, 54);
                                $composer.endReplaceGroup();
                                str3 = strT3;
                            }
                            TextKt.m3225Text4IGK_g(str3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            boolean enabled = SelfHostScreenKt.SelfHostScreen$lambda$1(state).getEnabled();
                            $composer.startReplaceGroup(1480577664);
                            ComposerKt.sourceInformation($composer, "CC(remember):SelfHostScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changedInstance(selfHostConfig);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SelfHostScreenKt.AnonymousClass1.C02041.invoke$lambda$3$lambda$2$lambda$1(selfHostConfig, ((Boolean) obj).booleanValue());
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            MibotControlsKt.MibotSwitch(enabled, (Function1) it$iv, false, $composer, 0, 4);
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
                    public static final Unit invoke$lambda$3$lambda$2$lambda$1(SelfHostConfig $cfg, boolean it) {
                        $cfg.setEnabled(it);
                        return Unit.INSTANCE;
                    }
                }

                public final void invoke(ColumnScope MibotScaffold, Composer $composer3, int $changed2) {
                    Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
                    ComposerKt.sourceInformation($composer3, "C90@3904L26,90@3885L46,91@3950L1215,91@3940L1225,116@5201L235,115@5174L273,123@5553L18,123@5534L38,124@5623L2036,124@5581L2078,173@7695L208,172@7668L246,180@8017L31,180@7998L51,181@8099L2679,181@8058L2720,237@10788L37:SelfHostScreen.kt#d9oktd");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2050498316, $changed2, -1, "com.openminis.app.mikova.selfhost.SelfHostScreen.<anonymous> (SelfHostScreen.kt:90)");
                        }
                        MibotUiKt.MibotSectionHeader(LangKt.t("数据自托管", "Self-hosting", $composer3, 54), null, null, $composer3, 0, 6);
                        MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-794999055, true, new C02041(cfg, state$delegate), $composer3, 54), $composer3, 3072, 7);
                        MibotUiKt.MibotFootnote(LangKt.t("自托管只改变数据落在哪，不改变权限模型：敏感操作仍按本体的权限与自动化设置逐项确认。", "Self-hosting only changes where data lives, not the permission model: sensitive actions are still confirmed per your automation settings.", $composer3, 54), $composer3, 0);
                        MibotUiKt.MibotSectionHeader(LangKt.t("服务器", HttpHeaders.SERVER, $composer3, 54), null, null, $composer3, 0, 6);
                        MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(14)), ComposableLambdaKt.rememberComposableLambda(-1036053400, true, new AnonymousClass2(serverUrl$delegate, apiKey$delegate, state$delegate, scope, cfg, testing$delegate, result$delegate), $composer3, 54), $composer3, 3456, 3);
                        MibotUiKt.MibotFootnote(LangKt.t("测试连接会把你填的地址与密钥先保存到本机加密存储，再发起一次只读请求（GET /）。", "Testing first saves the URL & key to this device's encrypted storage, then issues one read-only GET / request.", $composer3, 54), $composer3, 0);
                        MibotUiKt.MibotSectionHeader(LangKt.t("一键部署指南", "One-click deploy", $composer3, 54), null, null, $composer3, 0, 6);
                        MibotUiKt.MibotCard(null, null, PaddingKt.m828PaddingValues0680j_4(Dp.m7946constructorimpl(0)), ComposableLambdaKt.rememberComposableLambda(-1920789207, true, new AnonymousClass3(guideOpen$delegate, clipboard), $composer3, 54), $composer3, 3456, 3);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9787getLD9Ej5fM()), $composer3, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }

                /* JADX INFO: renamed from: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: SelfHostScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ MutableState<String> $apiKey$delegate;
                    final /* synthetic */ SelfHostConfig $cfg;
                    final /* synthetic */ MutableState<SelfHostTestResult> $result$delegate;
                    final /* synthetic */ CoroutineScope $scope;
                    final /* synthetic */ MutableState<String> $serverUrl$delegate;
                    final /* synthetic */ State<SelfHostState> $state$delegate;
                    final /* synthetic */ MutableState<Boolean> $testing$delegate;

                    AnonymousClass2(MutableState<String> mutableState, MutableState<String> mutableState2, State<SelfHostState> state, CoroutineScope coroutineScope, SelfHostConfig selfHostConfig, MutableState<Boolean> mutableState3, MutableState<SelfHostTestResult> mutableState4) {
                        this.$serverUrl$delegate = mutableState;
                        this.$apiKey$delegate = mutableState2;
                        this.$state$delegate = state;
                        this.$scope = coroutineScope;
                        this.$cfg = selfHostConfig;
                        this.$testing$delegate = mutableState3;
                        this.$result$delegate = mutableState4;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        int i;
                        String str;
                        String str2;
                        long jM9797errColorWaAFU9c;
                        String strT;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C126@5676L18,127@5712L24,125@5637L173,130@5823L30,132@5902L15,133@5935L38,131@5866L264,137@6143L30,138@6186L1094,*163@7328L37,164@7382L253:SelfHostScreen.kt#d9oktd");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1036053400, $changed, -1, "com.openminis.app.mikova.selfhost.SelfHostScreen.<anonymous>.<anonymous> (SelfHostScreen.kt:125)");
                            }
                            String strSelfHostScreen$lambda$3 = SelfHostScreenKt.SelfHostScreen$lambda$3(this.$serverUrl$delegate);
                            $composer.startReplaceGroup(448937661);
                            ComposerKt.sourceInformation($composer, "CC(remember):SelfHostScreen.kt#9igjgp");
                            boolean invalid$iv = $composer.changed(this.$serverUrl$delegate);
                            final MutableState<String> mutableState = this.$serverUrl$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function1() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$2$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SelfHostScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            MibotControlsKt.m9766GlassFieldllUQ5bY(strSelfHostScreen$lambda$3, (Function1) it$iv, LangKt.t("服务器地址", "Server URL", $composer, 54), null, "https://mibot.example.com", false, false, 0, 0, null, $composer, CpioConstants.C_ISBLK, 1000);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
                            String strSelfHostScreen$lambda$6 = SelfHostScreenKt.SelfHostScreen$lambda$6(this.$apiKey$delegate);
                            $composer.startReplaceGroup(448944890);
                            ComposerKt.sourceInformation($composer, "CC(remember):SelfHostScreen.kt#9igjgp");
                            final MutableState<String> mutableState2 = this.$apiKey$delegate;
                            Object it$iv2 = $composer.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv2 = new Function1() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$2$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SelfHostScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2, (String) obj);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv2);
                                it$iv2 = value$iv2;
                            }
                            Function1 function1 = (Function1) it$iv2;
                            $composer.endReplaceGroup();
                            String strT2 = LangKt.t("API Key（可选）", "API key (optional)", $composer, 54);
                            $composer.startReplaceGroup(448948250);
                            ComposerKt.sourceInformation($composer, "134@6026L46");
                            String strT3 = SelfHostScreenKt.SelfHostScreen$lambda$1(this.$state$delegate).getHasApiKey() ? LangKt.t("已保存，留空保持不变", "Saved — leave blank to keep", $composer, 54) : "sk-…";
                            $composer.endReplaceGroup();
                            MibotControlsKt.m9766GlassFieldllUQ5bY(strSelfHostScreen$lambda$6, function1, strT2, null, strT3, true, false, 0, 0, null, $composer, 196656, 968);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer, 6);
                            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            final CoroutineScope coroutineScope = this.$scope;
                            final SelfHostConfig selfHostConfig = this.$cfg;
                            final MutableState<String> mutableState3 = this.$serverUrl$delegate;
                            final MutableState<Boolean> mutableState4 = this.$testing$delegate;
                            final MutableState<SelfHostTestResult> mutableState5 = this.$result$delegate;
                            final MutableState<String> mutableState6 = this.$apiKey$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                            int $changed$iv$iv = (438 << 3) & 112;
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                            int i3 = ((438 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer, -1345498187, "C141@6467L398,139@6334L624:SelfHostScreen.kt#d9oktd");
                            if (SelfHostScreenKt.SelfHostScreen$lambda$12(mutableState4)) {
                                $composer.startReplaceGroup(1480618047);
                                ComposerKt.sourceInformation($composer, "140@6380L21");
                                str = "测试中…";
                                str2 = "Testing…";
                                i = 54;
                            } else {
                                i = 54;
                                $composer.startReplaceGroup(1480618918);
                                ComposerKt.sourceInformation($composer, "140@6407L28");
                                str = "测试连接";
                                str2 = "Test connection";
                            }
                            String strT4 = LangKt.t(str, str2, $composer, i);
                            $composer.endReplaceGroup();
                            $composer.startReplaceGroup(1480621208);
                            ComposerKt.sourceInformation($composer, "CC(remember):SelfHostScreen.kt#9igjgp");
                            boolean invalid$iv2 = $composer.changedInstance(coroutineScope) | $composer.changedInstance(selfHostConfig) | $composer.changed(mutableState3);
                            Object it$iv3 = $composer.rememberedValue();
                            if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                Object value$iv3 = new Function0() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$2$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SelfHostScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$6$lambda$5$lambda$4(coroutineScope, mutableState4, mutableState5, selfHostConfig, mutableState3, mutableState6);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv3);
                                it$iv3 = value$iv3;
                            }
                            r5.endReplaceGroup();
                            MibotUiKt.MibotButton(strT4, (Function0) it$iv3, null, !SelfHostScreenKt.SelfHostScreen$lambda$12(mutableState4), true, false, r5, CpioConstants.C_ISBLK, 36);
                            $composer.startReplaceGroup(1480637357);
                            ComposerKt.sourceInformation($composer, "156@7054L194");
                            if (SelfHostScreenKt.SelfHostScreen$lambda$9(mutableState5) != null) {
                                SelfHostTestResult r = SelfHostScreenKt.SelfHostScreen$lambda$9(mutableState5);
                                Intrinsics.checkNotNull(r);
                                if (r.getOk()) {
                                    $composer.startReplaceGroup(1480641103);
                                    ComposerKt.sourceInformation($composer, "157@7103L13");
                                    strT = LangKt.t("通过", "OK", $composer, 54) + ScheduledTaskDetailModel.CARD_SEPARATOR + r.getLatencyMs() + "ms";
                                } else {
                                    $composer.startReplaceGroup(1480642459);
                                    ComposerKt.sourceInformation($composer, "157@7143L17");
                                    strT = LangKt.t("失败", "Failed", $composer, 54);
                                }
                                $composer.endReplaceGroup();
                                MibotUiKt.StatusChip(strT, r.getOk() ? ChipKind.OK : ChipKind.ERR, $composer, 0);
                            }
                            $composer.endReplaceGroup();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            SelfHostTestResult r2 = SelfHostScreenKt.SelfHostScreen$lambda$9(this.$result$delegate);
                            if (r2 != null) {
                                SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer, 6);
                                String message = r2.getMessage();
                                long jM9831getSecondaryXSAIIZE = MibotType.INSTANCE.m9831getSecondaryXSAIIZE();
                                long jM9832getSecondaryLineXSAIIZE = MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE();
                                if (r2.getOk()) {
                                    $composer.startReplaceGroup(1480656403);
                                    ComposerKt.sourceInformation($composer, "168@7579L9");
                                    jM9797errColorWaAFU9c = MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer, 6);
                                } else {
                                    $composer.startReplaceGroup(1480657268);
                                    ComposerKt.sourceInformation($composer, "168@7606L10");
                                    jM9797errColorWaAFU9c = MibotTokens.INSTANCE.m9797errColorWaAFU9c($composer, 6);
                                }
                                $composer.endReplaceGroup();
                                TextKt.m3225Text4IGK_g(message, (Modifier) null, jM9797errColorWaAFU9c, jM9831getSecondaryXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, jM9832getSecondaryLineXSAIIZE, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 6, 130034);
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
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $serverUrl$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        SelfHostScreenKt.SelfHostScreen$lambda$4($serverUrl$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(MutableState $apiKey$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        SelfHostScreenKt.SelfHostScreen$lambda$7($apiKey$delegate, it);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$6$lambda$5$lambda$4(CoroutineScope $scope, MutableState $testing$delegate, MutableState $result$delegate, SelfHostConfig $cfg, MutableState $serverUrl$delegate, MutableState $apiKey$delegate) {
                        SelfHostScreenKt.SelfHostScreen$lambda$13($testing$delegate, true);
                        SelfHostScreenKt.SelfHostScreen$lambda$10($result$delegate, null);
                        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new SelfHostScreenKt$SelfHostScreen$1$2$3$1$1$1($cfg, $serverUrl$delegate, $apiKey$delegate, $result$delegate, $testing$delegate, null), 3, null);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX INFO: renamed from: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$3, reason: invalid class name */
                /* JADX INFO: compiled from: SelfHostScreen.kt */
                @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
                    final /* synthetic */ ClipboardManager $clipboard;
                    final /* synthetic */ MutableState<Boolean> $guideOpen$delegate;

                    AnonymousClass3(MutableState<Boolean> mutableState, ClipboardManager clipboardManager) {
                        this.$guideOpen$delegate = mutableState;
                        this.$clipboard = clipboardManager;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer, int $changed) {
                        Function0<ComposeUiNode> function0;
                        Function0<ComposeUiNode> function1;
                        Function0<ComposeUiNode> function2;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer, "C185@8210L26,182@8113L1016,203@9176L1244,229@10472L263,228@10437L317:SelfHostScreen.kt#d9oktd");
                        if (($changed & 17) != 16 || !$composer.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1920789207, $changed, -1, "com.openminis.app.mikova.selfhost.SelfHostScreen.<anonymous>.<anonymous> (SelfHostScreen.kt:182)");
                            }
                            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                            $composer.startReplaceGroup(449018757);
                            ComposerKt.sourceInformation($composer, "CC(remember):SelfHostScreen.kt#9igjgp");
                            final MutableState<Boolean> mutableState = this.$guideOpen$delegate;
                            Object it$iv = $composer.rememberedValue();
                            if (it$iv == Composer.INSTANCE.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt$SelfHostScreen$1$3$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return SelfHostScreenKt.AnonymousClass1.AnonymousClass3.invoke$lambda$1$lambda$0(mutableState);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Modifier modifierM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(modifierFillMaxWidth$default, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, (Function0) it$iv);
                            float arg0$iv = MibotSpace.INSTANCE.m9788getMD9Ej5fM();
                            float other$iv = Dp.m7946constructorimpl(2);
                            Modifier modifier$iv = SizeKt.m873height3ABfNKs(PaddingKt.m836paddingVpY3zN4(modifierM300clickableoSLSa3U, Dp.m7946constructorimpl(arg0$iv + other$iv), MibotSpace.INSTANCE.m9790getSD9Ej5fM()), MibotSpace.INSTANCE.m9789getRowMinD9Ej5fM());
                            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                            MutableState<Boolean> mutableState2 = this.$guideOpen$delegate;
                            ComposerKt.sourceInformationMarkerStart($composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                            int $changed$iv$iv = (384 << 3) & 112;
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
                            ComposerKt.sourceInformationMarkerStart($composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            int i2 = ((384 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer, -1343389133, "C190@8469L370,198@9068L11,194@8856L259:SelfHostScreen.kt#d9oktd");
                            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv2 = (0 << 3) & 112;
                            ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                            CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
                            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer, modifier$iv2);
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
                            ComposerKt.sourceInformationMarkerStart($composer, 310372140, "C191@8524L31,191@8637L11,191@8519L140,192@8685L51,192@8792L11,192@8680L141:SelfHostScreen.kt#d9oktd");
                            TextKt.m3225Text4IGK_g(LangKt.t("Docker 部署", "Docker deploy", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9824getBodyXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                            TextKt.m3225Text4IGK_g(LangKt.t("一行命令把服务端跑起来", "Run the server with one command", $composer, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9831getSecondaryXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getChevronDown(), RotateKt.rotate(Modifier.INSTANCE, SelfHostScreenKt.SelfHostScreen$lambda$15(mutableState2) ? 180.0f : 0.0f), MibotIcon.INSTANCE.m9778getSmallD9Ej5fM(), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), false, null, $composer, 384, 48);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            $composer.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            ComposerKt.sourceInformationMarkerEnd($composer);
                            if (SelfHostScreenKt.SelfHostScreen$lambda$15(this.$guideOpen$delegate)) {
                                Modifier modifier$iv3 = PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14), 0.0f, 2, null);
                                ClipboardManager clipboardManager = this.$clipboard;
                                ComposerKt.sourceInformationMarkerStart($composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                                int $changed$iv$iv3 = (6 << 3) & 112;
                                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer, modifier$iv3);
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
                                ComposerKt.sourceInformationMarkerStart($composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i6 = ((6 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer, -1342593890, "C207@9418L984,204@9255L1147:SelfHostScreen.kt#d9oktd");
                                FrostKt.m11206FrostedSurfaceWHejsw(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotRadius.INSTANCE.getRowShape()), null, FrostLevel.Card, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(666910549, true, new SelfHostScreenKt$SelfHostScreen$1$3$3$1(clipboardManager), $composer, 54), $composer, 196998, 26);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                $composer.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                ComposerKt.sourceInformationMarkerEnd($composer);
                                MibotUiKt.MibotFootnote(LangKt.t("把上面的 <PH:YOUR_API_KEY> 换成你在服务器上设置的密钥；默认监听 8899，按需改端口映射。", "Replace <PH:YOUR_API_KEY> with the key you set on the server; it listens on 8899 by default — adjust the port mapping as needed.", $composer, 54), $composer, 0);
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
                    public static final Unit invoke$lambda$1$lambda$0(MutableState $guideOpen$delegate) {
                        SelfHostScreenKt.SelfHostScreen$lambda$16($guideOpen$delegate, !SelfHostScreenKt.SelfHostScreen$lambda$15($guideOpen$delegate));
                        return Unit.INSTANCE;
                    }
                }
            }, $composer2, 54), $composer2, (($dirty2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.selfhost.SelfHostScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SelfHostScreenKt.SelfHostScreen$lambda$17(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfHostState SelfHostScreen$lambda$1(State<SelfHostState> state) {
        Object thisObj$iv = state.getValue();
        return (SelfHostState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SelfHostScreen$lambda$3(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfHostScreen$lambda$4(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String SelfHostScreen$lambda$6(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfHostScreen$lambda$7(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfHostScreen$lambda$10(MutableState<SelfHostTestResult> mutableState, SelfHostTestResult selfHostTestResult) {
        mutableState.setValue(selfHostTestResult);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelfHostTestResult SelfHostScreen$lambda$9(MutableState<SelfHostTestResult> mutableState) {
        MutableState<SelfHostTestResult> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SelfHostScreen$lambda$12(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfHostScreen$lambda$13(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean SelfHostScreen$lambda$15(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelfHostScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }
}
