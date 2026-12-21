package com.openminis.app.ui.sandbox;

import android.content.Context;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ListItemKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import com.mibot.cap.phone.a11y.WheelDriver;
import com.openminis.app.ui.components.SettingsSectionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RootfsManagementScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes25.dex */
@Metadata(k = WheelDriver.MIN_DRAG_ROWS, mv = {2, 1, 0}, xi = WheelDriver.MIN_DRAG_PX)
final class RootfsManagementScreenKt$RootfsManagementScreen$4$1$4 implements Function3<ColumnScope, Composer, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ MutableState<Boolean> $showResetBackupDialog$delegate;
    final /* synthetic */ MutableState<Boolean> $showResetDialog$delegate;
    final /* synthetic */ State<RootfsManagementUiState> $state$delegate;
    final /* synthetic */ RootfsManagementViewModel $viewModel;

    RootfsManagementScreenKt$RootfsManagementScreen$4$1$4(RootfsManagementViewModel rootfsManagementViewModel, Context context, State<RootfsManagementUiState> state, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2) {
        this.$viewModel = rootfsManagementViewModel;
        this.$context = context;
        this.$state$delegate = state;
        this.$showResetDialog$delegate = mutableState;
        this.$showResetBackupDialog$delegate = mutableState2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
        invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
        int i;
        String str;
        Modifier modifier;
        Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
        ComposerKt.sourceInformation($composer, "C235@10908L20,246@11579L36,248@11681L27,236@10949L782:RootfsManagementScreen.kt#ov3rmr");
        if (($changed & 17) != 16 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2046826578, $changed, -1, "com.openminis.app.ui.sandbox.RootfsManagementScreen.<anonymous>.<anonymous>.<anonymous> (RootfsManagementScreen.kt:188)");
            }
            if (!RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).isInstalled()) {
                $composer.startReplaceGroup(624729803);
                ComposerKt.sourceInformation($composer, "198@9061L30,200@9157L27,189@8558L649");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean z = !RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).isProcessing();
                $composer.startReplaceGroup(851452708);
                ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changedInstance(this.$context);
                final RootfsManagementViewModel rootfsManagementViewModel = this.$viewModel;
                final Context context = this.$context;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$4$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return RootfsManagementScreenKt$RootfsManagementScreen$4$1$4.invoke$lambda$1$lambda$0(rootfsManagementViewModel, context);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                ListItemKt.ListItem-HXNGIdc(ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m91getLambda10$app_githubDebug(), RootfsManagementScreenKt.clickableListItem(modifierFillMaxWidth$default, z, (Function0) it$iv), (Function2) null, (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m92getLambda11$app_githubDebug(), (Function2) null, RootfsManagementScreenKt.transparentListItemColors($composer, 0), 0.0f, 0.0f, $composer, 24582, 428);
                $composer.endReplaceGroup();
                str = "CC(remember):RootfsManagementScreen.kt#9igjgp";
                modifier = null;
                i = 1;
            } else {
                $composer.startReplaceGroup(625447980);
                ComposerKt.sourceInformation($composer, "213@9858L26,215@9950L27,203@9253L747,217@10021L20,228@10681L32,230@10779L27,218@10062L767");
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean z2 = !RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).isProcessing();
                $composer.startReplaceGroup(851478208);
                ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$showResetDialog$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$4$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return RootfsManagementScreenKt$RootfsManagementScreen$4$1$4.invoke$lambda$3$lambda$2(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                ListItemKt.ListItem-HXNGIdc(ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m93getLambda12$app_githubDebug(), RootfsManagementScreenKt.clickableListItem(modifierFillMaxWidth$default2, z2, (Function0) it$iv2), (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m94getLambda13$app_githubDebug(), ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m95getLambda14$app_githubDebug(), (Function2) null, RootfsManagementScreenKt.transparentListItemColors($composer, 0), 0.0f, 0.0f, $composer, 27654, 420);
                SettingsSectionKt.SettingsRowDivider((Modifier) null, $composer, 0, 1);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                boolean z3 = !RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).isProcessing();
                $composer.startReplaceGroup(851504550);
                ComposerKt.sourceInformation($composer, "CC(remember):RootfsManagementScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState2 = this.$showResetBackupDialog$delegate;
                Object it$iv3 = $composer.rememberedValue();
                if (it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$4$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return RootfsManagementScreenKt$RootfsManagementScreen$4$1$4.invoke$lambda$5$lambda$4(mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                $composer.endReplaceGroup();
                i = 1;
                str = "CC(remember):RootfsManagementScreen.kt#9igjgp";
                modifier = null;
                ListItemKt.ListItem-HXNGIdc(ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m96getLambda15$app_githubDebug(), RootfsManagementScreenKt.clickableListItem(modifierFillMaxWidth$default3, z3, (Function0) it$iv3), (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m97getLambda16$app_githubDebug(), ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m98getLambda17$app_githubDebug(), (Function2) null, RootfsManagementScreenKt.transparentListItemColors($composer, 0), 0.0f, 0.0f, $composer, 27654, 420);
                $composer.endReplaceGroup();
            }
            if (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).getHasBackup()) {
                SettingsSectionKt.SettingsRowDivider(modifier, $composer, 0, i);
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, i, modifier);
                boolean z4 = (RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).isProcessing() || !RootfsManagementScreenKt.RootfsManagementScreen$lambda$2(this.$state$delegate).isInstalled()) ? 0 : i;
                $composer.startReplaceGroup(851533290);
                ComposerKt.sourceInformation($composer, str);
                boolean invalid$iv2 = $composer.changedInstance(this.$viewModel) | $composer.changedInstance(this.$context);
                final RootfsManagementViewModel rootfsManagementViewModel2 = this.$viewModel;
                final Context context2 = this.$context;
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.sandbox.RootfsManagementScreenKt$RootfsManagementScreen$4$1$4$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return RootfsManagementScreenKt$RootfsManagementScreen$4$1$4.invoke$lambda$7$lambda$6(rootfsManagementViewModel2, context2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer.endReplaceGroup();
                ListItemKt.ListItem-HXNGIdc(ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m99getLambda18$app_githubDebug(), RootfsManagementScreenKt.clickableListItem(modifierFillMaxWidth$default4, z4, (Function0) it$iv4), (Function2) null, ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m100getLambda19$app_githubDebug(), ComposableSingletons$RootfsManagementScreenKt.INSTANCE.m102getLambda20$app_githubDebug(), (Function2) null, RootfsManagementScreenKt.transparentListItemColors($composer, 0), 0.0f, 0.0f, $composer, 27654, 420);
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
    public static final Unit invoke$lambda$1$lambda$0(RootfsManagementViewModel $viewModel, Context $context) {
        $viewModel.install($context);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(MutableState $showResetDialog$delegate) {
        RootfsManagementScreenKt.RootfsManagementScreen$lambda$5($showResetDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(MutableState $showResetBackupDialog$delegate) {
        RootfsManagementScreenKt.RootfsManagementScreen$lambda$8($showResetBackupDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(RootfsManagementViewModel $viewModel, Context $context) {
        $viewModel.restoreBackup($context);
        return Unit.INSTANCE;
    }
}
