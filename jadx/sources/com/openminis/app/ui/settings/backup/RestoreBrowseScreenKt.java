package com.openminis.app.ui.settings.backup;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRightKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.Inventory2Kt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SheetState;
import androidx.compose.material3.SheetValue;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.profileinstaller.ProfileVerifier;
import com.omegabot.ui.OmegaTokens;
import com.openminis.app.R;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.sandbox.offload.ConfigOffloadHandler;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: RestoreBrowseScreen.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a9\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a7\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0010H\u0003¢\u0006\u0002\u0010\u0012\u001a+\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0018\u001a+\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u001d\u001aA\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u001c\u0010!\u001a\u0018\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00010\u0010¢\u0006\u0002\b#¢\u0006\u0002\b$H\u0003¢\u0006\u0002\u0010%\u001a#\u0010&\u001a\u00020\u00012\u0006\u0010'\u001a\u00020(2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010)\u001a-\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020\u00112\b\u0010,\u001a\u0004\u0018\u00010-2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010.\u001a\u0015\u0010/\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\fH\u0003¢\u0006\u0002\u00100¨\u00061²\u0006\u0010\u00102\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000eX\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u00104\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\f\u00105\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\f\u00106\u001a\u0004\u0018\u00010(X\u008a\u0084\u0002²\u0006\f\u00107\u001a\u0004\u0018\u00010\u0011X\u008a\u0084\u0002²\u0006\f\u00108\u001a\u0004\u0018\u00010-X\u008a\u0084\u0002²\u0006\f\u00109\u001a\u0004\u0018\u00010:X\u008a\u0084\u0002²\u0006\f\u0010;\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002²\u0006\f\u0010<\u001a\u0004\u0018\u00010\u001bX\u008a\u008e\u0002"}, d2 = {"RestoreBrowseScreen", "", "remote", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "vm", "Lcom/openminis/app/ui/settings/backup/BackupViewModel;", "onBack", "Lkotlin/Function0;", "onPicked", "(Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;Lcom/openminis/app/ui/settings/backup/BackupViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "BreadcrumbBar", "rootLabel", "", "segments", "", "onNavigate", "Lkotlin/Function1;", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Crumb", "text", "enabled", "", "onClick", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EntryRow", "entry", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;", "showDivider", "(Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ProgressSheet", ChatSearchUnits.TITLE, "onCancel", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "TransferSheet", "t", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$TransferInfo;", "(Lcom/openminis/app/ui/settings/backup/BackupViewModel$TransferInfo;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "OpenStageSheet", "stage", NotificationCompat.CATEGORY_PROGRESS, "Lcom/openminis/app/ui/settings/backup/BackupViewModel$OpenProgress;", "(ILcom/openminis/app/ui/settings/backup/BackupViewModel$OpenProgress;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "LoadingRow", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "entries", "path", "loading", "error", "transfer", "openStage", "openProgress", "pending", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$PendingRestore;", "confirming", "pendingDelete"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RestoreBrowseScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbBar$lambda$39(String str, List list, Function1 function1, int i, Composer composer, int i2) {
        BreadcrumbBar(str, list, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Crumb$lambda$40(String str, boolean z, Function0 function0, int i, Composer composer, int i2) {
        Crumb(str, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EntryRow$lambda$47(RcloneChunkedUpload.RemoteEntry remoteEntry, boolean z, Function0 function0, int i, Composer composer, int i2) {
        EntryRow(remoteEntry, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingRow$lambda$56(String str, int i, Composer composer, int i2) {
        LoadingRow(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OpenStageSheet$lambda$54(int i, BackupViewModel.OpenProgress openProgress, Function0 function0, int i2, Composer composer, int i3) {
        OpenStageSheet(i, openProgress, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProgressSheet$lambda$52(String str, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        ProgressSheet(str, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreBrowseScreen$lambda$30(RcloneRemoteStore.Remote remote, BackupViewModel backupViewModel, Function0 function0, Function0 function1, int i, Composer composer, int i2) {
        RestoreBrowseScreen(remote, backupViewModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TransferSheet$lambda$53(BackupViewModel.TransferInfo transferInfo, Function0 function0, int i, Composer composer, int i2) {
        TransferSheet(transferInfo, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RestoreBrowseScreen(final RcloneRemoteStore.Remote remote, final BackupViewModel vm, final Function0<Unit> onBack, final Function0<Unit> onPicked, Composer $composer, final int $changed) {
        boolean z;
        int i;
        Object objSplit$default;
        Composer $composer2;
        String str;
        final MutableState confirming$delegate;
        final MutableState pendingDelete$delegate;
        int i2;
        Integer numRestoreBrowseScreen$lambda$5;
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onPicked, "onPicked");
        Composer $composer3 = $composer.startRestartGroup(1288647847);
        ComposerKt.sourceInformation($composer3, "C(RestoreBrowseScreen)P(2,3)80@3739L16,81@3786L16,82@3834L16,83@3881L16,84@3930L16,85@3981L16,86@4038L16,87@4085L16,89@4125L67,91@4316L67,93@4417L32,93@4389L60,95@4553L34,95@4530L57,97@4696L35,97@4672L59,103@4983L145,108@5209L3705,108@5134L3780,*245@11440L14,245@11396L59:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(remote) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(vm) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onBack) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer3.changedInstance(onPicked) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) == 1170 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1288647847, $dirty2, -1, "com.openminis.app.ui.settings.backup.RestoreBrowseScreen (RestoreBrowseScreen.kt:79)");
            }
            State entries$delegate = SnapshotStateKt.collectAsState(vm.getBrowseEntries(), null, $composer3, 0, 1);
            State path$delegate = SnapshotStateKt.collectAsState(vm.getBrowsePath(), null, $composer3, 0, 1);
            State loading$delegate = SnapshotStateKt.collectAsState(vm.getBrowsing(), null, $composer3, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(vm.getErrorText(), null, $composer3, 0, 1);
            State transfer$delegate = SnapshotStateKt.collectAsState(vm.getTransfer(), null, $composer3, 0, 1);
            State openStage$delegate = SnapshotStateKt.collectAsState(vm.getOpenStage(), null, $composer3, 0, 1);
            State openProgress$delegate = SnapshotStateKt.collectAsState(vm.getOpenProgress(), null, $composer3, 0, 1);
            State pending$delegate = SnapshotStateKt.collectAsState(vm.getPending(), null, $composer3, 0, 1);
            $composer3.startReplaceGroup(110733474);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState confirming$delegate2 = (MutableState) it$iv;
            $composer3.endReplaceGroup();
            $composer3.startReplaceGroup(110739586);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(mutableStateMutableStateOf$default);
                it$iv2 = mutableStateMutableStateOf$default;
            }
            MutableState pendingDelete$delegate2 = (MutableState) it$iv2;
            $composer3.endReplaceGroup();
            String name = remote.getName();
            $composer3.startReplaceGroup(110742783);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(vm) | $composer3.changedInstance(remote);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = (Function2) new RestoreBrowseScreenKt$RestoreBrowseScreen$1$1(vm, remote, null);
                $composer3.updateRememberedValue(value$iv2);
                it$iv3 = value$iv2;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(name, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer3, 0);
            Unit unit = Unit.INSTANCE;
            $composer3.startReplaceGroup(110747137);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer3.changedInstance(vm);
            Object it$iv4 = $composer3.rememberedValue();
            if (invalid$iv2 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                Object value$iv3 = new Function1() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RestoreBrowseScreenKt.RestoreBrowseScreen$lambda$17$lambda$16(vm, (DisposableEffectScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
                it$iv4 = value$iv3;
            }
            $composer3.endReplaceGroup();
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) it$iv4, $composer3, 6);
            BackupViewModel.PendingRestore pendingRestoreRestoreBrowseScreen$lambda$7 = RestoreBrowseScreen$lambda$7(pending$delegate);
            $composer3.startReplaceGroup(110751714);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer3.changed(pending$delegate) | (($dirty2 & 7168) == 2048);
            Object it$iv5 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                Object value$iv4 = (Function2) new RestoreBrowseScreenKt$RestoreBrowseScreen$3$1(onPicked, pending$delegate, null);
                $composer3.updateRememberedValue(value$iv4);
                it$iv5 = value$iv4;
            }
            $composer3.endReplaceGroup();
            EffectsKt.LaunchedEffect(pendingRestoreRestoreBrowseScreen$lambda$7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv5, $composer3, 0);
            String root = StringsKt.trim(remote.getPath(), IOUtils.DIR_SEPARATOR_UNIX);
            String current = StringsKt.trim(RestoreBrowseScreen$lambda$1(path$delegate), IOUtils.DIR_SEPARATOR_UNIX);
            $composer3.startReplaceGroup(110761008);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(current) | $composer3.changed(root);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                String rel = StringsKt.trim(StringsKt.removePrefix(current, (CharSequence) root), IOUtils.DIR_SEPARATOR_UNIX);
                if (rel.length() == 0) {
                    objSplit$default = CollectionsKt.emptyList();
                    z = true;
                    i = 0;
                } else {
                    z = true;
                    i = 0;
                    objSplit$default = StringsKt.split$default((CharSequence) rel, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
                }
                Object value$iv5 = objSplit$default;
                $composer3.updateRememberedValue(value$iv5);
                it$iv6 = value$iv5;
            } else {
                z = true;
                i = 0;
            }
            List segments = (List) it$iv6;
            $composer3.endReplaceGroup();
            boolean z2 = z;
            int i3 = i;
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsScaffold(remote.getName(), onBack, null, null, false, null, false, null, ComposableLambdaKt.rememberComposableLambda(-467483895, z2, new AnonymousClass4(remote, segments, root, vm, entries$delegate, loading$delegate, pendingDelete$delegate2, confirming$delegate2, error$delegate), $composer3, 54), $composer2, (($dirty2 >> 3) & 112) | 102236160, 188);
            final RcloneChunkedUpload.RemoteEntry e = RestoreBrowseScreen$lambda$9(confirming$delegate2);
            $composer2.startReplaceGroup(110892237);
            ComposerKt.sourceInformation($composer2, "*189@9116L21,194@9379L591,209@10000L170,191@9237L112,188@9072L1109");
            if (e == null) {
                str = "CC(remember):RestoreBrowseScreen.kt#9igjgp";
            } else {
                $composer2.startReplaceGroup(636564435);
                str = "CC(remember):RestoreBrowseScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv7 = $composer2.rememberedValue();
                if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                    confirming$delegate = confirming$delegate2;
                    Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RestoreBrowseScreenKt.RestoreBrowseScreen$lambda$22$lambda$21$lambda$20(confirming$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv7 = value$iv6;
                } else {
                    confirming$delegate = confirming$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv7, ComposableLambdaKt.rememberComposableLambda(-1228045336, z2, new RestoreBrowseScreenKt$RestoreBrowseScreen$5$2(vm, e, remote, confirming$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1304096234, z2, new RestoreBrowseScreenKt$RestoreBrowseScreen$5$3(confirming$delegate), $composer2, 54), null, ComposableSingletons$RestoreBrowseScreenKt.INSTANCE.m12603getLambda3$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(807341293, z2, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$RestoreBrowseScreen$5$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C192@9260L74,192@9255L80:RestoreBrowseScreen.kt#dyv0on");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(807341293, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreBrowseScreen.<anonymous>.<anonymous> (RestoreBrowseScreen.kt:192)");
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_download_note, new Object[]{e.getName(), BackupAndRestoreScreenKt.humanBytes(e.getSize())}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                Unit unit2 = Unit.INSTANCE;
                Unit unit3 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            final RcloneChunkedUpload.RemoteEntry e2 = RestoreBrowseScreen$lambda$12(pendingDelete$delegate2);
            $composer2.startReplaceGroup(110933711);
            ComposerKt.sourceInformation($composer2, "*221@10419L24,224@10664L384,235@11078L173,223@10545L89,220@10375L887");
            if (e2 != null) {
                $composer2.startReplaceGroup(636606134);
                ComposerKt.sourceInformation($composer2, str);
                Object it$iv8 = $composer2.rememberedValue();
                if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                    pendingDelete$delegate = pendingDelete$delegate2;
                    Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RestoreBrowseScreenKt.RestoreBrowseScreen$lambda$25$lambda$24$lambda$23(pendingDelete$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv8 = value$iv7;
                } else {
                    pendingDelete$delegate = pendingDelete$delegate2;
                }
                $composer2.endReplaceGroup();
                AndroidAlertDialog_androidKt.m2293AlertDialogOix01E0((Function0) it$iv8, ComposableLambdaKt.rememberComposableLambda(-862027375, z2, new RestoreBrowseScreenKt$RestoreBrowseScreen$6$2(vm, remote, e2, pendingDelete$delegate), $composer2, 54), null, ComposableLambdaKt.rememberComposableLambda(1574531859, z2, new RestoreBrowseScreenKt$RestoreBrowseScreen$6$3(pendingDelete$delegate), $composer2, 54), null, ComposableSingletons$RestoreBrowseScreenKt.INSTANCE.m12606getLambda6$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(934403414, z2, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$RestoreBrowseScreen$6$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C223@10552L79,223@10547L85:RestoreBrowseScreen.kt#dyv0on");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(934403414, $changed2, -1, "com.openminis.app.ui.settings.backup.RestoreBrowseScreen.<anonymous>.<anonymous> (RestoreBrowseScreen.kt:223)");
                        }
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_browse_delete_note, new Object[]{e2.getName(), BackupAndRestoreScreenKt.humanBytes(e2.getSize())}, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16276);
                Unit unit4 = Unit.INSTANCE;
                Unit unit5 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            BackupViewModel.TransferInfo t = RestoreBrowseScreen$lambda$4(transfer$delegate);
            $composer2.startReplaceGroup(110962555);
            ComposerKt.sourceInformation($composer2, "*243@11323L18,243@11295L47");
            if (t == null) {
                i2 = i3;
            } else {
                $composer2.startReplaceGroup(636635056);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv5 = $composer2.changedInstance(vm);
                Object it$iv9 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv8 = (KFunction) new RestoreBrowseScreenKt$RestoreBrowseScreen$7$1$1(vm);
                    $composer2.updateRememberedValue(value$iv8);
                    it$iv9 = value$iv8;
                }
                $composer2.endReplaceGroup();
                i2 = i3;
                TransferSheet(t, (Function0) ((KFunction) it$iv9), $composer2, i2);
                Unit unit6 = Unit.INSTANCE;
                Unit unit7 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            if (RestoreBrowseScreen$lambda$4(transfer$delegate) == null && (numRestoreBrowseScreen$lambda$5 = RestoreBrowseScreen$lambda$5(openStage$delegate)) != null) {
                int it = numRestoreBrowseScreen$lambda$5.intValue();
                BackupViewModel.OpenProgress openProgressRestoreBrowseScreen$lambda$6 = RestoreBrowseScreen$lambda$6(openProgress$delegate);
                $composer2.startReplaceGroup(636638796);
                ComposerKt.sourceInformation($composer2, str);
                boolean invalid$iv6 = $composer2.changedInstance(vm);
                Object it$iv10 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv9 = (KFunction) new RestoreBrowseScreenKt$RestoreBrowseScreen$8$1$1(vm);
                    $composer2.updateRememberedValue(value$iv9);
                    it$iv10 = value$iv9;
                }
                $composer2.endReplaceGroup();
                OpenStageSheet(it, openProgressRestoreBrowseScreen$lambda$6, (Function0) ((KFunction) it$iv10), $composer2, i2);
                Unit unit8 = Unit.INSTANCE;
                Unit unit9 = Unit.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.RestoreBrowseScreen$lambda$30(remote, vm, onBack, onPicked, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<RcloneChunkedUpload.RemoteEntry> RestoreBrowseScreen$lambda$0(State<? extends List<RcloneChunkedUpload.RemoteEntry>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final String RestoreBrowseScreen$lambda$1(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RestoreBrowseScreen$lambda$2(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RestoreBrowseScreen$lambda$3(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final BackupViewModel.TransferInfo RestoreBrowseScreen$lambda$4(State<BackupViewModel.TransferInfo> state) {
        Object thisObj$iv = state.getValue();
        return (BackupViewModel.TransferInfo) thisObj$iv;
    }

    private static final Integer RestoreBrowseScreen$lambda$5(State<Integer> state) {
        Object thisObj$iv = state.getValue();
        return (Integer) thisObj$iv;
    }

    private static final BackupViewModel.OpenProgress RestoreBrowseScreen$lambda$6(State<BackupViewModel.OpenProgress> state) {
        Object thisObj$iv = state.getValue();
        return (BackupViewModel.OpenProgress) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BackupViewModel.PendingRestore RestoreBrowseScreen$lambda$7(State<BackupViewModel.PendingRestore> state) {
        Object thisObj$iv = state.getValue();
        return (BackupViewModel.PendingRestore) thisObj$iv;
    }

    private static final RcloneChunkedUpload.RemoteEntry RestoreBrowseScreen$lambda$9(MutableState<RcloneChunkedUpload.RemoteEntry> mutableState) {
        MutableState<RcloneChunkedUpload.RemoteEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final RcloneChunkedUpload.RemoteEntry RestoreBrowseScreen$lambda$12(MutableState<RcloneChunkedUpload.RemoteEntry> mutableState) {
        MutableState<RcloneChunkedUpload.RemoteEntry> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RestoreBrowseScreen$lambda$17$lambda$16(final BackupViewModel $vm, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$RestoreBrowseScreen$lambda$17$lambda$16$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                $vm.clearBrowse();
            }
        };
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$RestoreBrowseScreen$4, reason: invalid class name */
    /* JADX INFO: compiled from: RestoreBrowseScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<RcloneChunkedUpload.RemoteEntry> $confirming$delegate;
        final /* synthetic */ State<List<RcloneChunkedUpload.RemoteEntry>> $entries$delegate;
        final /* synthetic */ State<String> $error$delegate;
        final /* synthetic */ State<Boolean> $loading$delegate;
        final /* synthetic */ MutableState<RcloneChunkedUpload.RemoteEntry> $pendingDelete$delegate;
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        final /* synthetic */ String $root;
        final /* synthetic */ List<String> $segments;
        final /* synthetic */ BackupViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(RcloneRemoteStore.Remote remote, List<String> list, String str, BackupViewModel backupViewModel, State<? extends List<RcloneChunkedUpload.RemoteEntry>> state, State<Boolean> state2, MutableState<RcloneChunkedUpload.RemoteEntry> mutableState, MutableState<RcloneChunkedUpload.RemoteEntry> mutableState2, State<String> state3) {
            this.$remote = remote;
            this.$segments = list;
            this.$root = str;
            this.$vm = backupViewModel;
            this.$entries$delegate = state;
            this.$loading$delegate = state2;
            this.$pendingDelete$delegate = mutableState;
            this.$confirming$delegate = mutableState2;
            this.$error$delegate = state3;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope SettingsScaffold, Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Intrinsics.checkNotNullParameter(SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C115@5535L231,112@5425L352,125@5921L21,121@5786L3122:RestoreBrowseScreen.kt#dyv0on");
            int $dirty = $changed;
            if (($changed & 6) == 0) {
                $dirty |= $composer.changed(SettingsScaffold) ? 4 : 2;
            }
            if (($dirty & 19) == 18 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-467483895, $dirty, -1, "com.openminis.app.ui.settings.backup.RestoreBrowseScreen.<anonymous> (RestoreBrowseScreen.kt:112)");
            }
            String name = this.$remote.getName();
            List<String> list = this.$segments;
            $composer.startReplaceGroup(636450053);
            ComposerKt.sourceInformation($composer, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$root) | $composer.changedInstance(this.$segments) | $composer.changedInstance(this.$vm) | $composer.changedInstance(this.$remote);
            final String str = this.$root;
            final List<String> list2 = this.$segments;
            final BackupViewModel backupViewModel = this.$vm;
            final RcloneRemoteStore.Remote remote = this.$remote;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$RestoreBrowseScreen$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RestoreBrowseScreenKt.AnonymousClass4.invoke$lambda$2$lambda$1(str, list2, backupViewModel, remote, ((Integer) obj).intValue());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            RestoreBrowseScreenKt.BreadcrumbBar(name, list, (Function1) it$iv, $composer, 0);
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SettingsScaffold.weight(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            State<List<RcloneChunkedUpload.RemoteEntry>> state = this.$entries$delegate;
            State<Boolean> state2 = this.$loading$delegate;
            MutableState<RcloneChunkedUpload.RemoteEntry> mutableState = this.$pendingDelete$delegate;
            BackupViewModel backupViewModel2 = this.$vm;
            RcloneRemoteStore.Remote remote2 = this.$remote;
            MutableState<RcloneChunkedUpload.RemoteEntry> mutableState2 = this.$confirming$delegate;
            State<String> state3 = this.$error$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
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
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1008520949, "C128@6011L46,129@6084L170,133@6270L2256,127@5969L2557,181@8868L30:RestoreBrowseScreen.kt#dyv0on");
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.restore_browse_header, $composer, 0), StringResources_androidKt.stringResource(RestoreBrowseScreenKt.RestoreBrowseScreen$lambda$0(state).isEmpty() ? R.string.restore_browse_footer_empty : R.string.restore_browse_footer, $composer, 0), null, ComposableLambdaKt.rememberComposableLambda(-2008801425, true, new RestoreBrowseScreenKt$RestoreBrowseScreen$4$2$1(state2, state, mutableState, backupViewModel2, remote2, mutableState2), $composer, 54), $composer, 3072, 4);
            String it = RestoreBrowseScreenKt.RestoreBrowseScreen$lambda$3(state3);
            $composer.startReplaceGroup(309707442);
            ComposerKt.sourceInformation($composer, "*176@8640L10,177@8704L11,174@8568L273");
            if (it != null) {
                TextKt.m3225Text4IGK_g(it, PaddingKt.m836paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
            }
            $composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(24)), $composer, 6);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(String $root, List $segments, BackupViewModel $vm, RcloneRemoteStore.Remote $remote, int depth) {
            String target;
            if (depth == 0) {
                target = $root;
            } else {
                Iterable $this$filter$iv = CollectionsKt.plus((Collection) CollectionsKt.listOf($root), (Iterable) CollectionsKt.take($segments, depth));
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    String it = (String) element$iv$iv;
                    if (it.length() > 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                target = CollectionsKt.joinToString$default((List) destination$iv$iv, "/", null, null, 0, null, null, 62, null);
            }
            $vm.browseDestination($remote, target);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreBrowseScreen$lambda$22$lambda$21$lambda$20(MutableState $confirming$delegate) {
        $confirming$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RestoreBrowseScreen$lambda$25$lambda$24$lambda$23(MutableState $pendingDelete$delegate) {
        $pendingDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x0427  */
    /* JADX WARN: Code duplicated, block: B:101:0x042c  */
    /* JADX WARN: Code duplicated, block: B:106:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x028d  */
    /* JADX WARN: Code duplicated, block: B:59:0x0299  */
    /* JADX WARN: Code duplicated, block: B:60:0x029f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0354  */
    /* JADX WARN: Code duplicated, block: B:72:0x0356  */
    /* JADX WARN: Code duplicated, block: B:84:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:86:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:89:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:90:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:93:0x0407  */
    /* JADX WARN: Code duplicated, block: B:94:0x0409  */
    /* JADX WARN: Code duplicated, block: B:97:0x041c  */
    public static final void BreadcrumbBar(final String rootLabel, final List<String> list, final Function1<? super Integer, Unit> function1, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        int $changed2;
        String str;
        boolean invalid$iv;
        Object it$iv;
        List<String> $this$forEachIndexed$iv;
        int $i$f$forEachIndexed;
        final int index$iv;
        Iterator it;
        boolean z;
        boolean z2;
        boolean invalid$iv2;
        Object it$iv2;
        int $dirty;
        Composer $composer2 = $composer.startRestartGroup(499920929);
        ComposerKt.sourceInformation($composer2, "C(BreadcrumbBar)P(1,2)263@11938L21,264@11994L43,264@11964L73,265@12042L915:RestoreBrowseScreen.kt#dyv0on");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(rootLabel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($dirty2 & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(499920929, $dirty2, -1, "com.openminis.app.ui.settings.backup.BreadcrumbBar (RestoreBrowseScreen.kt:262)");
            }
            ScrollState scroll = ScrollKt.rememberScrollState(0, $composer2, 0, 1);
            Integer numValueOf = Integer.valueOf(list.size());
            $composer2.startReplaceGroup(-219995850);
            ComposerKt.sourceInformation($composer2, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changed(scroll);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                Object value$iv = (Function2) new RestoreBrowseScreenKt$BreadcrumbBar$1$1(scroll, null);
                $composer2.updateRememberedValue(value$iv);
                it$iv3 = value$iv;
            }
            $composer2.endReplaceGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) it$iv3, $composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor2;
                $composer2.createNode(function0);
            } else {
                function0 = constructor2;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1771065699, "C266@12059L747,286@12913L11,284@12815L136:RestoreBrowseScreen.kt#dyv0on");
                Modifier modifier$iv$iv = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Modifier modifier$iv$iv2 = PaddingKt.m836paddingVpY3zN4(ScrollKt.horizontalScroll$default(modifier$iv$iv, scroll, false, null, false, 14, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                $changed2 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -78840911, "C273@12357L17,273@12307L67:RestoreBrowseScreen.kt#dyv0on");
                boolean z3 = !list.isEmpty();
                $composer2.startReplaceGroup(1382931194);
                str = "CC(remember):RestoreBrowseScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty2 & 896) == 256) {
                    invalid$iv = true;
                } else {
                    invalid$iv = false;
                }
                it$iv = $composer2.rememberedValue();
                if (!invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RestoreBrowseScreenKt.BreadcrumbBar$lambda$38$lambda$37$lambda$33$lambda$32(function1);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                    it$iv = value$iv2;
                }
                $composer2.endReplaceGroup();
                Crumb(rootLabel, z3, (Function0) it$iv, $composer2, $dirty2 & 14);
                $composer2.startReplaceGroup(1382932825);
                ComposerKt.sourceInformation($composer2, "*278@12599L11,275@12439L260,281@12761L21,281@12716L66");
                $this$forEachIndexed$iv = list;
                $i$f$forEachIndexed = 0;
                index$iv = 0;
                it = $this$forEachIndexed$iv.iterator();
                while (it.hasNext()) {
                    Object item$iv = it.next();
                    int index$iv2 = index$iv + 1;
                    if (index$iv < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                    String seg = (String) item$iv;
                    int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                    Iterator it2 = it;
                    int $changed3 = $changed2;
                    IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, 432, 0);
                    if (index$iv < CollectionsKt.getLastIndex(list)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    $composer2.startReplaceGroup(-729208323);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    invalid$iv2 = z2 | $composer2.changed(index$iv);
                    it$iv2 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                        $dirty = $dirty2;
                    } else {
                        $dirty = $dirty2;
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        }
                        $composer2.endReplaceGroup();
                        Crumb(seg, z, (Function0) it$iv2, $composer2, 0);
                        str = str;
                        $dirty2 = $dirty;
                        index$iv = index$iv2;
                        $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                        $i$f$forEachIndexed = $i$f$forEachIndexed2;
                        it = it2;
                        $changed2 = $changed3;
                    }
                    Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RestoreBrowseScreenKt.BreadcrumbBar$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(function1, index$iv);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                    it$iv2 = value$iv3;
                    $composer2.endReplaceGroup();
                    Crumb(seg, z, (Function0) it$iv2, $composer2, 0);
                    str = str;
                    $dirty2 = $dirty;
                    index$iv = index$iv2;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                    $i$f$forEachIndexed = $i$f$forEachIndexed2;
                    it = it2;
                    $changed2 = $changed3;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant(), null, 2, null), $composer2, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i4 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i5 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1771065699, "C266@12059L747,286@12913L11,284@12815L136:RestoreBrowseScreen.kt#dyv0on");
            Modifier modifier$iv$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Modifier modifier$iv$iv4 = PaddingKt.m836paddingVpY3zN4(ScrollKt.horizontalScroll$default(modifier$iv$iv3, scroll, false, null, false, 14, null), Dp.m7946constructorimpl(16), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv$iv4);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
            int i6 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            $changed2 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -78840911, "C273@12357L17,273@12307L67:RestoreBrowseScreen.kt#dyv0on");
            boolean z4 = !list.isEmpty();
            $composer2.startReplaceGroup(1382931194);
            str = "CC(remember):RestoreBrowseScreen.kt#9igjgp";
            ComposerKt.sourceInformation($composer2, str);
            if (($dirty2 & 896) == 256) {
                invalid$iv = true;
            } else {
                invalid$iv = false;
            }
            it$iv = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RestoreBrowseScreenKt.BreadcrumbBar$lambda$38$lambda$37$lambda$33$lambda$32(function1);
                }
            };
            $composer2.updateRememberedValue(value$iv4);
            it$iv = value$iv4;
            $composer2.endReplaceGroup();
            Crumb(rootLabel, z4, (Function0) it$iv, $composer2, $dirty2 & 14);
            $composer2.startReplaceGroup(1382932825);
            ComposerKt.sourceInformation($composer2, "*278@12599L11,275@12439L260,281@12761L21,281@12716L66");
            $this$forEachIndexed$iv = list;
            $i$f$forEachIndexed = 0;
            index$iv = 0;
            it = $this$forEachIndexed$iv.iterator();
            while (it.hasNext()) {
                Object item$iv2 = it.next();
                int index$iv3 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv3 = $this$forEachIndexed$iv;
                String seg2 = (String) item$iv2;
                int $i$f$forEachIndexed3 = $i$f$forEachIndexed;
                Iterator it3 = it;
                int $changed4 = $changed2;
                IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, 432, 0);
                if (index$iv < CollectionsKt.getLastIndex(list)) {
                    z = true;
                } else {
                    z = false;
                }
                $composer2.startReplaceGroup(-729208323);
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty2 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                invalid$iv2 = z2 | $composer2.changed(index$iv);
                it$iv2 = $composer2.rememberedValue();
                if (invalid$iv2) {
                    $dirty = $dirty2;
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    }
                    $composer2.endReplaceGroup();
                    Crumb(seg2, z, (Function0) it$iv2, $composer2, 0);
                    str = str;
                    $dirty2 = $dirty;
                    index$iv = index$iv3;
                    $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    it = it3;
                    $changed2 = $changed4;
                } else {
                    $dirty = $dirty2;
                }
                Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RestoreBrowseScreenKt.BreadcrumbBar$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(function1, index$iv);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv2 = value$iv5;
                $composer2.endReplaceGroup();
                Crumb(seg2, z, (Function0) it$iv2, $composer2, 0);
                str = str;
                $dirty2 = $dirty;
                index$iv = index$iv3;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv3;
                $i$f$forEachIndexed = $i$f$forEachIndexed3;
                it = it3;
                $changed2 = $changed4;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant(), null, 2, null), $composer2, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.BreadcrumbBar$lambda$39(rootLabel, list, function1, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbBar$lambda$38$lambda$37$lambda$33$lambda$32(Function1 $onNavigate) {
        $onNavigate.invoke(0);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BreadcrumbBar$lambda$38$lambda$37$lambda$36$lambda$35$lambda$34(Function1 $onNavigate, int $i) {
        $onNavigate.invoke(Integer.valueOf($i + 1));
        return Unit.INSTANCE;
    }

    private static final void Crumb(final String text, final boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed) {
        long j;
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(1440624277);
        ComposerKt.sourceInformation($composer3, "C(Crumb)P(2)295@13100L10,293@13050L383:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(enabled) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1440624277, $dirty2, -1, "com.openminis.app.ui.settings.backup.Crumb (RestoreBrowseScreen.kt:292)");
            }
            TextStyle bodyMedium = MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium();
            if (enabled) {
                $composer3.startReplaceGroup(1104776765);
                ComposerKt.sourceInformation($composer3, "296@13166L11");
                long primary = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getPrimary();
                $composer3.endReplaceGroup();
                j = primary;
            } else {
                $composer3.startReplaceGroup(1104778271);
                ComposerKt.sourceInformation($composer3, "297@13213L11");
                long onSurface = MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurface();
                $composer3.endReplaceGroup();
                j = onSurface;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier.Companion companionM300clickableoSLSa3U = Modifier.INSTANCE;
            if (enabled) {
                companionM300clickableoSLSa3U = ClickableKt.m300clickableoSLSa3U(companionM300clickableoSLSa3U, (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0);
            }
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, PaddingKt.m836paddingVpY3zN4(companion.then(companionM300clickableoSLSa3U), Dp.m7946constructorimpl(4), Dp.m7946constructorimpl(2)), j, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, bodyMedium, $composer2, $dirty2 & 14, 3072, 57336);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.Crumb$lambda$40(text, enabled, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0629  */
    /* JADX WARN: Code duplicated, block: B:104:0x0644  */
    /* JADX WARN: Code duplicated, block: B:106:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:109:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:112:0x072b  */
    /* JADX WARN: Code duplicated, block: B:115:0x078f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0255  */
    /* JADX WARN: Code duplicated, block: B:52:0x0261  */
    /* JADX WARN: Code duplicated, block: B:53:0x0267  */
    /* JADX WARN: Code duplicated, block: B:64:0x0318  */
    /* JADX WARN: Code duplicated, block: B:65:0x031f  */
    /* JADX WARN: Code duplicated, block: B:68:0x039b  */
    /* JADX WARN: Code duplicated, block: B:71:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:72:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:83:0x044c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0453  */
    /* JADX WARN: Code duplicated, block: B:87:0x052b  */
    /* JADX WARN: Code duplicated, block: B:90:0x0537  */
    /* JADX WARN: Code duplicated, block: B:91:0x053d  */
    public static final void EntryRow(final RcloneChunkedUpload.RemoteEntry entry, final boolean showDivider, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function1;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        long jM9409getAccent0d7_KjU;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        ImageVector inventory2;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function4;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        StringBuilder $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443;
        Long modified;
        Composer $composer2 = $composer.startRestartGroup(-777467357);
        ComposerKt.sourceInformation($composer2, "C(EntryRow)P(!1,2)311@13574L2255:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(entry) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-777467357, $dirty2, -1, "com.openminis.app.ui.settings.backup.EntryRow (RestoreBrowseScreen.kt:310)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor4);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                function1 = constructor4;
            } else {
                function1 = constructor4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                int i = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 947607039, "C312@13591L2011:RestoreBrowseScreen.kt#dyv0on");
                Modifier modifier$iv2 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.INSTANCE.getSetModifier());
                int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i4 = ((384 >> 6) & 112) | 6;
                RowScope $this$EntryRow_u24lambda_u2446_u24lambda_u2445 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -15122870, "C320@13882L582,334@14477L29,335@14519L745:RestoreBrowseScreen.kt#dyv0on");
                Modifier modifierM887size3ABfNKs = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30));
                if (entry.isDirectory()) {
                    jM9409getAccent0d7_KjU = OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
                } else {
                    jM9409getAccent0d7_KjU = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
                }
                Modifier modifier$iv3 = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs, jM9409getAccent0d7_KjU, RoundedCornerShapeKt.getCircleShape());
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, false);
                int $changed$iv$iv3 = (48 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor2;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor2;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv3, ComposeUiNode.INSTANCE.getSetModifier());
                int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 188296853, "C327@14190L260:RestoreBrowseScreen.kt#dyv0on");
                if (entry.isDirectory()) {
                    inventory2 = FolderKt.getFolder(Icons.Outlined.INSTANCE);
                } else {
                    inventory2 = Inventory2Kt.getInventory2(Icons.Outlined.INSTANCE);
                }
                IconKt.m2682Iconww6aTOc(inventory2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(17)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3504, 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$EntryRow_u24lambda_u2446_u24lambda_u2445, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv4 = ComposedModifierKt.materializeModifier($composer2, modifier$iv4);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function4 = constructor3;
                    $composer2.createNode(function4);
                } else {
                    function4 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                }
                Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv4, ComposeUiNode.INSTANCE.getSetModifier());
                int i7 = ($changed$iv$iv$iv4 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i8 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 188682028, "C338@14645L10,336@14565L214:RestoreBrowseScreen.kt#dyv0on");
                TextKt.m3225Text4IGK_g(entry.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 3120, 55294);
                $composer2.startReplaceGroup(-2072116304);
                ComposerKt.sourceInformation($composer2, "348@15113L10,349@15181L11,343@14842L390");
                if (!entry.isDirectory()) {
                    $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443 = new StringBuilder();
                    $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.append(BackupAndRestoreScreenKt.humanBytes(entry.getSize()));
                    modified = entry.getModified();
                    if (modified != null) {
                        long it = modified.longValue();
                        $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.append(ScheduledTaskDetailModel.CARD_SEPARATOR);
                        $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.append(BackupAndRestoreScreenKt.formatTimestamp(it));
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    TextKt.m3225Text4IGK_g($this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.toString(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-416086586);
                ComposerKt.sourceInformation($composer2, "357@15478L11,354@15318L260");
                if (entry.isDirectory()) {
                    IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, 432, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-939200736);
                ComposerKt.sourceInformation($composer2, "365@15771L11,363@15642L171");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant(), null, 2, null), $composer2, 0);
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv4, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 947607039, "C312@13591L2011:RestoreBrowseScreen.kt#dyv0on");
            Modifier modifier$iv5 = PaddingKt.m836paddingVpY3zN4(ClickableKt.m300clickableoSLSa3U(SizeKt.m875heightInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 2, null), (15 & 1) != 0, (15 & 2) != 0 ? null : null, (15 & 4) != 0 ? null : null, (15 & 8) != 0 ? null : null, function0), Dp.m7946constructorimpl(14), Dp.m7946constructorimpl(10));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv5 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv5 = ComposedModifierKt.materializeModifier($composer2, modifier$iv5);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv5, ComposeUiNode.INSTANCE.getSetModifier());
            int i11 = ($changed$iv$iv$iv5 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i12 = ((384 >> 6) & 112) | 6;
            RowScope $this$EntryRow_u24lambda_u2446_u24lambda_u2446 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -15122870, "C320@13882L582,334@14477L29,335@14519L745:RestoreBrowseScreen.kt#dyv0on");
            Modifier modifierM887size3ABfNKs2 = SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(30));
            if (entry.isDirectory()) {
                jM9409getAccent0d7_KjU = OmegaTokens.INSTANCE.m9414getInk20d7_KjU();
            } else {
                jM9409getAccent0d7_KjU = OmegaTokens.INSTANCE.m9409getAccent0d7_KjU();
            }
            Modifier modifier$iv6 = BackgroundKt.m259backgroundbw27NRU(modifierM887size3ABfNKs2, jM9409getAccent0d7_KjU, RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart($composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv6 = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv2, false);
            int $changed$iv$iv6 = (48 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv6 = ComposedModifierKt.materializeModifier($composer2, modifier$iv6);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function3 = constructor2;
                $composer2.createNode(function3);
            } else {
                function3 = constructor2;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv6, ComposeUiNode.INSTANCE.getSetModifier());
            int i13 = ($changed$iv$iv$iv6 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i14 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 188296853, "C327@14190L260:RestoreBrowseScreen.kt#dyv0on");
            if (entry.isDirectory()) {
                inventory2 = FolderKt.getFolder(Icons.Outlined.INSTANCE);
            } else {
                inventory2 = Inventory2Kt.getInventory2(Icons.Outlined.INSTANCE);
            }
            IconKt.m2682Iconww6aTOc(inventory2, (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(17)), Color.INSTANCE.m5240getWhite0d7_KjU(), $composer2, 3504, 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer2, 6);
            Modifier modifier$iv7 = RowScope.weight$default($this$EntryRow_u24lambda_u2446_u24lambda_u2446, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv7 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv7 = ComposedModifierKt.materializeModifier($composer2, modifier$iv7);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function4 = constructor3;
                $composer2.createNode(function4);
            } else {
                function4 = constructor3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m4522constructorimpl($composer2);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash7);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv7, ComposeUiNode.INSTANCE.getSetModifier());
            int i15 = ($changed$iv$iv$iv7 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            int i16 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 188682028, "C338@14645L10,336@14565L214:RestoreBrowseScreen.kt#dyv0on");
            TextKt.m3225Text4IGK_g(entry.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyMedium(), $composer2, 0, 3120, 55294);
            $composer2.startReplaceGroup(-2072116304);
            ComposerKt.sourceInformation($composer2, "348@15113L10,349@15181L11,343@14842L390");
            if (!entry.isDirectory()) {
                $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443 = new StringBuilder();
                $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.append(BackupAndRestoreScreenKt.humanBytes(entry.getSize()));
                modified = entry.getModified();
                if (modified != null) {
                    long it2 = modified.longValue();
                    $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.append(ScheduledTaskDetailModel.CARD_SEPARATOR);
                    $this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.append(BackupAndRestoreScreenKt.formatTimestamp(it2));
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                TextKt.m3225Text4IGK_g($this$EntryRow_u24lambda_u2446_u24lambda_u2445_u24lambda_u2444_u24lambda_u2443.toString(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 0, 0, 65530);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-416086586);
            ComposerKt.sourceInformation($composer2, "357@15478L11,354@15318L260");
            if (entry.isDirectory()) {
                IconKt.m2682Iconww6aTOc(KeyboardArrowRightKt.getKeyboardArrowRight(Icons.AutoMirrored.Filled.INSTANCE), (String) null, SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant(), $composer2, 432, 0);
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-939200736);
            ComposerKt.sourceInformation($composer2, "365@15771L11,363@15642L171");
            if (showDivider) {
                BoxKt.Box(BackgroundKt.m260backgroundbw27NRU$default(SizeKt.m873height3ABfNKs(PaddingKt.m839paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(56), 0.0f, 0.0f, 0.0f, 14, null), Dp.m7946constructorimpl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant(), null, 2, null), $composer2, 0);
            }
            $composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.EntryRow$lambda$47(entry, showDivider, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ProgressSheet(final String title, final Function0<Unit> function0, final Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1144117470);
        ComposerKt.sourceInformation($composer3, "C(ProgressSheet)P(2,1)400@17180L27,398@17082L132,403@17264L2,406@17334L662,402@17219L777:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(title) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1144117470, $dirty2, -1, "com.openminis.app.ui.settings.backup.ProgressSheet (RestoreBrowseScreen.kt:397)");
            }
            $composer3.startReplaceGroup(-628197624);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(RestoreBrowseScreenKt.ProgressSheet$lambda$49$lambda$48((SheetValue) obj));
                    }
                };
                $composer3.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer3.endReplaceGroup();
            SheetState sheetState = ModalBottomSheetKt.rememberModalBottomSheetState(true, (Function1) it$iv, $composer3, 54, 0);
            $composer3.startReplaceGroup(-628194961);
            ComposerKt.sourceInformation($composer3, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            $composer3.endReplaceGroup();
            $composer2 = $composer3;
            ModalBottomSheetKt.m2774ModalBottomSheetdYc4hso((Function0) it$iv2, null, sheetState, 0.0f, null, 0L, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2095603675, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt.ProgressSheet.2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope ModalBottomSheet, Composer $composer4, int $changed2) {
                    Function0<ComposeUiNode> function1;
                    Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
                    ComposerKt.sourceInformation($composer4, "C407@17344L646:RestoreBrowseScreen.kt#dyv0on");
                    if (($changed2 & 17) != 16 || !$composer4.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2095603675, $changed2, -1, "com.openminis.app.ui.settings.backup.ProgressSheet.<anonymous> (RestoreBrowseScreen.kt:407)");
                        }
                        Modifier modifier$iv = PaddingKt.m839paddingqDBjuR0$default(PaddingKt.m837paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(20), 0.0f, 2, null), 0.0f, Dp.m7946constructorimpl(24), 0.0f, Dp.m7946constructorimpl(28), 5, null);
                        String str = title;
                        Function3<ColumnScope, Composer, Integer, Unit> function4 = function3;
                        Function0<Unit> function2 = function0;
                        ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                        int $changed$iv$iv = (6 << 3) & 112;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
                        CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function1 = constructor;
                            $composer4.createNode(function1);
                        } else {
                            function1 = constructor;
                            $composer4.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer4);
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                        }
                        Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                        int i = ($changed$iv$iv$iv >> 6) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScope $this$invoke_u24lambda_u240 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, -1274384651, "C415@17596L10,413@17529L154,418@17696L30,419@17739L9,420@17761L30,421@17804L176:RestoreBrowseScreen.kt#dyv0on");
                        TextKt.m3225Text4IGK_g(str, (Modifier) null, 0L, 0L, (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleMedium(), $composer4, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 65502);
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(14)), $composer4, 6);
                        function4.invoke($this$invoke_u24lambda_u240, $composer4, Integer.valueOf((((6 >> 6) & 112) | 6) & 14));
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(20)), $composer4, 6);
                        MinisButtonKt.MinisOutlinedButton(function2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableSingletons$RestoreBrowseScreenKt.INSTANCE.m12607getLambda7$app_githubDebug(), $composer4, 805306416, TarConstants.XSTAR_MAGIC_OFFSET);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer4.skipToGroupEnd();
                }
            }, $composer3, 54), $composer2, 805306374, 384, 3578);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.ProgressSheet$lambda$52(title, function0, function3, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ProgressSheet$lambda$49$lambda$48(SheetValue it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it != SheetValue.Hidden;
    }

    private static final void TransferSheet(final BackupViewModel.TransferInfo t, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-415758328);
        ComposerKt.sourceInformation($composer2, "C(TransferSheet)P(1)433@18207L44,435@18288L1075,432@18176L1187:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(t) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($dirty & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-415758328, $dirty, -1, "com.openminis.app.ui.settings.backup.TransferSheet (RestoreBrowseScreen.kt:431)");
            }
            ProgressSheet(StringResources_androidKt.stringResource(R.string.restore_downloading, $composer2, 0), function0, ComposableLambdaKt.rememberComposableLambda(30179763, true, new C20141(t), $composer2, 54), $composer2, ($dirty & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.TransferSheet$lambda$53(t, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$TransferSheet$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RestoreBrowseScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C20141 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ BackupViewModel.TransferInfo $t;

        C20141(BackupViewModel.TransferInfo transferInfo) {
            this.$t = transferInfo;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
            invoke(columnScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope ProgressSheet, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(ProgressSheet, "$this$ProgressSheet");
            ComposerKt.sourceInformation($composer, "C436@18333L10,436@18298L122,438@18429L30,440@18516L14,439@18468L121,443@18598L29,451@18973L10,452@19029L11,444@18636L432,*456@19137L67,457@19244L10,458@19304L11,455@19115L232:RestoreBrowseScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(30179763, $changed, -1, "com.openminis.app.ui.settings.backup.TransferSheet.<anonymous> (RestoreBrowseScreen.kt:436)");
            }
            TextKt.m3225Text4IGK_g(this.$t.getName(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 3120, 55294);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer, 6);
            $composer.startReplaceGroup(-1239373316);
            ComposerKt.sourceInformation($composer, "CC(remember):RestoreBrowseScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changed(this.$t);
            final BackupViewModel.TransferInfo transferInfo = this.$t;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$TransferSheet$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(transferInfo.getFraction());
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            ProgressIndicatorKt.m2903LinearProgressIndicatorGJbTh5U((Function0) it$iv, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0L, 0L, 0, 0.0f, null, $composer, 48, ConfigOffloadHandler.EXIT_TIMEOUT);
            SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(8)), $composer, 6);
            BackupViewModel.TransferInfo transferInfo2 = this.$t;
            StringBuilder $this$invoke_u24lambda_u242 = new StringBuilder();
            $this$invoke_u24lambda_u242.append(BackupAndRestoreScreenKt.humanBytes(transferInfo2.getBytesDone()));
            $this$invoke_u24lambda_u242.append(" / ");
            $this$invoke_u24lambda_u242.append(BackupAndRestoreScreenKt.humanBytes(transferInfo2.getTotalBytes()));
            if (transferInfo2.getBytesPerSecond() > 0.0d) {
                $this$invoke_u24lambda_u242.append("  ·  ");
                $this$invoke_u24lambda_u242.append(BackupAndRestoreScreenKt.humanBytes((long) transferInfo2.getBytesPerSecond()));
                $this$invoke_u24lambda_u242.append("/s");
            }
            TextKt.m3225Text4IGK_g($this$invoke_u24lambda_u242.toString(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            Long secondsRemaining = this.$t.getSecondsRemaining();
            if (secondsRemaining != null) {
                long it = secondsRemaining.longValue();
                TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_time_left, new Object[]{BackupHistoryDetailScreenKt.durationText(((long) 1000) * it)}, $composer, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 0, 0, 65530);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }

    private static final void OpenStageSheet(final int stage, final BackupViewModel.OpenProgress progress, final Function0<Unit> function0, Composer $composer, final int $changed) {
        final int label;
        Composer $composer2 = $composer.startRestartGroup(-553486160);
        ComposerKt.sourceInformation($composer2, "C(OpenStageSheet)P(2,1)483@19965L40,485@20042L1051,482@19934L1159:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(stage) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(progress) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 256 : 128;
        }
        if (($dirty & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-553486160, $dirty, -1, "com.openminis.app.ui.settings.backup.OpenStageSheet (RestoreBrowseScreen.kt:475)");
            }
            switch (stage) {
                case 0:
                    label = R.string.restore_stage_reading;
                    break;
                case 1:
                    label = R.string.restore_stage_expanding;
                    break;
                case 2:
                    label = R.string.restore_stage_checking;
                    break;
                default:
                    label = R.string.restore_stage_almost;
                    break;
            }
            ProgressSheet(StringResources_androidKt.stringResource(R.string.restore_opening, $composer2, 0), function0, ComposableLambdaKt.rememberComposableLambda(-551661083, true, new Function3<ColumnScope, Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt.OpenStageSheet.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(ColumnScope columnScope, Composer composer, Integer num) {
                    invoke(columnScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(ColumnScope ProgressSheet, Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function1;
                    Intrinsics.checkNotNullParameter(ProgressSheet, "$this$ProgressSheet");
                    ComposerKt.sourceInformation($composer3, "C486@20052L270,*494@20520L30,496@20585L76,497@20701L10,498@20761L11,495@20563L241,502@20888L10,503@20948L11,500@20817L260:RestoreBrowseScreen.kt#dyv0on");
                    if (($changed2 & 17) == 16 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-551661083, $changed2, -1, "com.openminis.app.ui.settings.backup.OpenStageSheet.<anonymous> (RestoreBrowseScreen.kt:486)");
                    }
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    int i = label;
                    ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    Modifier modifier$iv = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv = (384 << 3) & 112;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    int $i$f$Row = $changed$iv$iv << 6;
                    int $changed$iv$iv$iv = ($i$f$Row & 896) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
                    int i2 = ($changed$iv$iv$iv >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i3 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -183950797, "C487@20118L67,488@20198L29,489@20245L21,489@20290L10,489@20240L72:RestoreBrowseScreen.kt#dyv0on");
                    ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(18)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer3, 390, 26);
                    SpacerKt.Spacer(SizeKt.m892width3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(12)), $composer3, 6);
                    TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(i, $composer3, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, 0, 0, 65534);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    BackupViewModel.OpenProgress p = progress;
                    if (p != null) {
                        SpacerKt.Spacer(SizeKt.m873height3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(10)), $composer3, 6);
                        TextKt.m3225Text4IGK_g(StringResources_androidKt.stringResource(R.string.restore_open_progress, new Object[]{Integer.valueOf(p.getFiles()), BackupAndRestoreScreenKt.humanBytes(p.getBytes())}, $composer3, 0), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 0, 65530);
                        TextKt.m3225Text4IGK_g(p.getCurrent(), (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m7855getMiddleEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodySmall(), $composer3, 0, 3120, 55290);
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), $composer2, (($dirty >> 3) & 112) | 384);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.OpenStageSheet$lambda$54(stage, progress, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void LoadingRow(final String text, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(285222254);
        ComposerKt.sourceInformation($composer3, "C(LoadingRow)513@21152L422:RestoreBrowseScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(text) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) == 2 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(285222254, $dirty2, -1, "com.openminis.app.ui.settings.backup.LoadingRow (RestoreBrowseScreen.kt:512)");
            }
            Modifier modifier$iv$iv = PaddingKt.m835padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7946constructorimpl(14));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM694spacedBy0680j_4 = Arrangement.INSTANCE.m694spacedBy0680j_4(Dp.m7946constructorimpl(10));
            ComposerKt.sourceInformationMarkerStart($composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalOrVerticalM694spacedBy0680j_4, centerVertically, $composer3, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv = (438 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer3, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer3, 0));
            CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer3, modifier$iv$iv);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m4522constructorimpl($composer3);
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            Updater.m4529setimpl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.INSTANCE.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i2 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 441720507, "C518@21338L67,521@21472L10,522@21529L11,519@21414L154:RestoreBrowseScreen.kt#dyv0on");
            ProgressIndicatorKt.m2899CircularProgressIndicatorLxG7B9w(SizeKt.m887size3ABfNKs(Modifier.INSTANCE, Dp.m7946constructorimpl(16)), 0L, Dp.m7946constructorimpl(2), 0L, 0, $composer3, 390, 26);
            $composer2 = $composer3;
            TextKt.m3225Text4IGK_g(text, (Modifier) null, MaterialTheme.INSTANCE.getColorScheme($composer3, MaterialTheme.$stable).getOnSurfaceVariant(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MaterialTheme.INSTANCE.getTypography($composer3, MaterialTheme.$stable).getBodyMedium(), $composer3, $dirty2 & 14, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RestoreBrowseScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RestoreBrowseScreenKt.LoadingRow$lambda$56(text, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
