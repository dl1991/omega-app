package com.openminis.app.ui.sandbox;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.openminis.app.sandbox.PRootKernel;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: FileBrowserViewModel.kt */
/* JADX INFO: loaded from: classes25.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 42\u00020\u0001:\u00014BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u001d\u001a\u00020\u0003H\u0002J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010$\u001a\u00020!J\u000e\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u0017J\u0006\u0010)\u001a\u00020\u001fJ$\u0010*\u001a\u00020\u001f2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020!2\b\b\u0002\u0010.\u001a\u00020!J$\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u00101\u001a\u00020\u0010H\u0002J\b\u00102\u001a\u00020\u001fH\u0002J\b\u00103\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u00065"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileBrowserViewModel;", "Landroidx/lifecycle/ViewModel;", "rootPath", "Ljava/io/File;", "initialPath", "rootLabel", "", "linuxRootPath", "sessionId", "appContext", "Landroid/content/Context;", "displayLinuxPrefix", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Ljava/lang/String;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/ui/sandbox/FileBrowserUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "rawItems", "", "Lcom/openminis/app/ui/sandbox/FileItem;", "relativePath", "initialRelativePath", "currentHostPath", "getCurrentHostPath", "()Ljava/io/File;", "resolveCurrentHostPath", "setShowHidden", "", "value", "", "navigateTo", "item", "goBack", "navigateToPathComponent", "index", "", "deleteItem", "dismissError", "setSort", "key", "Lcom/openminis/app/ui/sandbox/FileSortKey;", "ascending", "foldersFirst", "applySort", "items", "state", "loadItems", "updatePathComponents", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FileBrowserViewModel extends ViewModel {
    public static final String PREFS_NAME = "file_browser_prefs";
    public static final String PREF_KEY_SHOW_HIDDEN = "file_browser_show_hidden";
    private final MutableStateFlow<FileBrowserUiState> _uiState;
    private final Context appContext;
    private final String displayLinuxPrefix;
    private final String initialRelativePath;
    private final String linuxRootPath;
    private List<FileItem> rawItems;
    private String relativePath;
    private final String rootLabel;
    private final File rootPath;
    private final String sessionId;
    private final StateFlow<FileBrowserUiState> uiState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final SimpleDateFormat dateFormatter = new SimpleDateFormat("MMM d, yyyy HH:mm", Locale.getDefault());

    /* JADX INFO: compiled from: FileBrowserViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FileSortKey.values().length];
            try {
                iArr[FileSortKey.NAME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[FileSortKey.MODIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[FileSortKey.SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[FileSortKey.KIND.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ FileBrowserViewModel(File file, File file2, String str, String str2, String str3, Context context, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? null : file2, (i & 4) != 0 ? file.getName() : str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? null : context, (i & 64) == 0 ? str4 : null);
    }

    public FileBrowserViewModel(File rootPath, File initialPath, String rootLabel, String linuxRootPath, String sessionId, Context appContext, String displayLinuxPrefix) {
        SharedPreferences sharedPreferences;
        Intrinsics.checkNotNullParameter(rootPath, "rootPath");
        Intrinsics.checkNotNullParameter(rootLabel, "rootLabel");
        this.rootPath = rootPath;
        this.rootLabel = rootLabel;
        this.linuxRootPath = linuxRootPath;
        this.sessionId = sessionId;
        this.appContext = appContext;
        this.displayLinuxPrefix = displayLinuxPrefix;
        String strTrim = null;
        this._uiState = StateFlowKt.MutableStateFlow(new FileBrowserUiState(null, null, false, false, false, null, null, null, false, false, false, null, null, 8191, null));
        this.uiState = FlowKt.asStateFlow(this._uiState);
        this.rawItems = CollectionsKt.emptyList();
        boolean z = false;
        if (initialPath != null) {
            String absolutePath = initialPath.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            String absolutePath2 = this.rootPath.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            if (StringsKt.startsWith$default(absolutePath, absolutePath2, false, 2, (Object) null)) {
                String absolutePath3 = initialPath.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath3, "getAbsolutePath(...)");
                String absolutePath4 = this.rootPath.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath4, "getAbsolutePath(...)");
                strTrim = StringsKt.trim(StringsKt.removePrefix(absolutePath3, (CharSequence) absolutePath4), IOUtils.DIR_SEPARATOR_UNIX);
            } else {
                strTrim = "";
            }
        }
        this.relativePath = strTrim != null ? strTrim : "";
        this.initialRelativePath = this.relativePath;
        Context context = this.appContext;
        if (context != null && (sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0)) != null) {
            z = sharedPreferences.getBoolean(PREF_KEY_SHOW_HIDDEN, false);
        }
        boolean persisted = z;
        if (persisted) {
            MutableStateFlow<FileBrowserUiState> mutableStateFlow = this._uiState;
            FileBrowserUiState value = this._uiState.getValue();
            mutableStateFlow.setValue(value.copy((8127 & 1) != 0 ? value.items : null, (8127 & 2) != 0 ? value.pathComponents : null, (8127 & 4) != 0 ? value.isLoading : false, (8127 & 8) != 0 ? value.isEmpty : false, (8127 & 16) != 0 ? value.canGoBack : false, (8127 & 32) != 0 ? value.currentPath : null, (8127 & 64) != 0 ? value.errorMessage : null, (8127 & 128) != 0 ? value.sortKey : null, (8127 & 256) != 0 ? value.sortAscending : false, (8127 & 512) != 0 ? value.foldersFirst : false, (8127 & 1024) != 0 ? value.showHidden : true, (8127 & 2048) != 0 ? value.currentLinuxPath : null, (8127 & 4096) != 0 ? value.refusedMountPointName : null));
        }
        updatePathComponents();
        loadItems();
    }

    public final StateFlow<FileBrowserUiState> getUiState() {
        return this.uiState;
    }

    private final File getCurrentHostPath() {
        return resolveCurrentHostPath();
    }

    private final File resolveCurrentHostPath() {
        File it;
        String linuxRoot = this.linuxRootPath;
        if (linuxRoot != null) {
            String linuxPath = this.relativePath.length() == 0 ? linuxRoot : StringsKt.trimEnd(linuxRoot, IOUtils.DIR_SEPARATOR_UNIX) + "/" + this.relativePath;
            String sid = this.sessionId;
            Context ctx = this.appContext;
            if (sid != null && ctx != null && (it = PRootKernel.INSTANCE.resolveSessionHostPath(sid, linuxPath, ctx)) != null) {
                return it;
            }
            File it2 = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
            if (it2 != null) {
                return it2;
            }
        }
        return this.relativePath.length() == 0 ? this.rootPath : new File(this.rootPath, this.relativePath);
    }

    public final void setShowHidden(boolean value) {
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        if (this._uiState.getValue().getShowHidden() == value) {
            return;
        }
        MutableStateFlow<FileBrowserUiState> mutableStateFlow = this._uiState;
        FileBrowserUiState value2 = this._uiState.getValue();
        mutableStateFlow.setValue(value2.copy((8127 & 1) != 0 ? value2.items : null, (8127 & 2) != 0 ? value2.pathComponents : null, (8127 & 4) != 0 ? value2.isLoading : false, (8127 & 8) != 0 ? value2.isEmpty : false, (8127 & 16) != 0 ? value2.canGoBack : false, (8127 & 32) != 0 ? value2.currentPath : null, (8127 & 64) != 0 ? value2.errorMessage : null, (8127 & 128) != 0 ? value2.sortKey : null, (8127 & 256) != 0 ? value2.sortAscending : false, (8127 & 512) != 0 ? value2.foldersFirst : false, (8127 & 1024) != 0 ? value2.showHidden : value, (8127 & 2048) != 0 ? value2.currentLinuxPath : null, (8127 & 4096) != 0 ? value2.refusedMountPointName : null));
        Context context = this.appContext;
        if (context != null && (sharedPreferences = context.getSharedPreferences(PREFS_NAME, 0)) != null && (editorEdit = sharedPreferences.edit()) != null && (editorPutBoolean = editorEdit.putBoolean(PREF_KEY_SHOW_HIDDEN, value)) != null) {
            editorPutBoolean.apply();
        }
        loadItems();
    }

    public final void navigateTo(FileItem item) {
        String name;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.isDirectory()) {
            if (this.relativePath.length() == 0) {
                name = item.getName();
            } else {
                name = this.relativePath + "/" + item.getName();
            }
            this.relativePath = name;
            updatePathComponents();
            loadItems();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    public final boolean goBack() {
        String str;
        if (Intrinsics.areEqual(this.relativePath, this.initialRelativePath)) {
            return false;
        }
        String parent = StringsKt.substringBeforeLast(this.relativePath, IOUtils.DIR_SEPARATOR_UNIX, "");
        String initial = this.initialRelativePath;
        if (initial.length() == 0) {
            str = parent;
        } else {
            if (!(parent.length() == 0) && (Intrinsics.areEqual(parent, initial) || StringsKt.startsWith$default(parent, initial + "/", false, 2, (Object) null))) {
                str = parent;
            } else {
                str = initial;
            }
        }
        this.relativePath = str;
        updatePathComponents();
        loadItems();
        return true;
    }

    public final void navigateToPathComponent(int index) {
        String str;
        String candidate = index <= 0 ? "" : CollectionsKt.joinToString$default(CollectionsKt.take(CollectionsKt.drop(this._uiState.getValue().getPathComponents(), 1), index), "/", null, null, 0, null, null, 62, null);
        String initial = this.initialRelativePath;
        if ((initial.length() == 0) || Intrinsics.areEqual(candidate, initial) || StringsKt.startsWith$default(candidate, initial + "/", false, 2, (Object) null)) {
            str = candidate;
        } else {
            str = initial;
        }
        this.relativePath = str;
        updatePathComponents();
        loadItems();
    }

    public final void deleteItem(FileItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FileBrowserDeletePolicy.Action action = FileBrowserDeletePolicy.INSTANCE.action(FileBrowserDeletePolicy.INSTANCE.rowLinuxPath(this._uiState.getValue().getCurrentLinuxPath(), item.getName()), Files.isSymbolicLink(item.getFile().toPath()));
        if (action != FileBrowserDeletePolicy.Action.REFUSE_MOUNT_POINT) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(item, action, this, null), 2, null);
            return;
        }
        MutableStateFlow<FileBrowserUiState> mutableStateFlow = this._uiState;
        FileBrowserUiState value = this._uiState.getValue();
        mutableStateFlow.setValue(value.copy((8127 & 1) != 0 ? value.items : null, (8127 & 2) != 0 ? value.pathComponents : null, (8127 & 4) != 0 ? value.isLoading : false, (8127 & 8) != 0 ? value.isEmpty : false, (8127 & 16) != 0 ? value.canGoBack : false, (8127 & 32) != 0 ? value.currentPath : null, (8127 & 64) != 0 ? value.errorMessage : null, (8127 & 128) != 0 ? value.sortKey : null, (8127 & 256) != 0 ? value.sortAscending : false, (8127 & 512) != 0 ? value.foldersFirst : false, (8127 & 1024) != 0 ? value.showHidden : false, (8127 & 2048) != 0 ? value.currentLinuxPath : null, (8127 & 4096) != 0 ? value.refusedMountPointName : item.getName()));
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.FileBrowserViewModel$deleteItem$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileBrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.FileBrowserViewModel$deleteItem$1", f = "FileBrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FileBrowserDeletePolicy.Action $action;
        final /* synthetic */ FileItem $item;
        int label;
        final /* synthetic */ FileBrowserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(FileItem fileItem, FileBrowserDeletePolicy.Action action, FileBrowserViewModel fileBrowserViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$item = fileItem;
            this.$action = action;
            this.this$0 = fileBrowserViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$item, this.$action, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        FileBrowserDeletePolicy.INSTANCE.delete(this.$item.getFile(), this.$action);
                        this.this$0.loadItems();
                        break;
                    } catch (Exception e) {
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        FileBrowserUiState fileBrowserUiState = (FileBrowserUiState) this.this$0._uiState.getValue();
                        mutableStateFlow.setValue(fileBrowserUiState.copy((8127 & 1) != 0 ? fileBrowserUiState.items : null, (8127 & 2) != 0 ? fileBrowserUiState.pathComponents : null, (8127 & 4) != 0 ? fileBrowserUiState.isLoading : false, (8127 & 8) != 0 ? fileBrowserUiState.isEmpty : false, (8127 & 16) != 0 ? fileBrowserUiState.canGoBack : false, (8127 & 32) != 0 ? fileBrowserUiState.currentPath : null, (8127 & 64) != 0 ? fileBrowserUiState.errorMessage : e.getMessage(), (8127 & 128) != 0 ? fileBrowserUiState.sortKey : null, (8127 & 256) != 0 ? fileBrowserUiState.sortAscending : false, (8127 & 512) != 0 ? fileBrowserUiState.foldersFirst : false, (8127 & 1024) != 0 ? fileBrowserUiState.showHidden : false, (8127 & 2048) != 0 ? fileBrowserUiState.currentLinuxPath : null, (8127 & 4096) != 0 ? fileBrowserUiState.refusedMountPointName : null));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void dismissError() {
        MutableStateFlow<FileBrowserUiState> mutableStateFlow = this._uiState;
        FileBrowserUiState value = this._uiState.getValue();
        mutableStateFlow.setValue(value.copy((8127 & 1) != 0 ? value.items : null, (8127 & 2) != 0 ? value.pathComponents : null, (8127 & 4) != 0 ? value.isLoading : false, (8127 & 8) != 0 ? value.isEmpty : false, (8127 & 16) != 0 ? value.canGoBack : false, (8127 & 32) != 0 ? value.currentPath : null, (8127 & 64) != 0 ? value.errorMessage : null, (8127 & 128) != 0 ? value.sortKey : null, (8127 & 256) != 0 ? value.sortAscending : false, (8127 & 512) != 0 ? value.foldersFirst : false, (8127 & 1024) != 0 ? value.showHidden : false, (8127 & 2048) != 0 ? value.currentLinuxPath : null, (8127 & 4096) != 0 ? value.refusedMountPointName : null));
    }

    public static /* synthetic */ void setSort$default(FileBrowserViewModel fileBrowserViewModel, FileSortKey fileSortKey, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            fileSortKey = fileBrowserViewModel._uiState.getValue().getSortKey();
        }
        if ((i & 2) != 0) {
            z = fileBrowserViewModel._uiState.getValue().getSortAscending();
        }
        if ((i & 4) != 0) {
            z2 = fileBrowserViewModel._uiState.getValue().getFoldersFirst();
        }
        fileBrowserViewModel.setSort(fileSortKey, z, z2);
    }

    public final void setSort(FileSortKey key, boolean ascending, boolean foldersFirst) {
        Intrinsics.checkNotNullParameter(key, "key");
        FileBrowserUiState value = this._uiState.getValue();
        FileBrowserUiState newState = value.copy((8127 & 1) != 0 ? value.items : null, (8127 & 2) != 0 ? value.pathComponents : null, (8127 & 4) != 0 ? value.isLoading : false, (8127 & 8) != 0 ? value.isEmpty : false, (8127 & 16) != 0 ? value.canGoBack : false, (8127 & 32) != 0 ? value.currentPath : null, (8127 & 64) != 0 ? value.errorMessage : null, (8127 & 128) != 0 ? value.sortKey : key, (8127 & 256) != 0 ? value.sortAscending : ascending, (8127 & 512) != 0 ? value.foldersFirst : foldersFirst, (8127 & 1024) != 0 ? value.showHidden : false, (8127 & 2048) != 0 ? value.currentLinuxPath : null, (8127 & 4096) != 0 ? value.refusedMountPointName : null);
        List<FileItem> listApplySort = applySort(this.rawItems, newState);
        this._uiState.setValue(newState.copy((8127 & 1) != 0 ? newState.items : listApplySort, (8127 & 2) != 0 ? newState.pathComponents : null, (8127 & 4) != 0 ? newState.isLoading : false, (8127 & 8) != 0 ? newState.isEmpty : listApplySort.isEmpty(), (8127 & 16) != 0 ? newState.canGoBack : false, (8127 & 32) != 0 ? newState.currentPath : null, (8127 & 64) != 0 ? newState.errorMessage : null, (8127 & 128) != 0 ? newState.sortKey : null, (8127 & 256) != 0 ? newState.sortAscending : false, (8127 & 512) != 0 ? newState.foldersFirst : false, (8127 & 1024) != 0 ? newState.showHidden : false, (8127 & 2048) != 0 ? newState.currentLinuxPath : null, (8127 & 4096) != 0 ? newState.refusedMountPointName : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<FileItem> applySort(List<FileItem> items, FileBrowserUiState state) {
        Comparator keyComparator;
        Comparator comparatorThen;
        final Comparator nameAsc = new Comparator() { // from class: com.openminis.app.ui.sandbox.FileBrowserViewModel$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return FileBrowserViewModel.applySort$lambda$3((FileItem) obj, (FileItem) obj2);
            }
        };
        switch (WhenMappings.$EnumSwitchMapping$0[state.getSortKey().ordinal()]) {
            case 1:
                keyComparator = nameAsc;
                break;
            case 2:
                keyComparator = new Comparator() { // from class: com.openminis.app.ui.sandbox.FileBrowserViewModel$$ExternalSyntheticLambda1
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return FileBrowserViewModel.applySort$lambda$4(nameAsc, (FileItem) obj, (FileItem) obj2);
                    }
                };
                break;
            case 3:
                keyComparator = new Comparator() { // from class: com.openminis.app.ui.sandbox.FileBrowserViewModel$$ExternalSyntheticLambda2
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return FileBrowserViewModel.applySort$lambda$5(nameAsc, (FileItem) obj, (FileItem) obj2);
                    }
                };
                break;
            case 4:
                keyComparator = new Comparator() { // from class: com.openminis.app.ui.sandbox.FileBrowserViewModel$$ExternalSyntheticLambda3
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return FileBrowserViewModel.applySort$lambda$6(nameAsc, (FileItem) obj, (FileItem) obj2);
                    }
                };
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Comparator directional = state.getSortAscending() ? keyComparator : keyComparator.reversed();
        if (state.getFoldersFirst()) {
            Comparator comparator = new Comparator() { // from class: com.openminis.app.ui.sandbox.FileBrowserViewModel$$ExternalSyntheticLambda4
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return FileBrowserViewModel.applySort$lambda$7((FileItem) obj, (FileItem) obj2);
                }
            };
            Intrinsics.checkNotNull(directional);
            comparatorThen = ComparisonsKt.then(comparator, directional);
        } else {
            Intrinsics.checkNotNull(directional);
            comparatorThen = directional;
        }
        return CollectionsKt.sortedWith(items, comparatorThen);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int applySort$lambda$3(FileItem a, FileItem b) {
        return StringsKt.compareTo(a.getName(), b.getName(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int applySort$lambda$4(Comparator $nameAsc, FileItem a, FileItem b) {
        int cmp = Intrinsics.compare(a.getModifiedMs(), b.getModifiedMs());
        return cmp != 0 ? cmp : $nameAsc.compare(a, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int applySort$lambda$5(Comparator $nameAsc, FileItem a, FileItem b) {
        int cmp = Intrinsics.compare(a.getSize(), b.getSize());
        return cmp != 0 ? cmp : $nameAsc.compare(a, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int applySort$lambda$6(Comparator $nameAsc, FileItem a, FileItem b) {
        String ea;
        String eb = "";
        if (a.isDirectory()) {
            ea = "";
        } else {
            ea = FilesKt.getExtension(a.getFile()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(ea, "toLowerCase(...)");
        }
        if (!b.isDirectory()) {
            eb = FilesKt.getExtension(b.getFile()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(eb, "toLowerCase(...)");
        }
        int cmp = ea.compareTo(eb);
        return cmp != 0 ? cmp : $nameAsc.compare(a, b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int applySort$lambda$7(FileItem a, FileItem b) {
        if (!a.isDirectory() || b.isDirectory()) {
            return (a.isDirectory() || !b.isDirectory()) ? 0 : 1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadItems() {
        MutableStateFlow<FileBrowserUiState> mutableStateFlow = this._uiState;
        FileBrowserUiState value = this._uiState.getValue();
        mutableStateFlow.setValue(value.copy((8127 & 1) != 0 ? value.items : null, (8127 & 2) != 0 ? value.pathComponents : null, (8127 & 4) != 0 ? value.isLoading : true, (8127 & 8) != 0 ? value.isEmpty : false, (8127 & 16) != 0 ? value.canGoBack : false, (8127 & 32) != 0 ? value.currentPath : null, (8127 & 64) != 0 ? value.errorMessage : null, (8127 & 128) != 0 ? value.sortKey : null, (8127 & 256) != 0 ? value.sortAscending : false, (8127 & 512) != 0 ? value.foldersFirst : false, (8127 & 1024) != 0 ? value.showHidden : false, (8127 & 2048) != 0 ? value.currentLinuxPath : null, (8127 & 4096) != 0 ? value.refusedMountPointName : null));
        File hostPath = getCurrentHostPath();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C18971(hostPath, this, null), 2, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.sandbox.FileBrowserViewModel$loadItems$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileBrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.sandbox.FileBrowserViewModel$loadItems$1", f = "FileBrowserViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C18971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $hostPath;
        int label;
        final /* synthetic */ FileBrowserViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C18971(File file, FileBrowserViewModel fileBrowserViewModel, Continuation<? super C18971> continuation) {
            super(2, continuation);
            this.$hostPath = file;
            this.this$0 = fileBrowserViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C18971(this.$hostPath, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C18971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0078 A[Catch: Exception -> 0x0112, TryCatch #1 {Exception -> 0x0112, blocks: (B:11:0x002e, B:13:0x0047, B:15:0x0055, B:17:0x005b, B:24:0x0078, B:25:0x007b, B:26:0x0080, B:27:0x009a, B:29:0x00a0, B:31:0x00b4, B:33:0x00ba, B:35:0x00c6, B:34:0x00c2, B:10:0x002c, B:7:0x001a), top: B:41:0x001a, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:46:0x007b A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            File resolvedPath;
            List files;
            File[] fileArr;
            boolean z;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    try {
                        try {
                            resolvedPath = this.$hostPath.toPath().toRealPath(new LinkOption[0]).toFile();
                        } catch (Exception e) {
                            resolvedPath = this.$hostPath;
                        }
                        boolean showHidden = ((FileBrowserUiState) this.this$0._uiState.getValue()).getShowHidden();
                        File[] fileArrListFiles = resolvedPath.listFiles();
                        if (fileArrListFiles != null) {
                            File[] fileArr2 = fileArrListFiles;
                            Collection destination$iv$iv = new ArrayList();
                            int length = fileArr2.length;
                            int i = 0;
                            while (i < length) {
                                File file = fileArr2[i];
                                if (showHidden) {
                                    fileArr = fileArr2;
                                } else {
                                    String name = file.getName();
                                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                                    fileArr = fileArr2;
                                    if (StringsKt.startsWith$default(name, ".", false, 2, (Object) null)) {
                                        z = false;
                                    }
                                    if (z) {
                                        destination$iv$iv.add(file);
                                    }
                                    i++;
                                    fileArr2 = fileArr;
                                }
                                z = true;
                                if (z) {
                                    destination$iv$iv.add(file);
                                }
                                i++;
                                fileArr2 = fileArr;
                            }
                            Iterable $this$forEach$iv$iv$iv = (List) destination$iv$iv;
                            Collection destination$iv$iv2 = new ArrayList();
                            for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                                File it = (File) element$iv$iv;
                                FileItem.Companion companion = FileItem.INSTANCE;
                                Intrinsics.checkNotNull(it);
                                FileItem fileItemFrom = companion.from(it);
                                if (fileItemFrom != null) {
                                    destination$iv$iv2.add(fileItemFrom);
                                }
                            }
                            files = (List) destination$iv$iv2;
                        } else {
                            files = CollectionsKt.emptyList();
                        }
                        this.this$0.rawItems = files;
                        List sorted = this.this$0.applySort(files, (FileBrowserUiState) this.this$0._uiState.getValue());
                        MutableStateFlow mutableStateFlow = this.this$0._uiState;
                        FileBrowserUiState fileBrowserUiState = (FileBrowserUiState) this.this$0._uiState.getValue();
                        mutableStateFlow.setValue(fileBrowserUiState.copy((8127 & 1) != 0 ? fileBrowserUiState.items : sorted, (8127 & 2) != 0 ? fileBrowserUiState.pathComponents : null, (8127 & 4) != 0 ? fileBrowserUiState.isLoading : false, (8127 & 8) != 0 ? fileBrowserUiState.isEmpty : sorted.isEmpty(), (8127 & 16) != 0 ? fileBrowserUiState.canGoBack : false, (8127 & 32) != 0 ? fileBrowserUiState.currentPath : null, (8127 & 64) != 0 ? fileBrowserUiState.errorMessage : null, (8127 & 128) != 0 ? fileBrowserUiState.sortKey : null, (8127 & 256) != 0 ? fileBrowserUiState.sortAscending : false, (8127 & 512) != 0 ? fileBrowserUiState.foldersFirst : false, (8127 & 1024) != 0 ? fileBrowserUiState.showHidden : false, (8127 & 2048) != 0 ? fileBrowserUiState.currentLinuxPath : null, (8127 & 4096) != 0 ? fileBrowserUiState.refusedMountPointName : null));
                        break;
                    } catch (Exception e2) {
                        MutableStateFlow mutableStateFlow2 = this.this$0._uiState;
                        FileBrowserUiState fileBrowserUiState2 = (FileBrowserUiState) this.this$0._uiState.getValue();
                        mutableStateFlow2.setValue(fileBrowserUiState2.copy((8127 & 1) != 0 ? fileBrowserUiState2.items : CollectionsKt.emptyList(), (8127 & 2) != 0 ? fileBrowserUiState2.pathComponents : null, (8127 & 4) != 0 ? fileBrowserUiState2.isLoading : false, (8127 & 8) != 0 ? fileBrowserUiState2.isEmpty : true, (8127 & 16) != 0 ? fileBrowserUiState2.canGoBack : false, (8127 & 32) != 0 ? fileBrowserUiState2.currentPath : null, (8127 & 64) != 0 ? fileBrowserUiState2.errorMessage : e2.getMessage(), (8127 & 128) != 0 ? fileBrowserUiState2.sortKey : null, (8127 & 256) != 0 ? fileBrowserUiState2.sortAscending : false, (8127 & 512) != 0 ? fileBrowserUiState2.foldersFirst : false, (8127 & 1024) != 0 ? fileBrowserUiState2.showHidden : false, (8127 & 2048) != 0 ? fileBrowserUiState2.currentLinuxPath : null, (8127 & 4096) != 0 ? fileBrowserUiState2.refusedMountPointName : null));
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final void updatePathComponents() {
        String strTrimEnd;
        List components = CollectionsKt.mutableListOf(this.rootLabel);
        if (this.relativePath.length() > 0) {
            List list = components;
            Iterable $this$filter$iv = StringsKt.split$default((CharSequence) this.relativePath, new String[]{"/"}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                if (it.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            CollectionsKt.addAll(list, (List) destination$iv$iv);
        }
        MutableStateFlow<FileBrowserUiState> mutableStateFlow = this._uiState;
        FileBrowserUiState value = this._uiState.getValue();
        boolean z = !Intrinsics.areEqual(this.relativePath, this.initialRelativePath);
        String absolutePath = getCurrentHostPath().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String root = this.displayLinuxPrefix;
        if (root == null) {
            root = this.linuxRootPath;
        }
        if (root != null) {
            strTrimEnd = this.relativePath.length() == 0 ? StringsKt.trimEnd(root, IOUtils.DIR_SEPARATOR_UNIX) : StringsKt.trimEnd(root, IOUtils.DIR_SEPARATOR_UNIX) + "/" + this.relativePath;
        } else {
            strTrimEnd = null;
        }
        mutableStateFlow.setValue(value.copy((8127 & 1) != 0 ? value.items : null, (8127 & 2) != 0 ? value.pathComponents : components, (8127 & 4) != 0 ? value.isLoading : false, (8127 & 8) != 0 ? value.isEmpty : false, (8127 & 16) != 0 ? value.canGoBack : z, (8127 & 32) != 0 ? value.currentPath : absolutePath, (8127 & 64) != 0 ? value.errorMessage : null, (8127 & 128) != 0 ? value.sortKey : null, (8127 & 256) != 0 ? value.sortAscending : false, (8127 & 512) != 0 ? value.foldersFirst : false, (8127 & 1024) != 0 ? value.showHidden : false, (8127 & 2048) != 0 ? value.currentLinuxPath : strTrimEnd, (8127 & 4096) != 0 ? value.refusedMountPointName : null));
    }

    /* JADX INFO: compiled from: FileBrowserViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/ui/sandbox/FileBrowserViewModel$Companion;", "", "<init>", "()V", "dateFormatter", "Ljava/text/SimpleDateFormat;", "getDateFormatter", "()Ljava/text/SimpleDateFormat;", "PREFS_NAME", "", "PREF_KEY_SHOW_HIDDEN", "formatDate", "timestamp", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SimpleDateFormat getDateFormatter() {
            return FileBrowserViewModel.dateFormatter;
        }

        public final String formatDate(long timestamp) {
            if (timestamp <= 0) {
                return "—";
            }
            String str = getDateFormatter().format(new Date(timestamp));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
