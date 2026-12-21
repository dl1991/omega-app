package com.openminis.app.ui.settings.backup;

import com.openminis.app.R;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.backup.remote.LocalFolderDelivery;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.logging.AppLogger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BackupViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$removeHistoryRecordWithFiles$failures$1", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class BackupViewModel$removeHistoryRecordWithFiles$failures$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<String>>, Object> {
    final /* synthetic */ String $name;
    final /* synthetic */ List<BackupHistory.DestinationOutcome> $targets;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BackupViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BackupViewModel$removeHistoryRecordWithFiles$failures$1(BackupViewModel backupViewModel, List<BackupHistory.DestinationOutcome> list, String str, Continuation<? super BackupViewModel$removeHistoryRecordWithFiles$failures$1> continuation) {
        super(2, continuation);
        this.this$0 = backupViewModel;
        this.$targets = list;
        this.$name = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BackupViewModel$removeHistoryRecordWithFiles$failures$1 backupViewModel$removeHistoryRecordWithFiles$failures$1 = new BackupViewModel$removeHistoryRecordWithFiles$failures$1(this.this$0, this.$targets, this.$name, continuation);
        backupViewModel$removeHistoryRecordWithFiles$failures$1.L$0 = obj;
        return backupViewModel$removeHistoryRecordWithFiles$failures$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<String>> continuation) {
        return ((BackupViewModel$removeHistoryRecordWithFiles$failures$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:102:? A[LOOP:0: B:15:0x0052->B:102:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0207 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0195 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:? A[LOOP:3: B:40:0x00e5->B:118:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x004e A[Catch: all -> 0x0214, TRY_ENTER, TryCatch #1 {all -> 0x0214, blocks: (B:7:0x0027, B:36:0x00ab, B:37:0x00cd, B:39:0x00d3, B:40:0x00e5, B:46:0x0107, B:51:0x0139, B:70:0x018d, B:72:0x0195, B:69:0x0183, B:14:0x004e, B:15:0x0052, B:52:0x013b, B:54:0x014b, B:57:0x015b, B:62:0x016b, B:66:0x017a, B:63:0x016f, B:64:0x0176, B:65:0x0177), top: B:92:0x0027, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0058 A[Catch: all -> 0x0049, TRY_ENTER, TryCatch #3 {all -> 0x0049, blocks: (B:9:0x003e, B:35:0x00a8, B:42:0x00eb, B:49:0x010d, B:17:0x0058, B:18:0x006c, B:20:0x0072, B:24:0x008c, B:26:0x0091), top: B:96:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0072 A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:9:0x003e, B:35:0x00a8, B:42:0x00eb, B:49:0x010d, B:17:0x0058, B:18:0x006c, B:20:0x0072, B:24:0x008c, B:26:0x0091), top: B:96:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0091 A[Catch: all -> 0x0049, TryCatch #3 {all -> 0x0049, blocks: (B:9:0x003e, B:35:0x00a8, B:42:0x00eb, B:49:0x010d, B:17:0x0058, B:18:0x006c, B:20:0x0072, B:24:0x008c, B:26:0x0091), top: B:96:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8 A[Catch: all -> 0x0049, TRY_LEAVE, TryCatch #3 {all -> 0x0049, blocks: (B:9:0x003e, B:35:0x00a8, B:42:0x00eb, B:49:0x010d, B:17:0x0058, B:18:0x006c, B:20:0x0072, B:24:0x008c, B:26:0x0091), top: B:96:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3 A[Catch: all -> 0x0214, TryCatch #1 {all -> 0x0214, blocks: (B:7:0x0027, B:36:0x00ab, B:37:0x00cd, B:39:0x00d3, B:40:0x00e5, B:46:0x0107, B:51:0x0139, B:70:0x018d, B:72:0x0195, B:69:0x0183, B:14:0x004e, B:15:0x0052, B:52:0x013b, B:54:0x014b, B:57:0x015b, B:62:0x016b, B:66:0x017a, B:63:0x016f, B:64:0x0176, B:65:0x0177), top: B:92:0x0027, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb A[Catch: all -> 0x0049, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0049, blocks: (B:9:0x003e, B:35:0x00a8, B:42:0x00eb, B:49:0x010d, B:17:0x0058, B:18:0x006c, B:20:0x0072, B:24:0x008c, B:26:0x0091), top: B:96:0x003e }] */
    /* JADX WARN: Code duplicated, block: B:54:0x014b A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:52:0x013b, B:54:0x014b, B:57:0x015b, B:62:0x016b, B:66:0x017a, B:63:0x016f, B:64:0x0176, B:65:0x0177), top: B:90:0x013b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0159  */
    /* JADX WARN: Code duplicated, block: B:59:0x0166  */
    /* JADX WARN: Code duplicated, block: B:60:0x0168  */
    /* JADX WARN: Code duplicated, block: B:62:0x016b A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:52:0x013b, B:54:0x014b, B:57:0x015b, B:62:0x016b, B:66:0x017a, B:63:0x016f, B:64:0x0176, B:65:0x0177), top: B:90:0x013b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x016f A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:52:0x013b, B:54:0x014b, B:57:0x015b, B:62:0x016b, B:66:0x017a, B:63:0x016f, B:64:0x0176, B:65:0x0177), top: B:90:0x013b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0177 A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:52:0x013b, B:54:0x014b, B:57:0x015b, B:62:0x016b, B:66:0x017a, B:63:0x016f, B:64:0x0176, B:65:0x0177), top: B:90:0x013b, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01dc A[Catch: all -> 0x0205, TryCatch #2 {all -> 0x0205, blocks: (B:74:0x01a3, B:76:0x01dc, B:77:0x01e4), top: B:94:0x01a3 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x023c  */
    /* JADX WARN: Code duplicated, block: B:98:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00a2 A[SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String message;
        boolean hasNonLocalDest;
        RcloneChunkedUpload uploader;
        LocalFolderDelivery localDelivery;
        Iterator it;
        Object obj2;
        RcloneRemoteStore.Remote remote;
        String str;
        Object objM13175constructorimpl;
        String str2;
        Throwable it2;
        String message2;
        String treeUri;
        boolean z;
        Object element$iv;
        Iterator it3;
        BackupHistory.DestinationOutcome outcome;
        Iterator it4;
        Object element$iv2;
        RcloneRemoteStore.Remote remote2;
        boolean z2;
        BackupViewModel$removeHistoryRecordWithFiles$failures$1 backupViewModel$removeHistoryRecordWithFiles$failures$1 = this;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (backupViewModel$removeHistoryRecordWithFiles$failures$1.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Object $result = obj;
                CoroutineScope $this$withContext = (CoroutineScope) backupViewModel$removeHistoryRecordWithFiles$failures$1.L$0;
                List failed = new ArrayList();
                try {
                    RcloneRemoteStore store = new RcloneRemoteStore(backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication());
                    Iterable $this$any$iv = backupViewModel$removeHistoryRecordWithFiles$failures$1.$targets;
                    if ($this$any$iv instanceof Collection) {
                        try {
                            if (((Collection) $this$any$iv).isEmpty()) {
                                hasNonLocalDest = false;
                            } else {
                                it3 = $this$any$iv.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        outcome = (BackupHistory.DestinationOutcome) it3.next();
                                        Iterable $this$firstOrNull$iv = store.getRemotes();
                                        it4 = $this$firstOrNull$iv.iterator();
                                        do {
                                            if (it4.hasNext()) {
                                                element$iv2 = it4.next();
                                            } else {
                                                element$iv2 = null;
                                            }
                                            remote2 = (RcloneRemoteStore.Remote) element$iv2;
                                            if (remote2 != null || RcloneRemoteStore.INSTANCE.isLocalFolder(remote2.getBackend())) {
                                                z2 = false;
                                            } else {
                                                z2 = true;
                                            }
                                            if (z2) {
                                                hasNonLocalDest = true;
                                            }
                                        } while (!Intrinsics.areEqual(((RcloneRemoteStore.Remote) element$iv2).getName(), outcome.getName()));
                                        remote2 = (RcloneRemoteStore.Remote) element$iv2;
                                        if (remote2 != null) {
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            hasNonLocalDest = true;
                                        }
                                    } else {
                                        hasNonLocalDest = false;
                                    }
                                }
                            }
                            if (hasNonLocalDest) {
                                store.syncToRclone();
                            }
                            uploader = new RcloneChunkedUpload(backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication());
                            localDelivery = new LocalFolderDelivery(backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication());
                            for (BackupHistory.DestinationOutcome outcome2 : backupViewModel$removeHistoryRecordWithFiles$failures$1.$targets) {
                                Iterable $this$firstOrNull$iv2 = store.getRemotes();
                                it = $this$firstOrNull$iv2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        element$iv = it.next();
                                        if (Intrinsics.areEqual(((RcloneRemoteStore.Remote) element$iv).getName(), outcome2.getName())) {
                                            obj2 = element$iv;
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                remote = (RcloneRemoteStore.Remote) obj2;
                                if (remote == null) {
                                    failed.add(outcome2.getName() + ": " + backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication().getString(R.string.backup_delete_files_dest_missing));
                                } else {
                                    str = backupViewModel$removeHistoryRecordWithFiles$failures$1.$name;
                                    try {
                                        Result.Companion companion = Result.INSTANCE;
                                        if (RcloneRemoteStore.INSTANCE.isLocalFolder(remote.getBackend())) {
                                            treeUri = remote.getParams().get(RcloneRemoteStore.PARAM_TREE_URI);
                                            if (treeUri == null) {
                                                treeUri = "";
                                            }
                                            if (treeUri.length() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (!z) {
                                                throw new IllegalStateException("This folder destination is missing its location.");
                                            }
                                            localDelivery.delete(treeUri, str);
                                        } else {
                                            uploader.deletePackage(remote, str);
                                        }
                                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    }
                                    str2 = backupViewModel$removeHistoryRecordWithFiles$failures$1.$name;
                                    it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                    if (it2 != null) {
                                        Object $result2 = $result;
                                        try {
                                            CoroutineScope $this$withContext2 = $this$withContext;
                                            AppLogger.INSTANCE.error("BackupViewModel", "[Backup] deleting '" + str2 + "' from '" + outcome2.getName() + "' failed: " + it2.getMessage());
                                            List list = failed;
                                            String name = outcome2.getName();
                                            message2 = it2.getMessage();
                                            if (message2 == null) {
                                                message2 = it2.getClass().getSimpleName();
                                            }
                                            list.add(name + ": " + message2);
                                            backupViewModel$removeHistoryRecordWithFiles$failures$1 = this;
                                            $result = $result2;
                                            $this$withContext = $this$withContext2;
                                        } catch (Throwable th2) {
                                            t = th2;
                                            AppLogger.INSTANCE.error("BackupViewModel", "[Backup] delete-with-files setup failed: " + t.getMessage());
                                            List list2 = failed;
                                            message = t.getMessage();
                                            if (message == null) {
                                                message = t.getClass().getSimpleName();
                                            }
                                            list2.add(message);
                                            return failed;
                                        }
                                    } else {
                                        backupViewModel$removeHistoryRecordWithFiles$failures$1 = this;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            t = th3;
                            AppLogger.INSTANCE.error("BackupViewModel", "[Backup] delete-with-files setup failed: " + t.getMessage());
                            List list3 = failed;
                            message = t.getMessage();
                            if (message == null) {
                                message = t.getClass().getSimpleName();
                            }
                            list3.add(message);
                            return failed;
                        }
                    } else {
                        it3 = $this$any$iv.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                outcome = (BackupHistory.DestinationOutcome) it3.next();
                                Iterable $this$firstOrNull$iv3 = store.getRemotes();
                                it4 = $this$firstOrNull$iv3.iterator();
                                do {
                                    if (it4.hasNext()) {
                                        element$iv2 = it4.next();
                                    } else {
                                        element$iv2 = null;
                                    }
                                    remote2 = (RcloneRemoteStore.Remote) element$iv2;
                                    if (remote2 != null) {
                                        z2 = false;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        hasNonLocalDest = true;
                                    }
                                } while (!Intrinsics.areEqual(((RcloneRemoteStore.Remote) element$iv2).getName(), outcome.getName()));
                                remote2 = (RcloneRemoteStore.Remote) element$iv2;
                                if (remote2 != null) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    hasNonLocalDest = true;
                                }
                            } else {
                                hasNonLocalDest = false;
                            }
                        }
                        if (hasNonLocalDest) {
                            store.syncToRclone();
                        }
                        uploader = new RcloneChunkedUpload(backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication());
                        localDelivery = new LocalFolderDelivery(backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication());
                        while (r9.hasNext()) {
                            Iterable $this$firstOrNull$iv4 = store.getRemotes();
                            it = $this$firstOrNull$iv4.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    element$iv = it.next();
                                    if (Intrinsics.areEqual(((RcloneRemoteStore.Remote) element$iv).getName(), outcome2.getName())) {
                                        obj2 = element$iv;
                                    }
                                } else {
                                    obj2 = null;
                                }
                            }
                            remote = (RcloneRemoteStore.Remote) obj2;
                            if (remote == null) {
                                failed.add(outcome2.getName() + ": " + backupViewModel$removeHistoryRecordWithFiles$failures$1.this$0.getApplication().getString(R.string.backup_delete_files_dest_missing));
                            } else {
                                str = backupViewModel$removeHistoryRecordWithFiles$failures$1.$name;
                                Result.Companion companion3 = Result.INSTANCE;
                                if (RcloneRemoteStore.INSTANCE.isLocalFolder(remote.getBackend())) {
                                    treeUri = remote.getParams().get(RcloneRemoteStore.PARAM_TREE_URI);
                                    if (treeUri == null) {
                                        treeUri = "";
                                    }
                                    if (treeUri.length() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (!z) {
                                        throw new IllegalStateException("This folder destination is missing its location.");
                                    }
                                    localDelivery.delete(treeUri, str);
                                } else {
                                    uploader.deletePackage(remote, str);
                                }
                                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                                str2 = backupViewModel$removeHistoryRecordWithFiles$failures$1.$name;
                                it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                if (it2 != null) {
                                    Object $result3 = $result;
                                    CoroutineScope $this$withContext3 = $this$withContext;
                                    AppLogger.INSTANCE.error("BackupViewModel", "[Backup] deleting '" + str2 + "' from '" + outcome2.getName() + "' failed: " + it2.getMessage());
                                    List list4 = failed;
                                    String name2 = outcome2.getName();
                                    message2 = it2.getMessage();
                                    if (message2 == null) {
                                        message2 = it2.getClass().getSimpleName();
                                    }
                                    list4.add(name2 + ": " + message2);
                                    backupViewModel$removeHistoryRecordWithFiles$failures$1 = this;
                                    $result = $result3;
                                    $this$withContext = $this$withContext3;
                                } else {
                                    backupViewModel$removeHistoryRecordWithFiles$failures$1 = this;
                                }
                            }
                        }
                    }
                    break;
                } catch (Throwable th4) {
                    t = th4;
                    AppLogger.INSTANCE.error("BackupViewModel", "[Backup] delete-with-files setup failed: " + t.getMessage());
                    List list5 = failed;
                    message = t.getMessage();
                    if (message == null) {
                        message = t.getClass().getSimpleName();
                    }
                    list5.add(message);
                    return failed;
                }
                return failed;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
