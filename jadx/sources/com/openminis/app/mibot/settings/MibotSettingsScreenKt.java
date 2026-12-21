package com.openminis.app.mibot.settings;

import android.content.Context;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AccountTreeKt;
import androidx.compose.material.icons.outlined.AdminPanelSettingsKt;
import androidx.compose.material.icons.outlined.AlternateEmailKt;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.BatteryChargingFullKt;
import androidx.compose.material.icons.outlined.BugReportKt;
import androidx.compose.material.icons.outlined.BuildKt;
import androidx.compose.material.icons.outlined.EmailKt;
import androidx.compose.material.icons.outlined.ExtensionKt;
import androidx.compose.material.icons.outlined.FaceKt;
import androidx.compose.material.icons.outlined.HubKt;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.material.icons.outlined.KeyKt;
import androidx.compose.material.icons.outlined.LanKt;
import androidx.compose.material.icons.outlined.LayersKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.MonitorHeartKt;
import androidx.compose.material.icons.outlined.PhonelinkSetupKt;
import androidx.compose.material.icons.outlined.PsychologyKt;
import androidx.compose.material.icons.outlined.SecurityKt;
import androidx.compose.material.icons.outlined.SmartToyKt;
import androidx.compose.material.icons.outlined.StorageKt;
import androidx.compose.material.icons.outlined.TextFieldsKt;
import androidx.compose.material.icons.outlined.ViewInArKt;
import androidx.compose.material.icons.outlined.VpnKeyKt;
import androidx.compose.material.icons.outlined.WallpaperKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import com.openminis.app.MinisApp;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.mibot.design.LangKt;
import com.openminis.app.mibot.design.MibotTokens;
import com.openminis.app.mibot.design.MibotUiKt;
import com.openminis.app.mibot.vault.VaultEntry;
import com.openminis.app.mibot.vault.VaultStore;
import com.openminis.app.ui.glass.GlassTabBarKt;
import com.openminis.app.ui.terminal.emulator.TextAttributes;
import com.openminis.app.usage.UsageReportBuilder;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: MibotSettingsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes26.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002²\u0006\u0010\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u008a\u0084\u0002"}, d2 = {"MibotSettingsScreen", UsageReportBuilder.UNKNOWN_MODEL, "a", "Lcom/openminis/app/mibot/settings/MibotSettingsActions;", "(Lcom/openminis/app/mibot/settings/MibotSettingsActions;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "accounts", UsageReportBuilder.UNKNOWN_MODEL, "Lcom/openminis/app/mibot/vault/VaultEntry;"}, k = 2, mv = {2, TextAttributes.BOLD, 0}, xi = 48)
public final class MibotSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotSettingsScreen$lambda$14(MibotSettingsActions mibotSettingsActions, int i, Composer composer, int i2) {
        MibotSettingsScreen(mibotSettingsActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MibotSettingsScreen(final MibotSettingsActions a, Composer $composer, final int $changed) {
        Object obj;
        ModelEntry modelEntry;
        ProviderInstance providerInstance;
        int i;
        String strT;
        Composer $composer2;
        String str;
        String it;
        Object next;
        List memberEntryIds;
        Object next2;
        Intrinsics.checkNotNullParameter(a, "a");
        Composer $composer3 = $composer.startRestartGroup(740471849);
        ComposerKt.sourceInformation($composer3, "C(MibotSettingsScreen)104@4471L7,105@4494L68,106@4593L16,107@4630L36,107@4667L16,108@4723L7,124@5949L8342,124@5841L8450:MibotSettingsScreen.kt#3ndvb8");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(a) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(740471849, $dirty2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen (MibotSettingsScreen.kt:103)");
            }
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            Context ctx = (Context) objConsume;
            $composer3.startReplaceGroup(821321260);
            ComposerKt.sourceInformation($composer3, "CC(remember):MibotSettingsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                MinisApp applicationContext = ctx.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                Object value$iv = applicationContext.getProviderRepository();
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            ProviderRepository repo = (ProviderRepository) it$iv;
            $composer3.endReplaceGroup();
            final State config$delegate = SnapshotStateKt.collectAsState(repo.getConfig(), (CoroutineContext) null, $composer3, 0, 1);
            $composer3.startReplaceGroup(821325580);
            ComposerKt.sourceInformation($composer3, "CC(remember):MibotSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = VaultStore.INSTANCE.entries(ctx);
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            final State accounts$delegate = SnapshotStateKt.collectAsState((StateFlow) it$iv2, (CoroutineContext) null, $composer3, 0, 1);
            CompositionLocal this_$iv2 = GlassTabBarKt.getLocalGlassBottomInset();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(this_$iv2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            float bottom = ((Dp) objConsume2).unbox-impl();
            Iterator it2 = MibotSettingsScreen$lambda$1(config$delegate).getModelGroups().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                Object next3 = it2.next();
                if (Intrinsics.areEqual(((ModelGroup) next3).getId(), MibotSettingsScreen$lambda$1(config$delegate).getDefaultPrimaryGroupId())) {
                    obj = next3;
                    break;
                }
            }
            ModelGroup modelGroup = (ModelGroup) obj;
            if (modelGroup == null) {
                modelGroup = (ModelGroup) CollectionsKt.firstOrNull(MibotSettingsScreen$lambda$1(config$delegate).getModelGroups());
            }
            ModelGroup group = modelGroup;
            if (group != null && (memberEntryIds = group.getMemberEntryIds()) != null) {
                Iterator it3 = memberEntryIds.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        modelEntry = null;
                        break;
                    }
                    String id = (String) it3.next();
                    Iterator it4 = MibotSettingsScreen$lambda$1(config$delegate).getModelEntries().iterator();
                    do {
                        if (!it4.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it4.next();
                    } while (!Intrinsics.areEqual(((ModelEntry) next2).getId(), id));
                    ModelEntry modelEntry2 = (ModelEntry) next2;
                    if (modelEntry2 != null) {
                        modelEntry = modelEntry2;
                        break;
                    }
                }
            } else {
                modelEntry = null;
                break;
            }
            final ModelEntry entry = modelEntry;
            if (entry != null) {
                int i2 = 0;
                Iterator it5 = MibotSettingsScreen$lambda$1(config$delegate).getInstances().iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    int i3 = i2;
                    if (Intrinsics.areEqual(((ProviderInstance) next).getId(), entry.getProviderInstanceId())) {
                        break;
                    } else {
                        i2 = i3;
                    }
                }
                providerInstance = (ProviderInstance) next;
            } else {
                providerInstance = null;
            }
            ProviderInstance inst = providerInstance;
            if (inst != null) {
                int i4 = 0;
                Iterable $this$count$iv = MibotSettingsScreen$lambda$1(config$delegate).getInstances();
                if (($this$count$iv instanceof Collection) && ((Collection) $this$count$iv).isEmpty()) {
                    i = 0;
                } else {
                    int count$iv = 0;
                    for (Object element$iv : $this$count$iv) {
                        i4 = i4;
                        $this$count$iv = $this$count$iv;
                        if (((ProviderInstance) element$iv).getProviderType() == inst.getProviderType()) {
                            count$iv++;
                            if (count$iv < 0) {
                                CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i = count$iv;
                }
            } else {
                i = 0;
            }
            int sameProvider = i;
            if ((entry == null || inst == null) && !MibotSettingsScreen$lambda$1(config$delegate).getInstances().isEmpty()) {
                $composer3.startReplaceGroup(-308092623);
                ComposerKt.sourceInformation($composer3, "115@5260L121");
                strT = LangKt.t(MibotSettingsScreen$lambda$1(config$delegate).getInstances().size() + " 个服务商 · 未设默认模型组，点此管理", MibotSettingsScreen$lambda$1(config$delegate).getInstances().size() + " providers · no default group, tap to manage", $composer3, 0);
                $composer3.endReplaceGroup();
            } else if (entry == null || inst == null) {
                $composer3.startReplaceGroup(-307918062);
                ComposerKt.sourceInformation($composer3, "117@5438L56");
                strT = LangKt.t("未配置 · 点此添加服务商", "Not set up · tap to add a provider", $composer3, 54);
                $composer3.endReplaceGroup();
            } else {
                $composer3.startReplaceGroup(-307838702);
                ComposerKt.sourceInformation($composer3, "119@5548L17");
                String label = inst.getLabel();
                String strT2 = LangKt.t(" 账号", " acct", $composer3, 54);
                String displayName = entry.getModel().getDisplayName();
                if (group == null || (it = group.getName()) == null || (str = " · " + it) == null) {
                    str = UsageReportBuilder.UNKNOWN_MODEL;
                }
                strT = label + "（" + sameProvider + strT2 + "）· " + displayName + str;
                $composer3.endReplaceGroup();
            }
            final String modelLine = strT;
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxSize$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, bottom, 7, (Object) null);
            PaddingValues paddingValues = PaddingKt.PaddingValues-a9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.constructor-impl(16), 7, (Object) null);
            $composer3.startReplaceGroup(821376094);
            ComposerKt.sourceInformation($composer3, "CC(remember):MibotSettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changed(modelLine) | $composer3.changedInstance(entry) | $composer3.changed(config$delegate) | (($dirty2 & 14) == 4) | $composer3.changed(accounts$delegate);
            Object value$iv3 = $composer3.rememberedValue();
            if (invalid$iv || value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$$ExternalSyntheticLambda0
                    public final Object invoke(Object obj2) {
                        return MibotSettingsScreenKt.MibotSettingsScreen$lambda$13$lambda$12(modelLine, entry, a, config$delegate, accounts$delegate, (LazyListScope) obj2);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            LazyDslKt.LazyColumn(modifier, (LazyListState) null, paddingValues, false, (Arrangement.Vertical) null, (Alignment.Horizontal) null, (FlingBehavior) null, false, (OverscrollEffect) null, (Function1) value$iv3, $composer2, 384, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2, Object obj3) {
                    return MibotSettingsScreenKt.MibotSettingsScreen$lambda$14(a, $changed, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ProviderConfig MibotSettingsScreen$lambda$1(State<ProviderConfig> state) {
        Object thisObj$iv = state.getValue();
        return (ProviderConfig) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<VaultEntry> MibotSettingsScreen$lambda$3(State<? extends List<VaultEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MibotSettingsScreen$lambda$13$lambda$12(final String $modelLine, final ModelEntry $entry, final MibotSettingsActions $a, final State $config$delegate, final State $accounts$delegate, LazyListScope $this$LazyColumn) {
        Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$MibotSettingsScreenKt.INSTANCE.m26getLambda1$app_githubDebug(), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1291001699, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$1
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C127@6031L29,128@6083L351,128@6073L361:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1291001699, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:127)");
                    }
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(4)), $composer, 6);
                    final String str = $modelLine;
                    final ModelEntry modelEntry = $entry;
                    final MibotSettingsActions mibotSettingsActions = $a;
                    final State<ProviderConfig> state = $config$delegate;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(-1547219136, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$1.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C130@6139L16,129@6101L319:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1547219136, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:129)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("模型", "Model", $composer2, 54), str, LayersKt.getLayers(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getBrick-0d7_KjU(), (modelEntry == null && MibotSettingsScreenKt.MibotSettingsScreen$lambda$1(state).getInstances().isEmpty()) ? mibotSettingsActions.getProviders() : mibotSettingsActions.getGateway(), false, (Function2) null, false, $composer2, 3072, 224);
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-1706328516, true, new MibotSettingsScreenKt$MibotSettingsScreen$1$1$2($a)), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(-2121655333, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$3
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C164@8468L33,164@8449L53,165@8525L1476,165@8515L1486:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2121655333, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:164)");
                    }
                    MibotUiKt.MibotSectionHeader(LangKt.t("账号与服务", "Accounts & services", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
                    final MibotSettingsActions mibotSettingsActions = $a;
                    final State<List<VaultEntry>> state = $accounts$delegate;
                    final State<ProviderConfig> state2 = $config$delegate;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(1917094526, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$3.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C166@8552L26,167@8600L97,166@8543L253,169@8822L21,169@8845L115,169@8813L251,171@9090L24,171@9116L73,171@9081L209,173@9316L24,173@9342L59,173@9307L207,175@9540L22,175@9564L98,175@9531L229,177@9786L24,177@9812L85,177@9777L210:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1917094526, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:166)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("账号台账", "Account Vault", $composer2, 54), LangKt.t("AI 服务、登录与密钥 · " + MibotSettingsScreenKt.MibotSettingsScreen$lambda$3(state).size() + " 个账号", "AI services, logins & keys · " + MibotSettingsScreenKt.MibotSettingsScreen$lambda$3(state).size() + " accounts", $composer2, 0), KeyKt.getKey(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getBrick-0d7_KjU(), mibotSettingsActions.getVault(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("服务商", "Providers", $composer2, 54), LangKt.t(MibotSettingsScreenKt.MibotSettingsScreen$lambda$1(state2).getInstances().size() + " 个 · API Key、一键登录、免费可用", MibotSettingsScreenKt.MibotSettingsScreen$lambda$1(state2).getInstances().size() + " · API keys, 1-tap login, free tiers", $composer2, 0), VpnKeyKt.getVpnKey(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSky-0d7_KjU(), mibotSettingsActions.getProviders(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("AI 网关", "AI gateway", $composer2, 54), LangKt.t("账号池、故障切换、冷却与健康检查", "Account pools, failover, cooldown, health checks", $composer2, 54), HubKt.getHub(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSlate-0d7_KjU(), mibotSettingsActions.getGateway(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("模型组", "Model groups", $composer2, 54), LangKt.t("模型别名与回退/负载均衡", "Model aliases, fallback / load-balance", $composer2, 54), AccountTreeKt.getAccountTree(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getGreen-0d7_KjU(), mibotSettingsActions.getModelGroups(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("邮箱台账", "Mailboxes", $composer2, 54), LangKt.t("临时邮箱（仅收信）与 AI 邮箱 · 探针、保活、验证码", "Temp (receive-only) & AI mailboxes · probe, keep-alive, codes", $composer2, 54), EmailKt.getEmail(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSky-0d7_KjU(), mibotSettingsActions.getMail(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("AI 邮箱", "AI mailbox", $composer2, 54), LangKt.t("能发信的邮箱 · 自动化等级、撤销窗口、发信记录", "Mailboxes that can send · autonomy, undo window, log", $composer2, 54), AlternateEmailKt.getAlternateEmail(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getTeal-0d7_KjU(), mibotSettingsActions.getAiMail(), false, (Function2) null, false, $composer2, 3072, 224);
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1757985146, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$4
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C182@10058L37,182@10039L57,183@10119L420,183@10109L430:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1757985146, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:182)");
                    }
                    MibotUiKt.MibotSectionHeader(LangKt.t("外观与背景", "Appearance & background", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
                    final MibotSettingsActions mibotSettingsActions = $a;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(1501767709, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$4.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C184@10146L32,184@10180L72,184@10137L222,186@10385L42,186@10376L149:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1501767709, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:184)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("背景与主题", "Background & theme", $composer2, 54), LangKt.t("云天 / 夜空、浅色深色、照片或纯色", "Cloud sky / night, light-dark, photo or solid", $composer2, 54), WallpaperKt.getWallpaper(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getTeal-0d7_KjU(), mibotSettingsActions.getBackdrop(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("字体、语言与显示", "Fonts, language & display", $composer2, 54), (String) null, TextFieldsKt.getTextFields(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getPurple-0d7_KjU(), mibotSettingsActions.getAppearance(), false, (Function2) null, false, $composer2, 3120, 224);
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(1342658329, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$5
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C191@10577L26,192@10626L989,192@10616L999:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1342658329, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:191)");
                    }
                    MibotUiKt.MibotSectionHeader("Bots", (String) null, (Function0) null, $composer, 6, 6);
                    final MibotSettingsActions mibotSettingsActions = $a;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(1086440892, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$5.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C193@10653L35,193@10690L84,193@10644L233,195@10903L15,195@10920L51,195@10894L154,196@11074L17,196@11065L121,197@11212L17,197@11203L118,198@11338L103,199@11467L26,199@11495L45,199@11458L143:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1086440892, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:193)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("Bots 与子代理", "Bots & sub-agents", $composer2, 54), LangKt.t("保存的 Bot 可被主 AI 当作子代理调用", "Saved Bots can be called by the main AI as sub-agents", $composer2, 54), SmartToyKt.getSmartToy(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getTaupe-0d7_KjU(), mibotSettingsActions.getBots(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("人格", "Soul", $composer2, 54), LangKt.t("主 AI 的性格与说话方式", "Main AI personality and voice", $composer2, 54), FaceKt.getFace(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRed-0d7_KjU(), mibotSettingsActions.getSoul(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("技能", "Skills", $composer2, 54), (String) null, AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getPurple-0d7_KjU(), mibotSettingsActions.getSkills(), true, (Function2) null, false, $composer2, 199728, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("记忆", "Memory", $composer2, 54), (String) null, PsychologyKt.getPsychology(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRose-0d7_KjU(), mibotSettingsActions.getMemory(), true, (Function2) null, false, $composer2, 199728, 192);
                                MibotUiKt.MibotRow-8r3B23s("MCP", (String) null, ExtensionKt.getExtension(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getGreen-0d7_KjU(), mibotSettingsActions.getMcp(), true, (Function2) null, false, $composer2, 199734, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("工具开关", "Tool switches", $composer2, 54), LangKt.t("浏览器、提问卡片等", "Browser, ask cards and more", $composer2, 54), BuildKt.getBuild(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSteel-0d7_KjU(), mibotSettingsActions.getTools(), false, (Function2) null, false, $composer2, 3072, 224);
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(927331512, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$6
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C203@11672L34,203@11653L54,204@11730L1703,204@11720L1713:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(927331512, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:203)");
                    }
                    MibotUiKt.MibotSectionHeader(LangKt.t("运行时 / 沙箱", "Runtime / sandbox", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
                    final MibotSettingsActions mibotSettingsActions = $a;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(671114075, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$6.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C205@11757L37,205@11796L108,205@11748L275,207@12049L35,207@12086L78,207@12040L229,209@12295L28,209@12286L122,210@12425L108,211@12559L18,211@12550L119,212@12695L22,212@12686L123,213@12835L39,213@12876L88,213@12826L259,215@13111L31,215@13144L49,215@13102L191,216@13319L30,216@13310L109:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(671114075, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:205)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("后台操控 / 虚拟屏", "Background control", $composer2, 54), LangKt.t("在隐藏虚拟屏操作 App，不占你的屏幕 · 无线调试 / Shizuku", "Operate apps on a hidden display · Wireless Debugging / Shizuku", $composer2, 54), PhonelinkSetupKt.getPhonelinkSetup(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getBrick-0d7_KjU(), mibotSettingsActions.getVirtualDisplay(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("沙箱 / 运行环境", "Sandbox / runtime", $composer2, 54), LangKt.t("Alpine Linux · 终端、文件、DNS、重置", "Alpine Linux · terminal, files, DNS, reset", $composer2, 54), ViewInArKt.getViewInAr(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getTeal-0d7_KjU(), mibotSettingsActions.getSandbox(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("网络路由", "Network routing", $composer2, 54), (String) null, LanKt.getLan(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSky-0d7_KjU(), mibotSettingsActions.getNetwork(), true, (Function2) null, false, $composer2, 199728, 192);
                                MibotUiKt.MibotRow-8r3B23s("Tailscale", (String) null, LanKt.getLan(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getNavy-0d7_KjU(), mibotSettingsActions.getTailscale(), true, (Function2) null, false, $composer2, 199734, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("代理", "Proxies", $composer2, 54), (String) null, SecurityKt.getSecurity(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSlate-0d7_KjU(), mibotSettingsActions.getProxies(), true, (Function2) null, false, $composer2, 199728, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("权限", "Permissions", $composer2, 54), (String) null, LockKt.getLock(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getAmber-0d7_KjU(), mibotSettingsActions.getPermissions(), true, (Function2) null, false, $composer2, 199728, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("权限与自动化", "Permissions & automation", $composer2, 54), LangKt.t("已授予什么、实际用来做什么 · 自动化等级", "What is granted and what it is used for · automation level", $composer2, 54), AdminPanelSettingsKt.getAdminPanelSettings(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getBrick-0d7_KjU(), mibotSettingsActions.getCapabilities(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("后台运行", "Background running", $composer2, 54), LangKt.t("电池优化与自启动", "Battery optimisation & autostart", $composer2, 54), BatteryChargingFullKt.getBatteryChargingFull(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getGreen-0d7_KjU(), mibotSettingsActions.getBackground(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("存储与备份", "Storage & backup", $composer2, 54), (String) null, StorageKt.getStorage(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSteel-0d7_KjU(), mibotSettingsActions.getBackup(), false, (Function2) null, false, $composer2, 3120, 224);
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(512004695, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$7
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C220@13490L36,220@13471L56,221@13550L386,221@13540L396:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(512004695, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:220)");
                    }
                    MibotUiKt.MibotSectionHeader(LangKt.t("诊断与反馈", "Diagnostics & feedback", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
                    final MibotSettingsActions mibotSettingsActions = $a;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(255787258, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$7.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C222@13577L22,222@13601L40,222@13568L166,223@13760L29,223@13791L64,223@13751L171:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) != 16 || !$composer2.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(255787258, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:222)");
                                }
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("诊断", "Diagnostics", $composer2, 54), LangKt.t("日志、测试与上报", "Logs, tests and reports", $composer2, 54), MonitorHeartKt.getMonitorHeart(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRose-0d7_KjU(), mibotSettingsActions.getDiagnostics(), true, (Function2) null, false, $composer2, 199680, 192);
                                MibotUiKt.MibotRow-8r3B23s(LangKt.t("反馈问题", "Report a problem", $composer2, 54), LangKt.t("打开已填好设备信息的问题单", "Opens an issue pre-filled with device info", $composer2, 54), BugReportKt.getBugReport(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getRed-0d7_KjU(), mibotSettingsActions.getReportBug(), false, (Function2) null, false, $composer2, 3072, 224);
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableLambdaKt.composableLambdaInstance(96677878, true, new Function3<LazyItemScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$8
            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((LazyItemScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter($this$item, "$this$item");
                ComposerKt.sourceInformation($composer, "C227@13993L16,227@13974L36,228@14033L198,228@14023L208:MibotSettingsScreen.kt#3ndvb8");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(96677878, $changed, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:227)");
                    }
                    MibotUiKt.MibotSectionHeader(LangKt.t("关于", "About", $composer, 54), (String) null, (Function0) null, $composer, 0, 6);
                    final MibotSettingsActions mibotSettingsActions = $a;
                    MibotUiKt.MibotCard((Modifier) null, (Function0) null, (PaddingValues) null, ComposableLambdaKt.rememberComposableLambda(-159539559, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.mibot.settings.MibotSettingsScreenKt$MibotSettingsScreen$1$1$8.1
                        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(ColumnScope $this$MibotCard, Composer $composer2, int $changed2) {
                            Intrinsics.checkNotNullParameter($this$MibotCard, "$this$MibotCard");
                            ComposerKt.sourceInformation($composer2, "C229@14060L28,229@14090L67,229@14051L166:MibotSettingsScreen.kt#3ndvb8");
                            if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                                $composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-159539559, $changed2, -1, "com.openminis.app.mibot.settings.MibotSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MibotSettingsScreen.kt:229)");
                            }
                            MibotUiKt.MibotRow-8r3B23s(LangKt.t("关于 Omega", "About Omega", $composer2, 54), LangKt.t("版本、更新与开源许可（GPL-3.0）", "Version, updates and licenses (GPL-3.0)", $composer2, 54), InfoKt.getInfo(Icons.Outlined.INSTANCE), MibotTokens.INSTANCE.getSteel-0d7_KjU(), mibotSettingsActions.getAbout(), false, (Function2) null, false, $composer2, 3072, 224);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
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
        }), 3, (Object) null);
        LazyListScope.item$default($this$LazyColumn, (Object) null, (Object) null, ComposableSingletons$MibotSettingsScreenKt.INSTANCE.m27getLambda2$app_githubDebug(), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
