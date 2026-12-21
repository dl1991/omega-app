package com.openminis.app.ui.settings.backup;

import androidx.autofill.HintConstants;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.res.StringResources_androidKt;
import com.mibot.core.cap.phone.AppAfterTask;
import com.openminis.app.R;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: BackupDestinationDetail.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0016J\u000e\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u001dJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0002\u0010\u001fR/\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00058F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010¨\u0006 "}, d2 = {"Lcom/openminis/app/ui/settings/backup/DestinationDetailNav;", "", "<init>", "()V", "<set-?>", "", HintConstants.AUTOFILL_HINT_NAME, "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", "name$delegate", "Landroidx/compose/runtime/MutableState;", "", "editingConnection", "getEditingConnection", "()Z", "setEditingConnection", "(Z)V", "editingConnection$delegate", "isOpen", AbstractCircuitBreaker.PROPERTY_NAME, "", "destination", "renamed", "to", AppAfterTask.CLOSE, "back", "vm", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;", ChatSearchUnits.TITLE, "(Landroidx/compose/runtime/Composer;I)Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DestinationDetailNav {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: name$delegate, reason: from kotlin metadata */
    private final MutableState name = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);

    /* JADX INFO: renamed from: editingConnection$delegate, reason: from kotlin metadata */
    private final MutableState editingConnection = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    private final void setName(String str) {
        MutableState $this$setValue$iv = this.name;
        $this$setValue$iv.setValue(str);
    }

    public final String getName() {
        State $this$getValue$iv = this.name;
        return (String) $this$getValue$iv.getValue();
    }

    public final boolean getEditingConnection() {
        State $this$getValue$iv = this.editingConnection;
        return ((Boolean) $this$getValue$iv.getValue()).booleanValue();
    }

    public final void setEditingConnection(boolean z) {
        MutableState $this$setValue$iv = this.editingConnection;
        $this$setValue$iv.setValue(Boolean.valueOf(z));
    }

    public final boolean isOpen() {
        return getName() != null;
    }

    public final void open(String destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        setName(destination);
        setEditingConnection(false);
    }

    public final void renamed(String to) {
        Intrinsics.checkNotNullParameter(to, "to");
        setName(to);
    }

    public final void close() {
        setName(null);
        setEditingConnection(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final void back(RcloneDestinationsViewModel vm) {
        boolean z;
        Intrinsics.checkNotNullParameter(vm, "vm");
        RcloneDestinationsViewModel.BrowseState value = vm.getBrowse().getValue();
        if (value != null) {
            z = value.getExisting();
        }
        if (!z) {
            if (getEditingConnection()) {
                vm.clearError();
                vm.clearCertificateRejection();
                setEditingConnection(false);
                return;
            } else {
                vm.clearError();
                close();
                return;
            }
        }
        vm.cancelPending();
    }

    public final String title(Composer $composer, int $changed) {
        String strStringResource;
        $composer.startReplaceGroup(-68979319);
        ComposerKt.sourceInformation($composer, "C(title)84@3078L58:BackupDestinationDetail.kt#dyv0on");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-68979319, $changed, -1, "com.openminis.app.ui.settings.backup.DestinationDetailNav.title (BackupDestinationDetail.kt:82)");
        }
        if (getName() == null) {
            strStringResource = null;
        } else {
            strStringResource = getEditingConnection() ? StringResources_androidKt.stringResource(R.string.backup_dest_edit_connection_title, $composer, 0) : getName();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        $composer.endReplaceGroup();
        return strStringResource;
    }
}
