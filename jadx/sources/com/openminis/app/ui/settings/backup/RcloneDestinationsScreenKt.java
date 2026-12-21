package com.openminis.app.ui.settings.backup;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.NorthWestKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.omegabot.ui.OmegaRadius;
import com.openminis.app.R;
import com.openminis.app.backup.remote.RcloneBackendCatalog;
import com.openminis.app.backup.remote.RcloneBrowser;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.data.SafMountHelper;
import com.openminis.app.ui.components.MinisButtonKt;
import com.openminis.app.ui.components.SafePickerLaunchKt;
import com.openminis.app.ui.settings.SettingsComponentsKt;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes27.dex */
@Metadata(d1 = {"\u0000\\\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001aC\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0001¢\u0006\u0002\u0010\u000e\u001aO\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0002\u0010\u0017\u001a1\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\n2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0014\u001a\u00020\nH\u0001¢\u0006\u0002\u0010\u001b\u001aQ\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b$\u0010%\u001a)\u0010&\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\fH\u0001¢\u0006\u0002\u0010'¨\u0006(²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010/X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\nX\u008a\u008e\u0002²\u0006\f\u00101\u001a\u0004\u0018\u00010\rX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002²\u0006\n\u00102\u001a\u00020\nX\u008a\u0084\u0002²\u0006\n\u00103\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u00104\u001a\u000205X\u008a\u008e\u0002²\u0006\n\u00106\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\rX\u008a\u008e\u0002²\u0006\f\u0010.\u001a\u0004\u0018\u00010/X\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u0004\u0018\u00010\rX\u008a\u0084\u0002²\u0006\n\u00109\u001a\u00020\nX\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"RcloneDestinationsScreen", "", "onBack", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AddServerForm", "vm", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;", "onCancel", "pickFolder", "", "onSaved", "Lkotlin/Function1;", "", "(Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ServerFieldInput", "field", "Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Field;", "value", "onValueChange", "enabled", "label", "supportingText", "(Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Field;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLjava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "TrustCertificateRow", "checked", "onCheckedChange", "(ZLkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/Composer;I)V", "FolderPickerRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "tint", "Landroidx/compose/ui/graphics/Color;", "showDivider", "onClick", "trailing", "FolderPickerRow-TgFrcIs", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JZZLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "FolderBrowser", "(Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_githubDebug", "remotes", "", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "busy", "error", "browse", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel$BrowseState;", "adding", "justSaved", "certificateRejected", "backendExpanded", "backend", "Lcom/openminis/app/backup/remote/RcloneBackendCatalog$Backend;", "displayName", "allowInsecureTLS", "startPath", "showNewFolder", "newFolderName"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RcloneDestinationsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$57(RcloneDestinationsViewModel rcloneDestinationsViewModel, Function0 function0, boolean z, Function1 function1, int i, int i2, Composer composer, int i3) {
        AddServerForm(rcloneDestinationsViewModel, function0, z, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$68(RcloneDestinationsViewModel rcloneDestinationsViewModel, Function1 function1, int i, Composer composer, int i2) {
        FolderBrowser(rcloneDestinationsViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$95(RcloneDestinationsViewModel rcloneDestinationsViewModel, Function1 function1, int i, Composer composer, int i2) {
        FolderBrowser(rcloneDestinationsViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderPickerRow_TgFrcIs$lambda$64(ImageVector imageVector, String str, long j, boolean z, boolean z2, Function0 function0, String str2, int i, int i2, Composer composer, int i3) {
        m143FolderPickerRowTgFrcIs(imageVector, str, j, z, z2, function0, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RcloneDestinationsScreen$lambda$18(Function0 function0, int i, Composer composer, int i2) {
        RcloneDestinationsScreen(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ServerFieldInput$lambda$59(RcloneBackendCatalog.Field field, String str, Function1 function1, boolean z, String str2, String str3, int i, int i2, Composer composer, int i3) {
        ServerFieldInput(field, str, function1, z, str2, str3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TrustCertificateRow$lambda$60(boolean z, Function1 function1, boolean z2, int i, Composer composer, int i2) {
        TrustCertificateRow(z, function1, z2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void RcloneDestinationsScreen(final Function0<Unit> function0, Composer $composer, final int $changed) {
        CreationExtras extras$iv;
        Intrinsics.checkNotNullParameter(function0, "onBack");
        Composer $composer2 = $composer.startRestartGroup(-426500557);
        ComposerKt.sourceInformation($composer2, "C(RcloneDestinationsScreen)71@3425L11,72@3467L16,73@3508L16,74@3551L16,75@3596L16,77@3632L34,79@3763L35,80@3840L19,80@3803L56,83@4008L42,85@4083L7,94@4633L767,92@4540L860,112@5447L7,113@5519L52,114@5579L4607,111@5406L4780:RcloneDestinationsScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 4 : 2;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 3) != 2 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-426500557, $dirty2, -1, "com.openminis.app.ui.settings.backup.RcloneDestinationsScreen (RcloneDestinationsScreen.kt:70)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1729797275, "CC(viewModel)P(3,2,1)56@2573L7,67@2980L63:ViewModel.kt#3tja67");
            HasDefaultViewModelProviderFactory current = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer2, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            if (current instanceof HasDefaultViewModelProviderFactory) {
                extras$iv = current.getDefaultViewModelCreationExtras();
            } else {
                extras$iv = CreationExtras.Empty.INSTANCE;
            }
            RcloneDestinationsViewModel rcloneDestinationsViewModelViewModel = ViewModelKt.viewModel(Reflection.getOrCreateKotlinClass(RcloneDestinationsViewModel.class), current, (String) null, (ViewModelProvider.Factory) null, extras$iv, $composer2, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3)), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final RcloneDestinationsViewModel vm = rcloneDestinationsViewModelViewModel;
            State remotes$delegate = SnapshotStateKt.collectAsState(vm.getRemotes(), (CoroutineContext) null, $composer2, 0, 1);
            SnapshotStateKt.collectAsState(vm.getBusy(), (CoroutineContext) null, $composer2, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(vm.getError(), (CoroutineContext) null, $composer2, 0, 1);
            State browse$delegate = SnapshotStateKt.collectAsState(vm.getBrowse(), (CoroutineContext) null, $composer2, 0, 1);
            $composer2.startReplaceGroup(1001079299);
            ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            MutableState adding$delegate = (MutableState) it$iv;
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1001083492);
            ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv2 = $composer2.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = new DestinationDetailNav();
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final DestinationDetailNav detail = (DestinationDetailNav) it$iv2;
            $composer2.endReplaceGroup();
            boolean zIsOpen = detail.isOpen();
            $composer2.startReplaceGroup(1001085940);
            ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(vm);
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda24
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$9$lambda$8(detail, vm);
                    }
                };
                $composer2.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer2.endReplaceGroup();
            BackHandlerKt.BackHandler(zIsOpen, (Function0) it$iv3, $composer2, 0, 0);
            $composer2.startReplaceGroup(1001091339);
            ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.Companion.getEmpty()) {
                Object value$iv4 = SnapshotStateKt.mutableStateOf$default((Object) null, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer2.updateRememberedValue(value$iv4);
                it$iv4 = value$iv4;
            }
            final MutableState justSaved$delegate = (MutableState) it$iv4;
            $composer2.endReplaceGroup();
            CompositionLocal this_$iv = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(this_$iv);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context = (Context) objConsume;
            ActivityResultContract openDocumentTree = new ActivityResultContracts.OpenDocumentTree();
            $composer2.startReplaceGroup(1001112064);
            ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changedInstance(context) | $composer2.changedInstance(vm);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv5 == Composer.Companion.getEmpty()) {
                Object value$iv5 = new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda25
                    public final Object invoke(Object obj) {
                        return RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$15$lambda$14(context, vm, justSaved$delegate, (Uri) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
                it$iv5 = value$iv5;
            }
            $composer2.endReplaceGroup();
            ManagedActivityResultLauncher folderPicker = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocumentTree, (Function1) it$iv5, $composer2, 0);
            String strTitle = detail.title($composer2, 6);
            $composer2.startReplaceGroup(1001137181);
            ComposerKt.sourceInformation($composer2, "112@5458L42");
            if (strTitle == null) {
                strTitle = StringResources_androidKt.stringResource(R.string.backup_dest_title, $composer2, 0);
            }
            $composer2.endReplaceGroup();
            $composer2.startReplaceGroup(1001139701);
            ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv3 = (($dirty2 & 14) == 4) | $composer2.changedInstance(vm);
            Object it$iv6 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda1
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$17$lambda$16(detail, vm, function0);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
                it$iv6 = value$iv6;
            }
            $composer2.endReplaceGroup();
            SettingsComponentsKt.SettingsScaffold(strTitle, (Function0) it$iv6, (Function2) null, (Function2) null, false, (Function2) null, false, (Function2) null, ComposableLambdaKt.rememberComposableLambda(1946457617, true, new C00853(detail, vm, browse$delegate, adding$delegate, justSaved$delegate, remotes$delegate, folderPicker, context, error$delegate), $composer2, 54), $composer2, 100663296, 252);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda2
                public final Object invoke(Object obj, Object obj2) {
                    return RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$18(function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<RcloneRemoteStore.Remote> RcloneDestinationsScreen$lambda$0(State<? extends List<RcloneRemoteStore.Remote>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean RcloneDestinationsScreen$lambda$1(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RcloneDestinationsScreen$lambda$2(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RcloneDestinationsViewModel.BrowseState RcloneDestinationsScreen$lambda$3(State<RcloneDestinationsViewModel.BrowseState> state) {
        Object thisObj$iv = state.getValue();
        return (RcloneDestinationsViewModel.BrowseState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RcloneDestinationsScreen$lambda$5(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RcloneDestinationsScreen$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RcloneDestinationsScreen$lambda$9$lambda$8(DestinationDetailNav $detail, RcloneDestinationsViewModel $vm) {
        $detail.back($vm);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RcloneDestinationsScreen$lambda$11(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RcloneDestinationsScreen$lambda$12(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RcloneDestinationsScreen$lambda$15$lambda$14(Context $context, RcloneDestinationsViewModel $vm, MutableState $justSaved$delegate, Uri uri) {
        Object obj;
        if (uri == null) {
            return Unit.INSTANCE;
        }
        if (!SafMountHelper.INSTANCE.handlePickerResult($context, uri)) {
            Toast.makeText($context, $context.getString(R.string.backup_dest_local_folder_no_permission), 1).show();
            return Unit.INSTANCE;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(SafMountHelper.INSTANCE.treeDisplayPath(uri));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        String display = (String) obj;
        if (display == null) {
            display = "";
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        $justSaved$delegate.setValue($vm.addLocalFolder(string, display));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class C00853 implements Function3<ColumnScope, Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Boolean> $adding$delegate;
        final /* synthetic */ State<RcloneDestinationsViewModel.BrowseState> $browse$delegate;
        final /* synthetic */ Context $context;
        final /* synthetic */ DestinationDetailNav $detail;
        final /* synthetic */ State<String> $error$delegate;
        final /* synthetic */ ManagedActivityResultLauncher<Uri, Uri> $folderPicker;
        final /* synthetic */ MutableState<String> $justSaved$delegate;
        final /* synthetic */ State<List<RcloneRemoteStore.Remote>> $remotes$delegate;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        /* JADX WARN: Multi-variable type inference failed */
        C00853(DestinationDetailNav destinationDetailNav, RcloneDestinationsViewModel rcloneDestinationsViewModel, State<RcloneDestinationsViewModel.BrowseState> state, MutableState<Boolean> mutableState, MutableState<String> mutableState2, State<? extends List<RcloneRemoteStore.Remote>> state2, ManagedActivityResultLauncher<Uri, Uri> managedActivityResultLauncher, Context context, State<String> state3) {
            this.$detail = destinationDetailNav;
            this.$vm = rcloneDestinationsViewModel;
            this.$browse$delegate = state;
            this.$adding$delegate = mutableState;
            this.$justSaved$delegate = mutableState2;
            this.$remotes$delegate = state2;
            this.$folderPicker = managedActivityResultLauncher;
            this.$context = context;
            this.$error$delegate = state3;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
            invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(ColumnScope $this$SettingsScaffold, Composer $composer, int $changed) {
            Function0 factory$iv$iv$iv;
            Intrinsics.checkNotNullParameter($this$SettingsScaffold, "$this$SettingsScaffold");
            ComposerKt.sourceInformation($composer, "C149@6723L42,150@6788L43,151@6843L1892,148@6685L2050,193@8745L1435:RcloneDestinationsScreen.kt#dyv0on");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1946457617, $changed, -1, "com.openminis.app.ui.settings.backup.RcloneDestinationsScreen.<anonymous> (RcloneDestinationsScreen.kt:115)");
            }
            $composer.startReplaceGroup(22916979);
            ComposerKt.sourceInformation($composer, "116@5622L36");
            if (this.$detail.isOpen()) {
                BackupDestinationDetailKt.DestinationDetailContent(this.$vm, this.$detail, $composer, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(22921291);
            ComposerKt.sourceInformation($composer, "124@5998L97,124@5980L115");
            if (RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$3(this.$browse$delegate) != null) {
                RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                $composer.startReplaceGroup(22930049);
                ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState = this.$adding$delegate;
                final MutableState<String> mutableState2 = this.$justSaved$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return RcloneDestinationsScreenKt.C00853.invoke$lambda$1$lambda$0(mutableState, mutableState2, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                RcloneDestinationsScreenKt.FolderBrowser(rcloneDestinationsViewModel, (Function1) it$iv, $composer, 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.endReplaceGroup();
            $composer.startReplaceGroup(22935020);
            ComposerKt.sourceInformation($composer, "134@6244L18,132@6177L100");
            if (RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$5(this.$adding$delegate)) {
                RcloneDestinationsViewModel rcloneDestinationsViewModel2 = this.$vm;
                $composer.startReplaceGroup(22937842);
                ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                final MutableState<Boolean> mutableState3 = this.$adding$delegate;
                Object it$iv2 = $composer.rememberedValue();
                if (it$iv2 == Composer.Companion.getEmpty()) {
                    Object value$iv2 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$$ExternalSyntheticLambda1
                        public final Object invoke() {
                            return RcloneDestinationsScreenKt.C00853.invoke$lambda$3$lambda$2(mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                    it$iv2 = value$iv2;
                }
                $composer.endReplaceGroup();
                RcloneDestinationsScreenKt.AddServerForm(rcloneDestinationsViewModel2, (Function0) it$iv2, false, null, $composer, 48, 12);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                $composer.endReplaceGroup();
                return;
            }
            $composer.endReplaceGroup();
            String name = RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$11(this.$justSaved$delegate);
            $composer.startReplaceGroup(22941355);
            ComposerKt.sourceInformation($composer, "*141@6392L56,142@6488L11,143@6547L10,140@6370L295");
            if (name != null) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_saved_confirm, new Object[]{name}, $composer, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(16), Dp.constructor-impl(8)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getPrimary-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), $composer, 48, 0, 65528);
                Unit unit = Unit.INSTANCE;
            }
            $composer.endReplaceGroup();
            SettingsComponentsKt.SettingsSection(StringResources_androidKt.stringResource(R.string.backup_dest_saved, $composer, 0), StringResources_androidKt.stringResource(R.string.backup_dest_footer, $composer, 0), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(1012403317, true, new AnonymousClass4(this.$remotes$delegate, this.$vm, this.$detail), $composer, 54), $composer, 3072, 4);
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            final ManagedActivityResultLauncher<Uri, Uri> managedActivityResultLauncher = this.$folderPicker;
            final Context context = this.$context;
            final MutableState<Boolean> mutableState4 = this.$adding$delegate;
            State<String> state = this.$error$delegate;
            ComposerKt.sourceInformationMarkerStart($composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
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
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, -268313183, "C195@8830L17,194@8791L181,203@9300L29,205@9389L70,204@9342L248:RcloneDestinationsScreen.kt#dyv0on");
            $composer.startReplaceGroup(-2086865360);
            ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object value$iv3 = $composer.rememberedValue();
            if (value$iv3 == Composer.Companion.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$$ExternalSyntheticLambda2
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.C00853.invoke$lambda$10$lambda$6$lambda$5(mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) value$iv3, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m114getLambda1$app_githubDebug(), $composer, 805306422, 508);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(8)), $composer, 6);
            $composer.startReplaceGroup(-2086847419);
            ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(managedActivityResultLauncher) | $composer.changedInstance(context);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$$ExternalSyntheticLambda3
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.C00853.invoke$lambda$10$lambda$8$lambda$7(managedActivityResultLauncher, context);
                    }
                };
                $composer.updateRememberedValue(value$iv4);
                it$iv3 = value$iv4;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisOutlinedButton((Function0) it$iv3, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m120getLambda2$app_githubDebug(), $composer, 805306416, 508);
            String it = RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$2(state);
            $composer.startReplaceGroup(-2086830836);
            ComposerKt.sourceInformation($composer, "*217@9995L11,218@10056L10,215@9923L233");
            if (it != null) {
                TextKt.Text--4IGK_g(it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), $composer, 48, 0, 65528);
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
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $adding$delegate, MutableState $justSaved$delegate, String savedName) {
            Intrinsics.checkNotNullParameter(savedName, "savedName");
            RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$6($adding$delegate, false);
            RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$12($justSaved$delegate, savedName);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(MutableState $adding$delegate) {
            RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$6($adding$delegate, false);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4, reason: invalid class name */
        /* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class AnonymousClass4 implements Function3<ColumnScope, Composer, Integer, Unit> {
            final /* synthetic */ DestinationDetailNav $detail;
            final /* synthetic */ State<List<RcloneRemoteStore.Remote>> $remotes$delegate;
            final /* synthetic */ RcloneDestinationsViewModel $vm;

            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass4(State<? extends List<RcloneRemoteStore.Remote>> state, RcloneDestinationsViewModel rcloneDestinationsViewModel, DestinationDetailNav destinationDetailNav) {
                this.$remotes$delegate = state;
                this.$vm = rcloneDestinationsViewModel;
                this.$detail = destinationDetailNav;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2, Object p3) {
                invoke((ColumnScope) p1, (Composer) p2, ((Number) p3).intValue());
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(ColumnScope $this$SettingsSection, Composer $composer, int $changed) {
                String upperCase;
                Intrinsics.checkNotNullParameter($this$SettingsSection, "$this$SettingsSection");
                ComposerKt.sourceInformation($composer, "C:RcloneDestinationsScreen.kt#dyv0on");
                if (($changed & 17) != 16 || !$composer.getSkipping()) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1012403317, $changed, -1, "com.openminis.app.ui.settings.backup.RcloneDestinationsScreen.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:152)");
                    }
                    int i = 0;
                    if (RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$0(this.$remotes$delegate).isEmpty()) {
                        $composer.startReplaceGroup(-270244019);
                        ComposerKt.sourceInformation($composer, "154@6924L41,155@7009L11,153@6898L214");
                        TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_none, $composer, 0), PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16)), MaterialTheme.INSTANCE.getColorScheme($composer, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer, 48, 0, 131064);
                        $composer.endReplaceGroup();
                    } else {
                        Composer composer = $composer;
                        composer.startReplaceGroup(-269952278);
                        ComposerKt.sourceInformation(composer, "*165@7516L666,177@8218L119,181@8374L235,163@7428L1265");
                        Iterable $this$forEachIndexed$iv = RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$0(this.$remotes$delegate);
                        final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                        State<List<RcloneRemoteStore.Remote>> state = this.$remotes$delegate;
                        final DestinationDetailNav destinationDetailNav = this.$detail;
                        int index$iv = 0;
                        for (Object item$iv : $this$forEachIndexed$iv) {
                            int index$iv2 = index$iv + 1;
                            if (index$iv < 0) {
                                CollectionsKt.throwIndexOverflow();
                            }
                            final RcloneRemoteStore.Remote r = (RcloneRemoteStore.Remote) item$iv;
                            int i2 = index$iv;
                            String name = r.getName();
                            int i3 = R.string.backup_dest_row_subtitle;
                            composer.startReplaceGroup(-2086896576);
                            ComposerKt.sourceInformation(composer, "171@7929L54");
                            if (RcloneRemoteStore.Companion.isLocalFolder(r.getBackend())) {
                                upperCase = StringResources_androidKt.stringResource(R.string.backup_dest_kind_local_folder, composer, i);
                            } else {
                                upperCase = r.getBackend().toUpperCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            }
                            $composer.endReplaceGroup();
                            String path = r.getPath();
                            char[] cArr = new char[1];
                            cArr[i] = '/';
                            String strStringResource = StringResources_androidKt.stringResource(i3, new Object[]{upperCase, StringsKt.trimStart(path, cArr)}, composer, i);
                            int i4 = i2 < CollectionsKt.getLastIndex(RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$0(state)) ? 1 : i;
                            composer.startReplaceGroup(-1101245035);
                            ComposerKt.sourceInformation(composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                            boolean invalid$iv = composer.changedInstance(rcloneDestinationsViewModel) | composer.changedInstance(r);
                            Object it$iv = $composer.rememberedValue();
                            if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4$$ExternalSyntheticLambda0
                                    public final Object invoke() {
                                        return RcloneDestinationsScreenKt.C00853.AnonymousClass4.invoke$lambda$2$lambda$1$lambda$0(rcloneDestinationsViewModel, destinationDetailNav, r);
                                    }
                                };
                                $composer.updateRememberedValue(value$iv);
                                it$iv = value$iv;
                            }
                            $composer.endReplaceGroup();
                            Function2 function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-296467620, true, new RcloneDestinationsScreenKt$RcloneDestinationsScreen$3$4$1$2(r, rcloneDestinationsViewModel), composer, 54);
                            composer = $composer;
                            SettingsComponentsKt.SettingsRow-GQfvpZY(name, strStringResource, (ImageVector) null, 0L, (Function0) it$iv, false, i4, 0L, function2RememberComposableLambda, 0.0f, (Function0) null, composer, 100663296, 0, 1708);
                            index$iv = index$iv2;
                            rcloneDestinationsViewModel = rcloneDestinationsViewModel;
                            i = i;
                            destinationDetailNav = destinationDetailNav;
                            state = state;
                        }
                        $composer.endReplaceGroup();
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
            public static final Unit invoke$lambda$2$lambda$1$lambda$0(RcloneDestinationsViewModel $vm, DestinationDetailNav $detail, RcloneRemoteStore.Remote $r) {
                $vm.clearError();
                $detail.open($r.getName());
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$6$lambda$5(MutableState $adding$delegate) {
            RcloneDestinationsScreenKt.RcloneDestinationsScreen$lambda$6($adding$delegate, true);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$10$lambda$8$lambda$7(ManagedActivityResultLauncher $folderPicker, Context $context) {
            SafePickerLaunchKt.safeLaunchPicker$default((ActivityResultLauncher) $folderPicker, (Object) null, $context, "RcloneDestinations", 0, 8, (Object) null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RcloneDestinationsScreen$lambda$17$lambda$16(DestinationDetailNav $detail, RcloneDestinationsViewModel $vm, Function0 $onBack) {
        if ($detail.isOpen()) {
            $detail.back($vm);
        } else {
            $onBack.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$20$lambda$19(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v92 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v92 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v92 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v92 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v93 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v93 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v92 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void AddServerForm(com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel r77, kotlin.jvm.functions.Function0<kotlin.Unit> r78, boolean r79, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r80, androidx.compose.runtime.Composer r81, int r82, int r83) {
        /*
            Method dump skipped, instruction units count: 2318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt.AddServerForm(com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddServerForm$lambda$21(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String AddServerForm$lambda$22(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final boolean AddServerForm$lambda$23(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean AddServerForm$lambda$25(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AddServerForm$lambda$26(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RcloneBackendCatalog.Backend AddServerForm$lambda$28(MutableState<RcloneBackendCatalog.Backend> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (RcloneBackendCatalog.Backend) $this$getValue$iv.getValue();
    }

    private static final String AddServerForm$lambda$31(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    private static final boolean AddServerForm$lambda$35(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    private static final void AddServerForm$lambda$36(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    private static final String AddServerForm$lambda$38(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$41$lambda$40(MutableState $backendExpanded$delegate, boolean it) {
        AddServerForm$lambda$26($backendExpanded$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$43$lambda$42(MutableState $displayName$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $displayName$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$46$lambda$45$lambda$44(SnapshotStateMap $fieldValues, RcloneBackendCatalog.Field $f, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((Map) $fieldValues).put($f.getKey(), it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$48$lambda$47(MutableState $startPath$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $startPath$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$50$lambda$49(MutableState $allowInsecureTLS$delegate, boolean it) {
        AddServerForm$lambda$36($allowInsecureTLS$delegate, it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$54$lambda$53(final RcloneDestinationsViewModel $vm, SnapshotStateMap $fieldValues, boolean $pickFolder, MutableState $backend$delegate, MutableState $displayName$delegate, MutableState $startPath$delegate, MutableState $allowInsecureTLS$delegate, final Function1 $onSaved) {
        $vm.connectAndBrowse(AddServerForm$lambda$28($backend$delegate).getType(), StringsKt.trim(AddServerForm$lambda$31($displayName$delegate)).toString(), $fieldValues.toMap(), StringsKt.trim(AddServerForm$lambda$38($startPath$delegate)).toString(), AddServerForm$lambda$35($allowInsecureTLS$delegate), $pickFolder ? null : new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda15
            public final Object invoke() {
                return RcloneDestinationsScreenKt.AddServerForm$lambda$56$lambda$54$lambda$53$lambda$52($vm, $onSaved);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddServerForm$lambda$56$lambda$54$lambda$53$lambda$52(RcloneDestinationsViewModel $vm, Function1 $onSaved) {
        $vm.saveConnected($onSaved);
        return Unit.INSTANCE;
    }

    public static final void ServerFieldInput(final RcloneBackendCatalog.Field field, final String value, final Function1<? super String, Unit> function1, final boolean enabled, String label, String supportingText, Composer $composer, final int $changed, final int i) {
        final String label2;
        String str;
        String supportingText2;
        Function2 function2RememberComposableLambda;
        String label3;
        String supportingText3;
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Composer $composer2 = $composer.startRestartGroup(6817402);
        ComposerKt.sourceInformation($composer2, "C(ServerFieldInput)P(1,5,3)434@18954L15,435@18993L27,431@18857L484:RcloneDestinationsScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(field) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(value) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(enabled) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                label2 = label;
                int i2 = $composer2.changed(label2) ? 16384 : 8192;
                $dirty |= i2;
            } else {
                label2 = label;
            }
            $dirty |= i2;
        } else {
            label2 = label;
        }
        int i3 = i & 32;
        if (i3 != 0) {
            $dirty |= 196608;
            str = supportingText;
        } else if ((196608 & $changed) == 0) {
            str = supportingText;
            $dirty |= $composer2.changed(str) ? 131072 : 65536;
        } else {
            str = supportingText;
        }
        if ((74899 & $dirty) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            supportingText3 = str;
            label3 = label2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "425@18708L64");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                if ((i & 16) != 0) {
                    label2 = field.isOptional() ? StringResources_androidKt.stringResource(R.string.backup_dest_field_optional, new Object[]{field.getLabel()}, $composer2, 0) : field.getLabel();
                    $dirty &= -57345;
                }
                supportingText2 = i3 != 0 ? null : str;
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 16) != 0) {
                    $dirty &= -57345;
                }
                supportingText2 = str;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(6817402, $dirty, -1, "com.openminis.app.ui.settings.backup.ServerFieldInput (RcloneDestinationsScreen.kt:430)");
            }
            $composer2.startReplaceGroup(-1194768852);
            ComposerKt.sourceInformation($composer2, "*436@19069L12");
            if (supportingText2 == null) {
                function2RememberComposableLambda = null;
            } else {
                final String it = supportingText2;
                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1125750552, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$ServerFieldInput$1$1
                    public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                        invoke((Composer) p1, ((Number) p2).intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C436@19071L8:RcloneDestinationsScreen.kt#dyv0on");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1125750552, $changed2, -1, "com.openminis.app.ui.settings.backup.ServerFieldInput.<anonymous>.<anonymous> (RcloneDestinationsScreen.kt:436)");
                        }
                        TextKt.Text--4IGK_g(it, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, $composer2, 54);
            }
            $composer2.endReplaceGroup();
            OutlinedTextFieldKt.OutlinedTextField(value, function1, SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), enabled, false, (TextStyle) null, ComposableLambdaKt.rememberComposableLambda(933689120, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt.ServerFieldInput.2
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C434@18956L11:RcloneDestinationsScreen.kt#dyv0on");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(933689120, $changed2, -1, "com.openminis.app.ui.settings.backup.ServerFieldInput.<anonymous> (RcloneDestinationsScreen.kt:434)");
                    }
                    TextKt.Text--4IGK_g(label2, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), ComposableLambdaKt.rememberComposableLambda(-1168764383, true, new Function2<Composer, Integer, Unit>() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt.ServerFieldInput.3
                public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
                    invoke((Composer) p1, ((Number) p2).intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C435@18995L23:RcloneDestinationsScreen.kt#dyv0on");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1168764383, $changed2, -1, "com.openminis.app.ui.settings.backup.ServerFieldInput.<anonymous> (RcloneDestinationsScreen.kt:435)");
                    }
                    TextKt.Text--4IGK_g(field.getPlaceholder(), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, (TextStyle) null, $composer3, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, $composer2, 54), (Function2) null, (Function2) null, (Function2) null, (Function2) null, function2RememberComposableLambda, false, field.isSecret() ? (VisualTransformation) new PasswordVisualTransformation((char) 0, 1, (DefaultConstructorMarker) null) : VisualTransformation.Companion.getNone(), (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer2, (($dirty >> 3) & 14) | 14156160 | (($dirty >> 3) & 112) | ($dirty & 7168), 12582912, 0, 8236848);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            label3 = label2;
            supportingText3 = supportingText2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = label3;
            final String str3 = supportingText3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda13
                public final Object invoke(Object obj, Object obj2) {
                    return RcloneDestinationsScreenKt.ServerFieldInput$lambda$59(field, value, function1, enabled, str2, str3, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void TrustCertificateRow(final boolean checked, final Function1<? super Boolean, Unit> function1, final boolean enabled, Composer $composer, final int $changed) {
        Composer $composer2;
        Intrinsics.checkNotNullParameter(function1, "onCheckedChange");
        Composer $composer3 = $composer.startRestartGroup(-1544250601);
        ComposerKt.sourceInformation($composer3, "C(TrustCertificateRow)P(!1,2)449@19580L54,450@19655L62,448@19545L305:RcloneDestinationsScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(checked) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function1) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(enabled) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1544250601, $dirty2, -1, "com.openminis.app.ui.settings.backup.TrustCertificateRow (RcloneDestinationsScreen.kt:447)");
            }
            $composer2 = $composer3;
            SettingsComponentsKt.SettingsSwitchRow-1YH7lEI(StringResources_androidKt.stringResource(R.string.backup_dest_trust_certificate, $composer3, 0), StringResources_androidKt.stringResource(R.string.backup_dest_trust_certificate_warning, $composer3, 0), checked, function1, (ImageVector) null, 0L, enabled, false, $composer3, (($dirty2 << 6) & 896) | 12582912 | (($dirty2 << 6) & 7168) | (($dirty2 << 12) & 3670016), 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda14
                public final Object invoke(Object obj, Object obj2) {
                    return RcloneDestinationsScreenKt.TrustCertificateRow$lambda$60(checked, function1, enabled, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:110:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:114:0x0302  */
    /* JADX WARN: Code duplicated, block: B:117:0x0315  */
    /* JADX WARN: Code duplicated, block: B:118:0x0318  */
    /* JADX WARN: Code duplicated, block: B:123:0x042e  */
    /* JADX WARN: Code duplicated, block: B:126:0x04be  */
    /* JADX WARN: Code duplicated, block: B:129:0x0521  */
    /* JADX INFO: renamed from: FolderPickerRow-TgFrcIs, reason: not valid java name */
    private static final void m143FolderPickerRowTgFrcIs(final ImageVector icon, final String label, final long tint, final boolean enabled, final boolean showDivider, final Function0<Unit> function0, String trailing, Composer $composer, final int $changed, final int i) {
        String str;
        String trailing2;
        MeasurePolicy measurePolicy$iv;
        Arrangement.Vertical verticalArrangement$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Function0 factory$iv$iv$iv;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        Composer $composer2 = $composer.startRestartGroup(-1126392062);
        ComposerKt.sourceInformation($composer2, "C(FolderPickerRow)P(1,2,5:c#ui.graphics.Color!1,4)480@20698L1323:RcloneDestinationsScreen.kt#dyv0on");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changed(label) ? 32 : 16;
        }
        if ((i & 4) != 0) {
            $dirty |= 384;
        } else if (($changed & 384) == 0) {
            $dirty |= $composer2.changed(tint) ? 256 : 128;
        }
        if ((i & 8) != 0) {
            $dirty |= 3072;
        } else if (($changed & 3072) == 0) {
            $dirty |= $composer2.changed(enabled) ? 2048 : 1024;
        }
        if ((i & 16) != 0) {
            $dirty |= 24576;
        } else if (($changed & 24576) == 0) {
            $dirty |= $composer2.changed(showDivider) ? 16384 : 8192;
        }
        if ((i & 32) != 0) {
            $dirty |= 196608;
        } else if (($changed & 196608) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 131072 : 65536;
        }
        int i2 = i & 64;
        if (i2 != 0) {
            $dirty |= 1572864;
            str = trailing;
        } else if ((1572864 & $changed) == 0) {
            str = trailing;
            $dirty |= $composer2.changed(str) ? 1048576 : 524288;
        } else {
            str = trailing;
        }
        if ((599187 & $dirty) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            trailing2 = str;
        } else {
            trailing2 = i2 != 0 ? null : str;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1126392062, $dirty, -1, "com.openminis.app.ui.settings.backup.FolderPickerRow (RcloneDestinationsScreen.kt:479)");
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier$iv = Modifier.Companion;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer2, modifier$iv);
            Function0 factory$iv$iv$iv2 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv2);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv = measurePolicy$iv4;
                verticalArrangement$iv = verticalArrangement$iv2;
            } else {
                measurePolicy$iv = measurePolicy$iv4;
                verticalArrangement$iv = verticalArrangement$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                int i3 = ($changed$iv$iv$iv >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1004047991, "C481@20715L1016:RcloneDestinationsScreen.kt#dyv0on");
                Modifier modifier$iv2 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), enabled, (String) null, (Role) null, (MutableInteractionSource) null, function0, 14, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
                Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv2 = (384 << 3) & 112;
                ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer2, modifier$iv2);
                factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(factory$iv$iv$iv);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                    int i5 = ($changed$iv$iv$iv2 >> 6) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    int i6 = ((384 >> 6) & 112) | 6;
                    RowScope $this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2462 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1546440872, "C488@20997L83,492@21190L10,489@21093L289:RcloneDestinationsScreen.kt#dyv0on");
                    IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, ($dirty & 14) | 432 | (($dirty << 3) & 7168), 0);
                    TextKt.Text--4IGK_g(label, RowScope.weight$default($this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2462, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null), tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (($dirty >> 3) & 14) | ($dirty & 896), 3120, 55288);
                    $composer2.startReplaceGroup(504316787);
                    ComposerKt.sourceInformation($composer2, "*500@21499L10,501@21563L11,498@21427L280");
                    if (trailing2 != null) {
                        String it = trailing2;
                        TextKt.Text--4IGK_g(it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 3072, 57336);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.startReplaceGroup(-798863573);
                    ComposerKt.sourceInformation($composer2, "513@21963L11,508@21771L234");
                    if (showDivider) {
                        BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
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
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv2);
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
                int i7 = ($changed$iv$iv$iv2 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i8 = ((384 >> 6) & 112) | 6;
                RowScope $this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2463 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1546440872, "C488@20997L83,492@21190L10,489@21093L289:RcloneDestinationsScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, ($dirty & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.Text--4IGK_g(label, RowScope.weight$default($this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2463, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null), tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (($dirty >> 3) & 14) | ($dirty & 896), 3120, 55288);
                $composer2.startReplaceGroup(504316787);
                ComposerKt.sourceInformation($composer2, "*500@21499L10,501@21563L11,498@21427L280");
                if (trailing2 != null) {
                    String it2 = trailing2;
                    TextKt.Text--4IGK_g(it2, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 3072, 57336);
                    Unit unit3 = Unit.INSTANCE;
                    Unit unit4 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-798863573);
                ComposerKt.sourceInformation($composer2, "513@21963L11,508@21771L234");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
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
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i9 = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i10 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1004047991, "C481@20715L1016:RcloneDestinationsScreen.kt#dyv0on");
            Modifier modifier$iv3 = PaddingKt.padding-VpY3zN4(ClickableKt.clickable-oSLSa3U$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), enabled, (String) null, (Role) null, (MutableInteractionSource) null, function0, 14, (Object) null), Dp.constructor-impl(14), Dp.constructor-impl(12));
            Alignment.Vertical verticalAlignment$iv2 = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv3 = (384 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer2, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer2, modifier$iv3);
            factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(factory$iv$iv$iv);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer2);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
                int i11 = ($changed$iv$iv$iv3 >> 6) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                int i12 = ((384 >> 6) & 112) | 6;
                RowScope $this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2464 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -1546440872, "C488@20997L83,492@21190L10,489@21093L289:RcloneDestinationsScreen.kt#dyv0on");
                IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, ($dirty & 14) | 432 | (($dirty << 3) & 7168), 0);
                TextKt.Text--4IGK_g(label, RowScope.weight$default($this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2464, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null), tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (($dirty >> 3) & 14) | ($dirty & 896), 3120, 55288);
                $composer2.startReplaceGroup(504316787);
                ComposerKt.sourceInformation($composer2, "*500@21499L10,501@21563L11,498@21427L280");
                if (trailing2 != null) {
                    String it3 = trailing2;
                    TextKt.Text--4IGK_g(it3, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 3072, 57336);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer2.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.startReplaceGroup(-798863573);
                ComposerKt.sourceInformation($composer2, "513@21963L11,508@21771L234");
                if (showDivider) {
                    BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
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
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv3);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i13 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i14 = ((384 >> 6) & 112) | 6;
            RowScope $this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2465 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -1546440872, "C488@20997L83,492@21190L10,489@21093L289:RcloneDestinationsScreen.kt#dyv0on");
            IconKt.Icon-ww6aTOc(icon, (String) null, SizeKt.size-3ABfNKs(Modifier.Companion, Dp.constructor-impl(20)), tint, $composer2, ($dirty & 14) | 432 | (($dirty << 3) & 7168), 0);
            TextKt.Text--4IGK_g(label, RowScope.weight$default($this$FolderPickerRow_TgFrcIs_u24lambda_u2463_u24lambda_u2465, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(10), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null), tint, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getMiddleEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodyLarge(), $composer2, (($dirty >> 3) & 14) | ($dirty & 896), 3120, 55288);
            $composer2.startReplaceGroup(504316787);
            ComposerKt.sourceInformation($composer2, "*500@21499L10,501@21563L11,498@21427L280");
            if (trailing2 != null) {
                String it4 = trailing2;
                TextKt.Text--4IGK_g(it4, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, Dp.constructor-impl(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer2, MaterialTheme.$stable).getBodySmall(), $composer2, 48, 3072, 57336);
                Unit unit7 = Unit.INSTANCE;
                Unit unit8 = Unit.INSTANCE;
            }
            $composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.startReplaceGroup(-798863573);
            ComposerKt.sourceInformation($composer2, "513@21963L11,508@21771L234");
            if (showDivider) {
                BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.height-3ABfNKs(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), Dp.constructor-impl(14), 0.0f, 0.0f, 0.0f, 14, (Object) null), Dp.constructor-impl((float) 0.5d)), MaterialTheme.INSTANCE.getColorScheme($composer2, MaterialTheme.$stable).getOutlineVariant-0d7_KjU(), (Shape) null, 2, (Object) null), $composer2, 0);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final String str2 = trailing2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda3
                public final Object invoke(Object obj, Object obj2) {
                    return RcloneDestinationsScreenKt.FolderPickerRow_TgFrcIs$lambda$64(icon, label, tint, enabled, showDivider, function0, str2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void FolderBrowser(RcloneDestinationsViewModel vm, Function1<? super String, Unit> function1, Composer $composer, final int $changed) {
        Function0 factory$iv$iv$iv;
        Function0 factory$iv$iv$iv2;
        Function0 factory$iv$iv$iv3;
        Composer $composer2;
        Composer $composer3;
        final MutableState newFolderName$delegate;
        final RcloneDestinationsViewModel rcloneDestinationsViewModel = vm;
        final Function1<? super String, Unit> function2 = function1;
        Intrinsics.checkNotNullParameter(rcloneDestinationsViewModel, "vm");
        Intrinsics.checkNotNullParameter(function2, "onSaved");
        Composer $composer4 = $composer.startRestartGroup(-440706072);
        ComposerKt.sourceInformation($composer4, "C(FolderBrowser)P(1)521@22154L16,522@22195L16,523@22238L16,526@22310L34,527@22370L31,529@22407L5156,644@27642L45,654@28121L655,667@28806L194,646@27793L298,643@27598L1413:RcloneDestinationsScreen.kt#dyv0on");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changedInstance(rcloneDestinationsViewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changedInstance(function2) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer4.getSkipping()) {
            $composer4.skipToGroupEnd();
            $composer3 = $composer4;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-440706072, $dirty2, -1, "com.openminis.app.ui.settings.backup.FolderBrowser (RcloneDestinationsScreen.kt:520)");
            }
            State browse$delegate = SnapshotStateKt.collectAsState(vm.getBrowse(), (CoroutineContext) null, $composer4, 0, 1);
            State busy$delegate = SnapshotStateKt.collectAsState(vm.getBusy(), (CoroutineContext) null, $composer4, 0, 1);
            State error$delegate = SnapshotStateKt.collectAsState(vm.getError(), (CoroutineContext) null, $composer4, 0, 1);
            final RcloneDestinationsViewModel.BrowseState b = FolderBrowser$lambda$65(browse$delegate);
            if (b == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer4.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda4
                        public final Object invoke(Object obj, Object obj2) {
                            return RcloneDestinationsScreenKt.FolderBrowser$lambda$68(rcloneDestinationsViewModel, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            $composer4.startReplaceGroup(-1032380937);
            ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv = $composer4.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final MutableState showNewFolder$delegate = (MutableState) it$iv;
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-1032379020);
            ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv2 = $composer4.rememberedValue();
            if (it$iv2 == Composer.Companion.getEmpty()) {
                Object value$iv2 = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy) null, 2, (Object) null);
                $composer4.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            MutableState newFolderName$delegate2 = (MutableState) it$iv2;
            $composer4.endReplaceGroup();
            Modifier modifier$iv = PaddingKt.padding-3ABfNKs(Modifier.Companion, Dp.constructor-impl(16));
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer4, modifier$iv);
            Function0 factory$iv$iv$iv4 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv = (($changed$iv$iv << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer4.createNode(factory$iv$iv$iv);
            } else {
                factory$iv$iv$iv = factory$iv$iv$iv4;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), block$iv$iv$iv);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int i = ($changed$iv$iv$iv >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -826333349, "C530@22454L50,530@22528L10,530@22449L102,537@22943L1182,572@24581L11,567@24364L1933,611@26307L30,616@26612L304,612@26346L716,627@27115L22,626@27072L227:RcloneDestinationsScreen.kt#dyv0on");
            TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_choose_folder, $composer4, 0), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getTitleMedium(), $composer4, 0, 0, 65534);
            Modifier modifier$iv2 = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
            Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart($composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv2 = (390 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv2 = ComposedModifierKt.materializeModifier($composer4, modifier$iv2);
            Function0 factory$iv$iv$iv5 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer4.createNode(factory$iv$iv$iv2);
            } else {
                factory$iv$iv$iv2 = factory$iv$iv$iv5;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv2 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), block$iv$iv$iv2);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv2, materialized$iv$iv2, ComposeUiNode.Companion.getSetModifier());
            int i3 = ($changed$iv$iv$iv2 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            int i4 = ((390 >> 6) & 112) | 6;
            RowScope $this$FolderBrowser_u24lambda_u2492_u24lambda_u2477 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -86307271, "C543@23189L10,552@23671L11,541@23100L679,555@23813L24,555@23792L323:RcloneDestinationsScreen.kt#dyv0on");
            TextKt.Text--4IGK_g("/" + StringsKt.trimStart(b.getPath(), new char[]{'/'}), PaddingKt.padding-VpY3zN4(BackgroundKt.background-bw27NRU$default(ClipKt.clip(RowScope.weight$default($this$FolderBrowser_u24lambda_u2492_u24lambda_u2477, Modifier.Companion, 1.0f, false, 2, (Object) null), RoundedCornerShapeKt.RoundedCornerShape(50)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), (Shape) null, 2, (Object) null), Dp.constructor-impl(12), Dp.constructor-impl(6)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.Companion.getStartEllipsis-gIe3tQ8(), false, 1, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 0, 3120, 55292);
            $composer4.startReplaceGroup(-418404277);
            ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            Object it$iv3 = $composer4.rememberedValue();
            if (it$iv3 == Composer.Companion.getEmpty()) {
                Object value$iv3 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda5
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$77$lambda$76$lambda$75(showNewFolder$delegate);
                    }
                };
                $composer4.updateRememberedValue(value$iv3);
                it$iv3 = value$iv3;
            }
            $composer4.endReplaceGroup();
            IconButtonKt.IconButton((Function0) it$iv3, (Modifier) null, !FolderBrowser$lambda$66(busy$delegate), (IconButtonColors) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m126getLambda8$app_githubDebug(), $composer4, 196614, 26);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            Modifier modifier$iv3 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(4), 0.0f, 0.0f, 13, (Object) null), RoundedCornerShapeKt.RoundedCornerShape-0680j_4(OmegaRadius.INSTANCE.getSmall-D9Ej5fM())), Color.copy-wmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getSurfaceVariant-0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, (Object) null), (Shape) null, 2, (Object) null);
            ComposerKt.sourceInformationMarkerStart($composer4, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.Companion.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv3 = (0 << 3) & 112;
            ComposerKt.sourceInformationMarkerStart($composer4, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode($composer4, 0));
            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv3 = ComposedModifierKt.materializeModifier($composer4, modifier$iv3);
            Function0 factory$iv$iv$iv6 = ComposeUiNode.Companion.getConstructor();
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 6) & 896) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer4.createNode(factory$iv$iv$iv3);
            } else {
                factory$iv$iv$iv3 = factory$iv$iv$iv6;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.constructor-impl($composer4);
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.Companion.getSetMeasurePolicy());
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
            Function2 block$iv$iv$iv3 = ComposeUiNode.Companion.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), block$iv$iv$iv3);
            }
            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv3, materialized$iv$iv3, ComposeUiNode.Companion.getSetModifier());
            int i5 = ($changed$iv$iv$iv3 >> 6) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScope columnScope2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, -84612966, "C:RcloneDestinationsScreen.kt#dyv0on");
            $composer4.startReplaceGroup(-418372503);
            ComposerKt.sourceInformation($composer4, "579@24934L39,580@25016L11,583@25144L54,577@24836L381");
            if (b.getPath().length() > 0) {
                ImageVector northWest = NorthWestKt.getNorthWest(Icons.Outlined.INSTANCE);
                String strStringResource = StringResources_androidKt.stringResource(R.string.backup_dest_up, $composer4, 0);
                long j = MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getPrimary-0d7_KjU();
                boolean z = !FolderBrowser$lambda$66(busy$delegate);
                $composer4.startReplaceGroup(-418361655);
                ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                rcloneDestinationsViewModel = vm;
                $composer2 = $composer4;
                boolean invalid$iv = $composer2.changedInstance(rcloneDestinationsViewModel) | $composer2.changedInstance(b);
                Object value$iv4 = $composer4.rememberedValue();
                if (invalid$iv || value$iv4 == Composer.Companion.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda6
                        public final Object invoke() {
                            return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$84$lambda$79$lambda$78(rcloneDestinationsViewModel, b);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv4);
                }
                $composer4.endReplaceGroup();
                m143FolderPickerRowTgFrcIs(northWest, strStringResource, j, z, true, (Function0) value$iv4, null, $composer4, 24576, 64);
            } else {
                rcloneDestinationsViewModel = vm;
                $composer2 = $composer4;
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-418357524);
            ComposerKt.sourceInformation($composer4, "*591@25448L11,597@25826L29,588@25300L574");
            Iterable $this$forEachIndexed$iv = b.getEntries();
            int $i$f$forEachIndexed = 0;
            int index$iv = 0;
            for (Object item$iv : $this$forEachIndexed$iv) {
                int index$iv2 = index$iv + 1;
                if (index$iv < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Iterable $this$forEachIndexed$iv2 = $this$forEachIndexed$iv;
                final RcloneBrowser.Entry entry = (RcloneBrowser.Entry) item$iv;
                int i7 = index$iv;
                ImageVector folder = FolderKt.getFolder(Icons.Outlined.INSTANCE);
                String name = entry.getName();
                int $i$f$forEachIndexed2 = $i$f$forEachIndexed;
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                int $changed$iv$iv$iv4 = $changed$iv$iv$iv3;
                int $changed$iv$iv$iv5 = MaterialTheme.$stable;
                long j2 = materialTheme.getColorScheme($composer4, $changed$iv$iv$iv5).getPrimary-0d7_KjU();
                boolean z2 = !FolderBrowser$lambda$66(busy$delegate);
                boolean z3 = i7 < CollectionsKt.getLastIndex(b.getEntries());
                Long modified = entry.getModified();
                String timestamp = modified != null ? BackupAndRestoreScreenKt.formatTimestamp(modified.longValue()) : null;
                $composer4.startReplaceGroup(1902387567);
                ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changedInstance(rcloneDestinationsViewModel) | $composer2.changed(entry);
                Object it$iv4 = $composer4.rememberedValue();
                if (invalid$iv2 || it$iv4 == Composer.Companion.getEmpty()) {
                    Object value$iv5 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda7
                        public final Object invoke() {
                            return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$84$lambda$83$lambda$82$lambda$81(rcloneDestinationsViewModel, entry);
                        }
                    };
                    $composer4.updateRememberedValue(value$iv5);
                    it$iv4 = value$iv5;
                }
                $composer4.endReplaceGroup();
                m143FolderPickerRowTgFrcIs(folder, name, j2, z2, z3, (Function0) it$iv4, timestamp, $composer4, 0, 0);
                index$iv = index$iv2;
                $this$forEachIndexed$iv = $this$forEachIndexed$iv2;
                $i$f$forEachIndexed = $i$f$forEachIndexed2;
                $changed$iv$iv$iv3 = $changed$iv$iv$iv4;
            }
            $composer4.endReplaceGroup();
            $composer4.startReplaceGroup(-418337068);
            ComposerKt.sourceInformation($composer4, "603@25980L50,604@26074L11,605@26146L10,602@25954L319");
            if (b.getEntries().isEmpty() && !FolderBrowser$lambda$66(busy$delegate)) {
                TextKt.Text--4IGK_g(StringResources_androidKt.stringResource(R.string.backup_dest_no_subfolders, $composer4, 0), PaddingKt.padding-VpY3zN4(Modifier.Companion, Dp.constructor-impl(14), Dp.constructor-impl(12)), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getOnSurfaceVariant-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodyMedium(), $composer4, 48, 0, 65528);
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            SpacerKt.Spacer(SizeKt.height-3ABfNKs(Modifier.Companion, Dp.constructor-impl(12)), $composer4, 6);
            boolean z4 = !FolderBrowser$lambda$66(busy$delegate);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null);
            $composer4.startReplaceGroup(-1550548156);
            ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer2.changedInstance(b) | $composer2.changedInstance(rcloneDestinationsViewModel) | (($dirty2 & 112) == 32);
            Object it$iv5 = $composer4.rememberedValue();
            if (invalid$iv3 || it$iv5 == Composer.Companion.getEmpty()) {
                function2 = function1;
                Object value$iv6 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda8
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$88$lambda$87(b, rcloneDestinationsViewModel, function2);
                    }
                };
                $composer4.updateRememberedValue(value$iv6);
                it$iv5 = value$iv6;
            } else {
                function2 = function1;
            }
            $composer4.endReplaceGroup();
            MinisButtonKt.MinisButton((Function0) it$iv5, modifierFillMaxWidth$default, z4, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m127getLambda9$app_githubDebug(), $composer4, 805306416, 504);
            boolean z5 = !FolderBrowser$lambda$66(busy$delegate);
            Modifier modifier = PaddingKt.padding-qDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, (Object) null), 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null);
            $composer4.startReplaceGroup(-1550532342);
            ComposerKt.sourceInformation($composer4, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer2.changedInstance(rcloneDestinationsViewModel);
            Object it$iv6 = $composer4.rememberedValue();
            if (invalid$iv4 || it$iv6 == Composer.Companion.getEmpty()) {
                Object value$iv7 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda9
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$90$lambda$89(rcloneDestinationsViewModel);
                    }
                };
                $composer4.updateRememberedValue(value$iv7);
                it$iv6 = value$iv7;
            }
            $composer4.endReplaceGroup();
            MinisButtonKt.MinisOutlinedButton((Function0) it$iv6, modifier, z5, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m115getLambda10$app_githubDebug(), $composer4, 805306416, 504);
            String it = FolderBrowser$lambda$67(error$delegate);
            $composer4.startReplaceGroup(-1550525691);
            ComposerKt.sourceInformation($composer4, "*635@27398L11,636@27455L10,633@27334L213");
            if (it != null) {
                TextKt.Text--4IGK_g(it, PaddingKt.padding-qDBjuR0$default(Modifier.Companion, 0.0f, Dp.constructor-impl(8), 0.0f, 0.0f, 13, (Object) null), MaterialTheme.INSTANCE.getColorScheme($composer4, MaterialTheme.$stable).getError-0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1) null, MaterialTheme.INSTANCE.getTypography($composer4, MaterialTheme.$stable).getBodySmall(), $composer4, 48, 0, 65528);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (FolderBrowser$lambda$70(showNewFolder$delegate)) {
                $composer2.startReplaceGroup(-1032210302);
                ComposerKt.sourceInformation($composer2, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                Composer $this$cache$iv = $composer2;
                Object it$iv7 = $this$cache$iv.rememberedValue();
                if (it$iv7 == Composer.Companion.getEmpty()) {
                    newFolderName$delegate = newFolderName$delegate2;
                    Object value$iv8 = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda10
                        public final Object invoke() {
                            return RcloneDestinationsScreenKt.FolderBrowser$lambda$94$lambda$93(showNewFolder$delegate, newFolderName$delegate);
                        }
                    };
                    $this$cache$iv.updateRememberedValue(value$iv8);
                    it$iv7 = value$iv8;
                } else {
                    newFolderName$delegate = newFolderName$delegate2;
                }
                $composer2.endReplaceGroup();
                $composer3 = $composer2;
                AndroidAlertDialog_androidKt.AlertDialog-Oix01E0((Function0) it$iv7, ComposableLambdaKt.rememberComposableLambda(-845596363, true, new AnonymousClass3(rcloneDestinationsViewModel, newFolderName$delegate, showNewFolder$delegate), $composer2, 54), (Modifier) null, ComposableLambdaKt.rememberComposableLambda(-347039561, true, new AnonymousClass4(showNewFolder$delegate, newFolderName$delegate), $composer2, 54), (Function2) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m118getLambda13$app_githubDebug(), ComposableLambdaKt.rememberComposableLambda(400795642, true, new AnonymousClass5(newFolderName$delegate), $composer2, 54), (Shape) null, 0L, 0L, 0L, 0L, 0.0f, (DialogProperties) null, $composer3, 1772598, 0, 16276);
            } else {
                $composer3 = $composer2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            scopeUpdateScopeEndRestartGroup2.updateScope(new Function2() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda12
                public final Object invoke(Object obj, Object obj2) {
                    return RcloneDestinationsScreenKt.FolderBrowser$lambda$95(rcloneDestinationsViewModel, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final RcloneDestinationsViewModel.BrowseState FolderBrowser$lambda$65(State<RcloneDestinationsViewModel.BrowseState> state) {
        Object thisObj$iv = state.getValue();
        return (RcloneDestinationsViewModel.BrowseState) thisObj$iv;
    }

    private static final boolean FolderBrowser$lambda$66(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    private static final String FolderBrowser$lambda$67(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    private static final boolean FolderBrowser$lambda$70(MutableState<Boolean> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FolderBrowser$lambda$71(MutableState<Boolean> mutableState, boolean z) {
        Object value$iv = Boolean.valueOf(z);
        mutableState.setValue(value$iv);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String FolderBrowser$lambda$73(MutableState<String> mutableState) {
        State $this$getValue$iv = (State) mutableState;
        return (String) $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FolderBrowser$lambda$74(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$77$lambda$76$lambda$75(MutableState $showNewFolder$delegate) {
        FolderBrowser$lambda$71($showNewFolder$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$84$lambda$79$lambda$78(RcloneDestinationsViewModel $vm, RcloneDestinationsViewModel.BrowseState $b) {
        $vm.navigateTo(StringsKt.substringBeforeLast($b.getPath(), '/', ""));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$84$lambda$83$lambda$82$lambda$81(RcloneDestinationsViewModel $vm, RcloneBrowser.Entry $entry) {
        $vm.navigateTo($entry.getPath());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$88$lambda$87(final RcloneDestinationsViewModel.BrowseState $b, RcloneDestinationsViewModel $vm, final Function1 $onSaved) {
        if ($b.getExisting()) {
            $vm.applyFolder($b.getPath(), new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda16
                public final Object invoke(Object obj) {
                    return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$88$lambda$87$lambda$85($onSaved, (RcloneRemoteStore.Remote) obj);
                }
            });
        } else {
            $vm.savePending($b.getPath(), new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$$ExternalSyntheticLambda17
                public final Object invoke() {
                    return RcloneDestinationsScreenKt.FolderBrowser$lambda$92$lambda$88$lambda$87$lambda$86($onSaved, $b);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$88$lambda$87$lambda$85(Function1 $onSaved, RcloneRemoteStore.Remote it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $onSaved.invoke(it.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$88$lambda$87$lambda$86(Function1 $onSaved, RcloneDestinationsViewModel.BrowseState $b) {
        $onSaved.invoke($b.getRemote().getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$92$lambda$90$lambda$89(RcloneDestinationsViewModel $vm) {
        $vm.cancelPending();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FolderBrowser$lambda$94$lambda$93(MutableState $showNewFolder$delegate, MutableState $newFolderName$delegate) {
        FolderBrowser$lambda$71($showNewFolder$delegate, false);
        $newFolderName$delegate.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$FolderBrowser$5, reason: invalid class name */
    /* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $newFolderName$delegate;

        AnonymousClass5(MutableState<String> mutableState) {
            this.$newFolderName$delegate = mutableState;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C649@27909L22,647@27811L266:RcloneDestinationsScreen.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(400795642, $changed, -1, "com.openminis.app.ui.settings.backup.FolderBrowser.<anonymous> (RcloneDestinationsScreen.kt:647)");
                }
                String strFolderBrowser$lambda$73 = RcloneDestinationsScreenKt.FolderBrowser$lambda$73(this.$newFolderName$delegate);
                $composer.startReplaceGroup(-1550506934);
                ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                final MutableState<String> mutableState = this.$newFolderName$delegate;
                Object it$iv = $composer.rememberedValue();
                if (it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$FolderBrowser$5$$ExternalSyntheticLambda0
                        public final Object invoke(Object obj) {
                            return RcloneDestinationsScreenKt.AnonymousClass5.invoke$lambda$1$lambda$0(mutableState, (String) obj);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                $composer.endReplaceGroup();
                OutlinedTextFieldKt.OutlinedTextField(strFolderBrowser$lambda$73, (Function1) it$iv, (Modifier) null, false, false, (TextStyle) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m119getLambda14$app_githubDebug(), (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, $composer, 1572912, 12582912, 0, 8257468);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $newFolderName$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            RcloneDestinationsScreenKt.FolderBrowser$lambda$74($newFolderName$delegate, it);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$FolderBrowser$3, reason: invalid class name */
    /* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass3 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $newFolderName$delegate;
        final /* synthetic */ MutableState<Boolean> $showNewFolder$delegate;
        final /* synthetic */ RcloneDestinationsViewModel $vm;

        AnonymousClass3(RcloneDestinationsViewModel rcloneDestinationsViewModel, MutableState<String> mutableState, MutableState<Boolean> mutableState2) {
            this.$vm = rcloneDestinationsViewModel;
            this.$newFolderName$delegate = mutableState;
            this.$showNewFolder$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C660@28473L151,659@28426L336:RcloneDestinationsScreen.kt#dyv0on");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-845596363, $changed, -1, "com.openminis.app.ui.settings.backup.FolderBrowser.<anonymous> (RcloneDestinationsScreen.kt:659)");
                }
                $composer.startReplaceGroup(-1550488757);
                ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$vm);
                final RcloneDestinationsViewModel rcloneDestinationsViewModel = this.$vm;
                final MutableState<String> mutableState = this.$newFolderName$delegate;
                final MutableState<Boolean> mutableState2 = this.$showNewFolder$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.Companion.getEmpty()) {
                    Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$FolderBrowser$3$$ExternalSyntheticLambda0
                        public final Object invoke() {
                            return RcloneDestinationsScreenKt.AnonymousClass3.invoke$lambda$1$lambda$0(rcloneDestinationsViewModel, mutableState, mutableState2);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                    it$iv = value$iv;
                }
                Function0 function0 = (Function0) it$iv;
                $composer.endReplaceGroup();
                MinisButtonKt.MinisTextButton(function0, (Modifier) null, StringsKt.trim(RcloneDestinationsScreenKt.FolderBrowser$lambda$73(this.$newFolderName$delegate)).toString().length() > 0, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m116getLambda11$app_githubDebug(), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RcloneDestinationsViewModel $vm, MutableState $newFolderName$delegate, MutableState $showNewFolder$delegate) {
            $vm.createFolder(StringsKt.trim(RcloneDestinationsScreenKt.FolderBrowser$lambda$73($newFolderName$delegate)).toString());
            RcloneDestinationsScreenKt.FolderBrowser$lambda$71($showNewFolder$delegate, false);
            RcloneDestinationsScreenKt.FolderBrowser$lambda$74($newFolderName$delegate, "");
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$FolderBrowser$4, reason: invalid class name */
    /* JADX INFO: compiled from: RcloneDestinationsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<String> $newFolderName$delegate;
        final /* synthetic */ MutableState<Boolean> $showNewFolder$delegate;

        AnonymousClass4(MutableState<Boolean> mutableState, MutableState<String> mutableState2) {
            this.$showNewFolder$delegate = mutableState;
            this.$newFolderName$delegate = mutableState2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            invoke((Composer) p1, ((Number) p2).intValue());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(MutableState $showNewFolder$delegate, MutableState $newFolderName$delegate) {
            RcloneDestinationsScreenKt.FolderBrowser$lambda$71($showNewFolder$delegate, false);
            RcloneDestinationsScreenKt.FolderBrowser$lambda$74($newFolderName$delegate, "");
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C668@28850L45,668@28824L162:RcloneDestinationsScreen.kt#dyv0on");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-347039561, $changed, -1, "com.openminis.app.ui.settings.backup.FolderBrowser.<anonymous> (RcloneDestinationsScreen.kt:668)");
            }
            $composer.startReplaceGroup(-1550476799);
            ComposerKt.sourceInformation($composer, "CC(remember):RcloneDestinationsScreen.kt#9igjgp");
            final MutableState<Boolean> mutableState = this.$showNewFolder$delegate;
            final MutableState<String> mutableState2 = this.$newFolderName$delegate;
            Object it$iv = $composer.rememberedValue();
            if (it$iv == Composer.Companion.getEmpty()) {
                Object value$iv = new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsScreenKt$FolderBrowser$4$$ExternalSyntheticLambda0
                    public final Object invoke() {
                        return RcloneDestinationsScreenKt.AnonymousClass4.invoke$lambda$1$lambda$0(mutableState, mutableState2);
                    }
                };
                $composer.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            $composer.endReplaceGroup();
            MinisButtonKt.MinisTextButton((Function0) it$iv, (Modifier) null, false, (Shape) null, (ButtonColors) null, (ButtonElevation) null, (BorderStroke) null, (PaddingValues) null, (MutableInteractionSource) null, ComposableSingletons$RcloneDestinationsScreenKt.INSTANCE.m117getLambda12$app_githubDebug(), $composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    }
}
