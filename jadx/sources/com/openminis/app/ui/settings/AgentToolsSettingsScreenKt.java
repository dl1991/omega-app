package com.openminis.app.ui.settings;

import android.content.Context;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import com.openminis.app.R;
import com.openminis.app.agent.userask.UserAskSettings;
import com.openminis.app.agent.userask.UserAskSettingsSpec;
import com.openminis.app.tools.AgentToolSwitch;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: compiled from: AgentToolsSettingsScreen.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0003¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\r\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u000e\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"AgentToolsSettingsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "userAskWaitLabel", "", "minutes", "", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug", "browserEnabled", "", "userAskEnabled", "userAskTimeout", "userAskNotify", "showWaitPicker"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class AgentToolsSettingsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AgentToolsSettingsScreen$lambda$15(Function0 function0, int i, Composer composer, int i2) {
        AgentToolsSettingsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void AgentToolsSettingsScreen(final Function0<Unit> onBack, Composer $composer, final int $changed) {
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-951191185);
        ComposerKt.sourceInformation($composer2, "C(AgentToolsSettingsScreen)27@1114L7,28@1148L83,31@1258L107,34@1392L112,37@1530L116,40@1673L34,42@1738L45,42@1802L3762,42@1713L3851:AgentToolsSettingsScreen.kt#jsbuih");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(onBack) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-951191185, $dirty2, -1, "com.openminis.app.ui.settings.AgentToolsSettingsScreen (AgentToolsSettingsScreen.kt:26)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Context context = (Context) objConsume;
            $composer2.startReplaceGroup(-462205409);
            ComposerKt.sourceInformation($composer2, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(AgentToolSwitch.BROWSER.isEnabled(context)), null, 2, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState browserEnabled$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-462201865);
            ComposerKt.sourceInformation($composer2, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(UserAskSettings.INSTANCE.isEnabled(context)), null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState userAskEnabled$delegate = (MutableState) it$iv2;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-462197572);
            ComposerKt.sourceInformation($composer2, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Integer.valueOf(UserAskSettings.INSTANCE.timeoutMinutes(context)), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            MutableState userAskTimeout$delegate = (MutableState) it$iv3;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-462193152);
            ComposerKt.sourceInformation($composer2, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(UserAskSettings.INSTANCE.notifyInBackground(context)), null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            MutableState userAskNotify$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-462188658);
            ComposerKt.sourceInformation($composer2, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState showWaitPicker$delegate = (MutableState) it$iv5;
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsScaffold(StringResources_androidKt.stringResource(R.string.settings_agent_tools, $composer2, 0), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(249003857, true, new AnonymousClass1(context, browserEnabled$delegate, userAskEnabled$delegate, userAskTimeout$delegate, showWaitPicker$delegate, userAskNotify$delegate), $composer2, 54), $composer2, (($dirty2 << 3) & 112) | 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$15(onBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentToolsSettingsScreen$lambda$1(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentToolsSettingsScreen$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentToolsSettingsScreen$lambda$4(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentToolsSettingsScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int AgentToolsSettingsScreen$lambda$7(MutableState<Integer> mutableState) {
        MutableState<Integer> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentToolsSettingsScreen$lambda$8(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentToolsSettingsScreen$lambda$10(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentToolsSettingsScreen$lambda$11(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AgentToolsSettingsScreen$lambda$13(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AgentToolsSettingsScreen$lambda$14(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1, reason: invalid class name */
    /* JADX INFO: compiled from: AgentToolsSettingsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass1 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $browserEnabled$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ MutableState<Boolean> $showWaitPicker$delegate;
        final /* synthetic */ MutableState<Boolean> $userAskEnabled$delegate;
        final /* synthetic */ MutableState<Boolean> $userAskNotify$delegate;
        final /* synthetic */ MutableState<Integer> $userAskTimeout$delegate;

        AnonymousClass1(Context context, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, MutableState<Integer> mutableState3, MutableState<Boolean> mutableState4, MutableState<Boolean> mutableState5) {
            this.$context = context;
            this.$browserEnabled$delegate = mutableState;
            this.$userAskEnabled$delegate = mutableState2;
            this.$userAskTimeout$delegate = mutableState3;
            this.$showWaitPicker$delegate = mutableState4;
            this.$userAskNotify$delegate = mutableState5;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: AgentToolsSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C02891 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $browserEnabled$delegate;
            final /* synthetic */ Context $context;

            C02891(Context context, MutableState<Boolean> mutableState) {
                this.$context = context;
                this.$browserEnabled$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C45@1947L44,47@2069L127,44@1904L344:AgentToolsSettingsScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1019785581, $changed, -1, "com.openminis.app.ui.settings.AgentToolsSettingsScreen.<anonymous>.<anonymous> (AgentToolsSettingsScreen.kt:44)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.agent_tools_browser, $composer, 0);
                    boolean zAgentToolsSettingsScreen$lambda$1 = AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$1(this.$browserEnabled$delegate);
                    $composer.startReplaceGroup(1433213673);
                    ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$context);
                    final Context context = this.$context;
                    final MutableState<Boolean> mutableState = this.$browserEnabled$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AgentToolsSettingsScreenKt.AnonymousClass1.C02891.invoke$lambda$1$lambda$0(context, mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, zAgentToolsSettingsScreen$lambda$1, (Function1) it$iv, null, 0L, false, false, $composer, 12582912, 114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $browserEnabled$delegate, boolean it) {
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$2($browserEnabled$delegate, it);
                AgentToolSwitch.BROWSER.setEnabled($context, it);
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C43@1837L51,43@1890L368,43@1812L446,57@2512L48,57@2562L1169,57@2487L1244,87@3849L26,106@4878L237,89@4009L799,86@3801L1329:AgentToolsSettingsScreen.kt#jsbuih");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(249003857, $changed, -1, "com.openminis.app.ui.settings.AgentToolsSettingsScreen.<anonymous> (AgentToolsSettingsScreen.kt:43)");
                }
                SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.agent_tools_browser_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(1019785581, true, new C02891(this.$context, this.$browserEnabled$delegate), $composer, 54), $composer, 3072, 5);
                SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.user_ask_setting_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-1318944682, true, new AnonymousClass2(this.$context, this.$userAskEnabled$delegate, this.$userAskTimeout$delegate, this.$showWaitPicker$delegate, this.$userAskNotify$delegate), $composer, 54), $composer, 3072, 5);
                if (AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$13(this.$showWaitPicker$delegate)) {
                    $composer.startReplaceGroup(1024905093);
                    ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$showWaitPicker$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AgentToolsSettingsScreenKt.AnonymousClass1.invoke$lambda$1$lambda$0(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv, ComposableSingletons$AgentToolsSettingsScreenKt.INSTANCE.m11868getLambda1$app_githubDebug(), null, ComposableLambdaKt.rememberComposableLambda(-26760992, true, new AnonymousClass4(this.$showWaitPicker$delegate), $composer, 54), null, ComposableSingletons$AgentToolsSettingsScreenKt.INSTANCE.m11870getLambda3$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-830984733, true, new AnonymousClass5(this.$context, this.$userAskTimeout$delegate, this.$showWaitPicker$delegate), $composer, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer, 1772598, 0, 16276);
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AgentToolsSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass2 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableState<Boolean> $showWaitPicker$delegate;
            final /* synthetic */ MutableState<Boolean> $userAskEnabled$delegate;
            final /* synthetic */ MutableState<Boolean> $userAskNotify$delegate;
            final /* synthetic */ MutableState<Integer> $userAskTimeout$delegate;

            AnonymousClass2(Context context, MutableState<Boolean> mutableState, MutableState<Integer> mutableState2, MutableState<Boolean> mutableState3, MutableState<Boolean> mutableState4) {
                this.$context = context;
                this.$userAskEnabled$delegate = mutableState;
                this.$userAskTimeout$delegate = mutableState2;
                this.$showWaitPicker$delegate = mutableState3;
                this.$userAskNotify$delegate = mutableState4;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C59@2619L47,61@2744L151,58@2576L380,69@3053L46,70@3129L32,71@3193L25,68@3007L270,75@3341L48,77@3474L173,74@3294L413:AgentToolsSettingsScreen.kt#jsbuih");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1318944682, $changed, -1, "com.openminis.app.ui.settings.AgentToolsSettingsScreen.<anonymous>.<anonymous> (AgentToolsSettingsScreen.kt:58)");
                    }
                    String strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_setting_title, $composer, 0);
                    boolean zAgentToolsSettingsScreen$lambda$4 = AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$4(this.$userAskEnabled$delegate);
                    $composer.startReplaceGroup(1433235297);
                    ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer.changedInstance(this.$context);
                    final Context context = this.$context;
                    final MutableState<Boolean> mutableState = this.$userAskEnabled$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                        Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$2$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AgentToolsSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$1$lambda$0(context, mutableState, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource, null, zAgentToolsSettingsScreen$lambda$4, (Function1) it$iv, null, 0L, false, AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$4(this.$userAskEnabled$delegate), $composer, 0, 114);
                    if (AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$4(this.$userAskEnabled$delegate)) {
                        String strStringResource2 = StringResources_androidKt.stringResource(R.string.user_ask_setting_wait, $composer, 0);
                        String strUserAskWaitLabel = AgentToolsSettingsScreenKt.userAskWaitLabel(AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$7(this.$userAskTimeout$delegate), $composer, 0);
                        $composer.startReplaceGroup(1433249539);
                        ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                        final MutableState<Boolean> mutableState2 = this.$showWaitPicker$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$2$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AgentToolsSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$3$lambda$2(mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.m12363SettingsValueRowbogVsAg(strStringResource2, strUserAskWaitLabel, null, null, 0L, 0L, (Function0) it$iv2, true, $composer, 14155776, 60);
                        String strStringResource3 = StringResources_androidKt.stringResource(R.string.user_ask_setting_notify, $composer, 0);
                        boolean zAgentToolsSettingsScreen$lambda$10 = AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$10(this.$userAskNotify$delegate);
                        $composer.startReplaceGroup(1433258679);
                        ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer.changedInstance(this.$context);
                        final Context context2 = this.$context;
                        final MutableState<Boolean> mutableState3 = this.$userAskNotify$delegate;
                        Object it$iv3 = $composer.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$2$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AgentToolsSettingsScreenKt.AnonymousClass1.AnonymousClass2.invoke$lambda$5$lambda$4(context2, mutableState3, ((Boolean) obj).booleanValue());
                                }
                            };
                            $composer.updateRememberedValue(value$iv3);
                            it$iv3 = value$iv3;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.m12362SettingsSwitchRow1YH7lEI(strStringResource3, null, zAgentToolsSettingsScreen$lambda$10, (Function1) it$iv3, null, 0L, false, false, $composer, 12582912, 114);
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
            public static final Unit invoke$lambda$1$lambda$0(Context $context, MutableState $userAskEnabled$delegate, boolean it) {
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$5($userAskEnabled$delegate, it);
                UserAskSettings.INSTANCE.setEnabled($context, it);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$3$lambda$2(MutableState $showWaitPicker$delegate) {
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$14($showWaitPicker$delegate, true);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$5$lambda$4(Context $context, MutableState $userAskNotify$delegate, boolean it) {
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$11($userAskNotify$delegate, it);
                UserAskSettings.INSTANCE.setNotifyInBackground($context, it);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showWaitPicker$delegate) {
            AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$14($showWaitPicker$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: AgentToolsSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ Context $context;
            final /* synthetic */ MutableState<Boolean> $showWaitPicker$delegate;
            final /* synthetic */ MutableState<Integer> $userAskTimeout$delegate;

            AnonymousClass5(Context context, MutableState<Integer> mutableState, MutableState<Boolean> mutableState2) {
                this.$context = context;
                this.$userAskTimeout$delegate = mutableState;
                this.$showWaitPicker$delegate = mutableState2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                Function0<ComposeUiNode> function0;
                ComposerKt.sourceInformation($composer, "C90@4066L724:AgentToolsSettingsScreen.kt#jsbuih");
                if (($changed & 3) != 2 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-830984733, $changed, -1, "com.openminis.app.ui.settings.AgentToolsSettingsScreen.<anonymous>.<anonymous> (AgentToolsSettingsScreen.kt:90)");
                    }
                    final Context context = this.$context;
                    final MutableState<Integer> mutableState = this.$userAskTimeout$delegate;
                    final MutableState<Boolean> mutableState2 = this.$showWaitPicker$delegate;
                    ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv = (0 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                    CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Column = $changed$iv$iv << 6;
                    int $changed$iv$iv$iv = ($i$f$Column & 896) | 6;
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
                    int i2 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer, 1471134461, "C:AgentToolsSettingsScreen.kt#jsbuih");
                    $composer.startReplaceGroup(-229638714);
                    ComposerKt.sourceInformation($composer, "*93@4267L19,95@4395L263,92@4208L534");
                    Iterator<Integer> it = UserAskSettingsSpec.INSTANCE.getTIMEOUT_CHOICES().iterator();
                    while (it.hasNext()) {
                        final int m = it.next().intValue();
                        Iterator<Integer> it2 = it;
                        String strUserAskWaitLabel = AgentToolsSettingsScreenKt.userAskWaitLabel(m, $composer, 0);
                        boolean z = m == AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$7(mutableState);
                        $composer.startReplaceGroup(-229629648);
                        ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(m) | $composer.changedInstance(context);
                        int $changed$iv$iv$iv2 = $changed$iv$iv$iv;
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$5$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AgentToolsSettingsScreenKt.AnonymousClass1.AnonymousClass5.invoke$lambda$2$lambda$1$lambda$0(m, context, mutableState, mutableState2);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        SettingsComponentsKt.SettingsChoiceRow(strUserAskWaitLabel, z, (Function0) it$iv, null, false, $composer, CpioConstants.C_ISBLK, 8);
                        it = it2;
                        $changed$iv$iv$iv = $changed$iv$iv$iv2;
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
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(int $m, Context $context, MutableState $userAskTimeout$delegate, MutableState $showWaitPicker$delegate) {
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$8($userAskTimeout$delegate, $m);
                UserAskSettings.INSTANCE.setTimeoutMinutes($context, $m);
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$14($showWaitPicker$delegate, false);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: AgentToolsSettingsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $showWaitPicker$delegate;

            AnonymousClass4(MutableState<Boolean> mutableState) {
                this.$showWaitPicker$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$1$lambda$0(MutableState $showWaitPicker$delegate) {
                AgentToolsSettingsScreenKt.AgentToolsSettingsScreen$lambda$14($showWaitPicker$delegate, false);
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer, int $changed) {
                ComposerKt.sourceInformation($composer, "C107@4948L26,107@4927L170:AgentToolsSettingsScreen.kt#jsbuih");
                if (($changed & 3) == 2 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-26760992, $changed, -1, "com.openminis.app.ui.settings.AgentToolsSettingsScreen.<anonymous>.<anonymous> (AgentToolsSettingsScreen.kt:107)");
                }
                $composer.startReplaceGroup(1433305700);
                ComposerKt.sourceInformation($composer, "CC(remember):AgentToolsSettingsScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showWaitPicker$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.AgentToolsSettingsScreenKt$AgentToolsSettingsScreen$1$4$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AgentToolsSettingsScreenKt.AnonymousClass1.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                ButtonKt.TextButton((Function0) it$iv, null, false, null, null, null, null, null, null, ComposableSingletons$AgentToolsSettingsScreenKt.INSTANCE.m11869getLambda2$app_githubDebug(), $composer, 805306374, 510);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String userAskWaitLabel(int minutes, Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(116677);
        ComposerKt.sourceInformation($composer, "C(userAskWaitLabel):AgentToolsSettingsScreen.kt#jsbuih");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(116677, $changed, -1, "com.openminis.app.ui.settings.userAskWaitLabel (AgentToolsSettingsScreen.kt:126)");
        }
        if (minutes == 0) {
            $composer.startReplaceGroup(2073886702);
            ComposerKt.sourceInformation($composer, "126@5696L54");
            strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_setting_indefinitely, $composer, 0);
            $composer.endReplaceGroup();
        } else {
            $composer.startReplaceGroup(2073888754);
            ComposerKt.sourceInformation($composer, "127@5760L58");
            strStringResource = StringResources_androidKt.stringResource(R.string.user_ask_setting_minutes, new Object[]{Integer.valueOf(minutes)}, $composer, 0);
            $composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }
}
