package com.openminis.app.ui.settings.backup;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.openminis.app.R;
import com.openminis.app.backup.remote.RcloneBackendCatalog;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BackupDestinationDetail.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006\u001a9\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0003¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010X\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\u001a\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0016\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u0084\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u001e\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"DestinationDetailContent", "", "vm", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;", "nav", "Lcom/openminis/app/ui/settings/backup/DestinationDetailNav;", "(Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;Lcom/openminis/app/ui/settings/backup/DestinationDetailNav;Landroidx/compose/runtime/Composer;I)V", "ConnectionEditor", "remote", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "onDone", "Lkotlin/Function0;", "onCancel", "(Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "remotes", "", "browse", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel$BrowseState;", "busy", "", "error", "", "renaming", "confirmRemove", "testing", "testResult", "Lkotlin/Pair;", "draft", "certificateRejected", "secret", "anonymous", "allowInsecureTLS"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class BackupDestinationDetailKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$40(RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ConnectionEditor(rcloneDestinationsViewModel, remote, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$70(RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        ConnectionEditor(rcloneDestinationsViewModel, remote, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$10(RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, int i, Composer composer, int i2) {
        DestinationDetailContent(rcloneDestinationsViewModel, destinationDetailNav, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$15(RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, int i, Composer composer, int i2) {
        DestinationDetailContent(rcloneDestinationsViewModel, destinationDetailNav, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$36(RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, int i, Composer composer, int i2) {
        DestinationDetailContent(rcloneDestinationsViewModel, destinationDetailNav, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$4(RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, int i, Composer composer, int i2) {
        DestinationDetailContent(rcloneDestinationsViewModel, destinationDetailNav, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$7(RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, int i, Composer composer, int i2) {
        DestinationDetailContent(rcloneDestinationsViewModel, destinationDetailNav, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void DestinationDetailContent(final RcloneDestinationsViewModel vm, final DestinationDetailNav nav, Composer $composer, final int $changed) {
        Object element$iv;
        String str;
        int i;
        Composer $composer2;
        Composer $composer3;
        boolean local;
        boolean z;
        final RcloneDestinationsViewModel rcloneDestinationsViewModel;
        final DestinationDetailNav destinationDetailNav;
        final MutableState confirmRemove$delegate;
        final MutableState renaming$delegate;
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(nav, "nav");
        Composer $composer4 = $composer.startRestartGroup(379902052);
        ComposerKt.sourceInformation($composer4, "C(DestinationDetailContent)P(1)99@3676L16,100@3721L16,101@3762L16,102@3805L16,121@4405L34,122@4465L34,123@4519L34,125@4651L61,129@4810L50,131@4958L3000,128@4776L3182,211@8328L1879,209@8215L1992,297@11789L25,302@12173L399,314@12602L174,296@11745L1042:BackupDestinationDetail.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(vm) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(nav) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            rcloneDestinationsViewModel = vm;
            destinationDetailNav = nav;
            $composer3 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(379902052, $dirty2, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent (BackupDestinationDetail.kt:98)");
            }
            State remotes$delegate = SnapshotStateKt.collectAsState(vm.getRemotes(), (CoroutineContext) null, $composer4, 0, 1);
            State browse$delegate = SnapshotStateKt.collectAsState(vm.getBrowse(), (CoroutineContext) null, $composer4, 0, 1);
            State busy$delegate = SnapshotStateKt.collectAsState(vm.getBusy(), (CoroutineContext) null, $composer4, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(vm.getError(), (CoroutineContext) null, $composer4, 0, 1);
            String name = nav.getName();
            if (name == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda16
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$4(vm, nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterable $this$firstOrNull$iv = DestinationDetailContent$lambda$0(remotes$delegate);
            Iterator it = $this$firstOrNull$iv.iterator();
            do {
                if (!it.hasNext()) {
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
            } while (!Intrinsics.areEqual(((RcloneRemoteStore.Remote) element$iv).getName(), name));
            RcloneRemoteStore.Remote r = (RcloneRemoteStore.Remote) element$iv;
            $composer4.startReplaceGroup(-1037008646);
            ComposerKt.sourceInformation($composer4, "107@4031L15,107@4010L36");
            if (r == null) {
                $composer4.startReplaceGroup(-1037004978);
                ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                boolean invalid$iv = ($dirty2 & 112) == 32;
                Object it$iv = $composer4.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = (Function2) new BackupDestinationDetailKt$DestinationDetailContent$1$1(nav, null);
                    $composer4.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer4.endReplaceGroup();
                EffectsKt.LaunchedEffect(name, (Function2) it$iv, $composer4, 0);
                $composer4.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup2 != null) {
                    scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda17
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$7(vm, nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer4.endReplaceGroup();
            boolean local2 = RcloneRemoteStore.Companion.isLocalFolder(r.getBackend());
            $composer4.startReplaceGroup(-1037001679);
            ComposerKt.sourceInformation($composer4, "113@4190L3,113@4172L21");
            RcloneDestinationsViewModel.BrowseState browseStateDestinationDetailContent$lambda$1 = DestinationDetailContent$lambda$1(browse$delegate);
            if (browseStateDestinationDetailContent$lambda$1 != null && browseStateDestinationDetailContent$lambda$1.getExisting()) {
                $composer4.startReplaceGroup(-1036999902);
                ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                Object it$iv2 = $composer4.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda1
                        public final Object invoke(Object obj) {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$9$lambda$8((String) obj);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer4.endReplaceGroup();
                RcloneDestinationsScreenKt.FolderBrowser(vm, (Function1) it$iv2, $composer4, ($dirty2 & 14) | 48);
                $composer4.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup3 = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup3 != null) {
                    scopeUpdateScopeEndRestartGroup3.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda2
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$10(vm, nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1036998813);
            ComposerKt.sourceInformation($composer4, "117@4299L33,117@4345L16,117@4266L96");
            if (nav.getEditingConnection() && !local2) {
                $composer4.startReplaceGroup(-1036996384);
                ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                boolean invalid$iv2 = ($dirty2 & 112) == 32;
                Object it$iv3 = $composer4.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda3
                        public final Object invoke() {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$12$lambda$11(nav);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv3);
                    it$iv3 = value$iv3;
                }
                Function0 function0 = (Function0) it$iv3;
                $composer4.endReplaceGroup();
                $composer4.startReplaceGroup(-1036994929);
                ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                boolean invalid$iv3 = $composer4.changedInstance(vm) | (($dirty2 & 112) == 32);
                Object it$iv4 = $composer4.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda4
                        public final Object invoke() {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$14$lambda$13(nav, vm);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv4);
                    it$iv4 = value$iv4;
                }
                $composer4.endReplaceGroup();
                ConnectionEditor(vm, r, function0, (Function0) it$iv4, $composer4, $dirty2 & 14);
                $composer4.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup4 = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup4 != null) {
                    scopeUpdateScopeEndRestartGroup4.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda5
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$15(vm, nav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1036992991);
            ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            Object it$iv5 = $composer4.rememberedValue();
            if (it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            MutableState renaming$delegate2 = (MutableState) it$iv5;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1036991071);
            ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            Object it$iv6 = $composer4.rememberedValue();
            if (it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            MutableState confirmRemove$delegate2 = (MutableState) it$iv6;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1036989343);
            ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            Object it$iv7 = $composer4.rememberedValue();
            if (it$iv7 == Composer.Companion.getEmpty()) {
                Object value$iv7 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv7);
                it$iv7 = value$iv7;
            }
            MutableState testing$delegate = (MutableState) it$iv7;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1036985092);
            ComposerKt.sourceInformation($composer4, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean invalid$iv4 = $composer4.changed(r);
            Object it$iv8 = $composer4.rememberedValue();
            if (invalid$iv4 || it$iv8 == Composer.Companion.getEmpty()) {
                str = null;
                Object value$iv8 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv8);
                it$iv8 = value$iv8;
            } else {
                str = null;
            }
            MutableState testResult$delegate = (MutableState) it$iv8;
            $composer4.endReplaceGroup();
            RcloneBackendCatalog.Backend backend = RcloneBackendCatalog.INSTANCE.backend(r.getBackend());
            String strStringResource = StringResources_androidKt.stringResource(R.string.backup_dest_configuration, $composer4, 0);
            $composer4.startReplaceGroup(-1036977786);
            ComposerKt.sourceInformation($composer4, "130@4900L50");
            String strStringResource2 = local2 ? str : StringResources_androidKt.stringResource(R.string.backup_dest_detail_footer, $composer4, 0);
            $composer4.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(strStringResource, strStringResource2, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1067465416, true, new AnonymousClass8(local2, backend, r, vm, nav, busy$delegate, renaming$delegate2), $composer4, 54), $composer4, 3072, 4);
            String it2 = DestinationDetailContent$lambda$3(error$delegate);
            $composer4.startReplaceGroup(-1036878675);
            ComposerKt.sourceInformation($composer4, "*203@8041L11,204@8094L10,201@7985L218");
            if (it2 == null) {
                $composer2 = $composer4;
                i = 2;
            } else {
                i = 2;
                $composer2 = $composer4;
                TextKt.Text--4IGK_g(it2, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(32), Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 0, 65528);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(-1036869946);
            ComposerKt.sourceInformation($composer2, "210@8270L50");
            String strStringResource3 = r11 != 0 ? null : StringResources_androidKt.stringResource(R.string.backup_dest_remove_footer, $composer2, (int) r20);
            $composer2.endReplaceGroup();
            Composer $composer5 = $composer2;
            int i2 = i;
            SettingsComponentsKt.SettingsSection((String) null, strStringResource3, (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1950431423, true, new AnonymousClass10(r11, testResult$delegate, vm, r, testing$delegate, busy$delegate, confirmRemove$delegate2), $composer5, 54), $composer5, 3072, 5);
            $composer5.startReplaceGroup(-1036805672);
            ComposerKt.sourceInformation($composer5, "257@10250L35,259@10338L20,278@11149L345,287@11524L169,261@10460L659,258@10294L1410");
            if (DestinationDetailContent$lambda$17(renaming$delegate2)) {
                $composer5.startReplaceGroup(-1036805950);
                ComposerKt.sourceInformation($composer5, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                Object it$iv9 = $composer5.rememberedValue();
                if (it$iv9 == Composer.Companion.getEmpty()) {
                    Object value$iv9 = SnapshotStateKt.mutableStateOf$default(r.getName(), (SnapshotMutationPolicy) null, i2, (Object) null);
                    $composer5.updateRememberedValue(value$iv9);
                    it$iv9 = value$iv9;
                }
                MutableState draft$delegate = (MutableState) it$iv9;
                $composer5.endReplaceGroup();
                $composer5.startReplaceGroup(-1036803149);
                ComposerKt.sourceInformation($composer5, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                Object it$iv10 = $composer5.rememberedValue();
                if (it$iv10 == Composer.Companion.getEmpty()) {
                    renaming$delegate = renaming$delegate2;
                    Object value$iv10 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$33$lambda$32(renaming$delegate);
                        }
                    };
                    $composer5.updateRememberedValue(value$iv10);
                    it$iv10 = value$iv10;
                } else {
                    renaming$delegate = renaming$delegate2;
                }
                $composer5.endReplaceGroup();
                z = true;
                local = local2;
                $composer3 = $composer5;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv10, ComposableLambdaKt.rememberComposableLambda(1702102128, true, new AnonymousClass12(vm, r, nav, renaming$delegate, draft$delegate), $composer5, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1454133934, true, new AnonymousClass13(renaming$delegate), $composer5, 54), (Function2) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m96getLambda3$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(-1065302005, true, new AnonymousClass14(local, draft$delegate), $composer5, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1772598, 0, 16276);
            } else {
                $composer3 = $composer5;
                local = local2;
                z = true;
            }
            $composer3.endReplaceGroup();
            if (DestinationDetailContent$lambda$20(confirmRemove$delegate2)) {
                Function2<Composer, Integer, Unit> function2M98getLambda5$app_githubDebug = local ? null : ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m98getLambda5$app_githubDebug();
                $composer3.startReplaceGroup(-1036756712);
                ComposerKt.sourceInformation($composer3, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                Composer $this$cache$iv = $composer3;
                Object it$iv11 = $this$cache$iv.rememberedValue();
                if (it$iv11 == Composer.Companion.getEmpty()) {
                    confirmRemove$delegate = confirmRemove$delegate2;
                    Object value$iv11 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return BackupDestinationDetailKt.DestinationDetailContent$lambda$35$lambda$34(confirmRemove$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv11);
                    it$iv11 = value$iv11;
                } else {
                    confirmRemove$delegate = confirmRemove$delegate2;
                }
                $composer3.endReplaceGroup();
                destinationDetailNav = nav;
                boolean z2 = z;
                rcloneDestinationsViewModel = vm;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv11, ComposableLambdaKt.rememberComposableLambda(1874516209, z2, new AnonymousClass16(rcloneDestinationsViewModel, r, destinationDetailNav, confirmRemove$delegate), $composer3, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1626548015, z2, new AnonymousClass17(confirmRemove$delegate), $composer3, 54), (Function2) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m101getLambda8$app_githubDebug(), function2M98getLambda5$app_githubDebug, (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 199734, 0, 16276);
            } else {
                rcloneDestinationsViewModel = vm;
                destinationDetailNav = nav;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup5 = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup5 != null) {
            scopeUpdateScopeEndRestartGroup5.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda8
                public final Object invoke(Object obj, Object obj2) {
                    return BackupDestinationDetailKt.DestinationDetailContent$lambda$36(rcloneDestinationsViewModel, destinationDetailNav, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<RcloneRemoteStore.Remote> DestinationDetailContent$lambda$0(State<? extends List<RcloneRemoteStore.Remote>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final RcloneDestinationsViewModel.BrowseState DestinationDetailContent$lambda$1(State<RcloneDestinationsViewModel.BrowseState> state) {
        Object thisObj$iv = state.getValue();
        return (RcloneDestinationsViewModel.BrowseState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DestinationDetailContent$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String DestinationDetailContent$lambda$3(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$9$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$12$lambda$11(DestinationDetailNav $nav) {
        $nav.setEditingConnection(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$14$lambda$13(DestinationDetailNav $nav, RcloneDestinationsViewModel $vm) {
        $nav.back($vm);
        return Unit.INSTANCE;
    }

    private static final boolean DestinationDetailContent$lambda$17(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DestinationDetailContent$lambda$18(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean DestinationDetailContent$lambda$20(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DestinationDetailContent$lambda$21(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean DestinationDetailContent$lambda$23(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DestinationDetailContent$lambda$24(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<Boolean, String> DestinationDetailContent$lambda$26(MutableState<Pair<Boolean, String>> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (Pair) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DestinationDetailContent$lambda$27(MutableState<Pair<Boolean, String>> mutableState, Pair<Boolean, String> pair) {
        mutableState.setValue(pair);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$8, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass8 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ RcloneBackendCatalog.Backend $backend;
        final /* synthetic */ State<Boolean> $busy$delegate;
        final /* synthetic */ boolean $local;
        final /* synthetic */ DestinationDetailNav $nav;
        final /* synthetic */ RcloneRemoteStore.Remote $r;
        final /* synthetic */ MutableState<Boolean> $renaming$delegate;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        AnonymousClass8(boolean z, RcloneBackendCatalog.Backend backend, RcloneRemoteStore.Remote remote, RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav, State<Boolean> state, MutableState<Boolean> mutableState) {
            this.$local = z;
            this.$backend = backend;
            this.$r = remote;
            this.$vm = rcloneDestinationsViewModel;
            this.$nav = destinationDetailNav;
            this.$busy$delegate = state;
            this.$renaming$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            String upperCase;
            Function0 function0;
            String str;
            Function0 function1;
            String str2;
            Collection destination$iv$iv;
            Iterable fields;
            int i;
            Function0 function2;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C133@5006L41,132@4968L276,140@5291L41,139@5253L183,189@7588L52,190@7685L11,188@7551L391:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1067465416, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:132)");
            }
            String strStringResource = StringResources_androidKt.stringResource(R.string.backup_dest_type, $composer, 0);
            $composer.startReplaceGroup(512703778);
            ComposerKt.sourceInformation($composer, "135@5101L54");
            if (this.$local) {
                upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_kind_local_folder, $composer, 0);
            } else {
                RcloneBackendCatalog.Backend backend = this.$backend;
                if (backend == null || (upperCase = backend.getTitle()) == null) {
                    upperCase = this.$r.getBackend().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                }
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsValueRow-bogVsAg(strStringResource, upperCase, (String) null, (ImageVector) null, 0L, 0L, (Function0) null, false, $composer, 0, 252);
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_dest_name, $composer, 0);
            String name = this.$r.getName();
            $composer.startReplaceGroup(512713735);
            ComposerKt.sourceInformation($composer, "142@5405L19");
            if (BackupDestinationDetailKt.DestinationDetailContent$lambda$2(this.$busy$delegate)) {
                function0 = null;
            } else {
                $composer.startReplaceGroup(512714385);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$renaming$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$8$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return BackupDestinationDetailKt.AnonymousClass8.invoke$lambda$1$lambda$0(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                function0 = (Function0) it$iv;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsValueRow-bogVsAg(strStringResource2, name, (String) null, (ImageVector) null, 0L, 0L, function0, false, $composer, 0, 188);
            if (this.$local) {
                $composer.startReplaceGroup(-1285667540);
                ComposerKt.sourceInformation($composer, "146@5512L50,145@5470L160");
                SettingsComponentsKt.SettingsValueRow-bogVsAg(StringResources_androidKt.stringResource(R.string.backup_dest_backup_folder, $composer, 0), "/" + StringsKt.trimStart(this.$r.getPath(), new char[]{'/'}), (String) null, (ImageVector) null, 0L, 0L, (Function0) null, false, $composer, 0, 252);
                $composer.endReplaceGroup();
                $composer = $composer;
                str2 = "CC(remember):BackupDestinationDetail.kt#9igjgp";
            } else {
                $composer.startReplaceGroup(-1285443906);
                ComposerKt.sourceInformation($composer, "151@5697L50,154@5892L611,150@5660L858");
                String strStringResource3 = StringResources_androidKt.stringResource(R.string.backup_dest_backup_folder, $composer, 0);
                $composer.startReplaceGroup(512726257);
                ComposerKt.sourceInformation($composer, "152@5796L29");
                if (BackupDestinationDetailKt.DestinationDetailContent$lambda$2(this.$busy$delegate)) {
                    str = "CC(remember):BackupDestinationDetail.kt#9igjgp";
                    function1 = null;
                } else {
                    $composer.startReplaceGroup(512726907);
                    str = "CC(remember):BackupDestinationDetail.kt#9igjgp";
                    ComposerKt.sourceInformation($composer, str);
                    boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$r);
                    final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                    final RcloneRemoteStore.Remote remote = this.$r;
                    Object it$iv2 = $composer.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.Companion.getEmpty()) {
                        Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$8$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return BackupDestinationDetailKt.AnonymousClass8.invoke$lambda$3$lambda$2(rcloneDestinationsViewModel, remote);
                            }
                        };
                        $composer.updateRememberedValue(value$iv2);
                        it$iv2 = value$iv2;
                    }
                    $composer.endReplaceGroup();
                    function1 = (Function0) it$iv2;
                }
                $composer.endReplaceGroup();
                boolean z = !BackupDestinationDetailKt.DestinationDetailContent$lambda$2(this.$busy$delegate);
                final RcloneRemoteStore.Remote remote2 = this.$r;
                final State<Boolean> state = this.$busy$delegate;
                str2 = str;
                SettingsComponentsKt.SettingsRow-GQfvpZY(strStringResource3, (String) null, (ImageVector) null, 0L, function1, z, false, 0L, ComposableLambdaKt.rememberComposableLambda(26245536, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt.DestinationDetailContent.8.3
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C:BackupDestinationDetail.kt#dyv0on");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(26245536, $changed2, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous>.<anonymous> (BackupDestinationDetail.kt:155)");
                            }
                            if (BackupDestinationDetailKt.DestinationDetailContent$lambda$2(state)) {
                                $composer2.startReplaceGroup(766250631);
                                ComposerKt.sourceInformation($composer2, "156@5950L78");
                                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, Dp.constructor-impl(2), 0L, 0, $composer2, 390, 26);
                                $composer2.endReplaceGroup();
                            } else {
                                $composer2.startReplaceGroup(766390968);
                                ComposerKt.sourceInformation($composer2, "160@6195L10,161@6268L11,158@6082L381");
                                TextKt.Text--4IGK_g("/" + StringsKt.trimStart(remote2.getPath(), new char[]{'/'}), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getStartEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 3120, 55290);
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
                }, $composer, 54), 0.0f, (Function0) null, $composer, 100663296, 0, 1742);
                RcloneBackendCatalog.Backend backend2 = this.$backend;
                if (backend2 == null || (fields = backend2.getFields()) == null) {
                    destination$iv$iv = null;
                } else {
                    Iterable $this$filter$iv = fields;
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        RcloneBackendCatalog.Field it = (RcloneBackendCatalog.Field) element$iv$iv;
                        if (!it.isSecret()) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    destination$iv$iv = (List) destination$iv$iv2;
                }
                if (destination$iv$iv != null) {
                    Collection $this$forEach$iv = destination$iv$iv;
                    RcloneRemoteStore.Remote remote3 = this.$r;
                    for (Object element$iv : $this$forEach$iv) {
                        RcloneBackendCatalog.Field f = (RcloneBackendCatalog.Field) element$iv;
                        String v = (String) remote3.getParams().get(f.getKey());
                        $composer.startReplaceGroup(512761378);
                        ComposerKt.sourceInformation($composer, "173@6896L44");
                        String str3 = v;
                        if (!(str3 == null || str3.length() == 0)) {
                            SettingsComponentsKt.SettingsValueRow-bogVsAg(f.getLabel(), v, (String) null, (ImageVector) null, 0L, 0L, (Function0) null, false, $composer, 0, 252);
                        }
                        $composer.endReplaceGroup();
                        remote3 = remote3;
                    }
                    Unit unit = Unit.INSTANCE;
                }
                $composer.endReplaceGroup();
            }
            $composer.startReplaceGroup(512764864);
            ComposerKt.sourceInformation($composer, "178@7050L42,177@7008L277");
            if (this.$r.getCreatedAt() > 0) {
                i = 0;
                String strStringResource4 = StringResources_androidKt.stringResource(R.string.backup_dest_added, $composer, 0);
                String str4 = DateFormat.getDateTimeInstance(2, 3).format(new Date(this.$r.getCreatedAt()));
                Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                SettingsComponentsKt.SettingsValueRow-bogVsAg(strStringResource4, str4, (String) null, (ImageVector) null, 0L, 0L, (Function0) null, !this.$local, $composer, 0, 124);
            } else {
                i = 0;
            }
            $composer.endReplaceGroup();
            if (!this.$local) {
                String strStringResource5 = StringResources_androidKt.stringResource(R.string.backup_dest_edit_connection, $composer, i);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer.startReplaceGroup(512788988);
                ComposerKt.sourceInformation($composer, "191@7753L136");
                if (BackupDestinationDetailKt.DestinationDetailContent$lambda$2(this.$busy$delegate)) {
                    function2 = null;
                } else {
                    $composer.startReplaceGroup(512789638);
                    ComposerKt.sourceInformation($composer, str2);
                    boolean invalid$iv2 = $composer.changedInstance(this.$vm) | $composer.changed(this.$nav);
                    final RcloneDestinationsViewModel rcloneDestinationsViewModel2 = this.$vm;
                    final DestinationDetailNav destinationDetailNav = this.$nav;
                    Object it$iv3 = $composer.rememberedValue();
                    if (invalid$iv2 || it$iv3 == Composer.Companion.getEmpty()) {
                        Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$8$$ExternalSyntheticLambda2
                            public final Object invoke() {
                                return BackupDestinationDetailKt.AnonymousClass8.invoke$lambda$7$lambda$6(rcloneDestinationsViewModel2, destinationDetailNav);
                            }
                        };
                        $composer.updateRememberedValue(value$iv3);
                        it$iv3 = value$iv3;
                    }
                    $composer.endReplaceGroup();
                    function2 = (Function0) it$iv3;
                }
                $composer.endReplaceGroup();
                SettingsComponentsKt.SettingsRow-GQfvpZY(strStringResource5, (String) null, (ImageVector) null, 0L, function2, false, false, j, (Function2) null, 0.0f, (Function0) null, $composer, 1572864, 0, 1838);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $renaming$delegate) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$18($renaming$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(RcloneDestinationsViewModel $vm, RcloneRemoteStore.Remote $r) {
            $vm.browseExisting($r.getName());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(RcloneDestinationsViewModel $vm, DestinationDetailNav $nav) {
            $vm.clearError();
            $vm.clearCertificateRejection();
            $nav.setEditingConnection(true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$10, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass10 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ State<Boolean> $busy$delegate;
        final /* synthetic */ MutableState<Boolean> $confirmRemove$delegate;
        final /* synthetic */ boolean $local;
        final /* synthetic */ RcloneRemoteStore.Remote $r;
        final /* synthetic */ MutableState<Pair<Boolean, String>> $testResult$delegate;
        final /* synthetic */ MutableState<Boolean> $testing$delegate;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        AnonymousClass10(boolean z, MutableState<Pair<Boolean, String>> mutableState, RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, MutableState<Boolean> mutableState2, State<Boolean> state, MutableState<Boolean> mutableState3) {
            this.$local = z;
            this.$testResult$delegate = mutableState;
            this.$vm = rcloneDestinationsViewModel;
            this.$r = remote;
            this.$testing$delegate = mutableState2;
            this.$busy$delegate = state;
            this.$confirmRemove$delegate = mutableState3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
            String str;
            Function0 function0;
            Function0 function1;
            Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
            ComposerKt.sourceInformation($composer, "C248@9941L55,249@10037L11,247@9908L293:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1950431423, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:212)");
            }
            $composer.startReplaceGroup(512809783);
            ComposerKt.sourceInformation($composer, "214@8401L52,215@8498L11,225@8896L470,213@8364L1017,*241@9689L11,242@9750L10,239@9606L269");
            if (this.$local) {
                str = "CC(remember):BackupDestinationDetail.kt#9igjgp";
            } else {
                String strStringResource = StringResources_androidKt.stringResource(R.string.backup_dest_test_connection, $composer, 0);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU();
                $composer.startReplaceGroup(512815131);
                ComposerKt.sourceInformation($composer, "216@8569L260");
                if (BackupDestinationDetailKt.DestinationDetailContent$lambda$23(this.$testing$delegate)) {
                    function1 = null;
                } else {
                    $composer.startReplaceGroup(512815874);
                    ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                    boolean invalid$iv = $composer.changed(this.$testResult$delegate) | $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$r);
                    final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                    final RcloneRemoteStore.Remote remote = this.$r;
                    final MutableState<Boolean> mutableState = this.$testing$delegate;
                    final MutableState<Pair<Boolean, String>> mutableState2 = this.$testResult$delegate;
                    Object it$iv = $composer.rememberedValue();
                    if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                        Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$10$$ExternalSyntheticLambda1
                            public final Object invoke() {
                                return BackupDestinationDetailKt.AnonymousClass10.invoke$lambda$2$lambda$1(rcloneDestinationsViewModel, remote, mutableState, mutableState2);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                        it$iv = value$iv;
                    }
                    $composer.endReplaceGroup();
                    function1 = (Function0) it$iv;
                }
                $composer.endReplaceGroup();
                final MutableState<Boolean> mutableState3 = this.$testing$delegate;
                final MutableState<Pair<Boolean, String>> mutableState4 = this.$testResult$delegate;
                str = "CC(remember):BackupDestinationDetail.kt#9igjgp";
                SettingsComponentsKt.SettingsRow-GQfvpZY(strStringResource, (String) null, (ImageVector) null, 0L, function1, false, false, j, ComposableLambdaKt.rememberComposableLambda(-2099137216, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt.DestinationDetailContent.10.2
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:19:0x0081  */
                    public final void invoke(Composer $composer2, int $changed2) {
                        boolean z;
                        ComposerKt.sourceInformation($composer2, "C:BackupDestinationDetail.kt#dyv0on");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2099137216, $changed2, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous>.<anonymous> (BackupDestinationDetail.kt:226)");
                            }
                            if (!BackupDestinationDetailKt.DestinationDetailContent$lambda$23(mutableState3)) {
                                Pair pairDestinationDetailContent$lambda$26 = BackupDestinationDetailKt.DestinationDetailContent$lambda$26(mutableState4);
                                if (pairDestinationDetailContent$lambda$26 != null) {
                                    z = ((Boolean) pairDestinationDetailContent$lambda$26.getFirst()).booleanValue();
                                }
                                if (z) {
                                    $composer2.startReplaceGroup(769396635);
                                    ComposerKt.sourceInformation($composer2, "229@9126L46,230@9224L10,228@9092L234");
                                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_connected, $composer2, 0), (Modifier) null, ColorKt.Color(4281641043L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 384, 0, 65530);
                                    $composer2.endReplaceGroup();
                                } else {
                                    $composer2.startReplaceGroup(769643333);
                                    $composer2.endReplaceGroup();
                                }
                            } else {
                                $composer2.startReplaceGroup(856098859);
                                ComposerKt.sourceInformation($composer2, "227@8960L78");
                                ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), 0L, Dp.constructor-impl(2), 0L, 0, $composer2, 390, 26);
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
                }, $composer, 54), 0.0f, (Function0) null, $composer, 100859904, 0, 1614);
                Pair it = BackupDestinationDetailKt.DestinationDetailContent$lambda$26(this.$testResult$delegate);
                if (it == null || ((Boolean) it.getFirst()).booleanValue()) {
                    it = null;
                }
                if (it != null) {
                    String msg = (String) it.component2();
                    TextKt.Text--4IGK_g(msg == null ? "" : msg, PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
                }
            }
            $composer.endReplaceGroup();
            String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_dest_remove_destination, $composer, 0);
            long j2 = MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU();
            $composer.startReplaceGroup(512863948);
            ComposerKt.sourceInformation($composer, "250@10099L24");
            if (BackupDestinationDetailKt.DestinationDetailContent$lambda$2(this.$busy$delegate)) {
                function0 = null;
            } else {
                $composer.startReplaceGroup(512864598);
                ComposerKt.sourceInformation($composer, str);
                final MutableState<Boolean> mutableState5 = this.$confirmRemove$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$10$$ExternalSyntheticLambda2
                        public final Object invoke() {
                            return BackupDestinationDetailKt.AnonymousClass10.invoke$lambda$6$lambda$5(mutableState5);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                function0 = (Function0) it$iv2;
                $composer.endReplaceGroup();
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsRow-GQfvpZY(strStringResource2, (String) null, (ImageVector) null, 0L, function0, false, false, j2, (Function2) null, 0.0f, (Function0) null, $composer, 1769472, 0, 1806);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(RcloneDestinationsViewModel $vm, RcloneRemoteStore.Remote $r, final MutableState $testing$delegate, final MutableState $testResult$delegate) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$24($testing$delegate, true);
            BackupDestinationDetailKt.DestinationDetailContent$lambda$27($testResult$delegate, null);
            $vm.testConnection($r.getName(), new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$10$$ExternalSyntheticLambda0
                public final Object invoke(Object obj, Object obj2) {
                    return BackupDestinationDetailKt.AnonymousClass10.invoke$lambda$2$lambda$1$lambda$0($testing$delegate, $testResult$delegate, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $testing$delegate, MutableState $testResult$delegate, boolean ok, String msg) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$24($testing$delegate, false);
            BackupDestinationDetailKt.DestinationDetailContent$lambda$27($testResult$delegate, TuplesKt.to(Boolean.valueOf(ok), msg));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(MutableState $confirmRemove$delegate) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$21($confirmRemove$delegate, true);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String DestinationDetailContent$lambda$30(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void DestinationDetailContent$lambda$31(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$33$lambda$32(MutableState $renaming$delegate) {
        DestinationDetailContent$lambda$18($renaming$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$14, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass14 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $draft$delegate;
        final /* synthetic */ boolean $local;

        AnonymousClass14(boolean z, MutableState<String> mutableState) {
            this.$local = z;
            this.$draft$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            ComposerKt.sourceInformation($composer, "C262@10478L627:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1065302005, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:262)");
                }
                boolean z = this.$local;
                final MutableState<String> mutableState = this.$draft$delegate;
                ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier$iv = Modifier.Companion;
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer, 0));
                CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer.createNode(factory$iv$iv$iv);
                } else {
                    factory$iv$iv$iv = factory$iv$iv$iv2;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 770811042, "C272@10922L14,270@10824L263:BackupDestinationDetail.kt#dyv0on");
                $composer.startReplaceGroup(856148581);
                ComposerKt.sourceInformation($composer, "265@10579L48,266@10679L10,264@10545L182,268@10752L29");
                if (!z) {
                    TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_rename_hint, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 0, 0, 65534);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
                }
                $composer.endReplaceGroup();
                String strDestinationDetailContent$lambda$30 = BackupDestinationDetailKt.DestinationDetailContent$lambda$30(mutableState);
                $composer.startReplaceGroup(856161579);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                Object value$iv = $composer.rememberedValue();
                if (value$iv == Composer.Companion.getEmpty()) {
                    value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$14$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return BackupDestinationDetailKt.AnonymousClass14.invoke$lambda$2$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strDestinationDetailContent$lambda$30, (Function1) value$iv, (Modifier) null, false, false, (TextStyle) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m97getLambda4$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 8257468);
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
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $draft$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            BackupDestinationDetailKt.DestinationDetailContent$lambda$31($draft$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$12, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass12 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $draft$delegate;
        final /* synthetic */ DestinationDetailNav $nav;
        final /* synthetic */ RcloneRemoteStore.Remote $r;
        final /* synthetic */ MutableState<Boolean> $renaming$delegate;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        AnonymousClass12(RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, DestinationDetailNav destinationDetailNav, MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
            this.$vm = rcloneDestinationsViewModel;
            this.$r = remote;
            this.$nav = destinationDetailNav;
            this.$renaming$delegate = mutableState;
            this.$draft$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C280@11214L138,279@11167L313:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1702102128, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:279)");
                }
                $composer.startReplaceGroup(512900392);
                ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$r) | $composer.changed(this.$nav);
                final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                final RcloneRemoteStore.Remote remote = this.$r;
                final MutableState<Boolean> mutableState = this.$renaming$delegate;
                final MutableState<String> mutableState2 = this.$draft$delegate;
                final DestinationDetailNav destinationDetailNav = this.$nav;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$12$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return BackupDestinationDetailKt.AnonymousClass12.invoke$lambda$2$lambda$1(rcloneDestinationsViewModel, remote, mutableState, mutableState2, destinationDetailNav);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                Function0 function0 = (Function0) it$iv;
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton(function0, (Modifier) null, StringsKt.trim(BackupDestinationDetailKt.DestinationDetailContent$lambda$30(this.$draft$delegate)).toString().length() > 0, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m94getLambda1$app_githubDebug(), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(RcloneDestinationsViewModel $vm, RcloneRemoteStore.Remote $r, MutableState $renaming$delegate, MutableState $draft$delegate, final DestinationDetailNav $nav) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$18($renaming$delegate, false);
            $vm.rename($r.getName(), BackupDestinationDetailKt.DestinationDetailContent$lambda$30($draft$delegate), new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$12$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return BackupDestinationDetailKt.AnonymousClass12.invoke$lambda$2$lambda$1$lambda$0($nav, (RcloneRemoteStore.Remote) obj);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(DestinationDetailNav $nav, RcloneRemoteStore.Remote it) {
            Intrinsics.checkNotNullParameter(it, "it");
            $nav.renamed(it.getName());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$13, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass13 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $renaming$delegate;

        AnonymousClass13(MutableState<Boolean> mutableState) {
            this.$renaming$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $renaming$delegate) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$18($renaming$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C288@11568L20,288@11542L137:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1454133934, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:288)");
            }
            $composer.startReplaceGroup(512911602);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$renaming$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$13$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupDestinationDetailKt.AnonymousClass13.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m95getLambda2$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DestinationDetailContent$lambda$35$lambda$34(MutableState $confirmRemove$delegate) {
        DestinationDetailContent$lambda$21($confirmRemove$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$16, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass16 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRemove$delegate;
        final /* synthetic */ DestinationDetailNav $nav;
        final /* synthetic */ RcloneRemoteStore.Remote $r;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        AnonymousClass16(RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, DestinationDetailNav destinationDetailNav, MutableState<Boolean> mutableState) {
            this.$vm = rcloneDestinationsViewModel;
            this.$r = remote;
            this.$nav = destinationDetailNav;
            this.$confirmRemove$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C303@12217L131,303@12191L367:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1874516209, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:303)");
            }
            $composer.startReplaceGroup(512932481);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$r) | $composer.changed(this.$nav);
            final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
            final RcloneRemoteStore.Remote remote = this.$r;
            final DestinationDetailNav destinationDetailNav = this.$nav;
            final MutableState<Boolean> mutableState = this.$confirmRemove$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$16$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupDestinationDetailKt.AnonymousClass16.invoke$lambda$1$lambda$0(rcloneDestinationsViewModel, remote, destinationDetailNav, mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m99getLambda6$app_githubDebug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RcloneDestinationsViewModel $vm, RcloneRemoteStore.Remote $r, DestinationDetailNav $nav, MutableState $confirmRemove$delegate) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$21($confirmRemove$delegate, false);
            $vm.remove($r.getName());
            $nav.close();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$17, reason: invalid class name */
    /* JADX INFO: compiled from: BackupDestinationDetail.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass17 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $confirmRemove$delegate;

        AnonymousClass17(MutableState<Boolean> mutableState) {
            this.$confirmRemove$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $confirmRemove$delegate) {
            BackupDestinationDetailKt.DestinationDetailContent$lambda$21($confirmRemove$delegate, false);
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C315@12646L25,315@12620L142:BackupDestinationDetail.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1626548015, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailContent.<anonymous> (BackupDestinationDetail.kt:315)");
            }
            $composer.startReplaceGroup(512946103);
            ComposerKt.sourceInformation($composer, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$confirmRemove$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$DestinationDetailContent$17$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return BackupDestinationDetailKt.AnonymousClass17.invoke$lambda$1$lambda$0(mutableState);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m100getLambda7$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0436  */
    /* JADX WARN: Code duplicated, block: B:122:0x0448  */
    /* JADX WARN: Code duplicated, block: B:127:0x0462  */
    /* JADX WARN: Code duplicated, block: B:129:0x0498  */
    /* JADX WARN: Code duplicated, block: B:130:0x049b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0518  */
    /* JADX WARN: Code duplicated, block: B:155:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:158:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:159:0x0606  */
    /* JADX WARN: Code duplicated, block: B:162:0x0615  */
    /* JADX WARN: Code duplicated, block: B:163:0x0618  */
    /* JADX WARN: Code duplicated, block: B:166:0x0631  */
    /* JADX WARN: Code duplicated, block: B:181:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:183:0x06db  */
    /* JADX WARN: Code duplicated, block: B:187:0x06e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x075a  */
    /* JADX WARN: Code duplicated, block: B:193:0x075c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0787  */
    /* JADX WARN: Code duplicated, block: B:204:0x0849  */
    /* JADX WARN: Code duplicated, block: B:207:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:217:0x044b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v15 */
    private static final void ConnectionEditor(final RcloneDestinationsViewModel rcloneDestinationsViewModel, final RcloneRemoteStore.Remote remote, final Function0<Unit> function0, final Function0<Unit> function1, Composer composer, final int i) {
        Object next;
        MeasurePolicy measurePolicy;
        CompositionLocalMap compositionLocalMap;
        int i2;
        Composer composer2;
        List fields;
        ArrayList arrayList;
        ArrayList<RcloneBackendCatalog.Field> arrayList2;
        int i3;
        boolean zChanged;
        Object objRememberedValue;
        boolean z;
        boolean z2;
        boolean z3;
        Object objRememberedValue2;
        ?? r15;
        String strConnectionEditor$lambda$38;
        boolean zChanged2;
        Object objRememberedValue3;
        boolean z4;
        String label;
        int i4;
        boolean zChanged3;
        Object objRememberedValue4;
        String str;
        String str2;
        boolean zChanged4;
        Object objRememberedValue5;
        Composer composerStartRestartGroup = composer.startRestartGroup(-831397427);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ConnectionEditor)P(3,2,1)339@13398L16,340@13441L16,341@13512L16,345@13685L202,350@13906L44,351@13972L47,352@14048L65,354@14119L4080:BackupDestinationDetail.kt#dyv0on");
        int i5 = i;
        if ((i & 6) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(rcloneDestinationsViewModel) ? 4 : 2;
        }
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(remote) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        int i6 = i5;
        if ((i6 & 1171) == 1170 && composerStartRestartGroup.getSkipping()) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-831397427, i6, -1, "com.openminis.app.ui.settings.backup.ConnectionEditor (BackupDestinationDetail.kt:338)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(rcloneDestinationsViewModel.getBusy(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(rcloneDestinationsViewModel.getError(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            State stateCollectAsState3 = SnapshotStateKt.collectAsState(rcloneDestinationsViewModel.getCertificateRejected(), (CoroutineContext) null, composerStartRestartGroup, 0, 1);
            RcloneBackendCatalog.Backend backend = RcloneBackendCatalog.INSTANCE.backend(remote.getBackend());
            if (backend == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj, Object obj2) {
                            return BackupDestinationDetailKt.ConnectionEditor$lambda$40(rcloneDestinationsViewModel, remote, function0, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Iterator it = backend.getFields().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((RcloneBackendCatalog.Field) next).isSecret());
            RcloneBackendCatalog.Field field = (RcloneBackendCatalog.Field) next;
            String name = remote.getName();
            composerStartRestartGroup.startReplaceGroup(1417623546);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(name);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue6 == Composer.Companion.getEmpty()) {
                int i7 = 0;
                SnapshotStateMap snapshotStateMapMutableStateMapOf = SnapshotStateKt.mutableStateMapOf();
                List fields2 = backend.getFields();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : fields2) {
                    if (!((RcloneBackendCatalog.Field) obj).isSecret()) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList<RcloneBackendCatalog.Field> arrayList4 = arrayList3;
                for (RcloneBackendCatalog.Field field2 : arrayList4) {
                    boolean z5 = zChanged5;
                    String key = field2.getKey();
                    int i8 = i7;
                    ArrayList arrayList5 = arrayList4;
                    String str3 = (String) remote.getParams().get(field2.getKey());
                    if (str3 == null) {
                        str3 = "";
                    }
                    snapshotStateMapMutableStateMapOf.put(key, str3);
                    zChanged5 = z5;
                    i7 = i8;
                    arrayList4 = arrayList5;
                }
                composerStartRestartGroup.updateRememberedValue(snapshotStateMapMutableStateMapOf);
                objRememberedValue6 = snapshotStateMapMutableStateMapOf;
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objRememberedValue6;
            composerStartRestartGroup.endReplaceGroup();
            String name2 = remote.getName();
            composerStartRestartGroup.startReplaceGroup(1417630460);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(name2);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue7 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue7 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState = (MutableState) objRememberedValue7;
            composerStartRestartGroup.endReplaceGroup();
            String name3 = remote.getName();
            composerStartRestartGroup.startReplaceGroup(1417632575);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean zChanged7 = composerStartRestartGroup.changed(name3);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue8 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue8 = mutableStateMutableStateOf$default2;
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue8;
            composerStartRestartGroup.endReplaceGroup();
            String name4 = remote.getName();
            composerStartRestartGroup.startReplaceGroup(1417635025);
            ComposerKt.sourceInformation(composerStartRestartGroup, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean zChanged8 = composerStartRestartGroup.changed(name4);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue9 == Composer.Companion.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(remote.getAllowInsecureTLS()), (SnapshotMutationPolicy) null, 2, (Object) null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue9 = mutableStateMutableStateOf$default3;
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue9;
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifier = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            Function0 constructor = ComposeUiNode.Companion.getConstructor();
            int i9 = ((((6 << 3) & 112) << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composer3 = Updater.constructor-impl(composerStartRestartGroup);
            Updater.set-impl(composer3, measurePolicyColumnMeasurePolicy, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl(composer3, currentCompositionLocalMap, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 setCompositeKeyHash = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if (composer3.getInserting()) {
                measurePolicy = measurePolicyColumnMeasurePolicy;
                compositionLocalMap = currentCompositionLocalMap;
            } else {
                measurePolicy = measurePolicyColumnMeasurePolicy;
                compositionLocalMap = currentCompositionLocalMap;
                if (!Intrinsics.areEqual(composer3.rememberedValue(), Integer.valueOf(iHashCode))) {
                }
                Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
                i2 = (i9 >> 6) & 14;
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i10 = ((6 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart(composer2, -428007052, "C*356@14179L54,357@14281L10,358@14338L11,355@14161L216,417@16678L30,419@16752L539,434@17380L333,418@16717L996,444@17722L213:BackupDestinationDetail.kt#dyv0on");
                String upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_connection_header, composer2, 0).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                TextKt.Text--4IGK_g(upperCase, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
                composer2.startReplaceGroup(-1953464638);
                ComposerKt.sourceInformation(composer2, "*361@14452L29,365@14620L22,362@14494L196");
                fields = backend.getFields();
                arrayList = new ArrayList();
                for (Object obj2 : fields) {
                    List list = fields;
                    if (!((RcloneBackendCatalog.Field) obj2).isSecret()) {
                        arrayList.add(obj2);
                    }
                    fields = list;
                }
                arrayList2 = arrayList;
                i3 = 0;
                for (final RcloneBackendCatalog.Field field3 : arrayList2) {
                    ArrayList arrayList6 = arrayList2;
                    int i11 = i3;
                    int i12 = i2;
                    Composer composer4 = composer2;
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                    str = (String) snapshotStateMap.get(field3.getKey());
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    composer2.startReplaceGroup(-2146469468);
                    ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                    zChanged4 = composer2.changed(snapshotStateMap) | composer2.changed(field3);
                    objRememberedValue5 = composer2.rememberedValue();
                    if (!zChanged4 || objRememberedValue5 == Composer.Companion.getEmpty()) {
                        Function1 function2 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda9
                            public final Object invoke(Object obj3) {
                                return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$58$lambda$57$lambda$56(snapshotStateMap, field3, (String) obj3);
                            }
                        };
                        composer2.updateRememberedValue(function2);
                        objRememberedValue5 = function2;
                    }
                    composer2.endReplaceGroup();
                    RcloneDestinationsScreenKt.ServerFieldInput(field3, str2, (Function1) objRememberedValue5, !ConnectionEditor$lambda$37(stateCollectAsState), null, null, composer2, 0, 48);
                    arrayList2 = arrayList6;
                    i3 = i11;
                    i2 = i12;
                    composer2 = composer4;
                }
                Composer composer5 = composer2;
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1953454286);
                ComposerKt.sourceInformation(composer2, "371@14749L30,*373@14814L52,374@14918L10,375@14979L11,372@14792L230,377@15035L29,381@15196L15,388@15502L175,378@15077L615,397@15949L48,399@16078L18,396@15902L291");
                if (field != null) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), composer2, 6);
                    String upperCase2 = StringResources_androidKt.stringResource(R.string.backup_dest_password_header, composer2, 0).toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    TextKt.Text--4IGK_g(upperCase2, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                    String strConnectionEditor$lambda$47 = ConnectionEditor$lambda$47(mutableState);
                    composer2.startReplaceGroup(-1953440226);
                    ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                    zChanged2 = composer2.changed(mutableState);
                    objRememberedValue3 = composer2.rememberedValue();
                    if (!zChanged2 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                        Function1 function3 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda10
                            public final Object invoke(Object obj3) {
                                return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$60$lambda$59(mutableState, (String) obj3);
                            }
                        };
                        composer2.updateRememberedValue(function3);
                        objRememberedValue3 = function3;
                    }
                    Function1 function4 = (Function1) objRememberedValue3;
                    composer2.endReplaceGroup();
                    if (!ConnectionEditor$lambda$37(stateCollectAsState) || ConnectionEditor$lambda$50(mutableState2)) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    composer2.startReplaceGroup(-1953437242);
                    ComposerKt.sourceInformation(composer2, "384@15337L49");
                    if (Intrinsics.areEqual(field.getKey(), "pass")) {
                        label = StringResources_androidKt.stringResource(R.string.backup_dest_new_password, composer2, 0);
                    } else {
                        label = field.getLabel();
                    }
                    composer2.endReplaceGroup();
                    if (ConnectionEditor$lambda$50(mutableState2)) {
                        i4 = R.string.backup_dest_password_will_clear;
                    } else {
                        i4 = R.string.backup_dest_password_keep_hint;
                    }
                    RcloneDestinationsScreenKt.ServerFieldInput(field, strConnectionEditor$lambda$47, function4, z4, label, StringResources_androidKt.stringResource(i4, composer2, 0), composer2, 0, 0);
                    if (field.isOptional()) {
                        String strStringResource = StringResources_androidKt.stringResource(R.string.backup_dest_no_password, composer2, 0);
                        boolean zConnectionEditor$lambda$50 = ConnectionEditor$lambda$50(mutableState2);
                        composer2.startReplaceGroup(-1953411999);
                        ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                        zChanged3 = composer2.changed(mutableState2);
                        objRememberedValue4 = composer2.rememberedValue();
                        if (!zChanged3 || objRememberedValue4 == Composer.Companion.getEmpty()) {
                            Function1 function5 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda11
                                public final Object invoke(Object obj3) {
                                    return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$62$lambda$61(mutableState2, ((Boolean) obj3).booleanValue());
                                }
                            };
                            composer2.updateRememberedValue(function5);
                            objRememberedValue4 = function5;
                        }
                        composer2.endReplaceGroup();
                        SettingsComponentsKt.SettingsSwitchRow-1YH7lEI(strStringResource, (String) null, zConnectionEditor$lambda$50, (Function1) objRememberedValue4, (ImageVector) null, 0L, !ConnectionEditor$lambda$37(stateCollectAsState), false, composer2, 12582912, 50);
                    }
                }
                composer2.endReplaceGroup();
                composer2.startReplaceGroup(-1953402127);
                ComposerKt.sourceInformation(composer2, "409@16444L29,412@16585L25,410@16486L172");
                if (!ConnectionEditor$lambda$39(stateCollectAsState3) || remote.getAllowInsecureTLS()) {
                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                    boolean zConnectionEditor$lambda$53 = ConnectionEditor$lambda$53(mutableState3);
                    composer2.startReplaceGroup(-1953395768);
                    ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                    zChanged = composer2.changed(mutableState3);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                        Function1 function6 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda12
                            public final Object invoke(Object obj3) {
                                return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$64$lambda$63(mutableState3, ((Boolean) obj3).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(function6);
                        objRememberedValue = function6;
                    }
                    composer2.endReplaceGroup();
                    z = false;
                    RcloneDestinationsScreenKt.TrustCertificateRow(zConnectionEditor$lambda$53, (Function1) objRememberedValue, !ConnectionEditor$lambda$37(stateCollectAsState), composer2, 0);
                } else {
                    z = false;
                }
                composer2.endReplaceGroup();
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), composer2, 6);
                boolean z6 = !ConnectionEditor$lambda$37(stateCollectAsState);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
                composer2.startReplaceGroup(-1953389910);
                ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(rcloneDestinationsViewModel) | composerStartRestartGroup.changedInstance(remote) | composerStartRestartGroup.changed(snapshotStateMap) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                z3 = zChangedInstance | z2;
                objRememberedValue2 = composer2.rememberedValue();
                if (!z3 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                    r15 = 1;
                    objRememberedValue2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda13
                        public final Object invoke() {
                            return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$67$lambda$66(rcloneDestinationsViewModel, remote, snapshotStateMap, mutableState2, mutableState, mutableState3, function0);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                } else {
                    r15 = 1;
                }
                r3.endReplaceGroup();
                MinisButtonKt.MinisButton((Function0) objRememberedValue2, modifierFillMaxWidth$default, z6, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1196181419, (boolean) r15, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$ConnectionEditor$1$7
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                        invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope $this$MinisButton, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                        ComposerKt.sourceInformation($composer, "C:BackupDestinationDetail.kt#dyv0on");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                            $composer.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1196181419, $changed, -1, "com.openminis.app.ui.settings.backup.ConnectionEditor.<anonymous>.<anonymous> (BackupDestinationDetail.kt:435)");
                        }
                        if (BackupDestinationDetailKt.ConnectionEditor$lambda$37(stateCollectAsState)) {
                            $composer.startReplaceGroup(-2113276386);
                            ComposerKt.sourceInformation($composer, "438@17564L11,436@17422L182");
                            ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), Dp.constructor-impl(2), 0L, 0, $composer, 390, 24);
                            $composer.endReplaceGroup();
                        } else {
                            $composer.startReplaceGroup(-2113062331);
                            ComposerKt.sourceInformation($composer, "441@17647L41,441@17642L47");
                            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                            $composer.endReplaceGroup();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), composer2, 805306416, 504);
                MinisButtonKt.MinisOutlinedButton(function1, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, (int) r15, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), (ConnectionEditor$lambda$37(stateCollectAsState) ? 1 : 0) ^ r15, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m102getLambda9$app_githubDebug(), composer2, ((i6 >> 9) & 14) | 805306416, 504);
                strConnectionEditor$lambda$38 = ConnectionEditor$lambda$38(stateCollectAsState2);
                composer2.startReplaceGroup(-1953351808);
                ComposerKt.sourceInformation(composer2, "*453@18034L11,454@18091L10,451@17970L213");
                if (strConnectionEditor$lambda$38 != null) {
                    TextKt.Text--4IGK_g(strConnectionEditor$lambda$38, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 48, 0, 65528);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            composer3.updateRememberedValue(Integer.valueOf(iHashCode));
            composer3.apply(Integer.valueOf(iHashCode), setCompositeKeyHash);
            Updater.set-impl(composer3, modifierMaterializeModifier, ComposeUiNode.Companion.getSetModifier());
            i2 = (i9 >> 6) & 14;
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i13 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart(composer2, -428007052, "C*356@14179L54,357@14281L10,358@14338L11,355@14161L216,417@16678L30,419@16752L539,434@17380L333,418@16717L996,444@17722L213:BackupDestinationDetail.kt#dyv0on");
            String upperCase3 = StringResources_androidKt.stringResource(R.string.backup_dest_connection_header, composer2, 0).toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            TextKt.Text--4IGK_g(upperCase3, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
            composer2.startReplaceGroup(-1953464638);
            ComposerKt.sourceInformation(composer2, "*361@14452L29,365@14620L22,362@14494L196");
            fields = backend.getFields();
            arrayList = new ArrayList();
            while (r20.hasNext()) {
                List list2 = fields;
                if (!((RcloneBackendCatalog.Field) obj2).isSecret()) {
                    arrayList.add(obj2);
                }
                fields = list2;
            }
            arrayList2 = arrayList;
            i3 = 0;
            while (r17.hasNext()) {
                ArrayList arrayList7 = arrayList2;
                int i14 = i3;
                int i15 = i2;
                Composer composer6 = composer2;
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                str = (String) snapshotStateMap.get(field3.getKey());
                if (str == null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                composer2.startReplaceGroup(-2146469468);
                ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                zChanged4 = composer2.changed(snapshotStateMap) | composer2.changed(field3);
                objRememberedValue5 = composer2.rememberedValue();
                if (!zChanged4) {
                }
                Function1 function7 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda9
                    public final Object invoke(Object obj3) {
                        return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$58$lambda$57$lambda$56(snapshotStateMap, field3, (String) obj3);
                    }
                };
                composer2.updateRememberedValue(function7);
                objRememberedValue5 = function7;
                composer2.endReplaceGroup();
                RcloneDestinationsScreenKt.ServerFieldInput(field3, str2, (Function1) objRememberedValue5, !ConnectionEditor$lambda$37(stateCollectAsState), null, null, composer2, 0, 48);
                arrayList2 = arrayList7;
                i3 = i14;
                i2 = i15;
                composer2 = composer6;
            }
            Composer composer7 = composer2;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1953454286);
            ComposerKt.sourceInformation(composer2, "371@14749L30,*373@14814L52,374@14918L10,375@14979L11,372@14792L230,377@15035L29,381@15196L15,388@15502L175,378@15077L615,397@15949L48,399@16078L18,396@15902L291");
            if (field != null) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), composer2, 6);
                String upperCase4 = StringResources_androidKt.stringResource(R.string.backup_dest_password_header, composer2, 0).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                TextKt.Text--4IGK_g(upperCase4, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getLabelSmall(), composer2, 0, 0, 65530);
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                String strConnectionEditor$lambda$48 = ConnectionEditor$lambda$47(mutableState);
                composer2.startReplaceGroup(-1953440226);
                ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                zChanged2 = composer2.changed(mutableState);
                objRememberedValue3 = composer2.rememberedValue();
                if (!zChanged2) {
                }
                Function1 function8 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda10
                    public final Object invoke(Object obj3) {
                        return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$60$lambda$59(mutableState, (String) obj3);
                    }
                };
                composer2.updateRememberedValue(function8);
                objRememberedValue3 = function8;
                Function1 function9 = (Function1) objRememberedValue3;
                composer2.endReplaceGroup();
                if (ConnectionEditor$lambda$37(stateCollectAsState)) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                composer2.startReplaceGroup(-1953437242);
                ComposerKt.sourceInformation(composer2, "384@15337L49");
                if (Intrinsics.areEqual(field.getKey(), "pass")) {
                    label = StringResources_androidKt.stringResource(R.string.backup_dest_new_password, composer2, 0);
                } else {
                    label = field.getLabel();
                }
                composer2.endReplaceGroup();
                if (ConnectionEditor$lambda$50(mutableState2)) {
                    i4 = R.string.backup_dest_password_will_clear;
                } else {
                    i4 = R.string.backup_dest_password_keep_hint;
                }
                RcloneDestinationsScreenKt.ServerFieldInput(field, strConnectionEditor$lambda$48, function9, z4, label, StringResources_androidKt.stringResource(i4, composer2, 0), composer2, 0, 0);
                if (field.isOptional()) {
                    String strStringResource2 = StringResources_androidKt.stringResource(R.string.backup_dest_no_password, composer2, 0);
                    boolean zConnectionEditor$lambda$51 = ConnectionEditor$lambda$50(mutableState2);
                    composer2.startReplaceGroup(-1953411999);
                    ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                    zChanged3 = composer2.changed(mutableState2);
                    objRememberedValue4 = composer2.rememberedValue();
                    if (!zChanged3) {
                    }
                    Function1 function10 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda11
                        public final Object invoke(Object obj3) {
                            return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$62$lambda$61(mutableState2, ((Boolean) obj3).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(function10);
                    objRememberedValue4 = function10;
                    composer2.endReplaceGroup();
                    SettingsComponentsKt.SettingsSwitchRow-1YH7lEI(strStringResource2, (String) null, zConnectionEditor$lambda$51, (Function1) objRememberedValue4, (ImageVector) null, 0L, !ConnectionEditor$lambda$37(stateCollectAsState), false, composer2, 12582912, 50);
                }
            }
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(-1953402127);
            ComposerKt.sourceInformation(composer2, "409@16444L29,412@16585L25,410@16486L172");
            if (ConnectionEditor$lambda$39(stateCollectAsState3)) {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                boolean zConnectionEditor$lambda$54 = ConnectionEditor$lambda$53(mutableState3);
                composer2.startReplaceGroup(-1953395768);
                ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                zChanged = composer2.changed(mutableState3);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                }
                Function1 function11 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj3) {
                        return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$64$lambda$63(mutableState3, ((Boolean) obj3).booleanValue());
                    }
                };
                composer2.updateRememberedValue(function11);
                objRememberedValue = function11;
                composer2.endReplaceGroup();
                z = false;
                RcloneDestinationsScreenKt.TrustCertificateRow(zConnectionEditor$lambda$54, (Function1) objRememberedValue, !ConnectionEditor$lambda$37(stateCollectAsState), composer2, 0);
            } else {
                SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), composer2, 6);
                boolean zConnectionEditor$lambda$55 = ConnectionEditor$lambda$53(mutableState3);
                composer2.startReplaceGroup(-1953395768);
                ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
                zChanged = composer2.changed(mutableState3);
                objRememberedValue = composer2.rememberedValue();
                if (!zChanged) {
                }
                Function1 function12 = new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda12
                    public final Object invoke(Object obj3) {
                        return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$64$lambda$63(mutableState3, ((Boolean) obj3).booleanValue());
                    }
                };
                composer2.updateRememberedValue(function12);
                objRememberedValue = function12;
                composer2.endReplaceGroup();
                z = false;
                RcloneDestinationsScreenKt.TrustCertificateRow(zConnectionEditor$lambda$55, (Function1) objRememberedValue, !ConnectionEditor$lambda$37(stateCollectAsState), composer2, 0);
            }
            composer2.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), composer2, 6);
            boolean z7 = !ConnectionEditor$lambda$37(stateCollectAsState);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            composer2.startReplaceGroup(-1953389910);
            ComposerKt.sourceInformation(composer2, "CC(remember):BackupDestinationDetail.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(rcloneDestinationsViewModel) | composerStartRestartGroup.changedInstance(remote) | composerStartRestartGroup.changed(snapshotStateMap) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState3);
            if ((i6 & 896) == 256) {
                z2 = true;
            } else {
                z2 = z;
            }
            z3 = zChangedInstance2 | z2;
            objRememberedValue2 = composer2.rememberedValue();
            if (z3) {
                r15 = 1;
                objRememberedValue2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$67$lambda$66(rcloneDestinationsViewModel, remote, snapshotStateMap, mutableState2, mutableState, mutableState3, function0);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            } else {
                r15 = 1;
                objRememberedValue2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda13
                    public final Object invoke() {
                        return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$67$lambda$66(rcloneDestinationsViewModel, remote, snapshotStateMap, mutableState2, mutableState, mutableState3, function0);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            r3.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) objRememberedValue2, modifierFillMaxWidth$default2, z7, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableLambdaKt.rememberComposableLambda(-1196181419, (boolean) r15, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$ConnectionEditor$1$7
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                    invoke((RowScope) p1, (Composer) p2, ((Number) p3).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope $this$MinisButton, Composer $composer, int $changed) {
                    Intrinsics.checkNotNullParameter($this$MinisButton, "$this$MinisButton");
                    ComposerKt.sourceInformation($composer, "C:BackupDestinationDetail.kt#dyv0on");
                    if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1196181419, $changed, -1, "com.openminis.app.ui.settings.backup.ConnectionEditor.<anonymous>.<anonymous> (BackupDestinationDetail.kt:435)");
                    }
                    if (BackupDestinationDetailKt.ConnectionEditor$lambda$37(stateCollectAsState)) {
                        $composer.startReplaceGroup(-2113276386);
                        ComposerKt.sourceInformation($composer, "438@17564L11,436@17422L182");
                        ProgressIndicatorKt.CircularProgressIndicator-LxG7B9w(SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(18)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnPrimary-0d7_KjU(), Dp.constructor-impl(2), 0L, 0, $composer, 390, 24);
                        $composer.endReplaceGroup();
                    } else {
                        $composer.startReplaceGroup(-2113062331);
                        ComposerKt.sourceInformation($composer, "441@17647L41,441@17642L47");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_save, $composer, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 0, 0, 131070);
                        $composer.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer2, 54), composer2, 805306416, 504);
            MinisButtonKt.MinisOutlinedButton(function1, PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, (int) r15, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), (ConnectionEditor$lambda$37(stateCollectAsState) ? 1 : 0) ^ r15, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$BackupDestinationDetailKt.INSTANCE.m102getLambda9$app_githubDebug(), composer2, ((i6 >> 9) & 14) | 805306416, 504);
            strConnectionEditor$lambda$38 = ConnectionEditor$lambda$38(stateCollectAsState2);
            composer2.startReplaceGroup(-1953351808);
            ComposerKt.sourceInformation(composer2, "*453@18034L11,454@18091L10,451@17970L213");
            if (strConnectionEditor$lambda$38 != null) {
                TextKt.Text--4IGK_g(strConnectionEditor$lambda$38, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme(composer2, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography(composer2, MaterialTheme.$stable).getBodySmall(), composer2, 48, 0, 65528);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj3, Object obj4) {
                    return BackupDestinationDetailKt.ConnectionEditor$lambda$70(rcloneDestinationsViewModel, remote, function0, function1, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ConnectionEditor$lambda$37(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String ConnectionEditor$lambda$38(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final boolean ConnectionEditor$lambda$39(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String ConnectionEditor$lambda$47(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final boolean ConnectionEditor$lambda$50(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ConnectionEditor$lambda$51(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final boolean ConnectionEditor$lambda$53(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void ConnectionEditor$lambda$54(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$69$lambda$58$lambda$57$lambda$56(SnapshotStateMap $values, RcloneBackendCatalog.Field $f, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) $values).put($f.getKey(), it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$69$lambda$60$lambda$59(MutableState $secret$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $secret$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$69$lambda$62$lambda$61(MutableState $anonymous$delegate, boolean it) {
        ConnectionEditor$lambda$51($anonymous$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$69$lambda$64$lambda$63(MutableState $allowInsecureTLS$delegate, boolean it) {
        ConnectionEditor$lambda$54($allowInsecureTLS$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$69$lambda$67$lambda$66(RcloneDestinationsViewModel $vm, RcloneRemoteStore.Remote $remote, SnapshotStateMap $values, MutableState $anonymous$delegate, MutableState $secret$delegate, MutableState $allowInsecureTLS$delegate, final Function0 $onDone) {
        RcloneRemoteStore.SecretEdit secretEdit;
        String name = $remote.getName();
        Map<String, String> map = $values.toMap();
        if (ConnectionEditor$lambda$50($anonymous$delegate)) {
            secretEdit = (RcloneRemoteStore.SecretEdit) RcloneRemoteStore.SecretEdit.Clear.INSTANCE;
        } else {
            secretEdit = ConnectionEditor$lambda$47($secret$delegate).length() == 0 ? (RcloneRemoteStore.SecretEdit) RcloneRemoteStore.SecretEdit.Keep.INSTANCE : (RcloneRemoteStore.SecretEdit) new RcloneRemoteStore.SecretEdit.Replace(ConnectionEditor$lambda$47($secret$delegate));
        }
        $vm.saveConnection(name, map, secretEdit, ConnectionEditor$lambda$53($allowInsecureTLS$delegate), new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupDestinationDetailKt$$ExternalSyntheticLambda15
            public final Object invoke(Object obj) {
                return BackupDestinationDetailKt.ConnectionEditor$lambda$69$lambda$67$lambda$66$lambda$65($onDone, (RcloneRemoteStore.Remote) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ConnectionEditor$lambda$69$lambda$67$lambda$66$lambda$65(Function0 $onDone, RcloneRemoteStore.Remote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onDone.invoke();
        return Unit.INSTANCE;
    }
}
