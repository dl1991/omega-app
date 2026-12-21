package com.openminis.app.mikova.wallet;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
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
import androidx.profileinstaller.ProfileVerifier;
import com.openminis.app.mibot.design.ChipKind;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.LineIcons;
import com.openminis.app.mibot.design.MibotIcon;
import com.openminis.app.mibot.design.MibotIconsKt;
import com.openminis.app.mibot.design.MibotSpace;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotType;
import com.openminis.app.mibot.design.MibotUiKt;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WalletScreen.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002\u001a\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0002¨\u0006\u000b²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u0084\u0002"}, d2 = {"WalletScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "formatTime", "", "time", "", "formatSigned", "cents", "app_githubDebug", "state", "Lcom/openminis/app/mikova/wallet/WalletState;"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class WalletScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WalletScreen$lambda$2(Function0 function0, int i, Composer composer, int i2) {
        WalletScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void WalletScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(1641319920);
        ComposerKt.sourceInformation($composer2, "C(WalletScreen)49@1921L7,50@1945L33,51@2008L16,55@2122L17,55@2158L3630,55@2100L3688:WalletScreen.kt#ix59k6");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1641319920, $dirty2, -1, "com.openminis.app.mikova.wallet.WalletScreen (WalletScreen.kt:48)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context ctx = (Context) objConsume;
            $composer2.startReplaceGroup(1499574830);
            ComposerKt.sourceInformation($composer2, "CC(remember):WalletScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = WalletStore.INSTANCE.get(ctx);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            WalletStore store = (WalletStore) it$iv;
            $composer2.endReplaceGroup();
            State state$delegate = SnapshotStateKt.collectAsState(store.getState(), null, $composer2, 0, 1);
            long balance = WalletScreen$lambda$1(state$delegate).getBalanceCents();
            MibotUiKt.m9842MibotScaffoldWHejsw(LangKt.t("钱包", "Wallet", $composer2, 54), onBack, null, false, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1703442129, true, new AnonymousClass1(WalletScreen$lambda$1(state$delegate).getTransactions(), store, balance), $composer2, 54), $composer2, (($dirty2 << 3) & 112) | ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mikova.wallet.WalletScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WalletScreenKt.WalletScreen$lambda$2(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final WalletState WalletScreen$lambda$1(State<WalletState> state) {
        Object thisObj$iv = state.getValue();
        return (WalletState) thisObj$iv;
    }

    /* JADX INFO: renamed from: com.openminis.app.mikova.wallet.WalletScreenKt$WalletScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: WalletScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ long $balance;
        final /* synthetic */ WalletStore $store;
        final /* synthetic */ List<WalletTransaction> $txs;

        AnonymousClass1(List<WalletTransaction> list, WalletStore walletStore, long j) {
            this.$txs = list;
            this.$store = walletStore;
            this.$balance = j;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope MibotScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(MibotScaffold, "$this$MibotScaffold");
            ComposerKt.sourceInformation($composer, "C58@2257L18,58@2238L38,59@2369L1188,59@2285L1272,83@3649L17,83@3630L37,84@3676L408,96@4201L23,98@4325L17,95@4162L191,100@4372L1410,100@4362L1420:WalletScreen.kt#ix59k6");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1703442129, $changed, -1, "com.openminis.app.mikova.wallet.WalletScreen.<anonymous> (WalletScreen.kt:58)");
                }
                MibotUiKt.MibotSectionHeader(LangKt.t("余额", "Balance", $composer, 54), null, null, $composer, 0, 6);
                PaddingValues paddingValuesM828PaddingValues0680j_4 = PaddingKt.m828PaddingValues0680j_4(MibotSpace.INSTANCE.m9787getLD9Ej5fM());
                final long j = this.$balance;
                MibotUiKt.MibotCard(null, null, paddingValuesM828PaddingValues0680j_4, ComposableLambdaKt.rememberComposableLambda(-220434196, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wallet.WalletScreenKt.WalletScreen.1.1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer2, "C60@2383L483,66@2879L37,71@3099L11,67@2929L206,73@3148L38,75@3221L143,78@3504L11,74@3199L348:WalletScreen.kt#ix59k6");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-220434196, $changed2, -1, "com.openminis.app.mikova.wallet.WalletScreen.<anonymous>.<anonymous> (WalletScreen.kt:60)");
                            }
                            Modifier modifier$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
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
                            int i2 = ((390 >> 6) & 112) | 6;
                            RowScope $this$invoke_u24lambda_u240 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart($composer2, 878546403, "C61@2545L8,61@2478L76,62@2571L36,63@2629L30,63@2715L11,63@2624L152,64@2804L29,64@2793L59:WalletScreen.kt#ix59k6");
                            MibotIconsKt.m9782Glyph1WOgKVk(LineIcons.INSTANCE.getGem(), null, MibotIcon.INSTANCE.m9779getStandardD9Ej5fM(), MibotTokens.INSTANCE.m9795accentWaAFU9c($composer2, 6), false, null, $composer2, 384, 50);
                            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9790getSD9Ej5fM()), $composer2, 6);
                            String strT = LangKt.t("可用余额", "Available balance", $composer2, 54);
                            long jM9831getSecondaryXSAIIZE = MibotType.INSTANCE.m9831getSecondaryXSAIIZE();
                            TextKt.m3225Text4IGK_g(strT, RowScope.weight$default($this$invoke_u24lambda_u240, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), jM9831getSecondaryXSAIIZE, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131056);
                            MibotUiKt.StatusChip(LangKt.t("未接支付通道", "No pay channel", $composer2, 54), ChipKind.NEUTRAL, $composer2, 48);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9788getMD9Ej5fM()), $composer2, 6);
                            TextKt.m3225Text4IGK_g(PaymentRequestCardKt.formatCents(j), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurface(), MibotType.INSTANCE.m9829getHeroXSAIIZE(), (FontStyle) null, MibotType.INSTANCE.getSemi(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199680, 0, 131026);
                            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, MibotSpace.INSTANCE.m9794getXSD9Ej5fM()), $composer2, 6);
                            TextKt.m3225Text4IGK_g(LangKt.t("本版没有接支付通道：无绑卡、无真实账单。余额为本地台账，如实显示。", "No payment channel in this build: no card, no real billing. Balance is the local ledger, shown as-is.", $composer2, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, MibotType.INSTANCE.m9832getSecondaryLineXSAIIZE(), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 6, 130034);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3456, 3);
                MibotUiKt.MibotSectionHeader(LangKt.t("充值", "Top up", $composer, 54), null, null, $composer, 0, 6);
                MibotUiKt.MibotCard(null, null, null, ComposableSingletons$WalletScreenKt.INSTANCE.m10102getLambda2$app_githubDebug(), $composer, 3072, 7);
                String strT = LangKt.t("流水", "Transactions", $composer, 54);
                $composer.startReplaceGroup(-1116989156);
                ComposerKt.sourceInformation($composer, "97@4274L16");
                String strT2 = !this.$txs.isEmpty() ? LangKt.t("清空", "Clear", $composer, 54) : null;
                $composer.endReplaceGroup();
                $composer.startReplaceGroup(-1116986851);
                ComposerKt.sourceInformation($composer, "CC(remember):WalletScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$store);
                final WalletStore walletStore = this.$store;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.mikova.wallet.WalletScreenKt$WalletScreen$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WalletScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(walletStore);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                MibotUiKt.MibotSectionHeader(strT, strT2, (Function0) it$iv, $composer, 0, 0);
                final List<WalletTransaction> list = this.$txs;
                MibotUiKt.MibotCard(null, null, null, ComposableLambdaKt.rememberComposableLambda(-1964553948, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wallet.WalletScreenKt.WalletScreen.1.3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                        invoke(columnScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(ColumnScope MibotCard, Composer $composer2, int $changed2) {
                        Function0<ComposeUiNode> function0;
                        Intrinsics.checkNotNullParameter(MibotCard, "$this$MibotCard");
                        ComposerKt.sourceInformation($composer2, "C:WalletScreen.kt#ix59k6");
                        if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1964553948, $changed2, -1, "com.openminis.app.mikova.wallet.WalletScreen.<anonymous>.<anonymous> (WalletScreen.kt:101)");
                            }
                            boolean z = false;
                            boolean z2 = true;
                            if (list.isEmpty()) {
                                $composer2.startReplaceGroup(-723974155);
                                ComposerKt.sourceInformation($composer2, "102@4423L386");
                                Modifier modifier$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), MibotSpace.INSTANCE.m9787getLD9Ej5fM());
                                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                                MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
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
                                int i = ($changed$iv$iv$iv >> 6) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                int i2 = ((54 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer2, 880581367, "C104@4563L99,105@4740L11,103@4533L258:WalletScreen.kt#ix59k6");
                                TextKt.m3225Text4IGK_g(LangKt.t("暂无流水 · 充值通道接入后，收支会记在这里", "No transactions yet · once a pay channel is wired, they show up here", $composer2, 54), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), MibotType.INSTANCE.m9827getCaptionXSAIIZE(), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3072, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endNode();
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                ComposerKt.sourceInformationMarkerEnd($composer2);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(-723537272);
                                ComposerKt.sourceInformation($composer2, "*116@5328L389,110@4897L843");
                                Iterable $this$forEachIndexed$iv = list;
                                List<WalletTransaction> list2 = list;
                                int index$iv = 0;
                                for (Object item$iv : $this$forEachIndexed$iv) {
                                    int index$iv2 = index$iv + 1;
                                    if (index$iv < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    final WalletTransaction tx = (WalletTransaction) item$iv;
                                    int i3 = index$iv;
                                    String name = tx.getName();
                                    String note = tx.getNote();
                                    if (note.length() == 0 ? z2 : z) {
                                        note = WalletScreenKt.formatTime(tx.getTime());
                                    }
                                    MibotUiKt.m9841MibotRow8r3B23s(name, note, (tx.getAmountCents() >= 0 ? LineIcons.INSTANCE.getCircleCheck() : LineIcons.INSTANCE.getHand()).getOutline(), tx.getAmountCents() >= 0 ? MibotTokens.INSTANCE.m9803getGreen0d7_KjU() : MibotTokens.INSTANCE.m9807getRed0d7_KjU(), null, i3 < CollectionsKt.getLastIndex(list2) ? z2 : z, ComposableLambdaKt.rememberComposableLambda(1989072320, z2, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.mikova.wallet.WalletScreenKt$WalletScreen$1$3$2$2
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                            invoke(composer, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer $composer3, int $changed3) {
                                            long jM9797errColorWaAFU9c;
                                            ComposerKt.sourceInformation($composer3, "C117@5358L333:WalletScreen.kt#ix59k6");
                                            if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(1989072320, $changed3, -1, "com.openminis.app.mikova.wallet.WalletScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WalletScreen.kt:117)");
                                                }
                                                String signed = WalletScreenKt.formatSigned(tx.getAmountCents());
                                                long jM9824getBodyXSAIIZE = MibotType.INSTANCE.m9824getBodyXSAIIZE();
                                                FontWeight semi = MibotType.INSTANCE.getSemi();
                                                if (tx.getAmountCents() >= 0) {
                                                    $composer3.startReplaceGroup(-596971310);
                                                    ComposerKt.sourceInformation($composer3, "121@5623L9");
                                                    jM9797errColorWaAFU9c = MibotTokens.INSTANCE.m9819okColorWaAFU9c($composer3, 6);
                                                } else {
                                                    $composer3.startReplaceGroup(-596970445);
                                                    ComposerKt.sourceInformation($composer3, "121@5650L10");
                                                    jM9797errColorWaAFU9c = MibotTokens.INSTANCE.m9797errColorWaAFU9c($composer3, 6);
                                                }
                                                $composer3.endReplaceGroup();
                                                TextKt.m3225Text4IGK_g(signed, (Modifier) null, jM9797errColorWaAFU9c, jM9824getBodyXSAIIZE, (FontStyle) null, semi, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                    return;
                                                }
                                                return;
                                            }
                                            $composer3.skipToGroupEnd();
                                        }
                                    }, $composer2, 54), false, $composer2, 1572864, 144);
                                    z2 = z2;
                                    index$iv = index$iv2;
                                    z = false;
                                    list2 = list2;
                                }
                                $composer2.endReplaceGroup();
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }, $composer, 54), $composer, 3072, 7);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(WalletStore $store) {
            $store.reset();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatTime(long time) {
        String str = new SimpleDateFormat("MM-dd HH:mm", Locale.getDefault()).format(new Date(time));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatSigned(long cents) {
        StringBuilder sb;
        String str;
        String s = PaymentRequestCardKt.formatCents(Math.abs(cents));
        if (cents >= 0) {
            sb = new StringBuilder();
            str = "+";
        } else {
            sb = new StringBuilder();
            str = "-";
        }
        return sb.append(str).append(s).toString();
    }
}
