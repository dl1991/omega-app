package com.openminis.app.ui.settings.backup;

import android.app.Application;
import androidx.autofill.HintConstants;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.web.WebScreen;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.openminis.app.R;
import com.openminis.app.backup.remote.RcloneBridge;
import com.openminis.app.backup.remote.RcloneBrowser;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0003OPQB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\u0006\u0010\"\u001a\u00020 J\u0016\u0010#\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0011J\u000e\u0010&\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0015J\u000e\u0010'\u001a\u00020\u00112\u0006\u0010$\u001a\u00020\u0015J*\u0010(\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00152\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 0+JF\u0010,\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u00112\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 0+JH\u00102\u001a\u00020 2\u0006\u0010$\u001a\u00020\u001528\u00103\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b5\u0012\b\b$\u0012\u0004\b\b(6\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b5\u0012\b\b$\u0012\u0004\b\b(7\u0012\u0004\u0012\u00020 04J\u000e\u00108\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0015J\"\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020\u00152\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020 0+J\u0018\u0010;\u001a\u0004\u0018\u00010\u00152\u0006\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u0015J\u0010\u0010>\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0015H\u0002J\u0010\u0010@\u001a\u00020\u00152\u0006\u0010=\u001a\u00020\u0015H\u0002JN\u0010A\u001a\u00020 2\u0006\u0010B\u001a\u00020\u00152\u0006\u0010C\u001a\u00020\u00152\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150.2\u0006\u0010D\u001a\u00020\u00152\b\b\u0002\u00101\u001a\u00020\u00112\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010FJ\u000e\u0010G\u001a\u00020 2\u0006\u0010:\u001a\u00020\u0015J\u000e\u0010H\u001a\u00020 2\u0006\u0010$\u001a\u00020\u0015J\u001c\u0010I\u001a\u00020 2\u0006\u0010:\u001a\u00020\u00152\f\u0010*\u001a\b\u0012\u0004\u0012\u00020 0FJ\u001a\u0010J\u001a\u00020 2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 0+J\u0006\u0010K\u001a\u00020 J@\u0010M\u001a\u00020 2\u0006\u0010$\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00152\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150.2\b\u0010/\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u00101\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\r¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR\u0010\u0010L\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", KnowledgeIndex.APP, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "store", "Lcom/openminis/app/backup/remote/RcloneRemoteStore;", "_remotes", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "remotes", "Lkotlinx/coroutines/flow/StateFlow;", "getRemotes", "()Lkotlinx/coroutines/flow/StateFlow;", "_busy", "", "busy", "getBusy", "_error", "", "error", "getError", "_browse", "Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel$BrowseState;", "browse", "getBrowse", "_certificateRejected", "certificateRejected", "getCertificateRejected", "refresh", "", "clearError", "clearCertificateRejection", "setEnabled", HintConstants.AUTOFILL_HINT_NAME, "on", "remove", "hasSecret", "rename", "newName", "onDone", "Lkotlin/Function1;", "saveConnection", "values", "", "secret", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$SecretEdit;", "allowInsecureTLS", "testConnection", "onResult", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "ok", "message", "browseExisting", "applyFolder", "path", "addLocalFolder", RcloneRemoteStore.PARAM_TREE_URI, "displayPath", "prettyTreePath", "treeDocumentId", "uniqueLocalName", "connectAndBrowse", "backend", "displayName", "startPath", "onConnected", "Lkotlin/Function0;", "navigateTo", "createFolder", "savePending", "saveConnected", "cancelPending", "pendingSecret", "registerEphemeral", "nonSecret", "BrowseState", "ProbeFailed", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RcloneDestinationsViewModel extends AndroidViewModel {
    private static final String TAG = "Rclone";
    private final MutableStateFlow<BrowseState> _browse;
    private final MutableStateFlow<Boolean> _busy;
    private final MutableStateFlow<Boolean> _certificateRejected;
    private final MutableStateFlow<String> _error;
    private final MutableStateFlow<List<RcloneRemoteStore.Remote>> _remotes;
    private final StateFlow<BrowseState> browse;
    private final StateFlow<Boolean> busy;
    private final StateFlow<Boolean> certificateRejected;
    private final StateFlow<String> error;
    private volatile String pendingSecret;
    private final StateFlow<List<RcloneRemoteStore.Remote>> remotes;
    private final RcloneRemoteStore store;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RcloneDestinationsViewModel(Application app) {
        super(app);
        Intrinsics.checkNotNullParameter(app, "app");
        this.store = new RcloneRemoteStore(app);
        this._remotes = StateFlowKt.MutableStateFlow(this.store.getRemotes());
        this.remotes = FlowKt.asStateFlow(this._remotes);
        this._busy = StateFlowKt.MutableStateFlow(false);
        this.busy = FlowKt.asStateFlow(this._busy);
        this._error = StateFlowKt.MutableStateFlow(null);
        this.error = FlowKt.asStateFlow(this._error);
        this._browse = StateFlowKt.MutableStateFlow(null);
        this.browse = FlowKt.asStateFlow(this._browse);
        this._certificateRejected = StateFlowKt.MutableStateFlow(false);
        this.certificateRejected = FlowKt.asStateFlow(this._certificateRejected);
    }

    public final StateFlow<List<RcloneRemoteStore.Remote>> getRemotes() {
        return this.remotes;
    }

    public final StateFlow<Boolean> getBusy() {
        return this.busy;
    }

    public final StateFlow<String> getError() {
        return this.error;
    }

    public final StateFlow<BrowseState> getBrowse() {
        return this.browse;
    }

    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J7\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u001f"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel$BrowseState;", "", "remote", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "path", "", "entries", "", "Lcom/openminis/app/backup/remote/RcloneBrowser$Entry;", "existing", "", "<init>", "(Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;Ljava/lang/String;Ljava/util/List;Z)V", "getRemote", "()Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "getPath", "()Ljava/lang/String;", "getEntries", "()Ljava/util/List;", "getExisting", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class BrowseState {
        public static final int $stable = 8;
        private final List<RcloneBrowser.Entry> entries;
        private final boolean existing;
        private final String path;
        private final RcloneRemoteStore.Remote remote;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BrowseState copy$default(BrowseState browseState, RcloneRemoteStore.Remote remote, String str, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                remote = browseState.remote;
            }
            if ((i & 2) != 0) {
                str = browseState.path;
            }
            if ((i & 4) != 0) {
                list = browseState.entries;
            }
            if ((i & 8) != 0) {
                z = browseState.existing;
            }
            return browseState.copy(remote, str, list, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final RcloneRemoteStore.Remote getRemote() {
            return this.remote;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final List<RcloneBrowser.Entry> component3() {
            return this.entries;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getExisting() {
            return this.existing;
        }

        public final BrowseState copy(RcloneRemoteStore.Remote remote, String path, List<RcloneBrowser.Entry> entries, boolean existing) {
            Intrinsics.checkNotNullParameter(remote, "remote");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new BrowseState(remote, path, entries, existing);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BrowseState)) {
                return false;
            }
            BrowseState browseState = (BrowseState) other;
            return Intrinsics.areEqual(this.remote, browseState.remote) && Intrinsics.areEqual(this.path, browseState.path) && Intrinsics.areEqual(this.entries, browseState.entries) && this.existing == browseState.existing;
        }

        public int hashCode() {
            return (((((this.remote.hashCode() * 31) + this.path.hashCode()) * 31) + this.entries.hashCode()) * 31) + Boolean.hashCode(this.existing);
        }

        public String toString() {
            return "BrowseState(remote=" + this.remote + ", path=" + this.path + ", entries=" + this.entries + ", existing=" + this.existing + ")";
        }

        public BrowseState(RcloneRemoteStore.Remote remote, String path, List<RcloneBrowser.Entry> entries, boolean existing) {
            Intrinsics.checkNotNullParameter(remote, "remote");
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.remote = remote;
            this.path = path;
            this.entries = entries;
            this.existing = existing;
        }

        public /* synthetic */ BrowseState(RcloneRemoteStore.Remote remote, String str, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(remote, str, list, (i & 8) != 0 ? false : z);
        }

        public final RcloneRemoteStore.Remote getRemote() {
            return this.remote;
        }

        public final String getPath() {
            return this.path;
        }

        public final List<RcloneBrowser.Entry> getEntries() {
            return this.entries;
        }

        public final boolean getExisting() {
            return this.existing;
        }
    }

    public final StateFlow<Boolean> getCertificateRejected() {
        return this.certificateRejected;
    }

    public final void refresh() {
        this._remotes.setValue(this.store.getRemotes());
    }

    public final void clearError() {
        this._error.setValue(null);
    }

    public final void clearCertificateRejection() {
        this._certificateRejected.setValue(false);
    }

    public final void setEnabled(String name, boolean on) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.store.setEnabled(name, on);
        refresh();
    }

    public final void remove(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.store.remove(name);
        refresh();
    }

    public final boolean hasSecret(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.store.hasSecret(name);
    }

    public final void rename(String name, String newName, Function1<? super RcloneRemoteStore.Remote, Unit> onDone) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (this._busy.getValue().booleanValue()) {
            return;
        }
        this._busy.setValue(true);
        this._error.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20101(onDone, name, newName, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$rename$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$rename$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
    static final class C20101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        final /* synthetic */ String $newName;
        final /* synthetic */ Function1<RcloneRemoteStore.Remote, Unit> $onDone;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20101(Function1<? super RcloneRemoteStore.Remote, Unit> function1, String str, String str2, Continuation<? super C20101> continuation) {
            super(2, continuation);
            this.$onDone = function1;
            this.$name = str;
            this.$newName = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20101(this.$onDone, this.$name, this.$newName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$rename$1$updated$1(RcloneDestinationsViewModel.this, this.$name, this.$newName, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objWithContext;
                            break;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        obj = (RcloneRemoteStore.Remote) obj;
                        RcloneDestinationsViewModel.this.refresh();
                        this.$onDone.invoke((RcloneRemoteStore.Remote) obj);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        obj = obj;
                        MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Couldn't rename the destination.";
                        }
                        mutableStateFlow.setValue(message);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void saveConnection(String name, Map<String, String> values, RcloneRemoteStore.SecretEdit secret, boolean allowInsecureTLS, Function1<? super RcloneRemoteStore.Remote, Unit> onDone) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(secret, "secret");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (this._busy.getValue().booleanValue()) {
            return;
        }
        this._busy.setValue(true);
        this._error.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20111(onDone, name, allowInsecureTLS, values, secret, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$saveConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$saveConnection$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {133}, m = "invokeSuspend", n = {}, s = {})
    static final class C20111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $allowInsecureTLS;
        final /* synthetic */ String $name;
        final /* synthetic */ Function1<RcloneRemoteStore.Remote, Unit> $onDone;
        final /* synthetic */ RcloneRemoteStore.SecretEdit $secret;
        final /* synthetic */ Map<String, String> $values;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20111(Function1<? super RcloneRemoteStore.Remote, Unit> function1, String str, boolean z, Map<String, String> map, RcloneRemoteStore.SecretEdit secretEdit, Continuation<? super C20111> continuation) {
            super(2, continuation);
            this.$onDone = function1;
            this.$name = str;
            this.$allowInsecureTLS = z;
            this.$values = map;
            this.$secret = secretEdit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20111(this.$onDone, this.$name, this.$allowInsecureTLS, this.$values, this.$secret, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String message;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$saveConnection$1$updated$1(RcloneDestinationsViewModel.this, this.$name, this.$values, this.$secret, this.$allowInsecureTLS, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objWithContext;
                            break;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        obj = (RcloneRemoteStore.Remote) obj;
                        RcloneDestinationsViewModel.this._certificateRejected.setValue(Boxing.boxBoolean(false));
                        RcloneDestinationsViewModel.this.refresh();
                        this.$onDone.invoke((RcloneRemoteStore.Remote) obj);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (ProbeFailed e) {
                        e = e;
                        obj = obj;
                        Throwable cause = e.getCause();
                        if (cause == null || (message = cause.getMessage()) == null) {
                            message = "Could not connect to the server.";
                        }
                        AppLogger.INSTANCE.error(RcloneDestinationsViewModel.TAG, "[Rclone] edit of '" + this.$name + "' not saved, connection failed: " + message);
                        RcloneDestinationsViewModel.this._error.setValue(RcloneDestinationsViewModel.this.getApplication().getString(R.string.backup_dest_edit_failed, new Object[]{message}));
                        if (!this.$allowInsecureTLS && RcloneRemoteStore.INSTANCE.looksLikeCertificateFailure(message)) {
                            RcloneDestinationsViewModel.this._certificateRejected.setValue(Boxing.boxBoolean(true));
                        }
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e2) {
                        e = e2;
                        obj = obj;
                        MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                        String message2 = e.getMessage();
                        if (message2 == null) {
                            message2 = "Couldn't save the connection.";
                        }
                        mutableStateFlow.setValue(message2);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (ProbeFailed e3) {
                e = e3;
            } catch (Exception e4) {
                e = e4;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/settings/backup/RcloneDestinationsViewModel$ProbeFailed;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(Ljava/lang/Exception;)V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class ProbeFailed extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProbeFailed(Exception cause) {
            super(cause.getMessage(), cause);
            Intrinsics.checkNotNullParameter(cause, "cause");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$testConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$testConnection$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {176}, m = "invokeSuspend", n = {}, s = {})
    static final class C20131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Boolean, String, Unit> $onResult;
        final /* synthetic */ RcloneRemoteStore.Remote $r;
        int label;
        final /* synthetic */ RcloneDestinationsViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20131(Function2<? super Boolean, ? super String, Unit> function2, RcloneDestinationsViewModel rcloneDestinationsViewModel, RcloneRemoteStore.Remote remote, Continuation<? super C20131> continuation) {
            super(2, continuation);
            this.$onResult = function2;
            this.this$0 = rcloneDestinationsViewModel;
            this.$r = remote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C20131(this.$onResult, this.this$0, this.$r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String str = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$testConnection$1$result$1(this.this$0, this.$r, null), this);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objWithContext;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object result = ((Result) $result).getValue();
            Function2<Boolean, String, Unit> function2 = this.$onResult;
            Boolean boolBoxBoolean = Boxing.boxBoolean(Result.m13182isSuccessimpl(result));
            Throwable it = Result.m13178exceptionOrNullimpl(result);
            if (it != null) {
                String message = it.getMessage();
                if (message == null) {
                    message = it.getClass().getSimpleName();
                }
                str = message;
            }
            function2.invoke(boolBoxBoolean, str);
            return Unit.INSTANCE;
        }
    }

    public final void testConnection(String name, Function2<? super Boolean, ? super String, Unit> onResult) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        RcloneRemoteStore.Remote r = this.store.remote(name);
        if (r == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20131(onResult, this, r, null), 3, null);
    }

    public final void browseExisting(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        RcloneRemoteStore.Remote r = this.store.remote(name);
        if (r == null || this._busy.getValue().booleanValue()) {
            return;
        }
        this._busy.setValue(true);
        this._error.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20061(r, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$browseExisting$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$browseExisting$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {197}, m = "invokeSuspend", n = {}, s = {})
    static final class C20061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RcloneRemoteStore.Remote $r;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20061(RcloneRemoteStore.Remote remote, Continuation<? super C20061> continuation) {
            super(2, continuation);
            this.$r = remote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20061(this.$r, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v10, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r10v14 */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r10v4 */
        /* JADX WARN: Type inference failed for: r10v5 */
        /* JADX WARN: Type inference failed for: r10v9 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r10;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$browseExisting$1$entries$1(RcloneDestinationsViewModel.this, this.$r, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r10 = objWithContext;
                            break;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            r10 = obj;
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        obj = (List) r10;
                        RcloneDestinationsViewModel.this._browse.setValue(new BrowseState(this.$r, this.$r.getListRoot(), obj, true));
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        obj = obj;
                        MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Could not open that folder.";
                        }
                        mutableStateFlow.setValue(message);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void applyFolder(String path, Function1<? super RcloneRemoteStore.Remote, Unit> onDone) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        BrowseState b = this._browse.getValue();
        if (b == null) {
            return;
        }
        this._busy.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(onDone, b, path, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$applyFolder$1, reason: invalid class name */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$applyFolder$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {216}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrowseState $b;
        final /* synthetic */ Function1<RcloneRemoteStore.Remote, Unit> $onDone;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(Function1<? super RcloneRemoteStore.Remote, Unit> function1, BrowseState browseState, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onDone = function1;
            this.$b = browseState;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new AnonymousClass1(this.$onDone, this.$b, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$applyFolder$1$updated$1(RcloneDestinationsViewModel.this, this.$b, this.$path, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj = objWithContext;
                            break;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        obj = (RcloneRemoteStore.Remote) obj;
                        RcloneDestinationsViewModel.this.refresh();
                        RcloneDestinationsViewModel.this._browse.setValue(null);
                        this.$onDone.invoke((RcloneRemoteStore.Remote) obj);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        obj = obj;
                        MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Could not save the folder.";
                        }
                        mutableStateFlow.setValue(message);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final String addLocalFolder(String treeUri, String displayPath) {
        Intrinsics.checkNotNullParameter(treeUri, "treeUri");
        Intrinsics.checkNotNullParameter(displayPath, "displayPath");
        String pretty = prettyTreePath(displayPath);
        String name = uniqueLocalName(pretty);
        try {
            this.store.addLocalFolder(name, treeUri, pretty);
            refresh();
            return name;
        } catch (Exception e) {
            MutableStateFlow<String> mutableStateFlow = this._error;
            String message = e.getMessage();
            if (message == null) {
                message = "Couldn't add that folder.";
            }
            mutableStateFlow.setValue(message);
            return null;
        }
    }

    private final String prettyTreePath(String treeDocumentId) {
        String strTrim = StringsKt.trim(StringsKt.substringAfter(treeDocumentId, AbstractJsonLexerKt.COLON, treeDocumentId), IOUtils.DIR_SEPARATOR_UNIX);
        if (StringsKt.isBlank(strTrim)) {
            strTrim = treeDocumentId;
        }
        return strTrim;
    }

    private final String uniqueLocalName(String displayPath) {
        String strSubstringAfterLast$default = StringsKt.substringAfterLast$default(StringsKt.trimEnd(displayPath, IOUtils.DIR_SEPARATOR_UNIX), IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringAfterLast$default)) {
            strSubstringAfterLast$default = "Folder";
        }
        String base = strSubstringAfterLast$default;
        Iterable $this$map$iv = this.store.getRemotes();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            RcloneRemoteStore.Remote it = (RcloneRemoteStore.Remote) item$iv$iv;
            destination$iv$iv.add(it.getName());
        }
        Set taken = CollectionsKt.toSet((List) destination$iv$iv);
        if (!taken.contains(base)) {
            return base;
        }
        int n = 2;
        while (taken.contains(base + StringUtils.SPACE + n)) {
            n++;
        }
        return base + StringUtils.SPACE + n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void connectAndBrowse$default(RcloneDestinationsViewModel rcloneDestinationsViewModel, String str, String str2, Map map, String str3, boolean z, Function0 function0, int i, Object obj) {
        boolean z2;
        Function0 function1;
        if ((i & 16) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        if ((i & 32) == 0) {
            function1 = function0;
        } else {
            function1 = null;
        }
        rcloneDestinationsViewModel.connectAndBrowse(str, str2, map, str3, z2, function1);
    }

    public final void connectAndBrowse(String backend, String displayName, Map<String, String> values, String startPath, boolean allowInsecureTLS, Function0<Unit> onConnected) {
        Intrinsics.checkNotNullParameter(backend, "backend");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(startPath, "startPath");
        if (this._busy.getValue().booleanValue()) {
            return;
        }
        this._busy.setValue(true);
        this._error.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20071(allowInsecureTLS, onConnected, values, backend, displayName, startPath, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$connectAndBrowse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$connectAndBrowse$1", f = "RcloneDestinationsViewModel.kt", i = {0}, l = {312}, m = "invokeSuspend", n = {"connected"}, s = {"I$0"})
    static final class C20071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $allowInsecureTLS;
        final /* synthetic */ String $backend;
        final /* synthetic */ String $displayName;
        final /* synthetic */ Function0<Unit> $onConnected;
        final /* synthetic */ String $startPath;
        final /* synthetic */ Map<String, String> $values;
        int I$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20071(boolean z, Function0<Unit> function0, Map<String, String> map, String str, String str2, String str3, Continuation<? super C20071> continuation) {
            super(2, continuation);
            this.$allowInsecureTLS = z;
            this.$onConnected = function0;
            this.$values = map;
            this.$backend = str;
            this.$displayName = str2;
            this.$startPath = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20071(this.$allowInsecureTLS, this.$onConnected, this.$values, this.$backend, this.$displayName, this.$startPath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v12, types: [kotlinx.coroutines.flow.MutableStateFlow] */
        /* JADX WARN: Type inference failed for: r2v2 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r5v1 */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v6 */
        /* JADX WARN: Type inference failed for: r5v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            ?? r5;
            ?? r0;
            Function0<Unit> function0;
            Object $result2;
            int i;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r2 = this.label;
            try {
                try {
                    switch (r2) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.I$0 = 0;
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$connectAndBrowse$1$candidate$1(this.$values, this.$backend, this.$allowInsecureTLS, RcloneDestinationsViewModel.this, this.$displayName, this.$startPath, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r5 = $result;
                            $result2 = objWithContext;
                            i = 0;
                            break;
                        case 1:
                            $result2 = $result;
                            int i2 = this.I$0;
                            ResultKt.throwOnFailure($result2);
                            i = i2;
                            r5 = $result2;
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        BrowseState candidate = (BrowseState) $result2;
                        RcloneDestinationsViewModel.this._browse.setValue(candidate);
                        r2 = RcloneDestinationsViewModel.this._certificateRejected;
                        r2.setValue(Boxing.boxBoolean(false));
                        r0 = 1;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        r2 = r5;
                        r5 = i;
                        AppLogger.INSTANCE.error(RcloneDestinationsViewModel.TAG, "[Rclone] connect failed: " + e.getMessage());
                        MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Could not connect to the server.";
                        }
                        mutableStateFlow.setValue(message);
                        if (!this.$allowInsecureTLS && RcloneRemoteStore.INSTANCE.looksLikeCertificateFailure(e.getMessage())) {
                            RcloneDestinationsViewModel.this._certificateRejected.setValue(Boxing.boxBoolean(true));
                        }
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        r0 = r5;
                    } catch (Throwable th) {
                        th = th;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
            if (r0 != 0 && (function0 = this.$onConnected) != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
    }

    public final void navigateTo(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BrowseState b = this._browse.getValue();
        if (b == null || this._busy.getValue().booleanValue()) {
            return;
        }
        this._busy.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20091(b, path, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$navigateTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$navigateTo$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {374}, m = "invokeSuspend", n = {}, s = {})
    static final class C20091 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrowseState $b;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20091(BrowseState browseState, String str, Continuation<? super C20091> continuation) {
            super(2, continuation);
            this.$b = browseState;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20091(this.$b, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r12v1 */
        /* JADX WARN: Type inference failed for: r12v11, types: [kotlinx.coroutines.flow.MutableStateFlow] */
        /* JADX WARN: Type inference failed for: r12v15 */
        /* JADX WARN: Type inference failed for: r12v2 */
        /* JADX WARN: Type inference failed for: r12v4 */
        /* JADX WARN: Type inference failed for: r12v5 */
        /* JADX WARN: Type inference failed for: r12v9 */
        /* JADX WARN: Type inference failed for: r6v1 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r12;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$navigateTo$1$entries$1(this.$b, this.$path, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            r12 = objWithContext;
                            break;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            r12 = obj;
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    try {
                        List list = (List) r12;
                        obj = RcloneDestinationsViewModel.this._browse;
                        obj.setValue(BrowseState.copy$default(this.$b, null, this.$path, list, false, 9, null));
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        obj = obj;
                        MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Could not open that folder.";
                        }
                        mutableStateFlow.setValue(message);
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public final void createFolder(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        BrowseState b = this._browse.getValue();
        if (b == null || this._busy.getValue().booleanValue() || StringsKt.isBlank(name)) {
            return;
        }
        this._busy.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20081(b, name, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$createFolder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$createFolder$1", f = "RcloneDestinationsViewModel.kt", i = {1}, l = {392, 395}, m = "invokeSuspend", n = {"newPath"}, s = {"L$0"})
    static final class C20081 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrowseState $b;
        final /* synthetic */ String $name;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20081(BrowseState browseState, String str, Continuation<? super C20081> continuation) {
            super(2, continuation);
            this.$b = browseState;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20081(this.$b, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x006b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:22:0x006c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            String newPath;
            Object objWithContext;
            String newPath2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            Object objWithContext2 = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$createFolder$1$newPath$1(this.$b, this.$name, null), this);
                            if (objWithContext2 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objWithContext2;
                            try {
                                newPath = (String) $result;
                                this.L$0 = newPath;
                                this.label = 2;
                                objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$createFolder$1$entries$1(this.$b, null), this);
                                if (objWithContext == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                newPath2 = newPath;
                                $result = objWithContext;
                                List entries = (List) $result;
                                RcloneDestinationsViewModel.this._browse.setValue(BrowseState.copy$default(this.$b, null, null, entries, false, 11, null));
                                RcloneDestinationsViewModel.this.navigateTo(newPath2);
                                RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                                return Unit.INSTANCE;
                            } catch (Exception e) {
                                e = e;
                                $result = $result;
                                MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "Could not create the folder.";
                                }
                                mutableStateFlow.setValue(message);
                                RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                            } catch (Throwable th) {
                                th = th;
                                RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                                throw th;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            newPath = (String) $result;
                            this.L$0 = newPath;
                            this.label = 2;
                            objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new RcloneDestinationsViewModel$createFolder$1$entries$1(this.$b, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            newPath2 = newPath;
                            $result = objWithContext;
                            List entries2 = (List) $result;
                            RcloneDestinationsViewModel.this._browse.setValue(BrowseState.copy$default(this.$b, null, null, entries2, false, 11, null));
                            RcloneDestinationsViewModel.this.navigateTo(newPath2);
                            RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        case 2:
                            newPath2 = (String) this.L$0;
                            ResultKt.throwOnFailure($result);
                            $result = $result;
                            List entries3 = (List) $result;
                            RcloneDestinationsViewModel.this._browse.setValue(BrowseState.copy$default(this.$b, null, null, entries3, false, 11, null));
                            RcloneDestinationsViewModel.this.navigateTo(newPath2);
                            RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
    }

    public final void savePending(String path, Function0<Unit> onDone) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        BrowseState b = this._browse.getValue();
        if (b == null) {
            return;
        }
        this._busy.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20121(onDone, b, path, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$savePending$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$savePending$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {415}, m = "invokeSuspend", n = {}, s = {})
    static final class C20121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ BrowseState $b;
        final /* synthetic */ Function0<Unit> $onDone;
        final /* synthetic */ String $path;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20121(Function0<Unit> function0, BrowseState browseState, String str, Continuation<? super C20121> continuation) {
            super(2, continuation);
            this.$onDone = function0;
            this.$b = browseState;
            this.$path = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RcloneDestinationsViewModel.this.new C20121(this.$onDone, this.$b, this.$path, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C03301(this.$b, RcloneDestinationsViewModel.this, this.$path, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                RcloneDestinationsViewModel.this.refresh();
                RcloneDestinationsViewModel.this._browse.setValue(null);
                RcloneDestinationsViewModel.this.pendingSecret = null;
                this.$onDone.invoke();
            } catch (Exception e) {
                MutableStateFlow mutableStateFlow = RcloneDestinationsViewModel.this._error;
                String message = e.getMessage();
                if (message == null) {
                    message = "Could not save the destination.";
                }
                mutableStateFlow.setValue(message);
            } finally {
                RcloneDestinationsViewModel.this._busy.setValue(Boxing.boxBoolean(false));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$savePending$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: RcloneDestinationsViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$savePending$1$1", f = "RcloneDestinationsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C03301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ BrowseState $b;
            final /* synthetic */ String $path;
            int label;
            final /* synthetic */ RcloneDestinationsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03301(BrowseState browseState, RcloneDestinationsViewModel rcloneDestinationsViewModel, String str, Continuation<? super C03301> continuation) {
                super(2, continuation);
                this.$b = browseState;
                this.this$0 = rcloneDestinationsViewModel;
                this.$path = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03301(this.$b, this.this$0, this.$path, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        Intrinsics.areEqual(this.$b.getRemote().getBackend(), "s3");
                        this.this$0.store.add(this.$b.getRemote().getName(), this.$b.getRemote().getBackend(), this.$b.getRemote().getParams(), this.this$0.pendingSecret, this.$path, this.$b.getRemote().getAllowInsecureTLS());
                        this.this$0.store.syncToRclone();
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void saveConnected(final Function1<? super String, Unit> onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        final BrowseState b = this._browse.getValue();
        if (b == null) {
            return;
        }
        savePending(b.getPath(), new Function0() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RcloneDestinationsViewModel.saveConnected$lambda$3(onDone, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit saveConnected$lambda$3(Function1 $onDone, BrowseState $b) {
        $onDone.invoke($b.getRemote().getName());
        return Unit.INSTANCE;
    }

    public final void cancelPending() {
        this._browse.setValue(null);
        this.pendingSecret = null;
    }

    static /* synthetic */ void registerEphemeral$default(RcloneDestinationsViewModel rcloneDestinationsViewModel, String str, String str2, Map map, String str3, boolean z, int i, Object obj) {
        boolean z2;
        if ((i & 16) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        rcloneDestinationsViewModel.registerEphemeral(str, str2, map, str3, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerEphemeral(String name, String backend, Map<String, String> nonSecret, String secret, boolean allowInsecureTLS) {
        this.pendingSecret = secret;
        RcloneBridge.INSTANCE.rpc("config/create", MapsKt.mapOf(TuplesKt.to(HintConstants.AUTOFILL_HINT_NAME, name), TuplesKt.to(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, backend), TuplesKt.to("parameters", RcloneRemoteStore.INSTANCE.buildConfigParams(backend, nonSecret, secret, new Function1() { // from class: com.openminis.app.ui.settings.backup.RcloneDestinationsViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RcloneDestinationsViewModel.registerEphemeral$lambda$6(this.f$0, (String) obj);
            }
        }, allowInsecureTLS)), TuplesKt.to("opt", MapsKt.mapOf(TuplesKt.to("nonInteractive", true)))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String registerEphemeral$lambda$6(RcloneDestinationsViewModel this$0, String clear) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(clear, "clear");
        try {
            Result.Companion companion = Result.INSTANCE;
            String it = RcloneBridge.INSTANCE.rpc("core/obscure", MapsKt.mapOf(TuplesKt.to("clear", clear))).optString(WebScreen.OBSCURED);
            Intrinsics.checkNotNull(it);
            if (!(it.length() > 0)) {
                it = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(it);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }
}
