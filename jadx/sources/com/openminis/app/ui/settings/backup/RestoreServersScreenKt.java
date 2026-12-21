package com.openminis.app.ui.settings.backup;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AddKt;
import androidx.compose.material.icons.outlined.CloudKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.openminis.app.R;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RestoreServersScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a/\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0007¨\u0006\b²\u0006\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u008a\u0084\u0002²\u0006\n\u0010\f\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"RestoreServersScreen", "", "onBack", "Lkotlin/Function0;", "onPickServer", "Lkotlin/Function1;", "", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "remotes", "", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "adding", ""}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RestoreServersScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreServersScreen$lambda$10(Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        RestoreServersScreen(function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RestoreServersScreen(final Function0<Unit> onBack, final Function1<? super String, Unit> onPickServer, Composer $composer, final int $changed) {
        CreationExtras extras$iv;
        boolean z;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onPickServer, "onPickServer");
        Composer $composer3 = $composer.startRestartGroup(-1004040670);
        ComposerKt.sourceInformation($composer3, "C(RestoreServersScreen)56@2467L11,57@2509L16,58@2544L34,63@2899L35,64@3002L19,64@2965L56,68@3196L16,68@3175L37,71@3259L7,72@3333L52,73@3393L3256,70@3218L3431:RestoreServersScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onPickServer) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1004040670, $dirty2, -1, "com.openminis.app.ui.settings.backup.RestoreServersScreen (RestoreServersScreen.kt:55)");
            }
            ComposerKt.sourceInformationMarkerStart($composer3, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer3, 6);
            if (viewModelStoreOwner$iv == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            if (viewModelStoreOwner$iv instanceof HasDefaultViewModelProviderFactory) {
                extras$iv = ((HasDefaultViewModelProviderFactory) viewModelStoreOwner$iv).getDefaultViewModelCreationExtras();
            } else {
                extras$iv = CreationExtras.Empty.INSTANCE;
            }
            ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(RcloneDestinationsViewModel.class), viewModelStoreOwner$iv, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer3, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3)), 0);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final RcloneDestinationsViewModel vm = (RcloneDestinationsViewModel) viewModel;
            State remotes$delegate = SnapshotStateKt.collectAsState(vm.getRemotes(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(1508345781);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreServersScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState adding$delegate = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1508357142);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreServersScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new DestinationDetailNav();
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final DestinationDetailNav detail = (DestinationDetailNav) it$iv2;
            $composer3.endReplaceGroup();
            boolean zIsOpen = detail.isOpen();
            $composer3.startReplaceGroup(1508360422);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreServersScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(vm);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RestoreServersScreenKt.RestoreServersScreen$lambda$6$lambda$5(detail, vm);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer3.endReplaceGroup();
            BackHandlerKt.BackHandler(zIsOpen, (Function0) it$iv3, $composer3, 0, 0);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(1508366627);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreServersScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(vm);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new RestoreServersScreenKt$RestoreServersScreen$2$1(vm, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv4, $composer3, 6);
            String strTitle = detail.title($composer3, 6);
            $composer3.startReplaceGroup(1508368465);
            ComposerKt.sourceInformation($composer3, "71@3270L44");
            if (strTitle == null) {
                z = false;
                strTitle = StringResources_androidKt.stringResource(R.string.backup_server_title, $composer3, 0);
            } else {
                z = false;
            }
            String str = strTitle;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(1508371047);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreServersScreen.kt#9igjgp");
            boolean zChangedInstance = $composer3.changedInstance(vm);
            if (($dirty2 & 14) == 4) {
                z = true;
            }
            boolean invalid$iv3 = zChangedInstance | z;
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RestoreServersScreenKt.RestoreServersScreen$lambda$9$lambda$8(detail, vm, onBack);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(str, (Function0) it$iv5, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-1218869632, true, new AnonymousClass4(detail, vm, onPickServer, adding$delegate, remotes$delegate), $composer3, 54), $composer2, 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreServersScreenKt.RestoreServersScreen$lambda$10(onBack, onPickServer, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<RcloneRemoteStore.Remote> RestoreServersScreen$lambda$0(State<? extends List<RcloneRemoteStore.Remote>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RestoreServersScreen$lambda$2(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RestoreServersScreen$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreServersScreen$lambda$6$lambda$5(DestinationDetailNav $detail, RcloneDestinationsViewModel $vm) {
        $detail.back($vm);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: RestoreServersScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ DestinationDetailNav $detail;
        final /* synthetic */ Function1<String, Unit> $onPickServer;
        final /* synthetic */ State<List<RcloneRemoteStore.Remote>> $remotes$delegate;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(DestinationDetailNav destinationDetailNav, RcloneDestinationsViewModel rcloneDestinationsViewModel, Function1<? super String, Unit> function1, MutableState<Boolean> mutableState, State<? extends List<RcloneRemoteStore.Remote>> state) {
            this.$detail = destinationDetailNav;
            this.$vm = rcloneDestinationsViewModel;
            this.$onPickServer = function1;
            this.$adding$delegate = mutableState;
            this.$remotes$delegate = state;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C106@4907L54,107@4973L1670,105@4869L1774:RestoreServersScreen.kt#dyv0on");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1218869632, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreServersScreen.<anonymous> (RestoreServersScreen.kt:74)");
                }
                $composer.startReplaceGroup(1760063717);
                ComposerKt.sourceInformation($composer, "75@3436L36");
                if (!this.$detail.isOpen()) {
                    $composer.endReplaceGroup();
                    $composer.startReplaceGroup(1760082759);
                    ComposerKt.sourceInformation($composer, "90@4268L18,96@4654L144,88@4201L612");
                    if (RestoreServersScreenKt.RestoreServersScreen$lambda$2(this.$adding$delegate)) {
                        RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                        $composer.startReplaceGroup(1760091300);
                        ComposerKt.sourceInformation($composer, "CC(remember):RestoreServersScreen.kt#9igjgp");
                        final MutableState<Boolean> mutableState = this.$adding$delegate;
                        Object it$iv = $composer.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RestoreServersScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        Function0 function0 = (Function0) it$iv;
                        $composer.endReplaceGroup();
                        $composer.startReplaceGroup(1760103778);
                        ComposerKt.sourceInformation($composer, "CC(remember):RestoreServersScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changed(this.$onPickServer);
                        final RcloneDestinationsViewModel rcloneDestinationsViewModel2 = this.$vm;
                        final Function1<String, Unit> function1 = this.$onPickServer;
                        final MutableState<Boolean> mutableState2 = this.$adding$delegate;
                        Object it$iv2 = $composer.rememberedValue();
                        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RestoreServersScreenKt.AnonymousClass4.invoke$lambda$3$lambda$2(rcloneDestinationsViewModel2, function1, mutableState2, (String) obj);
                                }
                            };
                            $composer.updateRememberedValue(value$iv2);
                            it$iv2 = value$iv2;
                        }
                        $composer.endReplaceGroup();
                        RcloneDestinationsScreenKt.AddServerForm(rcloneDestinationsViewModel, function0, false, (Function1) it$iv2, $composer, 432, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        $composer.endReplaceGroup();
                        return;
                    }
                    $composer.endReplaceGroup();
                    SettingsComponentsKt.SettingsSection(null, StringResources_androidKt.stringResource(R.string.backup_restore_servers_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-1196887068, true, new AnonymousClass3(this.$remotes$delegate, this.$onPickServer, this.$vm, this.$detail, this.$adding$delegate), $composer, 54), $composer, 3072, 5);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                BackupDestinationDetailKt.DestinationDetailContent(this.$vm, this.$detail, $composer, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $adding$delegate) {
            RestoreServersScreenKt.RestoreServersScreen$lambda$3($adding$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(RcloneDestinationsViewModel $vm, Function1 $onPickServer, MutableState $adding$delegate, String savedName) {
            Intrinsics.checkNotNullParameter(savedName, "savedName");
            RestoreServersScreenKt.RestoreServersScreen$lambda$3($adding$delegate, false);
            $vm.refresh();
            $onPickServer.invoke(savedName);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4$3, reason: invalid class name */
        /* JADX INFO: compiled from: RestoreServersScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass3 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ MutableState<Boolean> $adding$delegate;
            final /* synthetic */ DestinationDetailNav $detail;
            final /* synthetic */ Function1<String, Unit> $onPickServer;
            final /* synthetic */ State<List<RcloneRemoteStore.Remote>> $remotes$delegate;
            final /* synthetic */ RcloneDestinationsViewModel $vm;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass3(State<? extends List<RcloneRemoteStore.Remote>> state, Function1<? super String, Unit> function1, RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, MutableState<Boolean> mutableState) {
                this.$remotes$delegate = state;
                this.$onPickServer = function1;
                this.$vm = rcloneDestinationsViewModel;
                this.$detail = destinationDetailNav;
                this.$adding$delegate = mutableState;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                invoke(columnScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(ColumnScope SettingsSection, Composer $composer, int $changed) {
                Intrinsics.checkNotNullParameter(SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C140@6412L11,141@6457L47,143@6564L17,138@6309L324:RestoreServersScreen.kt#dyv0on");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1196887068, $changed, -1, "com.openminis.app.ui.settings.backup.RestoreServersScreen.<anonymous>.<anonymous> (RestoreServersScreen.kt:108)");
                    }
                    $composer.startReplaceGroup(1159099089);
                    ComposerKt.sourceInformation($composer, "*111@5139L11,113@5227L183,119@5478L24,121@5575L507,109@5026L1075");
                    Iterable $this$forEach$iv = RestoreServersScreenKt.RestoreServersScreen$lambda$0(this.$remotes$delegate);
                    final Function1<String, Unit> function1 = this.$onPickServer;
                    RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                    DestinationDetailNav destinationDetailNav = this.$detail;
                    for (Object element$iv : $this$forEach$iv) {
                        final RcloneRemoteStore.Remote r = (RcloneRemoteStore.Remote) element$iv;
                        ImageVector cloud = CloudKt.getCloud(Icons.Outlined.INSTANCE);
                        long primary = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                        String name = r.getName();
                        int i = R.string.backup_server_row;
                        String upperCase = r.getBackend().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        String strStringResource = StringResources_androidKt.stringResource(i, new Object[]{upperCase, StringsKt.trimStart(r.getPath(), IOUtils.DIR_SEPARATOR_UNIX)}, $composer, 0);
                        $composer.startReplaceGroup(2108054376);
                        ComposerKt.sourceInformation($composer, "CC(remember):RestoreServersScreen.kt#9igjgp");
                        boolean invalid$iv = $composer.changed(function1) | $composer.changedInstance(r);
                        Object it$iv = $composer.rememberedValue();
                        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                            Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4$3$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RestoreServersScreenKt.AnonymousClass4.AnonymousClass3.invoke$lambda$2$lambda$1$lambda$0(function1, r);
                                }
                            };
                            $composer.updateRememberedValue(value$iv);
                            it$iv = value$iv;
                        }
                        $composer.endReplaceGroup();
                        BackupAndRestoreScreenKt.m12507RestoreSourceRowY2L_72g(cloud, primary, name, true, (Function0) it$iv, true, strStringResource, ComposableLambdaKt.rememberComposableLambda(363218468, true, new RestoreServersScreenKt$RestoreServersScreen$4$3$1$2(rcloneDestinationsViewModel, r, destinationDetailNav), $composer, 54), $composer, 12782592, 0);
                        destinationDetailNav = destinationDetailNav;
                        function1 = function1;
                        rcloneDestinationsViewModel = rcloneDestinationsViewModel;
                    }
                    $composer.endReplaceGroup();
                    ImageVector add = AddKt.getAdd(Icons.Outlined.INSTANCE);
                    long primary2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary();
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_dest_add_server, $composer, 0);
                    $composer.startReplaceGroup(1159148194);
                    ComposerKt.sourceInformation($composer, "CC(remember):RestoreServersScreen.kt#9igjgp");
                    final MutableState<Boolean> mutableState = this.$adding$delegate;
                    Object it$iv2 = $composer.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreServersScreenKt$RestoreServersScreen$4$3$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RestoreServersScreenKt.AnonymousClass4.AnonymousClass3.invoke$lambda$4$lambda$3(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    BackupAndRestoreScreenKt.m12507RestoreSourceRowY2L_72g(add, primary2, strStringResource2, true, (Function0) it$iv2, false, null, null, $composer, 224256, 192);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                        return;
                    }
                    return;
                }
                $composer.skipToGroupEnd();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onPickServer, RcloneRemoteStore.Remote $r) {
                $onPickServer.invoke($r.getName());
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invoke$lambda$4$lambda$3(MutableState $adding$delegate) {
                RestoreServersScreenKt.RestoreServersScreen$lambda$3($adding$delegate, true);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreServersScreen$lambda$9$lambda$8(DestinationDetailNav $detail, RcloneDestinationsViewModel $vm, Function0 $onBack) {
        if ($detail.isOpen()) {
            $detail.back($vm);
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }
}
