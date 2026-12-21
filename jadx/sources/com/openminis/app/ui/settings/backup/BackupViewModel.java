package com.openminis.app.ui.settings.backup;

import android.app.Application;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.uistate.UiStates;
import com.openminis.app.R;
import com.openminis.app.backup.BackupCategory;
import com.openminis.app.backup.BackupHistory;
import com.openminis.app.backup.BackupImporter;
import com.openminis.app.backup.BackupManifest;
import com.openminis.app.backup.BackupPackageReader;
import com.openminis.app.backup.BackupRunController;
import com.openminis.app.backup.BackupZip;
import com.openminis.app.backup.remote.RcloneChunkedUpload;
import com.openminis.app.backup.remote.RcloneRemoteStore;
import com.openminis.app.data.db.AppDatabase;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonCancellable;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: BackupViewModel.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0007\u0018\u0000 ·\u00012\u00020\u0001:\n³\u0001´\u0001µ\u0001¶\u0001·\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010$\u001a\u00020%J\u0006\u0010.\u001a\u00020%J\u0016\u0010/\u001a\u00020%2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u0017J\u0006\u0010B\u001a\u00020%J\u0016\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0017J\u000e\u0010E\u001a\u00020%2\u0006\u00102\u001a\u00020\u0017J\u000e\u0010F\u001a\u00020%2\u0006\u0010G\u001a\u00020\u001bJ\u000f\u0010H\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0002\u0010JJ\u0006\u0010K\u001a\u00020%J\u0006\u0010L\u001a\u00020%J\u0010\u0010M\u001a\u00020%2\b\u0010N\u001a\u0004\u0018\u000101J\u000e\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020QJ\u0006\u0010R\u001a\u00020%J\u0006\u0010]\u001a\u00020%J\u0016\u0010^\u001a\u00020_2\u0006\u0010`\u001a\u000201H\u0086@¢\u0006\u0002\u0010aJ\u000e\u0010b\u001a\u00020%2\u0006\u0010`\u001a\u000201J\u000e\u0010k\u001a\u00020%2\u0006\u0010l\u001a\u00020QJ\u0010\u0010m\u001a\u00020d2\u0006\u0010n\u001a\u00020oH\u0002J\u0010\u0010p\u001a\u00020%2\u0006\u0010e\u001a\u00020dH\u0002J\f\u0010q\u001a\b\u0012\u0004\u0012\u00020(0'J\u000e\u0010v\u001a\u00020%2\u0006\u0010w\u001a\u00020(J\u0006\u0010x\u001a\u00020%J\u001a\u0010\u0083\u0001\u001a\u00020%2\u0006\u0010w\u001a\u00020(2\t\b\u0002\u0010\u0084\u0001\u001a\u000201J\u0018\u0010\u0085\u0001\u001a\u00020%2\u0006\u0010w\u001a\u00020(2\u0007\u0010\u0086\u0001\u001a\u00020zJ\u0007\u0010\u0087\u0001\u001a\u00020%J\u0007\u0010\u008e\u0001\u001a\u00020%J\u0007\u0010¢\u0001\u001a\u00020%J\u0007\u0010£\u0001\u001a\u00020%J\u0018\u0010¤\u0001\u001a\u00020%2\u0006\u0010w\u001a\u00020(2\u0007\u0010¥\u0001\u001a\u00020sJ\u0018\u0010¦\u0001\u001a\u00020%2\u0007\u0010¥\u0001\u001a\u00020s2\u0006\u0010w\u001a\u00020(J\u0019\u0010§\u0001\u001a\u00020%2\u0007\u0010¨\u0001\u001a\u00020oH\u0082@¢\u0006\u0003\u0010©\u0001J\u0017\u0010\u00ad\u0001\u001a\u00020%2\u0006\u0010D\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u0017J\u0007\u0010®\u0001\u001a\u00020%J\u0007\u0010¯\u0001\u001a\u00020%J\u0011\u0010°\u0001\u001a\u00020%2\b\u0010N\u001a\u0004\u0018\u000101J\u0007\u0010±\u0001\u001a\u00020%J\u000f\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u001a\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0'0\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0015R\u0011\u0010+\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0016\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u0013¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0015R\u0019\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u0013¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0015R\u0019\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\u0013¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0015R\u0016\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\u0013¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0015R\u0019\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0\u0013¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0015R\u001b\u0010S\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bU\u0010VR\u001a\u0010Y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0'0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0'0\u0013¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u0015R\u0016\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010d0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010d0\u0013¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0015R\u0016\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0\u0013¢\u0006\b\n\u0000\u001a\u0004\bj\u0010\u0015R\u001a\u0010r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0'0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020s0'0\u0013¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u0015R\u001a\u0010y\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0'0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010{\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020z0'0\u0013¢\u0006\b\n\u0000\u001a\u0004\b|\u0010\u0015R\u0014\u0010}\u001a\b\u0012\u0004\u0012\u0002010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010~\u001a\b\u0012\u0004\u0012\u0002010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0015R\u0015\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00170\u0013¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0015R\u0018\u0010\u0088\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u008a\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0089\u00010\u0013¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u0015R\u0012\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u008f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0013¢\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u0015R\u0018\u0010\u0092\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0093\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0094\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0093\u00010\u0013¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u0015R\u0018\u0010\u0096\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0098\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0097\u00010\u0013¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0015R\u0017\u0010\u009a\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u009b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010I0\u0013¢\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010\u0015R\u0010\u0010\u009d\u0001\u001a\u00030\u009e\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u009f\u0001\u001a\u0005\u0018\u00010 \u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010¡\u0001\u001a\u0005\u0018\u00010 \u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010ª\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010«\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0013¢\u0006\t\n\u0000\u001a\u0005\b¬\u0001\u0010\u0015¨\u0006¸\u0001"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel;", "Landroidx/lifecycle/AndroidViewModel;", KnowledgeIndex.APP, "Landroid/app/Application;", "<init>", "(Landroid/app/Application;)V", "db", "Lcom/openminis/app/data/db/AppDatabase;", "getDb", "()Lcom/openminis/app/data/db/AppDatabase;", "prefs", "Landroid/content/SharedPreferences;", "kotlin.jvm.PlatformType", "Landroid/content/SharedPreferences;", "_selected", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/backup/BackupCategory;", UiStates.SELECTED, "Lkotlinx/coroutines/flow/StateFlow;", "getSelected", "()Lkotlinx/coroutines/flow/StateFlow;", "_encrypt", "", BackupViewModel.KEY_ENCRYPT, "getEncrypt", "_maxFileSizeMB", "", BackupViewModel.KEY_MAX_FILE_MB, "getMaxFileSizeMB", "_isRunning", "runner", "Lcom/openminis/app/backup/BackupRunController;", "exportRunning", "getExportRunning", "isRunning", "stopExport", "", "_destinations", "", "Lcom/openminis/app/backup/remote/RcloneRemoteStore$Remote;", "destinations", "getDestinations", "hasDestination", "getHasDestination", "()Z", "refreshDestinations", "setDestinationEnabled", HintConstants.AUTOFILL_HINT_NAME, "", "on", "_statusText", "statusText", "getStatusText", "exportReady", "Lcom/openminis/app/backup/BackupRunController$ExportResult;", "getExportReady", "saveState", "Lcom/openminis/app/backup/BackupRunController$SaveState;", "getSaveState", "_errorText", "errorText", "getErrorText", "lastResult", "Lcom/openminis/app/backup/BackupRunController$RunResult;", "getLastResult", "clearSettledSuccess", "toggleCategory", "category", "setEncrypt", "setMaxFileSizeMB", "value", "maxFileBytesOption", "", "()Ljava/lang/Long;", "clearError", "clearExportReady", "startExport", "passphrase", "saveExportTo", "target", "Landroid/net/Uri;", "clearSaveState", "history", "Lcom/openminis/app/backup/BackupHistory;", "getHistory", "()Lcom/openminis/app/backup/BackupHistory;", "history$delegate", "Lkotlin/Lazy;", "_historyRecords", "Lcom/openminis/app/backup/BackupHistory$Record;", "historyRecords", "getHistoryRecords", "refreshHistory", "removeHistoryRecordWithFiles", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "removeHistoryRecord", "_pending", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$PendingRestore;", "pending", "getPending", "_report", "Lcom/openminis/app/backup/BackupImporter$Report;", "report", "getReport", "loadPackage", "uri", "extractAndInspect", ArchiveStreamFactory.ZIP, "Ljava/io/File;", "setPending", "listServerRemotes", "_serverPackages", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemotePackage;", "serverPackages", "getServerPackages", "listServerPackages", "remote", "clearServerPackages", "_browseEntries", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$RemoteEntry;", "browseEntries", "getBrowseEntries", "_browsePath", "browsePath", "getBrowsePath", "_browsing", "browsing", "getBrowsing", "browseDestination", "path", "deleteBrowsedPackage", "entry", "clearBrowse", "_transfer", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$TransferInfo;", "transfer", "getTransfer", "downloadCancel", "Lcom/openminis/app/backup/remote/RcloneChunkedUpload$CancelFlag;", "cancelDownload", "_openStage", "openStage", "getOpenStage", "_openProgress", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$OpenProgress;", "openProgress", "getOpenProgress", "_restoreProgress", "Lcom/openminis/app/backup/BackupImporter$Progress;", "restoreProgress", "getRestoreProgress", "_restoreEtaSeconds", "restoreEtaSeconds", "getRestoreEtaSeconds", "restoreEta", "Lcom/openminis/app/ui/settings/backup/RestoreEta;", "restoreJob", "Lkotlinx/coroutines/Job;", "openJob", "cancelOpen", "resetRestoreState", "deleteServerPackage", "pkg", "downloadServerPackage", "openPackageFile", "file", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "_restoreSelected", "restoreSelected", "getRestoreSelected", "toggleRestoreCategory", "cancelRestore", "dismissReport", "startRestore", "stopRunningRestore", "loadSelectedCategories", "DeleteWithFilesResult", "PendingRestore", "TransferInfo", "OpenProgress", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupViewModel extends AndroidViewModel {
    private static final String KEY_CATEGORIES = "selectedCategories";
    private static final String KEY_ENCRYPT = "encrypt";
    private static final String KEY_MAX_FILE_MB = "maxFileSizeMB";
    public static final int OPEN_STAGE_COUNT = 4;
    private static final long OPEN_STAGE_MS = 2500;
    public static final String STOPPED_MARKER = "stopped";
    private static final String TAG = "BackupViewModel";
    private final MutableStateFlow<List<RcloneChunkedUpload.RemoteEntry>> _browseEntries;
    private final MutableStateFlow<String> _browsePath;
    private final MutableStateFlow<Boolean> _browsing;
    private final MutableStateFlow<List<RcloneRemoteStore.Remote>> _destinations;
    private final MutableStateFlow<Boolean> _encrypt;
    private final MutableStateFlow<String> _errorText;
    private final MutableStateFlow<List<BackupHistory.Record>> _historyRecords;
    private final MutableStateFlow<Boolean> _isRunning;
    private final MutableStateFlow<Integer> _maxFileSizeMB;
    private final MutableStateFlow<OpenProgress> _openProgress;
    private final MutableStateFlow<Integer> _openStage;
    private final MutableStateFlow<PendingRestore> _pending;
    private final MutableStateFlow<BackupImporter.Report> _report;
    private final MutableStateFlow<Long> _restoreEtaSeconds;
    private final MutableStateFlow<BackupImporter.Progress> _restoreProgress;
    private final MutableStateFlow<Set<BackupCategory>> _restoreSelected;
    private final MutableStateFlow<Set<BackupCategory>> _selected;
    private final MutableStateFlow<List<RcloneChunkedUpload.RemotePackage>> _serverPackages;
    private final MutableStateFlow<String> _statusText;
    private final MutableStateFlow<TransferInfo> _transfer;
    private final StateFlow<List<RcloneChunkedUpload.RemoteEntry>> browseEntries;
    private final StateFlow<String> browsePath;
    private final StateFlow<Boolean> browsing;
    private final StateFlow<List<RcloneRemoteStore.Remote>> destinations;
    private RcloneChunkedUpload.CancelFlag downloadCancel;
    private final StateFlow<Boolean> encrypt;
    private final StateFlow<String> errorText;
    private final StateFlow<BackupRunController.ExportResult> exportReady;
    private final StateFlow<Boolean> exportRunning;

    /* JADX INFO: renamed from: history$delegate, reason: from kotlin metadata */
    private final Lazy history;
    private final StateFlow<List<BackupHistory.Record>> historyRecords;
    private final StateFlow<Boolean> isRunning;
    private final StateFlow<BackupRunController.RunResult> lastResult;
    private final StateFlow<Integer> maxFileSizeMB;
    private Job openJob;
    private final StateFlow<OpenProgress> openProgress;
    private final StateFlow<Integer> openStage;
    private final StateFlow<PendingRestore> pending;
    private final SharedPreferences prefs;
    private final StateFlow<BackupImporter.Report> report;
    private final RestoreEta restoreEta;
    private final StateFlow<Long> restoreEtaSeconds;
    private Job restoreJob;
    private final StateFlow<BackupImporter.Progress> restoreProgress;
    private final StateFlow<Set<BackupCategory>> restoreSelected;
    private final BackupRunController runner;
    private final StateFlow<BackupRunController.SaveState> saveState;
    private final StateFlow<Set<BackupCategory>> selected;
    private final StateFlow<List<RcloneChunkedUpload.RemotePackage>> serverPackages;
    private final StateFlow<String> statusText;
    private final StateFlow<TransferInfo> transfer;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$openPackageFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel", f = "BackupViewModel.kt", i = {0, 0}, l = {785}, m = "openPackageFile", n = {"this", "ticker"}, s = {"L$0", "L$1"})
    static final class C20011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C20011(Continuation<? super C20011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupViewModel.this.openPackageFile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$removeHistoryRecordWithFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel", f = "BackupViewModel.kt", i = {0, 0, 0}, l = {300}, m = "removeHistoryRecordWithFiles", n = {"this", "id", "targets"}, s = {"L$0", "L$1", "L$2"})
    static final class C20021 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C20021(Continuation<? super C20021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupViewModel.this.removeHistoryRecordWithFiles(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupViewModel(Application app) {
        super(app);
        Intrinsics.checkNotNullParameter(app, "app");
        this.prefs = app.getSharedPreferences("backup_ui", 0);
        this._selected = StateFlowKt.MutableStateFlow(loadSelectedCategories());
        this.selected = FlowKt.asStateFlow(this._selected);
        this._encrypt = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_ENCRYPT, false)));
        this.encrypt = FlowKt.asStateFlow(this._encrypt);
        this._maxFileSizeMB = StateFlowKt.MutableStateFlow(Integer.valueOf(this.prefs.getInt(KEY_MAX_FILE_MB, 0)));
        this.maxFileSizeMB = FlowKt.asStateFlow(this._maxFileSizeMB);
        this._isRunning = StateFlowKt.MutableStateFlow(false);
        this.runner = BackupRunController.INSTANCE;
        this.exportRunning = this.runner.isRunning();
        this.isRunning = FlowKt.stateIn(FlowKt.combine(this._isRunning, this.runner.isRunning(), new C19981(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), this.runner.isRunning().getValue());
        this._destinations = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.destinations = FlowKt.asStateFlow(this._destinations);
        this._statusText = StateFlowKt.MutableStateFlow(null);
        this.statusText = FlowKt.stateIn(FlowKt.combine(this._statusText, this.runner.getStatusText(), new BackupViewModel$statusText$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
        this.exportReady = this.runner.getExportReady();
        this.saveState = this.runner.getSaveState();
        this._errorText = StateFlowKt.MutableStateFlow(null);
        this.errorText = FlowKt.stateIn(FlowKt.combine(this._errorText, this.runner.getErrorText(), new BackupViewModel$errorText$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
        this.lastResult = this.runner.getLastResult();
        this.history = LazyKt.lazy(new Function0() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BackupViewModel.history_delegate$lambda$6(this.f$0);
            }
        });
        this._historyRecords = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.historyRecords = FlowKt.asStateFlow(this._historyRecords);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
        this._pending = StateFlowKt.MutableStateFlow(null);
        this.pending = FlowKt.asStateFlow(this._pending);
        this._report = StateFlowKt.MutableStateFlow(null);
        this.report = FlowKt.asStateFlow(this._report);
        this._serverPackages = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.serverPackages = FlowKt.asStateFlow(this._serverPackages);
        this._browseEntries = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.browseEntries = FlowKt.asStateFlow(this._browseEntries);
        this._browsePath = StateFlowKt.MutableStateFlow("");
        this.browsePath = FlowKt.asStateFlow(this._browsePath);
        this._browsing = StateFlowKt.MutableStateFlow(false);
        this.browsing = FlowKt.asStateFlow(this._browsing);
        this._transfer = StateFlowKt.MutableStateFlow(null);
        this.transfer = FlowKt.asStateFlow(this._transfer);
        this._openStage = StateFlowKt.MutableStateFlow(null);
        this.openStage = FlowKt.asStateFlow(this._openStage);
        this._openProgress = StateFlowKt.MutableStateFlow(null);
        this.openProgress = FlowKt.asStateFlow(this._openProgress);
        this._restoreProgress = StateFlowKt.MutableStateFlow(null);
        this.restoreProgress = FlowKt.asStateFlow(this._restoreProgress);
        this._restoreEtaSeconds = StateFlowKt.MutableStateFlow(null);
        this.restoreEtaSeconds = FlowKt.asStateFlow(this._restoreEtaSeconds);
        this.restoreEta = new RestoreEta(0, null, 3, null);
        this._restoreSelected = StateFlowKt.MutableStateFlow(SetsKt.emptySet());
        this.restoreSelected = FlowKt.asStateFlow(this._restoreSelected);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AppDatabase getDb() {
        return AppDatabase.INSTANCE.getInstance(getApplication());
    }

    public final StateFlow<Set<BackupCategory>> getSelected() {
        return this.selected;
    }

    public final StateFlow<Boolean> getEncrypt() {
        return this.encrypt;
    }

    public final StateFlow<Integer> getMaxFileSizeMB() {
        return this.maxFileSizeMB;
    }

    public final StateFlow<Boolean> getExportRunning() {
        return this.exportRunning;
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$isRunning$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "restore", "export"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$isRunning$1", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C19981 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        C19981(Continuation<? super C19981> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Boolean bool2, Continuation<? super Boolean> continuation) {
            return invoke(bool.booleanValue(), bool2.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, boolean z2, Continuation<? super Boolean> continuation) {
            C19981 c19981 = new C19981(continuation);
            c19981.Z$0 = z;
            c19981.Z$1 = z2;
            return c19981.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    boolean restore = this.Z$0;
                    boolean export = this.Z$1;
                    boolean restore2 = restore || export;
                    return Boxing.boxBoolean(restore2);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final StateFlow<Boolean> isRunning() {
        return this.isRunning;
    }

    public final void stopExport() {
        this.runner.stop();
    }

    public final StateFlow<List<RcloneRemoteStore.Remote>> getDestinations() {
        return this.destinations;
    }

    public final boolean getHasDestination() {
        Iterable $this$any$iv = this._destinations.getValue();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            RcloneRemoteStore.Remote it = (RcloneRemoteStore.Remote) element$iv;
            if (it.getEnabled()) {
                return true;
            }
        }
        return false;
    }

    public final void refreshDestinations() {
        Object objM13175constructorimpl;
        MutableStateFlow<List<RcloneRemoteStore.Remote>> mutableStateFlow = this._destinations;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(new RcloneRemoteStore(getApplication()).getRemotes());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = listEmptyList;
        }
        mutableStateFlow.setValue((List<RcloneRemoteStore.Remote>) objM13175constructorimpl);
    }

    public final void setDestinationEnabled(String name, boolean on) {
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupViewModel $this$setDestinationEnabled_u24lambda_u242 = this;
            new RcloneRemoteStore($this$setDestinationEnabled_u24lambda_u242.getApplication()).setEnabled(name, on);
            Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        refreshDestinations();
    }

    public final StateFlow<String> getStatusText() {
        return this.statusText;
    }

    public final StateFlow<BackupRunController.ExportResult> getExportReady() {
        return this.exportReady;
    }

    public final StateFlow<BackupRunController.SaveState> getSaveState() {
        return this.saveState;
    }

    public final StateFlow<String> getErrorText() {
        return this.errorText;
    }

    public final StateFlow<BackupRunController.RunResult> getLastResult() {
        return this.lastResult;
    }

    public final void clearSettledSuccess() {
        this.runner.clearSettledSuccess();
    }

    public final void toggleCategory(BackupCategory category, boolean on) {
        Intrinsics.checkNotNullParameter(category, "category");
        MutableStateFlow<Set<BackupCategory>> mutableStateFlow = this._selected;
        Set<BackupCategory> mutableSet = CollectionsKt.toMutableSet(this._selected.getValue());
        if (on) {
            mutableSet.add(category);
        } else {
            mutableSet.remove(category);
        }
        mutableStateFlow.setValue(mutableSet);
        this.prefs.edit().putString(KEY_CATEGORIES, CollectionsKt.joinToString$default(this._selected.getValue(), ",", null, null, 0, null, new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupViewModel.toggleCategory$lambda$4((BackupCategory) obj);
            }
        }, 30, null)).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toggleCategory$lambda$4(BackupCategory it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getKey();
    }

    public final void setEncrypt(boolean on) {
        this._encrypt.setValue(Boolean.valueOf(on));
        this.prefs.edit().putBoolean(KEY_ENCRYPT, on).apply();
    }

    public final void setMaxFileSizeMB(int value) {
        this._maxFileSizeMB.setValue(Integer.valueOf(value));
        this.prefs.edit().putInt(KEY_MAX_FILE_MB, value).apply();
    }

    private final Long maxFileBytesOption() {
        int mb = this._maxFileSizeMB.getValue().intValue();
        switch (mb) {
            case -1:
                return 0L;
            case 0:
                return null;
            default:
                return Long.valueOf(((long) mb) * 1024 * 1024);
        }
    }

    public final void clearError() {
        this._errorText.setValue(null);
        this.runner.clearError();
    }

    public final void clearExportReady() {
        this.runner.clearExportReady();
    }

    public final void startExport(String passphrase) {
        if (this.isRunning.getValue().booleanValue()) {
            return;
        }
        Set<BackupCategory> value = this._selected.getValue();
        if (value.isEmpty()) {
            this._errorText.setValue("Choose at least one thing to include.");
            return;
        }
        boolean encrypting = this._encrypt.getValue().booleanValue();
        if (encrypting) {
            String str = passphrase;
            if (str == null || str.length() == 0) {
                this._errorText.setValue("Set a passphrase to encrypt this backup.");
                return;
            }
        }
        String str2 = null;
        this._errorText.setValue(null);
        refreshDestinations();
        BackupRunController backupRunController = this.runner;
        Application application = getApplication();
        Long lMaxFileBytesOption = maxFileBytesOption();
        if (passphrase != null && encrypting) {
            str2 = passphrase;
        }
        backupRunController.start(application, new BackupRunController.Request(value, lMaxFileBytesOption, str2));
    }

    public final void saveExportTo(Uri target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.runner.saveTo(getApplication(), target);
    }

    public final void clearSaveState() {
        this.runner.clearSaveState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BackupHistory getHistory() {
        return (BackupHistory) this.history.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BackupHistory history_delegate$lambda$6(BackupViewModel this$0) {
        return BackupHistory.INSTANCE.get(this$0.getApplication());
    }

    public final StateFlow<List<BackupHistory.Record>> getHistoryRecords() {
        return this.historyRecords;
    }

    public final void refreshHistory() {
        this._historyRecords.setValue(getHistory().records());
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$1", f = "BackupViewModel.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    StateFlow<Long> historyVersion = BackupViewModel.this.runner.getHistoryVersion();
                    final BackupViewModel backupViewModel = BackupViewModel.this;
                    this.label = 1;
                    if (historyVersion.collect(new FlowCollector() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel.1.1
                        public final Object emit(long it, Continuation<? super Unit> continuation) {
                            backupViewModel._historyRecords.setValue(backupViewModel.getHistory().records());
                            return Unit.INSTANCE;
                        }

                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public /* bridge */ /* synthetic */ Object emit(Object value, Continuation $completion) {
                            return emit(((Number) value).longValue(), (Continuation<? super Unit>) $completion);
                        }
                    }, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult;", "", "Success", "Failed", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult$Failed;", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface DeleteWithFilesResult {

        /* JADX INFO: compiled from: BackupViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult$Success;", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult;", "destinations", "", "<init>", "(I)V", "getDestinations", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success implements DeleteWithFilesResult {
            public static final int $stable = 0;
            private final int destinations;

            public static /* synthetic */ Success copy$default(Success success, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = success.destinations;
                }
                return success.copy(i);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getDestinations() {
                return this.destinations;
            }

            public final Success copy(int destinations) {
                return new Success(destinations);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && this.destinations == ((Success) other).destinations;
            }

            public int hashCode() {
                return Integer.hashCode(this.destinations);
            }

            public String toString() {
                return "Success(destinations=" + this.destinations + ")";
            }

            public Success(int destinations) {
                this.destinations = destinations;
            }

            public final int getDestinations() {
                return this.destinations;
            }
        }

        /* JADX INFO: compiled from: BackupViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult$Failed;", "Lcom/openminis/app/ui/settings/backup/BackupViewModel$DeleteWithFilesResult;", "failures", "", "", "<init>", "(Ljava/util/List;)V", "getFailures", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failed implements DeleteWithFilesResult {
            public static final int $stable = 8;
            private final List<String> failures;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Failed copy$default(Failed failed, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = failed.failures;
                }
                return failed.copy(list);
            }

            public final List<String> component1() {
                return this.failures;
            }

            public final Failed copy(List<String> failures) {
                Intrinsics.checkNotNullParameter(failures, "failures");
                return new Failed(failures);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.failures, ((Failed) other).failures);
            }

            public int hashCode() {
                return this.failures.hashCode();
            }

            public String toString() {
                return "Failed(failures=" + this.failures + ")";
            }

            public Failed(List<String> failures) {
                Intrinsics.checkNotNullParameter(failures, "failures");
                this.failures = failures;
            }

            public final List<String> getFailures() {
                return this.failures;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x007e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object removeHistoryRecordWithFiles(String str, Continuation<? super DeleteWithFilesResult> continuation) {
        C20021 c20021;
        BackupViewModel backupViewModel;
        String id;
        Object element$iv;
        BackupHistory.Record record;
        String name;
        String str2;
        boolean z;
        Collection destination$iv$iv;
        List targets;
        Object objWithContext;
        List targets2;
        BackupHistory.DestinationOutcome it;
        BackupHistory.Record it2;
        if (continuation instanceof C20021) {
            c20021 = (C20021) continuation;
            if ((c20021.label & Integer.MIN_VALUE) != 0) {
                c20021.label -= Integer.MIN_VALUE;
            } else {
                c20021 = new C20021(continuation);
            }
        } else {
            c20021 = new C20021(continuation);
        }
        Object $result = c20021.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c20021.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                backupViewModel = this;
                id = str;
                Iterable $this$firstOrNull$iv = backupViewModel.getHistory().records();
                Iterator it3 = $this$firstOrNull$iv.iterator();
                do {
                    if (it3.hasNext()) {
                        element$iv = it3.next();
                        it2 = (BackupHistory.Record) element$iv;
                    } else {
                        element$iv = null;
                    }
                    record = (BackupHistory.Record) element$iv;
                    if (record != null) {
                        name = record.getPackageName();
                    } else {
                        name = null;
                    }
                    if (record != null) {
                        str2 = name;
                        if (str2 != null || str2.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            Iterable $this$filterTo$iv$iv = record.getDestinations();
                            destination$iv$iv = new ArrayList();
                            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                                it = (BackupHistory.DestinationOutcome) element$iv$iv;
                                if (it.getSucceeded()) {
                                    destination$iv$iv.add(element$iv$iv);
                                }
                            }
                            targets = (List) destination$iv$iv;
                            CoroutineDispatcher io2 = Dispatchers.getIO();
                            BackupViewModel$removeHistoryRecordWithFiles$failures$1 backupViewModel$removeHistoryRecordWithFiles$failures$1 = new BackupViewModel$removeHistoryRecordWithFiles$failures$1(backupViewModel, targets, name, null);
                            c20021.L$0 = backupViewModel;
                            c20021.L$1 = id;
                            c20021.L$2 = targets;
                            c20021.label = 1;
                            objWithContext = BuildersKt.withContext(io2, backupViewModel$removeHistoryRecordWithFiles$failures$1, c20021);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            targets2 = targets;
                        }
                        break;
                    }
                    backupViewModel.removeHistoryRecord(id);
                    return new DeleteWithFilesResult.Success(0);
                } while (!Intrinsics.areEqual(it2.getId(), id));
                record = (BackupHistory.Record) element$iv;
                if (record != null) {
                    name = record.getPackageName();
                } else {
                    name = null;
                }
                if (record != null) {
                    str2 = name;
                    if (str2 != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        Iterable $this$filterTo$iv$iv2 = record.getDestinations();
                        destination$iv$iv = new ArrayList();
                        while (r14.hasNext()) {
                            it = (BackupHistory.DestinationOutcome) element$iv$iv;
                            if (it.getSucceeded()) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        targets = (List) destination$iv$iv;
                        CoroutineDispatcher io3 = Dispatchers.getIO();
                        BackupViewModel$removeHistoryRecordWithFiles$failures$1 backupViewModel$removeHistoryRecordWithFiles$failures$2 = new BackupViewModel$removeHistoryRecordWithFiles$failures$1(backupViewModel, targets, name, null);
                        c20021.L$0 = backupViewModel;
                        c20021.L$1 = id;
                        c20021.L$2 = targets;
                        c20021.label = 1;
                        objWithContext = BuildersKt.withContext(io3, backupViewModel$removeHistoryRecordWithFiles$failures$2, c20021);
                        if (objWithContext == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        targets2 = targets;
                    }
                    break;
                }
                backupViewModel.removeHistoryRecord(id);
                return new DeleteWithFilesResult.Success(0);
            case 1:
                targets2 = (List) c20021.L$2;
                id = (String) c20021.L$1;
                backupViewModel = (BackupViewModel) c20021.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List failures = (List) objWithContext;
        if (!failures.isEmpty()) {
            return new DeleteWithFilesResult.Failed(failures);
        }
        backupViewModel.removeHistoryRecord(id);
        return new DeleteWithFilesResult.Success(targets2.size());
    }

    public final void removeHistoryRecord(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getHistory().remove(id);
        this._historyRecords.setValue(getHistory().records());
    }

    public final StateFlow<PendingRestore> getPending() {
        return this.pending;
    }

    public final StateFlow<BackupImporter.Report> getReport() {
        return this.report;
    }

    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel$PendingRestore;", "", "extractedRoot", "Ljava/io/File;", "manifest", "Lcom/openminis/app/backup/BackupManifest;", "availableCategories", "", "Lcom/openminis/app/backup/BackupCategory;", "<init>", "(Ljava/io/File;Lcom/openminis/app/backup/BackupManifest;Ljava/util/Set;)V", "getExtractedRoot", "()Ljava/io/File;", "getManifest", "()Lcom/openminis/app/backup/BackupManifest;", "getAvailableCategories", "()Ljava/util/Set;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PendingRestore {
        public static final int $stable = 8;
        private final Set<BackupCategory> availableCategories;
        private final File extractedRoot;
        private final BackupManifest manifest;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PendingRestore copy$default(PendingRestore pendingRestore, File file, BackupManifest backupManifest, Set set, int i, Object obj) {
            if ((i & 1) != 0) {
                file = pendingRestore.extractedRoot;
            }
            if ((i & 2) != 0) {
                backupManifest = pendingRestore.manifest;
            }
            if ((i & 4) != 0) {
                set = pendingRestore.availableCategories;
            }
            return pendingRestore.copy(file, backupManifest, set);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getExtractedRoot() {
            return this.extractedRoot;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final BackupManifest getManifest() {
            return this.manifest;
        }

        public final Set<BackupCategory> component3() {
            return this.availableCategories;
        }

        public final PendingRestore copy(File extractedRoot, BackupManifest manifest, Set<? extends BackupCategory> availableCategories) {
            Intrinsics.checkNotNullParameter(extractedRoot, "extractedRoot");
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(availableCategories, "availableCategories");
            return new PendingRestore(extractedRoot, manifest, availableCategories);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingRestore)) {
                return false;
            }
            PendingRestore pendingRestore = (PendingRestore) other;
            return Intrinsics.areEqual(this.extractedRoot, pendingRestore.extractedRoot) && Intrinsics.areEqual(this.manifest, pendingRestore.manifest) && Intrinsics.areEqual(this.availableCategories, pendingRestore.availableCategories);
        }

        public int hashCode() {
            return (((this.extractedRoot.hashCode() * 31) + this.manifest.hashCode()) * 31) + this.availableCategories.hashCode();
        }

        public String toString() {
            return "PendingRestore(extractedRoot=" + this.extractedRoot + ", manifest=" + this.manifest + ", availableCategories=" + this.availableCategories + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PendingRestore(File extractedRoot, BackupManifest manifest, Set<? extends BackupCategory> availableCategories) {
            Intrinsics.checkNotNullParameter(extractedRoot, "extractedRoot");
            Intrinsics.checkNotNullParameter(manifest, "manifest");
            Intrinsics.checkNotNullParameter(availableCategories, "availableCategories");
            this.extractedRoot = extractedRoot;
            this.manifest = manifest;
            this.availableCategories = availableCategories;
        }

        public final File getExtractedRoot() {
            return this.extractedRoot;
        }

        public final BackupManifest getManifest() {
            return this.manifest;
        }

        public final Set<BackupCategory> getAvailableCategories() {
            return this.availableCategories;
        }
    }

    public final void loadPackage(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this._isRunning.setValue(true);
        this._statusText.setValue(getApplication().getString(R.string.restore_progress_reading));
        this._report.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20001(uri, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$loadPackage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$loadPackage$1", f = "BackupViewModel.kt", i = {}, l = {401}, m = "invokeSuspend", n = {}, s = {})
    static final class C20001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C20001(Uri uri, Continuation<? super C20001> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupViewModel.this.new C20001(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v10, types: [com.openminis.app.ui.settings.backup.BackupViewModel$PendingRestore] */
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
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupViewModel$loadPackage$1$pending$1(BackupViewModel.this, this.$uri, null), this);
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
                        obj = (PendingRestore) r10;
                        BackupViewModel.this.setPending(obj);
                        BackupViewModel.this._statusText.setValue(null);
                        BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        obj = obj;
                        AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] load failed: " + e.getMessage());
                        MutableStateFlow mutableStateFlow = BackupViewModel.this._errorText;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "This file could not be read as a backup.";
                        }
                        mutableStateFlow.setValue(message);
                        BackupViewModel.this._statusText.setValue(null);
                        BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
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

    /* JADX INFO: Access modifiers changed from: private */
    public final PendingRestore extractAndInspect(File zip) {
        final File extracted = new File(getApplication().getCacheDir(), "restore-extract");
        FilesKt.deleteRecursively(extracted);
        extracted.mkdirs();
        final Ref.IntRef files = new Ref.IntRef();
        final Ref.LongRef bytes = new Ref.LongRef();
        BackupZip.INSTANCE.extract(zip, extracted, new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupViewModel.extractAndInspect$lambda$10(files, bytes, extracted, this, (String) obj);
            }
        });
        File root = BackupZip.INSTANCE.packageRoot(extracted);
        BackupManifest manifest = new BackupPackageReader(root).readManifest();
        Iterable $this$mapNotNull$iv = manifest.getCategories().keySet();
        BackupCategory.Companion companion = BackupCategory.INSTANCE;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Ref.IntRef files2 = files;
            String p0 = (String) element$iv$iv$iv;
            BackupCategory backupCategoryFromKey = companion.fromKey(p0);
            if (backupCategoryFromKey != null) {
                destination$iv$iv.add(backupCategoryFromKey);
            }
            files = files2;
        }
        Set avail = CollectionsKt.toSet((List) destination$iv$iv);
        return new PendingRestore(extracted, manifest, avail);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit extractAndInspect$lambda$10(Ref.IntRef $files, Ref.LongRef $bytes, File $extracted, BackupViewModel this$0, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        $files.element++;
        $bytes.element += new File($extracted, name).length();
        this$0._openProgress.setValue(new OpenProgress($files.element, $bytes.element, StringsKt.substringAfterLast$default(name, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPending(PendingRestore pending) {
        this._pending.setValue(pending);
        this._restoreSelected.setValue(pending.getAvailableCategories());
    }

    public final List<RcloneRemoteStore.Remote> listServerRemotes() {
        return new RcloneRemoteStore(getApplication()).getRemotes();
    }

    public final StateFlow<List<RcloneChunkedUpload.RemotePackage>> getServerPackages() {
        return this.serverPackages;
    }

    public final void listServerPackages(RcloneRemoteStore.Remote remote) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        this._isRunning.setValue(true);
        this._statusText.setValue(getApplication().getString(R.string.restore_progress_listing));
        this._serverPackages.setValue(CollectionsKt.emptyList());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19991(remote, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$listServerPackages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$listServerPackages$1", f = "BackupViewModel.kt", i = {}, l = {463}, m = "invokeSuspend", n = {}, s = {})
    static final class C19991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19991(RcloneRemoteStore.Remote remote, Continuation<? super C19991> continuation) {
            super(2, continuation);
            this.$remote = remote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupViewModel.this.new C19991(this.$remote, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupViewModel$listServerPackages$1$pkgs$1(BackupViewModel.this, this.$remote, null), this);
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
                    try {
                        $result = (List) $result;
                        BackupViewModel.this._serverPackages.setValue($result);
                        BackupViewModel.this._statusText.setValue(null);
                        BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        $result = $result;
                        AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] list server packages failed: " + e.getMessage());
                        MutableStateFlow mutableStateFlow = BackupViewModel.this._errorText;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Could not list backups on that server.";
                        }
                        mutableStateFlow.setValue(message);
                        BackupViewModel.this._statusText.setValue(null);
                        BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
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

    public final void clearServerPackages() {
        this._serverPackages.setValue(CollectionsKt.emptyList());
    }

    public final StateFlow<List<RcloneChunkedUpload.RemoteEntry>> getBrowseEntries() {
        return this.browseEntries;
    }

    public final StateFlow<String> getBrowsePath() {
        return this.browsePath;
    }

    public final StateFlow<Boolean> getBrowsing() {
        return this.browsing;
    }

    public static /* synthetic */ void browseDestination$default(BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = remote.getPath();
        }
        backupViewModel.browseDestination(remote, str);
    }

    public final void browseDestination(RcloneRemoteStore.Remote remote, String path) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(path, "path");
        this._browsing.setValue(true);
        this._errorText.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19941(path, remote, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$browseDestination$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$browseDestination$1", f = "BackupViewModel.kt", i = {}, l = {515}, m = "invokeSuspend", n = {}, s = {})
    static final class C19941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $path;
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19941(String str, RcloneRemoteStore.Remote remote, Continuation<? super C19941> continuation) {
            super(2, continuation);
            this.$path = str;
            this.$remote = remote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupViewModel.this.new C19941(this.$path, this.$remote, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19941) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupViewModel$browseDestination$1$entries$1(BackupViewModel.this, this.$remote, this.$path, null), this);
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
                    try {
                        $result = (List) $result;
                        BackupViewModel.this._browsePath.setValue(this.$path);
                        BackupViewModel.this._browseEntries.setValue($result);
                        BackupViewModel.this._browsing.setValue(Boxing.boxBoolean(false));
                    } catch (Exception e) {
                        e = e;
                        $result = $result;
                        AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] listing '" + this.$path + "' failed: " + e.getMessage());
                        MutableStateFlow mutableStateFlow = BackupViewModel.this._errorText;
                        String message = e.getMessage();
                        if (message == null) {
                            message = "Could not list that folder.";
                        }
                        mutableStateFlow.setValue(message);
                        BackupViewModel.this._browsing.setValue(Boxing.boxBoolean(false));
                    } catch (Throwable th) {
                        th = th;
                        BackupViewModel.this._browsing.setValue(Boxing.boxBoolean(false));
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

    public final void deleteBrowsedPackage(RcloneRemoteStore.Remote remote, RcloneChunkedUpload.RemoteEntry entry) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (entry.isDirectory()) {
            return;
        }
        String value = this._browsePath.getValue();
        if (value.length() == 0) {
            value = remote.getPath();
        }
        String folder = value;
        this._browsing.setValue(true);
        this._errorText.setValue(null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19951(entry, this, remote, folder, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$deleteBrowsedPackage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$deleteBrowsedPackage$1", f = "BackupViewModel.kt", i = {}, l = {548}, m = "invokeSuspend", n = {}, s = {})
    static final class C19951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RcloneChunkedUpload.RemoteEntry $entry;
        final /* synthetic */ String $folder;
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        int label;
        final /* synthetic */ BackupViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19951(RcloneChunkedUpload.RemoteEntry remoteEntry, BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, String str, Continuation<? super C19951> continuation) {
            super(2, continuation);
            this.$entry = remoteEntry;
            this.this$0 = backupViewModel;
            this.$remote = remote;
            this.$folder = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19951(this.$entry, this.this$0, this.$remote, this.$folder, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        if (BuildersKt.withContext(Dispatchers.getIO(), new C03271(this.this$0, this.$remote, this.$entry, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this.this$0.browseDestination(this.$remote, this.$folder);
                return Unit.INSTANCE;
            } catch (Exception e) {
                AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] delete '" + this.$entry.getPath() + "' failed: " + e.getMessage());
                this.this$0._browsing.setValue(Boxing.boxBoolean(false));
                MutableStateFlow mutableStateFlow = this.this$0._errorText;
                String message = e.getMessage();
                if (message == null) {
                    message = "Could not delete that backup.";
                }
                mutableStateFlow.setValue(message);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$deleteBrowsedPackage$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BackupViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$deleteBrowsedPackage$1$1", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C03271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RcloneChunkedUpload.RemoteEntry $entry;
            final /* synthetic */ RcloneRemoteStore.Remote $remote;
            int label;
            final /* synthetic */ BackupViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03271(BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, RcloneChunkedUpload.RemoteEntry remoteEntry, Continuation<? super C03271> continuation) {
                super(2, continuation);
                this.this$0 = backupViewModel;
                this.$remote = remote;
                this.$entry = remoteEntry;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03271(this.this$0, this.$remote, this.$entry, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03271) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        RcloneRemoteStore store = new RcloneRemoteStore(this.this$0.getApplication());
                        store.syncToRclone();
                        new RcloneChunkedUpload(this.this$0.getApplication()).deletePackage(this.$remote, new RcloneChunkedUpload.RemotePackage(this.$entry.getPath(), this.$entry.getName(), this.$entry.getSize(), this.$entry.getModified(), 1));
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void clearBrowse() {
        this._browseEntries.setValue(CollectionsKt.emptyList());
        this._browsePath.setValue("");
    }

    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0014JB\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel$TransferInfo;", "", HintConstants.AUTOFILL_HINT_NAME, "", "bytesDone", "", "totalBytes", "bytesPerSecond", "", "secondsRemaining", "<init>", "(Ljava/lang/String;JJDLjava/lang/Long;)V", "getName", "()Ljava/lang/String;", "getBytesDone", "()J", "getTotalBytes", "getBytesPerSecond", "()D", "getSecondsRemaining", "()Ljava/lang/Long;", "Ljava/lang/Long;", "fraction", "", "getFraction", "()F", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;JJDLjava/lang/Long;)Lcom/openminis/app/ui/settings/backup/BackupViewModel$TransferInfo;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TransferInfo {
        public static final int $stable = 0;
        private final long bytesDone;
        private final double bytesPerSecond;
        private final String name;
        private final Long secondsRemaining;
        private final long totalBytes;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBytesDone() {
            return this.bytesDone;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final double getBytesPerSecond() {
            return this.bytesPerSecond;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Long getSecondsRemaining() {
            return this.secondsRemaining;
        }

        public final TransferInfo copy(String name, long bytesDone, long totalBytes, double bytesPerSecond, Long secondsRemaining) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new TransferInfo(name, bytesDone, totalBytes, bytesPerSecond, secondsRemaining);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TransferInfo)) {
                return false;
            }
            TransferInfo transferInfo = (TransferInfo) other;
            return Intrinsics.areEqual(this.name, transferInfo.name) && this.bytesDone == transferInfo.bytesDone && this.totalBytes == transferInfo.totalBytes && Double.compare(this.bytesPerSecond, transferInfo.bytesPerSecond) == 0 && Intrinsics.areEqual(this.secondsRemaining, transferInfo.secondsRemaining);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + Long.hashCode(this.bytesDone)) * 31) + Long.hashCode(this.totalBytes)) * 31) + Double.hashCode(this.bytesPerSecond)) * 31) + (this.secondsRemaining == null ? 0 : this.secondsRemaining.hashCode());
        }

        public String toString() {
            return "TransferInfo(name=" + this.name + ", bytesDone=" + this.bytesDone + ", totalBytes=" + this.totalBytes + ", bytesPerSecond=" + this.bytesPerSecond + ", secondsRemaining=" + this.secondsRemaining + ")";
        }

        public TransferInfo(String name, long bytesDone, long totalBytes, double bytesPerSecond, Long secondsRemaining) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.bytesDone = bytesDone;
            this.totalBytes = totalBytes;
            this.bytesPerSecond = bytesPerSecond;
            this.secondsRemaining = secondsRemaining;
        }

        public final String getName() {
            return this.name;
        }

        public final long getBytesDone() {
            return this.bytesDone;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final double getBytesPerSecond() {
            return this.bytesPerSecond;
        }

        public final Long getSecondsRemaining() {
            return this.secondsRemaining;
        }

        public final float getFraction() {
            if (this.totalBytes > 0) {
                return this.bytesDone / this.totalBytes;
            }
            return 0.0f;
        }
    }

    public final StateFlow<TransferInfo> getTransfer() {
        return this.transfer;
    }

    public final void cancelDownload() {
        AppLogger.INSTANCE.info(TAG, "[Restore] user cancelled download");
        RcloneChunkedUpload.CancelFlag cancelFlag = this.downloadCancel;
        if (cancelFlag != null) {
            cancelFlag.cancel();
        }
    }

    public final StateFlow<Integer> getOpenStage() {
        return this.openStage;
    }

    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/ui/settings/backup/BackupViewModel$OpenProgress;", "", "files", "", "bytes", "", "current", "", "<init>", "(IJLjava/lang/String;)V", "getFiles", "()I", "getBytes", "()J", "getCurrent", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class OpenProgress {
        public static final int $stable = 0;
        private final long bytes;
        private final String current;
        private final int files;

        public static /* synthetic */ OpenProgress copy$default(OpenProgress openProgress, int i, long j, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = openProgress.files;
            }
            if ((i2 & 2) != 0) {
                j = openProgress.bytes;
            }
            if ((i2 & 4) != 0) {
                str = openProgress.current;
            }
            return openProgress.copy(i, j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFiles() {
            return this.files;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCurrent() {
            return this.current;
        }

        public final OpenProgress copy(int files, long bytes, String current) {
            Intrinsics.checkNotNullParameter(current, "current");
            return new OpenProgress(files, bytes, current);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OpenProgress)) {
                return false;
            }
            OpenProgress openProgress = (OpenProgress) other;
            return this.files == openProgress.files && this.bytes == openProgress.bytes && Intrinsics.areEqual(this.current, openProgress.current);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.files) * 31) + Long.hashCode(this.bytes)) * 31) + this.current.hashCode();
        }

        public String toString() {
            return "OpenProgress(files=" + this.files + ", bytes=" + this.bytes + ", current=" + this.current + ")";
        }

        public OpenProgress(int files, long bytes, String current) {
            Intrinsics.checkNotNullParameter(current, "current");
            this.files = files;
            this.bytes = bytes;
            this.current = current;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final String getCurrent() {
            return this.current;
        }

        public final int getFiles() {
            return this.files;
        }
    }

    public final StateFlow<OpenProgress> getOpenProgress() {
        return this.openProgress;
    }

    public final StateFlow<BackupImporter.Progress> getRestoreProgress() {
        return this.restoreProgress;
    }

    public final StateFlow<Long> getRestoreEtaSeconds() {
        return this.restoreEtaSeconds;
    }

    public final void cancelOpen() {
        AppLogger.INSTANCE.info(TAG, "[Restore] user cancelled package open");
        Job job = this.openJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final void resetRestoreState() {
        clearBrowse();
        this._transfer.setValue(null);
        this._openStage.setValue(null);
        this._serverPackages.setValue(CollectionsKt.emptyList());
        this._errorText.setValue(null);
        this._statusText.setValue(null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$deleteServerPackage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$deleteServerPackage$1", f = "BackupViewModel.kt", i = {}, l = {692}, m = "invokeSuspend", n = {}, s = {})
    static final class C19961 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RcloneChunkedUpload.RemotePackage $pkg;
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        int label;
        final /* synthetic */ BackupViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19961(RcloneChunkedUpload.RemotePackage remotePackage, BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, Continuation<? super C19961> continuation) {
            super(2, continuation);
            this.$pkg = remotePackage;
            this.this$0 = backupViewModel;
            this.$remote = remote;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C19961(this.$pkg, this.this$0, this.$remote, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19961) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            this.label = 1;
                            if (BuildersKt.withContext(Dispatchers.getIO(), new C03281(this.this$0, this.$remote, this.$pkg, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Exception e) {
                    AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Backup] delete '" + this.$pkg.getDisplayName() + "' failed: " + e.getMessage());
                    MutableStateFlow mutableStateFlow = this.this$0._errorText;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "Could not delete that backup.";
                    }
                    mutableStateFlow.setValue(message);
                }
                this.this$0._isRunning.setValue(Boxing.boxBoolean(false));
                this.this$0.listServerPackages(this.$remote);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                this.this$0._isRunning.setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$deleteServerPackage$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BackupViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$deleteServerPackage$1$1", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C03281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ RcloneChunkedUpload.RemotePackage $pkg;
            final /* synthetic */ RcloneRemoteStore.Remote $remote;
            int label;
            final /* synthetic */ BackupViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03281(BackupViewModel backupViewModel, RcloneRemoteStore.Remote remote, RcloneChunkedUpload.RemotePackage remotePackage, Continuation<? super C03281> continuation) {
                super(2, continuation);
                this.this$0 = backupViewModel;
                this.$remote = remote;
                this.$pkg = remotePackage;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03281(this.this$0, this.$remote, this.$pkg, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        RcloneRemoteStore store = new RcloneRemoteStore(this.this$0.getApplication());
                        store.syncToRclone();
                        new RcloneChunkedUpload(this.this$0.getApplication()).deletePackage(this.$remote, this.$pkg);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void deleteServerPackage(RcloneRemoteStore.Remote remote, RcloneChunkedUpload.RemotePackage pkg) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        this._isRunning.setValue(true);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19961(pkg, this, remote, null), 3, null);
    }

    public final void downloadServerPackage(RcloneChunkedUpload.RemotePackage pkg, RcloneRemoteStore.Remote remote) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(remote, "remote");
        this._isRunning.setValue(true);
        this._report.setValue(null);
        this._errorText.setValue(null);
        RcloneChunkedUpload.CancelFlag flag = new RcloneChunkedUpload.CancelFlag();
        this.downloadCancel = flag;
        this._transfer.setValue(new TransferInfo(pkg.getDisplayName(), 0L, pkg.getSize(), 0.0d, null));
        File dest = new File(getApplication().getCacheDir(), "restore-server.minisbak");
        this.openJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C19971(dest, pkg, remote, flag, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1", f = "BackupViewModel.kt", i = {2}, l = {722, 737, 740}, m = "invokeSuspend", n = {"e"}, s = {"L$0"})
    static final class C19971 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ File $dest;
        final /* synthetic */ RcloneChunkedUpload.CancelFlag $flag;
        final /* synthetic */ RcloneChunkedUpload.RemotePackage $pkg;
        final /* synthetic */ RcloneRemoteStore.Remote $remote;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19971(File file, RcloneChunkedUpload.RemotePackage remotePackage, RcloneRemoteStore.Remote remote, RcloneChunkedUpload.CancelFlag cancelFlag, Continuation<? super C19971> continuation) {
            super(2, continuation);
            this.$dest = file;
            this.$pkg = remotePackage;
            this.$remote = remote;
            this.$flag = cancelFlag;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BackupViewModel.this.new C19971(this.$dest, this.$pkg, this.$remote, this.$flag, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C19971) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0074 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CancellationException e;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    try {
                        try {
                            switch (this.label) {
                                case 0:
                                    ResultKt.throwOnFailure($result);
                                    this.label = 1;
                                    if (BuildersKt.withContext(Dispatchers.getIO(), new C03291(BackupViewModel.this, this.$pkg, this.$remote, this.$dest, this.$flag, null), this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BackupViewModel.this._transfer.setValue(null);
                                    this.label = 2;
                                    if (BackupViewModel.this.openPackageFile(this.$dest, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BackupViewModel.this.downloadCancel = null;
                                    BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                    return Unit.INSTANCE;
                                case 1:
                                    ResultKt.throwOnFailure($result);
                                    BackupViewModel.this._transfer.setValue(null);
                                    this.label = 2;
                                    if (BackupViewModel.this.openPackageFile(this.$dest, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    BackupViewModel.this.downloadCancel = null;
                                    BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                    return Unit.INSTANCE;
                                case 2:
                                    ResultKt.throwOnFailure($result);
                                    BackupViewModel.this.downloadCancel = null;
                                    BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                    return Unit.INSTANCE;
                                case 3:
                                    e = (CancellationException) this.L$0;
                                    ResultKt.throwOnFailure($result);
                                    BackupViewModel.this._transfer.setValue(null);
                                    BackupViewModel.this._statusText.setValue(null);
                                    throw e;
                                default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        } catch (CancellationException e2) {
                            AppLogger.INSTANCE.info(BackupViewModel.TAG, "[Restore] download cancelled");
                            this.L$0 = e2;
                            this.label = 3;
                            if (BuildersKt.withContext(NonCancellable.INSTANCE.plus(Dispatchers.getIO()), new AnonymousClass2(this.$dest, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            e = e2;
                        }
                    } catch (Exception e3) {
                        AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] server download failed: " + e3.getMessage());
                        MutableStateFlow mutableStateFlow = BackupViewModel.this._errorText;
                        String message = e3.getMessage();
                        if (message == null) {
                            message = "Could not download that backup.";
                        }
                        mutableStateFlow.setValue(message);
                        BackupViewModel.this._transfer.setValue(null);
                        BackupViewModel.this._statusText.setValue(null);
                    }
                } catch (RcloneChunkedUpload.CancelledException e4) {
                    AppLogger.INSTANCE.info(BackupViewModel.TAG, "[Restore] download cancelled by user");
                    BackupViewModel.this._transfer.setValue(null);
                    BackupViewModel.this._statusText.setValue(null);
                }
            } catch (Throwable th) {
                BackupViewModel.this.downloadCancel = null;
                BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                throw th;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BackupViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1$1", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C03291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ File $dest;
            final /* synthetic */ RcloneChunkedUpload.CancelFlag $flag;
            final /* synthetic */ RcloneChunkedUpload.RemotePackage $pkg;
            final /* synthetic */ RcloneRemoteStore.Remote $remote;
            int label;
            final /* synthetic */ BackupViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C03291(BackupViewModel backupViewModel, RcloneChunkedUpload.RemotePackage remotePackage, RcloneRemoteStore.Remote remote, File file, RcloneChunkedUpload.CancelFlag cancelFlag, Continuation<? super C03291> continuation) {
                super(2, continuation);
                this.this$0 = backupViewModel;
                this.$pkg = remotePackage;
                this.$remote = remote;
                this.$dest = file;
                this.$flag = cancelFlag;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03291(this.this$0, this.$pkg, this.$remote, this.$dest, this.$flag, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C03291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        RcloneRemoteStore store = new RcloneRemoteStore(this.this$0.getApplication());
                        store.syncToRclone();
                        RcloneChunkedUpload rcloneChunkedUpload = new RcloneChunkedUpload(this.this$0.getApplication());
                        RcloneChunkedUpload.RemotePackage remotePackage = this.$pkg;
                        RcloneRemoteStore.Remote remote = this.$remote;
                        File file = this.$dest;
                        RcloneChunkedUpload.CancelFlag cancelFlag = this.$flag;
                        final BackupViewModel backupViewModel = this.this$0;
                        final RcloneChunkedUpload.RemotePackage remotePackage2 = this.$pkg;
                        rcloneChunkedUpload.download(remotePackage, remote, file, cancelFlag, new Function1() { // from class: com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return BackupViewModel.C19971.C03291.invokeSuspend$lambda$0(backupViewModel, remotePackage2, (RcloneChunkedUpload.Progress) obj2);
                            }
                        });
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit invokeSuspend$lambda$0(BackupViewModel this$0, RcloneChunkedUpload.RemotePackage $pkg, RcloneChunkedUpload.Progress p) {
                this$0._transfer.setValue(new TransferInfo($pkg.getDisplayName(), p.getBytesSent(), p.getTotalBytes(), p.getBytesPerSecond(), p.getSecondsRemaining()));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: BackupViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$downloadServerPackage$1$2", f = "BackupViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
            final /* synthetic */ File $dest;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(File file, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$dest = file;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$dest, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        return Boxing.boxBoolean(this.$dest.delete());
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object openPackageFile(File file, Continuation<? super Unit> continuation) throws Throwable {
        C20011 c20011;
        BackupViewModel backupViewModel;
        Throwable th;
        Job ticker;
        Object objWithContext;
        if (continuation instanceof C20011) {
            c20011 = (C20011) continuation;
            if ((c20011.label & Integer.MIN_VALUE) != 0) {
                c20011.label -= Integer.MIN_VALUE;
            } else {
                c20011 = new C20011(continuation);
            }
        } else {
            c20011 = new C20011(continuation);
        }
        Object $result = c20011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c20011.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                this._openStage.setValue(Boxing.boxInt(0));
                Job ticker2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new BackupViewModel$openPackageFile$ticker$1(this, null), 3, null);
                try {
                    CoroutineDispatcher io2 = Dispatchers.getIO();
                    BackupViewModel$openPackageFile$pending$1 backupViewModel$openPackageFile$pending$1 = new BackupViewModel$openPackageFile$pending$1(this, file, null);
                    c20011.L$0 = this;
                    c20011.L$1 = ticker2;
                    c20011.label = 1;
                    objWithContext = BuildersKt.withContext(io2, backupViewModel$openPackageFile$pending$1, c20011);
                    if (objWithContext == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    backupViewModel = this;
                    ticker = ticker2;
                    PendingRestore pending = (PendingRestore) objWithContext;
                    JobKt.ensureActive(c20011.getContext());
                    backupViewModel.setPending(pending);
                    backupViewModel._serverPackages.setValue(CollectionsKt.emptyList());
                    Job.DefaultImpls.cancel$default(ticker, (CancellationException) null, 1, (Object) null);
                    backupViewModel._openStage.setValue(null);
                    backupViewModel._openProgress.setValue(null);
                    backupViewModel._statusText.setValue(null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    backupViewModel = this;
                    th = th2;
                    ticker = ticker2;
                    Job.DefaultImpls.cancel$default(ticker, (CancellationException) null, 1, (Object) null);
                    backupViewModel._openStage.setValue(null);
                    backupViewModel._openProgress.setValue(null);
                    backupViewModel._statusText.setValue(null);
                    throw th;
                }
            case 1:
                ticker = (Job) c20011.L$1;
                backupViewModel = (BackupViewModel) c20011.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objWithContext = $result;
                    PendingRestore pending2 = (PendingRestore) objWithContext;
                    JobKt.ensureActive(c20011.getContext());
                    backupViewModel.setPending(pending2);
                    backupViewModel._serverPackages.setValue(CollectionsKt.emptyList());
                    Job.DefaultImpls.cancel$default(ticker, (CancellationException) null, 1, (Object) null);
                    backupViewModel._openStage.setValue(null);
                    backupViewModel._openProgress.setValue(null);
                    backupViewModel._statusText.setValue(null);
                    return Unit.INSTANCE;
                } catch (Throwable th3) {
                    th = th3;
                    Job.DefaultImpls.cancel$default(ticker, (CancellationException) null, 1, (Object) null);
                    backupViewModel._openStage.setValue(null);
                    backupViewModel._openProgress.setValue(null);
                    backupViewModel._statusText.setValue(null);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final StateFlow<Set<BackupCategory>> getRestoreSelected() {
        return this.restoreSelected;
    }

    public final void toggleRestoreCategory(BackupCategory category, boolean on) {
        Intrinsics.checkNotNullParameter(category, "category");
        MutableStateFlow<Set<BackupCategory>> mutableStateFlow = this._restoreSelected;
        Set<BackupCategory> mutableSet = CollectionsKt.toMutableSet(this._restoreSelected.getValue());
        if (on) {
            mutableSet.add(category);
        } else {
            mutableSet.remove(category);
        }
        mutableStateFlow.setValue(mutableSet);
    }

    public final void cancelRestore() {
        File extractedRoot;
        PendingRestore value = this._pending.getValue();
        if (value != null && (extractedRoot = value.getExtractedRoot()) != null) {
            FilesKt.deleteRecursively(extractedRoot);
        }
        this._pending.setValue(null);
        this._restoreSelected.setValue(SetsKt.emptySet());
    }

    public final void dismissReport() {
        this._report.setValue(null);
    }

    public final void startRestore(String passphrase) {
        PendingRestore pending = this._pending.getValue();
        if (pending == null || this.isRunning.getValue().booleanValue()) {
            return;
        }
        Set<BackupCategory> value = this._restoreSelected.getValue();
        if (value.isEmpty()) {
            this._errorText.setValue("Choose at least one thing to restore.");
            return;
        }
        if (pending.getManifest().getEncryption() != null) {
            String str = passphrase;
            if (str == null || str.length() == 0) {
                this._errorText.setValue("This backup is encrypted. Enter its passphrase to restore.");
                return;
            }
        }
        this._isRunning.setValue(true);
        this._statusText.setValue(getApplication().getString(R.string.backup_restoring));
        this.restoreEta.reset();
        this._restoreEtaSeconds.setValue(null);
        this.restoreJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C20031(pending, value, passphrase, null), 3, null);
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.settings.backup.BackupViewModel$startRestore$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.settings.backup.BackupViewModel$startRestore$1", f = "BackupViewModel.kt", i = {0}, l = {834}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C20031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Set<BackupCategory> $cats;
        final /* synthetic */ String $passphrase;
        final /* synthetic */ PendingRestore $pending;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C20031(PendingRestore pendingRestore, Set<? extends BackupCategory> set, String str, Continuation<? super C20031> continuation) {
            super(2, continuation);
            this.$pending = pendingRestore;
            this.$cats = set;
            this.$passphrase = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C20031 c20031 = BackupViewModel.this.new C20031(this.$pending, this.$cats, this.$passphrase, continuation);
            c20031.L$0 = obj;
            return c20031;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C20031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:42:0x0119  */
        /* JADX WARN: Code duplicated, block: B:46:0x014d  */
        /* JADX WARN: Code duplicated, block: B:56:0x018d  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v1, types: [kotlinx.coroutines.CoroutineScope] */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CoroutineScope $this$launch;
            Exception e;
            CoroutineScope $this$launch2;
            CancellationException e2;
            String message;
            PendingRestore pendingRestore;
            File extractedRoot;
            ?? coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        $this$launch = (CoroutineScope) this.L$0;
                        try {
                            this.L$0 = $this$launch;
                            this.label = 1;
                            Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new BackupViewModel$startRestore$1$report$1(BackupViewModel.this, this.$pending, this.$cats, this.$passphrase, null), this);
                            if (objWithContext == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = objWithContext;
                            try {
                                BackupImporter.Report report = (BackupImporter.Report) $result;
                                BackupViewModel.this._report.setValue(report);
                                BackupViewModel.this._restoreProgress.setValue(null);
                                BackupViewModel.this._restoreEtaSeconds.setValue(null);
                                pendingRestore = (PendingRestore) BackupViewModel.this._pending.getValue();
                                if (pendingRestore != null && (extractedRoot = pendingRestore.getExtractedRoot()) != null) {
                                    Boxing.boxBoolean(FilesKt.deleteRecursively(extractedRoot));
                                }
                                BackupViewModel.this._pending.setValue(null);
                                BackupViewModel.this._statusText.setValue(null);
                                if (BackupViewModel.this.restoreJob == $this$launch.getCoroutineContext().get(Job.INSTANCE)) {
                                    BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                    BackupViewModel.this.restoreJob = null;
                                    BackupViewModel.this.restoreEta.reset();
                                }
                            } catch (CancellationException e3) {
                                e2 = e3;
                                AppLogger.INSTANCE.info(BackupViewModel.TAG, "[Restore] cancelled by user");
                                throw e2;
                            } catch (Exception e4) {
                                CoroutineScope coroutineScope = $this$launch;
                                e = e4;
                                $result = $result;
                                $this$launch2 = coroutineScope;
                                AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] failed: " + e.getMessage());
                                MutableStateFlow mutableStateFlow = BackupViewModel.this._errorText;
                                message = e.getMessage();
                                if (message == null) {
                                    message = "Restore failed.";
                                }
                                mutableStateFlow.setValue(message);
                                BackupViewModel.this._statusText.setValue(null);
                                BackupViewModel.this._restoreProgress.setValue(null);
                                BackupViewModel.this._restoreEtaSeconds.setValue(null);
                                if (BackupViewModel.this.restoreJob == $this$launch2.getCoroutineContext().get(Job.INSTANCE)) {
                                    BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                    BackupViewModel.this.restoreJob = null;
                                    BackupViewModel.this.restoreEta.reset();
                                }
                            } catch (Throwable th) {
                                CoroutineScope coroutineScope2 = $this$launch;
                                e = th;
                                coroutine_suspended = coroutineScope2;
                                if (BackupViewModel.this.restoreJob == coroutine_suspended.getCoroutineContext().get(Job.INSTANCE)) {
                                    BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                    BackupViewModel.this.restoreJob = null;
                                    BackupViewModel.this.restoreEta.reset();
                                }
                                throw e;
                            }
                            return Unit.INSTANCE;
                        } catch (CancellationException e5) {
                            e2 = e5;
                            AppLogger.INSTANCE.info(BackupViewModel.TAG, "[Restore] cancelled by user");
                            throw e2;
                        } catch (Exception e6) {
                            e = e6;
                            $this$launch2 = $this$launch;
                            AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] failed: " + e.getMessage());
                            MutableStateFlow mutableStateFlow2 = BackupViewModel.this._errorText;
                            message = e.getMessage();
                            if (message == null) {
                                message = "Restore failed.";
                            }
                            mutableStateFlow2.setValue(message);
                            BackupViewModel.this._statusText.setValue(null);
                            BackupViewModel.this._restoreProgress.setValue(null);
                            BackupViewModel.this._restoreEtaSeconds.setValue(null);
                            if (BackupViewModel.this.restoreJob == $this$launch2.getCoroutineContext().get(Job.INSTANCE)) {
                                BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                BackupViewModel.this.restoreJob = null;
                                BackupViewModel.this.restoreEta.reset();
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            e = th2;
                            coroutine_suspended = $this$launch;
                            if (BackupViewModel.this.restoreJob == coroutine_suspended.getCoroutineContext().get(Job.INSTANCE)) {
                                BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                BackupViewModel.this.restoreJob = null;
                                BackupViewModel.this.restoreEta.reset();
                            }
                            throw e;
                        }
                    case 1:
                        $this$launch2 = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure($result);
                            $this$launch = $this$launch2;
                            BackupImporter.Report report2 = (BackupImporter.Report) $result;
                            BackupViewModel.this._report.setValue(report2);
                            BackupViewModel.this._restoreProgress.setValue(null);
                            BackupViewModel.this._restoreEtaSeconds.setValue(null);
                            pendingRestore = (PendingRestore) BackupViewModel.this._pending.getValue();
                            if (pendingRestore != null) {
                                Boxing.boxBoolean(FilesKt.deleteRecursively(extractedRoot));
                            }
                            BackupViewModel.this._pending.setValue(null);
                            BackupViewModel.this._statusText.setValue(null);
                            if (BackupViewModel.this.restoreJob == $this$launch.getCoroutineContext().get(Job.INSTANCE)) {
                                BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                BackupViewModel.this.restoreJob = null;
                                BackupViewModel.this.restoreEta.reset();
                            }
                        } catch (CancellationException e7) {
                            e2 = e7;
                            AppLogger.INSTANCE.info(BackupViewModel.TAG, "[Restore] cancelled by user");
                            throw e2;
                        } catch (Exception e8) {
                            e = e8;
                            AppLogger.INSTANCE.error(BackupViewModel.TAG, "[Restore] failed: " + e.getMessage());
                            MutableStateFlow mutableStateFlow3 = BackupViewModel.this._errorText;
                            message = e.getMessage();
                            if (message == null) {
                                message = "Restore failed.";
                            }
                            mutableStateFlow3.setValue(message);
                            BackupViewModel.this._statusText.setValue(null);
                            BackupViewModel.this._restoreProgress.setValue(null);
                            BackupViewModel.this._restoreEtaSeconds.setValue(null);
                            if (BackupViewModel.this.restoreJob == $this$launch2.getCoroutineContext().get(Job.INSTANCE)) {
                                BackupViewModel.this._isRunning.setValue(Boxing.boxBoolean(false));
                                BackupViewModel.this.restoreJob = null;
                                BackupViewModel.this.restoreEta.reset();
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                e = th3;
            }
        }
    }

    public final void stopRunningRestore() {
        Job job = this.restoreJob;
        if (job == null) {
            return;
        }
        AppLogger.INSTANCE.info(TAG, "[Restore] stop requested by user");
        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        this.restoreJob = null;
        this._isRunning.setValue(false);
        this._restoreProgress.setValue(null);
        this._restoreEtaSeconds.setValue(null);
        this.restoreEta.reset();
        this._statusText.setValue(null);
    }

    private final Set<BackupCategory> loadSelectedCategories() {
        String raw = this.prefs.getString(KEY_CATEGORIES, null);
        if (raw == null) {
            return CollectionsKt.toSet(BackupCategory.INSTANCE.getBackupable());
        }
        Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) raw, new String[]{","}, false, 0, 6, (Object) null);
        BackupCategory.Companion companion = BackupCategory.INSTANCE;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String p0 = (String) element$iv$iv$iv;
            BackupCategory backupCategoryFromKey = companion.fromKey(p0);
            if (backupCategoryFromKey != null) {
                destination$iv$iv.add(backupCategoryFromKey);
            }
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            BackupCategory it = (BackupCategory) element$iv$iv;
            if (BackupCategory.INSTANCE.getBackupable().contains(it)) {
                destination$iv$iv2.add(element$iv$iv);
            }
        }
        Set<BackupCategory> set = CollectionsKt.toSet((List) destination$iv$iv2);
        if (set.isEmpty()) {
            set = CollectionsKt.toSet(BackupCategory.INSTANCE.getBackupable());
        }
        return set;
    }
}
