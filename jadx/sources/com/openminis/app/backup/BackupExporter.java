package com.openminis.app.backup;

import android.content.Context;
import android.util.Base64;
import androidx.autofill.HintConstants;
import androidx.core.location.LocationRequestCompat;
import com.google.common.net.HttpHeaders;
import com.google.mlkit.common.sdkinternal.Constants;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.MinisApp;
import com.openminis.app.data.db.AppDatabase;
import com.openminis.app.data.db.ChatSessionEntity;
import com.openminis.app.data.db.CompactMarkerEntity;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.data.db.MessageEntity;
import com.openminis.app.data.db.ProviderConfigDao;
import com.openminis.app.data.db.ProviderDatabase;
import com.openminis.app.data.db.ProviderThinkingRuleEntity;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.WebAppShortcutRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObjectBuilder;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: BackupExporter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 K2\u00020\u0001:\u0003IJKB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0086@¢\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0082@¢\u0006\u0002\u0010\u0010J&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0015H\u0002J\u001e\u0010&\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(H\u0082@¢\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,H\u0002J\u0016\u0010.\u001a\u00020 2\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001e\u00101\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00152\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0002J\u0018\u00106\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u00152\u0006\u00107\u001a\u000208H\u0002J\u001e\u00109\u001a\u00020\u000f2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0,2\u0006\u00102\u001a\u00020\u0015H\u0002JN\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u000e2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00130?2\u0006\u0010@\u001a\u00020A2\u0006\u00102\u001a\u00020\u00152\b\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u000eH\u0002J0\u0010E\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u00152\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020(H\u0002J\b\u0010G\u001a\u00020\u000eH\u0002J\b\u0010H\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\u0004\u0018\u00010#8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006L"}, d2 = {"Lcom/openminis/app/backup/BackupExporter;", "", "context", "Landroid/content/Context;", "db", "Lcom/openminis/app/data/db/AppDatabase;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/db/AppDatabase;)V", "export", "Lcom/openminis/app/backup/BackupExporter$Summary;", "options", "Lcom/openminis/app/backup/BackupExporter$Options;", "onProgress", "Lkotlin/Function1;", "", "", "(Lcom/openminis/app/backup/BackupExporter$Options;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportBody", "exportChats", "Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "dataDir", "Ljava/io/File;", "trees", "Lcom/openminis/app/backup/BackupFileTreeExporter;", "snapshotAtMillis", "", "(Ljava/io/File;Lcom/openminis/app/backup/BackupFileTreeExporter;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportSharedFiles", "exportSkills", "exportMemory", "exportMcpServers", "mcpServerCount", "", "source", KnowledgeIndex.APP, "Lcom/openminis/app/MinisApp;", "getApp", "()Lcom/openminis/app/MinisApp;", "exportProviders", "includeCredentials", "", "(Ljava/io/File;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportSubAgents", "roster", "", "Lcom/openminis/app/data/model/SubAgentDefinition;", "exportThinkingRules", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exportEnvironmentVariables", "exportSecrets", "staging", "categories", "", "Lcom/openminis/app/backup/BackupCategory;", "encryptStagedMembers", "keys", "Lcom/openminis/app/backup/BackupCrypto$Keys;", "writeBlobIndex", "entries", "Lcom/openminis/app/backup/BackupBlobIndexEntry;", "buildManifest", "Lcom/openminis/app/backup/BackupManifest;", "backupId", "", "blobStore", "Lcom/openminis/app/backup/BackupBlobStore;", "encryption", "Lcom/openminis/app/backup/BackupManifest$Encryption;", "deviceName", "archive", "encrypted", "appVersion", "appBuild", "Options", "Summary", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupExporter {
    private static final String TAG = "Backup";
    private final Context context;
    private final AppDatabase db;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Mutex activityLock = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupExporter$export$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupExporter", f = "BackupExporter.kt", i = {0, 0, 0, 0, 1}, l = {893, 88}, m = "export", n = {"this", "options", "onProgress", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupExporter.this.export(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupExporter$exportBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupExporter", f = "BackupExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {139, 160}, m = "exportBody", n = {"this", "options", "onProgress", "backupId", "deviceName", "staging", "dataDir", "blobStore", "stats", "trees", "started", "this", "options", "onProgress", "backupId", "deviceName", "staging", "dataDir", "blobStore", "stats", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$10", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "J$0"})
    static final class C14271 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C14271(Continuation<? super C14271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupExporter.this.exportBody(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupExporter$exportChats$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupExporter", f = "BackupExporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, l = {268, 283, 288, 302}, m = "exportChats", n = {"this", "trees", "dao", "messageCount", "fileCount", "fileBytes", "jsonlBytes", Routes.SESSION_LIST, "messages", "markers", "folders", "snapshotAtMillis", "this", "trees", "dao", "messageCount", "fileCount", "fileBytes", "jsonlBytes", Routes.SESSION_LIST, "messages", "markers", "folders", "session", "snapshotAtMillis", "this", "trees", "dao", "messageCount", "fileCount", "fileBytes", "jsonlBytes", Routes.SESSION_LIST, "messages", "markers", "folders", "session", "snapshotAtMillis", "messageCount", "fileCount", "fileBytes", "jsonlBytes", Routes.SESSION_LIST, "messages", "markers", "folders"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$10", "L$12", "L$14", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$10", "L$12", "L$14", "L$16", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$10", "L$12", "L$14", "L$16", "J$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$7", "L$9", "L$11"})
    static final class C14281 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$16;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        C14281(Continuation<? super C14281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupExporter.this.exportChats(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupExporter$exportProviders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupExporter", f = "BackupExporter.kt", i = {0, 0, 0, 0, 0}, l = {439}, m = "exportProviders", n = {"this", "dataDir", "config", "includeCredentials", "bytes"}, s = {"L$0", "L$1", "L$2", "Z$0", "J$0"})
    static final class C14291 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C14291(Continuation<? super C14291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupExporter.this.exportProviders(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupExporter$exportThinkingRules$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupExporter", f = "BackupExporter.kt", i = {0}, l = {497}, m = "exportThinkingRules", n = {"dataDir"}, s = {"L$0"})
    static final class C14301 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C14301(Continuation<? super C14301> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupExporter.this.exportThinkingRules(null, this);
        }
    }

    public BackupExporter(Context context, AppDatabase db) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(db, "db");
        this.context = context;
        this.db = db;
    }

    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003JJ\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\nHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/openminis/app/backup/BackupExporter$Options;", "", "categories", "", "Lcom/openminis/app/backup/BackupCategory;", "maxFileBytes", "", "includeCredentials", "", "passphrase", "", "snapshotAtMillis", "<init>", "(Ljava/util/Set;Ljava/lang/Long;ZLjava/lang/String;J)V", "getCategories", "()Ljava/util/Set;", "getMaxFileBytes", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getIncludeCredentials", "()Z", "getPassphrase", "()Ljava/lang/String;", "getSnapshotAtMillis", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/util/Set;Ljava/lang/Long;ZLjava/lang/String;J)Lcom/openminis/app/backup/BackupExporter$Options;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Options {
        public static final int $stable = 8;
        private final Set<BackupCategory> categories;
        private final boolean includeCredentials;
        private final Long maxFileBytes;
        private final String passphrase;
        private final long snapshotAtMillis;

        public Options() {
            this(null, null, false, null, 0L, 31, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Options copy$default(Options options, Set set, Long l, boolean z, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                set = options.categories;
            }
            if ((i & 2) != 0) {
                l = options.maxFileBytes;
            }
            Long l2 = l;
            if ((i & 4) != 0) {
                z = options.includeCredentials;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                str = options.passphrase;
            }
            String str2 = str;
            if ((i & 16) != 0) {
                j = options.snapshotAtMillis;
            }
            return options.copy(set, l2, z2, str2, j);
        }

        public final Set<BackupCategory> component1() {
            return this.categories;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getMaxFileBytes() {
            return this.maxFileBytes;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIncludeCredentials() {
            return this.includeCredentials;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPassphrase() {
            return this.passphrase;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getSnapshotAtMillis() {
            return this.snapshotAtMillis;
        }

        public final Options copy(Set<? extends BackupCategory> categories, Long maxFileBytes, boolean includeCredentials, String passphrase, long snapshotAtMillis) {
            Intrinsics.checkNotNullParameter(categories, "categories");
            return new Options(categories, maxFileBytes, includeCredentials, passphrase, snapshotAtMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return Intrinsics.areEqual(this.categories, options.categories) && Intrinsics.areEqual(this.maxFileBytes, options.maxFileBytes) && this.includeCredentials == options.includeCredentials && Intrinsics.areEqual(this.passphrase, options.passphrase) && this.snapshotAtMillis == options.snapshotAtMillis;
        }

        public int hashCode() {
            return (((((((this.categories.hashCode() * 31) + (this.maxFileBytes == null ? 0 : this.maxFileBytes.hashCode())) * 31) + Boolean.hashCode(this.includeCredentials)) * 31) + (this.passphrase != null ? this.passphrase.hashCode() : 0)) * 31) + Long.hashCode(this.snapshotAtMillis);
        }

        public String toString() {
            return "Options(categories=" + this.categories + ", maxFileBytes=" + this.maxFileBytes + ", includeCredentials=" + this.includeCredentials + ", passphrase=" + this.passphrase + ", snapshotAtMillis=" + this.snapshotAtMillis + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Options(Set<? extends BackupCategory> categories, Long maxFileBytes, boolean includeCredentials, String passphrase, long snapshotAtMillis) {
            Intrinsics.checkNotNullParameter(categories, "categories");
            this.categories = categories;
            this.maxFileBytes = maxFileBytes;
            this.includeCredentials = includeCredentials;
            this.passphrase = passphrase;
            this.snapshotAtMillis = snapshotAtMillis;
        }

        public /* synthetic */ Options(Set set, Long l, boolean z, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? CollectionsKt.toSet(BackupCategory.INSTANCE.getBackupable()) : set, (i & 2) != 0 ? null : l, (i & 4) != 0 ? true : z, (i & 8) == 0 ? str : null, (i & 16) != 0 ? System.currentTimeMillis() : j);
        }

        public final Set<BackupCategory> getCategories() {
            return this.categories;
        }

        public final Long getMaxFileBytes() {
            return this.maxFileBytes;
        }

        public final boolean getIncludeCredentials() {
            return this.includeCredentials;
        }

        public final String getPassphrase() {
            return this.passphrase;
        }

        public final long getSnapshotAtMillis() {
            return this.snapshotAtMillis;
        }
    }

    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u0015\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fHÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003Jk\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u0007HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\fHÖ\u0001J\t\u0010/\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019¨\u00060"}, d2 = {"Lcom/openminis/app/backup/BackupExporter$Summary;", "", "packageFile", "Ljava/io/File;", "backupId", "", "totalBytes", "", "categories", "", "Lcom/openminis/app/backup/BackupManifest$CategoryStat;", "skippedFiles", "", "skippedBytes", "skippedPaths", "", "Lcom/openminis/app/backup/BackupBlobStore$SkippedPath;", "durationMillis", "<init>", "(Ljava/io/File;Ljava/lang/String;JLjava/util/Map;IJLjava/util/List;J)V", "getPackageFile", "()Ljava/io/File;", "getBackupId", "()Ljava/lang/String;", "getTotalBytes", "()J", "getCategories", "()Ljava/util/Map;", "getSkippedFiles", "()I", "getSkippedBytes", "getSkippedPaths", "()Ljava/util/List;", "getDurationMillis", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Summary {
        public static final int $stable = 8;
        private final String backupId;
        private final Map<String, BackupManifest.CategoryStat> categories;
        private final long durationMillis;
        private final File packageFile;
        private final long skippedBytes;
        private final int skippedFiles;
        private final List<BackupBlobStore.SkippedPath> skippedPaths;
        private final long totalBytes;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final File getPackageFile() {
            return this.packageFile;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBackupId() {
            return this.backupId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final Map<String, BackupManifest.CategoryStat> component4() {
            return this.categories;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getSkippedBytes() {
            return this.skippedBytes;
        }

        public final List<BackupBlobStore.SkippedPath> component7() {
            return this.skippedPaths;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final Summary copy(File packageFile, String backupId, long totalBytes, Map<String, BackupManifest.CategoryStat> categories, int skippedFiles, long skippedBytes, List<BackupBlobStore.SkippedPath> skippedPaths, long durationMillis) {
            Intrinsics.checkNotNullParameter(packageFile, "packageFile");
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(categories, "categories");
            Intrinsics.checkNotNullParameter(skippedPaths, "skippedPaths");
            return new Summary(packageFile, backupId, totalBytes, categories, skippedFiles, skippedBytes, skippedPaths, durationMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Summary)) {
                return false;
            }
            Summary summary = (Summary) other;
            return Intrinsics.areEqual(this.packageFile, summary.packageFile) && Intrinsics.areEqual(this.backupId, summary.backupId) && this.totalBytes == summary.totalBytes && Intrinsics.areEqual(this.categories, summary.categories) && this.skippedFiles == summary.skippedFiles && this.skippedBytes == summary.skippedBytes && Intrinsics.areEqual(this.skippedPaths, summary.skippedPaths) && this.durationMillis == summary.durationMillis;
        }

        public int hashCode() {
            return (((((((((((((this.packageFile.hashCode() * 31) + this.backupId.hashCode()) * 31) + Long.hashCode(this.totalBytes)) * 31) + this.categories.hashCode()) * 31) + Integer.hashCode(this.skippedFiles)) * 31) + Long.hashCode(this.skippedBytes)) * 31) + this.skippedPaths.hashCode()) * 31) + Long.hashCode(this.durationMillis);
        }

        public String toString() {
            return "Summary(packageFile=" + this.packageFile + ", backupId=" + this.backupId + ", totalBytes=" + this.totalBytes + ", categories=" + this.categories + ", skippedFiles=" + this.skippedFiles + ", skippedBytes=" + this.skippedBytes + ", skippedPaths=" + this.skippedPaths + ", durationMillis=" + this.durationMillis + ")";
        }

        public Summary(File packageFile, String backupId, long totalBytes, Map<String, BackupManifest.CategoryStat> categories, int skippedFiles, long skippedBytes, List<BackupBlobStore.SkippedPath> skippedPaths, long durationMillis) {
            Intrinsics.checkNotNullParameter(packageFile, "packageFile");
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(categories, "categories");
            Intrinsics.checkNotNullParameter(skippedPaths, "skippedPaths");
            this.packageFile = packageFile;
            this.backupId = backupId;
            this.totalBytes = totalBytes;
            this.categories = categories;
            this.skippedFiles = skippedFiles;
            this.skippedBytes = skippedBytes;
            this.skippedPaths = skippedPaths;
            this.durationMillis = durationMillis;
        }

        public final File getPackageFile() {
            return this.packageFile;
        }

        public final String getBackupId() {
            return this.backupId;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final Map<String, BackupManifest.CategoryStat> getCategories() {
            return this.categories;
        }

        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        public final long getSkippedBytes() {
            return this.skippedBytes;
        }

        public final List<BackupBlobStore.SkippedPath> getSkippedPaths() {
            return this.skippedPaths;
        }

        public final long getDurationMillis() {
            return this.durationMillis;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object export$default(BackupExporter backupExporter, Options options, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            options = new Options(null, null, false, null, 0L, 31, null);
        }
        if ((i & 2) != 0) {
            function1 = null;
        }
        return backupExporter.export(options, function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object export(Options options, Function1<? super String, Unit> function1, Continuation<? super Summary> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        BackupExporter backupExporter;
        Function1<? super String, Unit> function2;
        Options options2;
        Mutex owner$iv;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Throwable th;
        Mutex $this$withLock_u24default$iv3;
        Object objExportBody;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object $result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                backupExporter = this;
                function2 = function1;
                options2 = options;
                Mutex $this$withLock_u24default$iv4 = activityLock;
                owner$iv = null;
                anonymousClass1.L$0 = backupExporter;
                anonymousClass1.L$1 = options2;
                anonymousClass1.L$2 = function2;
                anonymousClass1.L$3 = $this$withLock_u24default$iv4;
                anonymousClass1.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                try {
                    anonymousClass1.L$0 = $this$withLock_u24default$iv;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 2;
                    objExportBody = backupExporter.exportBody(options2, function2, anonymousClass1);
                    if (objExportBody == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2 = owner$iv;
                    try {
                        Summary summary = (Summary) objExportBody;
                        Mutex owner$iv2 = $this$withLock_u24default$iv2;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        return summary;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withLock_u24default$iv3.unlock($this$withLock_u24default$iv2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    Mutex mutex = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2 = owner$iv;
                    th = th3;
                    $this$withLock_u24default$iv3 = mutex;
                    $this$withLock_u24default$iv3.unlock($this$withLock_u24default$iv2);
                    throw th;
                }
            case 1:
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) anonymousClass1.L$3;
                function2 = (Function1) anonymousClass1.L$2;
                options2 = (Options) anonymousClass1.L$1;
                backupExporter = (BackupExporter) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                anonymousClass1.L$0 = $this$withLock_u24default$iv;
                anonymousClass1.L$1 = null;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 2;
                objExportBody = backupExporter.exportBody(options2, function2, anonymousClass1);
                if (objExportBody == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                $this$withLock_u24default$iv2 = owner$iv;
                Summary summary2 = (Summary) objExportBody;
                Mutex owner$iv3 = $this$withLock_u24default$iv2;
                $this$withLock_u24default$iv3.unlock(owner$iv3);
                return summary2;
            case 2:
                $this$withLock_u24default$iv3 = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv2 = null;
                    objExportBody = $result;
                    Summary summary3 = (Summary) objExportBody;
                    Mutex owner$iv4 = $this$withLock_u24default$iv2;
                    $this$withLock_u24default$iv3.unlock(owner$iv4);
                    return summary3;
                } catch (Throwable th4) {
                    th = th4;
                    $this$withLock_u24default$iv2 = null;
                    $this$withLock_u24default$iv3.unlock($this$withLock_u24default$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 14901. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object exportBody(com.openminis.app.backup.BackupExporter.Options r40, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r41, kotlin.coroutines.Continuation<? super com.openminis.app.backup.BackupExporter.Summary> r42) {
        /*
            Method dump skipped, instruction units count: 1490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupExporter.exportBody(com.openminis.app.backup.BackupExporter$Options, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean exportBody$lambda$5$lambda$2(Job $runJob) {
        return ($runJob == null || $runJob.isActive()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BackupManifest.CategoryStat exportBody$lambda$6(String str, BackupManifest.CategoryStat v) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(v, "v");
        return v.copy((123 & 1) != 0 ? v.entries : 0, (123 & 2) != 0 ? v.bytes : 0L, (123 & 4) != 0 ? v.encrypted : true, (123 & 8) != 0 ? v.messages : null, (123 & 16) != 0 ? v.files : null, (123 & 32) != 0 ? v.includesCredentials : null, (123 & 64) != 0 ? v.thinkingRules : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BackupManifest.CategoryStat exportBody$lambda$7(Function2 $tmp0, Object p0, Object p1) {
        return (BackupManifest.CategoryStat) $tmp0.invoke(p0, p1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:262:0x03aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x04a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0415 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:296:0x04d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x04b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x0478 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x0479  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x053c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:93:0x053d  */
    /* JADX WARN: Code duplicated, block: B:97:0x056f A[Catch: all -> 0x063f, TRY_LEAVE, TryCatch #20 {all -> 0x063f, blocks: (B:94:0x0563, B:95:0x0569, B:97:0x056f), top: B:248:0x0563 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:93:0x053d -> B:248:0x0563). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object exportChats(java.io.File r38, com.openminis.app.backup.BackupFileTreeExporter r39, long r40, kotlin.coroutines.Continuation<? super com.openminis.app.backup.BackupManifest.CategoryStat> r42) {
        /*
            Method dump skipped, instruction units count: 2188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupExporter.exportChats(java.io.File, com.openminis.app.backup.BackupFileTreeExporter, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final BackupManifest.CategoryStat exportSharedFiles(BackupFileTreeExporter trees) {
        BackupFileTreeExporter.Result r = BackupFileTreeExporter.export$default(trees, new File(this.context.getFilesDir(), "minis-global/shared"), WebAppShortcutRepository.SCOPE_SHARED, BackupCategory.SHARED_FILES, null, 8, null);
        return new BackupManifest.CategoryStat(r.getFilesIncluded(), r.getBytesIncluded(), false, (Integer) null, (Integer) null, (Boolean) null, (Integer) null, 120, (DefaultConstructorMarker) null);
    }

    private final BackupManifest.CategoryStat exportSkills(BackupFileTreeExporter trees) {
        File root = new File(this.context.getFilesDir(), "minis-global/skills");
        BackupFileTreeExporter.Result r = BackupFileTreeExporter.export$default(trees, root, Routes.SKILLS, BackupCategory.SKILLS, null, 8, null);
        return new BackupManifest.CategoryStat(INSTANCE.skillCount(root), r.getBytesIncluded(), false, (Integer) null, Integer.valueOf(r.getFilesIncluded()), (Boolean) null, (Integer) null, LocationRequestCompat.QUALITY_LOW_POWER, (DefaultConstructorMarker) null);
    }

    private final BackupManifest.CategoryStat exportMemory(File dataDir) {
        File source = new File(this.context.getFilesDir(), "minis-global/memory");
        File $this$exportMemory_u24lambda_u2413 = new File(dataDir, Routes.MEMORY);
        $this$exportMemory_u24lambda_u2413.mkdirs();
        int entries = 0;
        long bytes = 0;
        if (source.isDirectory()) {
            for (File file : SequencesKt.filter(FilesKt.walkTopDown(source), new Function1() { // from class: com.openminis.app.backup.BackupExporter$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(BackupExporter.exportMemory$lambda$14((File) obj));
                }
            })) {
                String path = FilesKt.relativeTo(file, source).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                String rel = StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null);
                File out = new File($this$exportMemory_u24lambda_u2413, rel);
                File parentFile = out.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FilesKt.copyTo$default(file, out, true, 0, 4, null);
                entries++;
                bytes += file.length();
            }
        }
        return new BackupManifest.CategoryStat(entries, bytes, false, (Integer) null, (Integer) null, (Boolean) null, (Integer) null, 120, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean exportMemory$lambda$14(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final BackupManifest.CategoryStat exportMcpServers(File dataDir) {
        File source = new File(this.context.getFilesDir(), "minis-global/mcp-servers/servers.json");
        if (!source.isFile()) {
            return null;
        }
        File dest = new File(dataDir, "mcp_servers.json");
        FilesKt.copyTo$default(source, dest, true, 0, 4, null);
        return new BackupManifest.CategoryStat(mcpServerCount(source), source.length(), false, (Integer) null, (Integer) null, (Boolean) null, (Integer) null, 120, (DefaultConstructorMarker) null);
    }

    private final int mcpServerCount(File source) {
        return INSTANCE.mcpServerCount(source);
    }

    private final MinisApp getApp() {
        Context applicationContext = this.context.getApplicationContext();
        if (applicationContext instanceof MinisApp) {
            return (MinisApp) applicationContext;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object exportProviders(File dataDir, boolean includeCredentials, Continuation<? super BackupManifest.CategoryStat> continuation) throws Exception {
        C14291 c14291;
        ProviderConfig providerConfig;
        Object obj;
        long bytes;
        BackupExporter backupExporter;
        File dataDir2;
        ProviderConfig config;
        boolean includeCredentials2;
        StateFlow<ProviderConfig> config2;
        long bytes2;
        if (continuation instanceof C14291) {
            c14291 = (C14291) continuation;
            if ((c14291.label & Integer.MIN_VALUE) != 0) {
                c14291.label -= Integer.MIN_VALUE;
            } else {
                c14291 = new C14291(continuation);
            }
        } else {
            c14291 = new C14291(continuation);
        }
        Object $result = c14291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14291.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                MinisApp app = getApp();
                ProviderRepository repo = app != null ? app.getProviderRepositoryOrNull() : null;
                if (repo == null || (config2 = repo.getConfig()) == null || (providerConfig = config2.getValue()) == null) {
                    providerConfig = new ProviderConfig(null, null, null, null, null, null, null, null, null, null, null, 0L, UnixStat.PERM_MASK, null);
                }
                ProviderConfig config3 = providerConfig;
                File url = new File(dataDir, "provider_config.json");
                FilesKt.writeText$default(url, BackupProviderWire.INSTANCE.encode(config3), null, 2, null);
                long bytes3 = url.length();
                c14291.L$0 = this;
                c14291.L$1 = dataDir;
                c14291.L$2 = config3;
                c14291.Z$0 = includeCredentials;
                c14291.J$0 = bytes3;
                c14291.label = 1;
                Object objExportThinkingRules = exportThinkingRules(dataDir, c14291);
                if (objExportThinkingRules == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objExportThinkingRules;
                bytes = bytes3;
                backupExporter = this;
                dataDir2 = dataDir;
                config = config3;
                includeCredentials2 = includeCredentials;
                break;
                break;
            case 1:
                bytes = c14291.J$0;
                boolean includeCredentials3 = c14291.Z$0;
                ProviderConfig config4 = (ProviderConfig) c14291.L$2;
                File dataDir3 = (File) c14291.L$1;
                BackupExporter backupExporter2 = (BackupExporter) c14291.L$0;
                ResultKt.throwOnFailure($result);
                backupExporter = backupExporter2;
                dataDir2 = dataDir3;
                config = config4;
                includeCredentials2 = includeCredentials3;
                obj = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int ruleCount = ((Number) obj).intValue();
        if (ruleCount > 0) {
            bytes += new File(dataDir2, "thinking_rules.jsonl").length();
        }
        if (backupExporter.exportSubAgents(dataDir2, config.getSubAgents()) <= 0) {
            bytes2 = bytes;
        } else {
            bytes2 = bytes + new File(dataDir2, "sub_agents.jsonl").length();
        }
        int size = config.getInstances().size();
        Boolean boolBoxBoolean = Boxing.boxBoolean(includeCredentials2);
        Integer numBoxInt = Boxing.boxInt(ruleCount);
        int it = numBoxInt.intValue();
        return new BackupManifest.CategoryStat(size, bytes2, false, (Integer) null, (Integer) null, boolBoxBoolean, it > 0 ? numBoxInt : null, 24, (DefaultConstructorMarker) null);
    }

    private final int exportSubAgents(File dataDir, List<SubAgentDefinition> roster) throws Exception {
        List<SubAgentDefinition> listExportable = BackupSubAgentMapping.INSTANCE.exportable(roster);
        if (listExportable.isEmpty()) {
            return 0;
        }
        BackupJsonlWriter backupJsonlWriter = new BackupJsonlWriter(dataDir, "sub_agents", 0, 4, null);
        try {
            BackupJsonlWriter writer = backupJsonlWriter;
            for (SubAgentDefinition def : listExportable) {
                writer.write(BackupSubAgentMapping.RECORD_TYPE, 1, BackupFormat.INSTANCE.getJson().encodeToJsonElement(BackupSubAgentRecord.INSTANCE.serializer(), BackupSubAgentMapping.INSTANCE.toRecord(def)));
            }
            Unit unit = Unit.INSTANCE;
            AutoCloseableKt.closeFinally(backupJsonlWriter, null);
            AppLogger.INSTANCE.info(TAG, "[Backup] exported " + listExportable.size() + " custom sub agent(s)");
            return listExportable.size();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(backupJsonlWriter, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object exportThinkingRules(File dataDir, Continuation<? super Integer> continuation) throws Exception {
        C14301 c14301;
        Object objLoadAllThinkingRules;
        File dataDir2;
        if (continuation instanceof C14301) {
            c14301 = (C14301) continuation;
            if ((c14301.label & Integer.MIN_VALUE) != 0) {
                c14301.label -= Integer.MIN_VALUE;
            } else {
                c14301 = new C14301(continuation);
            }
        } else {
            c14301 = new C14301(continuation);
        }
        C14301 c14302 = c14301;
        Object $result = c14302.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14302.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                ProviderConfigDao dao = ProviderDatabase.INSTANCE.getInstance(this.context).providerConfigDao();
                c14302.L$0 = dataDir;
                c14302.label = 1;
                objLoadAllThinkingRules = dao.loadAllThinkingRules(c14302);
                if (objLoadAllThinkingRules == coroutine_suspended) {
                    return coroutine_suspended;
                }
                dataDir2 = dataDir;
                break;
                break;
            case 1:
                dataDir2 = (File) c14302.L$0;
                ResultKt.throwOnFailure($result);
                objLoadAllThinkingRules = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List<ProviderThinkingRuleEntity> rows = (List) objLoadAllThinkingRules;
        if (rows.isEmpty()) {
            return Boxing.boxInt(0);
        }
        BackupJsonlWriter backupJsonlWriter = new BackupJsonlWriter(dataDir2, "thinking_rules", 0, 4, null);
        try {
            BackupJsonlWriter writer = backupJsonlWriter;
            for (ProviderThinkingRuleEntity row : rows) {
                String id = row.getId();
                String providerInstanceId = row.getProviderInstanceId();
                int sortOrder = row.getSortOrder();
                String scopeKind = row.getScopeKind();
                String scopePattern = row.getScopePattern();
                String wireFormatJson = row.getWireFormatJson();
                if (wireFormatJson == null) {
                    wireFormatJson = "{}";
                }
                BackupThinkingRuleRecord record = new BackupThinkingRuleRecord(id, providerInstanceId, sortOrder, scopeKind, scopePattern, wireFormatJson, null, null, row.getLabel(), null, null);
                writer.write("ThinkingRuleV1", 1, BackupFormat.INSTANCE.getJson().encodeToJsonElement(BackupThinkingRuleRecord.INSTANCE.serializer(), record));
            }
            AppLogger.INSTANCE.info(TAG, "[Backup] exported " + rows.size() + " custom thinking rule(s)");
            Integer numBoxInt = Boxing.boxInt(rows.size());
            AutoCloseableKt.closeFinally(backupJsonlWriter, null);
            return numBoxInt;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AutoCloseableKt.closeFinally(backupJsonlWriter, th);
                throw th2;
            }
        }
    }

    private final BackupManifest.CategoryStat exportEnvironmentVariables(File dataDir) {
        List<EnvVarRepository.EnvVarEntry> listEmptyList;
        StateFlow<List<EnvVarRepository.EnvVarEntry>> entries;
        MinisApp it = getApp();
        EnvVarRepository envVarRepository = (it == null || !it.subsystemsReady()) ? null : it.getEnvVarRepository();
        EnvVarRepository repo = envVarRepository;
        if (repo == null || (entries = repo.getEntries()) == null || (listEmptyList = entries.getValue()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return null;
        }
        Iterable $this$map$iv = listEmptyList;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            EnvVarRepository.EnvVarEntry it2 = (EnvVarRepository.EnvVarEntry) item$iv$iv;
            destination$iv$iv.add(new BackupEnvVarMeta(it2.getId(), it2.getKey(), it2.getNote(), it2.getCreatedAt(), it2.getEnabled()));
        }
        File url = new File(dataDir, "env_vars.json");
        FilesKt.writeText$default(url, BackupFormat.INSTANCE.getJson().encodeToString(BuiltinSerializersKt.ListSerializer(BackupEnvVarMeta.INSTANCE.serializer()), (List) destination$iv$iv), null, 2, null);
        return new BackupManifest.CategoryStat(listEmptyList.size(), url.length(), false, (Integer) null, (Integer) null, (Boolean) null, (Integer) null, 120, (DefaultConstructorMarker) null);
    }

    private final void exportSecrets(File staging, Set<? extends BackupCategory> categories) {
        List providerSecrets;
        List envSecrets;
        BackupSecrets.EnvVarSecret envVarSecret;
        StateFlow<List<EnvVarRepository.EnvVarEntry>> entries;
        StateFlow<ProviderConfig> config;
        ProviderConfig value;
        if (categories.contains(BackupCategory.PROVIDERS)) {
            MinisApp app = getApp();
            ProviderRepository repo = app != null ? app.getProviderRepositoryOrNull() : null;
            Iterable instances = (repo == null || (config = repo.getConfig()) == null || (value = config.getValue()) == null) ? null : value.getInstances();
            if (instances == null) {
                instances = CollectionsKt.emptyList();
            }
            Iterable $this$mapNotNull$iv = instances;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                BackupSecrets.ProviderSecret providerSecretCollectBackupProviderSecret = repo != null ? repo.collectBackupProviderSecret((ProviderInstance) element$iv$iv$iv) : null;
                if (providerSecretCollectBackupProviderSecret != null) {
                    destination$iv$iv.add(providerSecretCollectBackupProviderSecret);
                }
            }
            providerSecrets = (List) destination$iv$iv;
        } else {
            providerSecrets = CollectionsKt.emptyList();
        }
        if (categories.contains(BackupCategory.ENVIRONMENT_VARIABLES)) {
            MinisApp it = getApp();
            EnvVarRepository envVarRepository = (it == null || !it.subsystemsReady()) ? null : it.getEnvVarRepository();
            EnvVarRepository repo2 = envVarRepository;
            Iterable iterableEmptyList = (repo2 == null || (entries = repo2.getEntries()) == null) ? null : (List) entries.getValue();
            if (iterableEmptyList == null) {
                iterableEmptyList = CollectionsKt.emptyList();
            }
            Iterable $this$mapNotNull$iv2 = iterableEmptyList;
            Collection destination$iv$iv2 = new ArrayList();
            for (Object element$iv$iv$iv2 : $this$mapNotNull$iv2) {
                EnvVarRepository.EnvVarEntry entry = (EnvVarRepository.EnvVarEntry) element$iv$iv$iv2;
                String value2 = repo2 != null ? repo2.getValue(entry.getKey()) : null;
                String str = value2;
                if (str == null || str.length() == 0) {
                    envVarSecret = null;
                } else {
                    String key = entry.getKey();
                    byte[] bytes = value2.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    String strEncodeToString = Base64.encodeToString(bytes, 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                    envVarSecret = new BackupSecrets.EnvVarSecret(key, strEncodeToString);
                }
                if (envVarSecret != null) {
                    destination$iv$iv2.add(envVarSecret);
                }
                repo2 = repo2;
            }
            envSecrets = (List) destination$iv$iv2;
        } else {
            envSecrets = CollectionsKt.emptyList();
        }
        if (providerSecrets.isEmpty() && envSecrets.isEmpty()) {
            return;
        }
        BackupSecrets secrets = new BackupSecrets(0, providerSecrets, envSecrets, (List) null, 9, (DefaultConstructorMarker) null);
        FilesKt.writeText$default(new File(staging, "secrets.json"), BackupFormat.INSTANCE.encodeSecrets(secrets), null, 2, null);
        AppLogger.INSTANCE.warning(TAG, "[Backup] package contains UNENCRYPTED credentials (stage 3a): providers=" + providerSecrets.size() + " envVars=" + envSecrets.size());
    }

    private final void encryptStagedMembers(File staging, BackupCrypto.Keys keys) throws IOException {
        File base = staging.getCanonicalFile();
        Intrinsics.checkNotNull(base);
        List<File> members = SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(base), new Function1() { // from class: com.openminis.app.backup.BackupExporter$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupExporter.encryptStagedMembers$lambda$24((File) obj));
            }
        }));
        for (File file : members) {
            String path = FilesKt.relativeTo(file, base).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            String rel = StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null);
            byte[] key = Intrinsics.areEqual(rel, "secrets.json") ? keys.getSecretsKey() : keys.getDataKey();
            File dest = new File(file.getParentFile(), file.getName() + ".enc");
            BackupCrypto.INSTANCE.encryptFile(file, dest, key, rel + ".enc");
            file.delete();
        }
        AppLogger.INSTANCE.info(TAG, "[Backup] encrypted " + members.size() + " member(s)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean encryptStagedMembers$lambda$24(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Intrinsics.areEqual(it.getName(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME);
    }

    private final void writeBlobIndex(List<BackupBlobIndexEntry> entries, File staging) {
        OutputStream fileOutputStream = new FileOutputStream(new File(staging, "blobs.index.jsonl"));
        BufferedOutputStream bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192);
        try {
            BufferedOutputStream out = bufferedOutputStream;
            for (BackupBlobIndexEntry e : entries) {
                String line = BackupFormat.INSTANCE.getJson().encodeToString(BackupBlobIndexEntry.INSTANCE.serializer(), e) + StringUtils.LF;
                byte[] bytes = line.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                out.write(bytes);
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(bufferedOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedOutputStream, th);
                throw th2;
            }
        }
    }

    private final BackupManifest buildManifest(String backupId, Map<String, BackupManifest.CategoryStat> categories, BackupBlobStore blobStore, File staging, BackupManifest.Encryption encryption, Options options, String deviceName) throws IOException {
        File base = staging.getCanonicalFile();
        Intrinsics.checkNotNull(base);
        Sequence $this$associate$iv = SequencesKt.filter(FilesKt.walkTopDown(base), new Function1() { // from class: com.openminis.app.backup.BackupExporter$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupExporter.buildManifest$lambda$26((File) obj));
            }
        });
        Map destination$iv$iv = new LinkedHashMap();
        for (Object element$iv$iv : $this$associate$iv) {
            File file = (File) element$iv$iv;
            String path = FilesKt.relativeTo(file, base).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            Pair pair = TuplesKt.to(StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null), BackupBlobStore.INSTANCE.sha256OfFile(file));
            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
        }
        return new BackupManifest((String) null, INSTANCE.iso8601(System.currentTimeMillis()), INSTANCE.iso8601(options.getSnapshotAtMillis()), new BackupManifest.AppInfo(SystemPickers.SYSTEM_PACKAGE, appVersion(), appBuild()), deviceName, backupId, categories, new BackupManifest.Limits(blobStore.getMaxFileBytes(), blobStore.getSkippedFiles(), blobStore.getSkippedBytes()), encryption, destination$iv$iv, (String) null, 1, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildManifest$lambda$26(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile() && !Intrinsics.areEqual(it.getName(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME);
    }

    private final File archive(File staging, String backupId, long snapshotAtMillis, String deviceName, boolean encrypted) throws Exception {
        String name = BackupPackageName.packageFileName$default(BackupPackageName.INSTANCE, backupId, snapshotAtMillis, deviceName, encrypted, null, 16, null);
        File out = new File(INSTANCE.backupsDirectory(this.context), name);
        File parentFile = out.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        out.delete();
        File partial = new File(out.getParentFile(), "." + out.getName() + ".partial");
        partial.delete();
        try {
            BackupZip.INSTANCE.archive(staging, partial);
            if (!partial.renameTo(out)) {
                throw new BackupException("Could not finalise the backup package.", null, 2, null);
            }
            return out;
        } catch (Exception e) {
            partial.delete();
            throw e;
        }
    }

    private final String appVersion() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupExporter $this$appVersion_u24lambda_u2428 = this;
            String str = $this$appVersion_u24lambda_u2428.context.getPackageManager().getPackageInfo($this$appVersion_u24lambda_u2428.context.getPackageName(), 0).versionName;
            if (str == null) {
                str = "?";
            }
            objM13175constructorimpl = Result.m13175constructorimpl(str);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? "?" : objM13175constructorimpl);
    }

    private final String appBuild() {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupExporter $this$appBuild_u24lambda_u2429 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(String.valueOf($this$appBuild_u24lambda_u2429.context.getPackageManager().getPackageInfo($this$appBuild_u24lambda_u2429.context.getPackageName(), 0).versionCode));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "?";
        }
        return (String) objM13175constructorimpl;
    }

    /* JADX INFO: compiled from: BackupExporter.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\tJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\tJ\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\u0010\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\u0015\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 H\u0000¢\u0006\u0002\b!J\u0015\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020$H\u0000¢\u0006\u0002\b%J\u000e\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020(R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/openminis/app/backup/BackupExporter$Companion;", "", "<init>", "()V", "TAG", "", "activityLock", "Lkotlinx/coroutines/sync/Mutex;", "backupsDirectory", "Ljava/io/File;", "context", "Landroid/content/Context;", "skillCount", "", "skillsRoot", "mcpServerCount", "source", "messageRecord", "Lkotlinx/serialization/json/JsonElement;", "m", "Lcom/openminis/app/data/db/MessageEntity;", "messageRecord$app_githubDebug", "markerRecord", "c", "Lcom/openminis/app/data/db/CompactMarkerEntity;", "markerRecord$app_githubDebug", "parseParts", "partsJson", "parseJsonOrNull", "raw", "sessionRecord", "s", "Lcom/openminis/app/data/db/ChatSessionEntity;", "sessionRecord$app_githubDebug", "folderRecord", "f", "Lcom/openminis/app/data/db/FolderEntity;", "folderRecord$app_githubDebug", "iso8601", "millis", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final File backupsDirectory(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            File $this$backupsDirectory_u24lambda_u240 = new File(context.getFilesDir(), BackupFileTreeExporter.BACKUPS_DIR_NAME);
            $this$backupsDirectory_u24lambda_u240.mkdirs();
            return $this$backupsDirectory_u24lambda_u240;
        }

        public final int skillCount(File skillsRoot) {
            Intrinsics.checkNotNullParameter(skillsRoot, "skillsRoot");
            File[] fileArrListFiles = skillsRoot.listFiles();
            if (fileArrListFiles == null) {
                return 0;
            }
            int count$iv = 0;
            for (File file : fileArrListFiles) {
                if (file.isDirectory()) {
                    count$iv++;
                }
            }
            return count$iv;
        }

        public final int mcpServerCount(File source) {
            Object objM13175constructorimpl;
            Intrinsics.checkNotNullParameter(source, "source");
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                JSONObject jSONObjectOptJSONObject = new JSONObject(FilesKt.readText$default(source, null, 1, null)).optJSONObject("mcpServers");
                objM13175constructorimpl = Result.m13175constructorimpl(Integer.valueOf(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.length() : 1));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = 1;
            }
            return ((Number) objM13175constructorimpl).intValue();
        }

        public final JsonElement messageRecord$app_githubDebug(MessageEntity m) {
            JsonNull jsonOrNull;
            JsonNull jsonNullJsonPrimitive;
            Intrinsics.checkNotNullParameter(m, "m");
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            builder$iv.put("id", JsonElementKt.JsonPrimitive(m.getId()));
            builder$iv.put("sessionId", JsonElementKt.JsonPrimitive(m.getSessionId()));
            builder$iv.put(InterfacesKt.DESCRIBED_ROLE, JsonElementKt.JsonPrimitive(m.getRole()));
            builder$iv.put("parts", BackupExporter.INSTANCE.parseParts(m.getPartsJson()));
            builder$iv.put("createdAt", JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(m.getCreatedAt())));
            String it = m.getTokenUsage();
            if (it == null || (jsonOrNull = BackupExporter.INSTANCE.parseJsonOrNull(it)) == null) {
                jsonOrNull = JsonNull.INSTANCE;
            }
            builder$iv.put("tokenUsage", jsonOrNull);
            String p0 = m.getReasoningContent();
            if (p0 == null || (jsonNullJsonPrimitive = JsonElementKt.JsonPrimitive(p0)) == null) {
                jsonNullJsonPrimitive = JsonNull.INSTANCE;
            }
            builder$iv.put("reasoningContent", jsonNullJsonPrimitive);
            builder$iv.put("streamInterruptCount", JsonElementKt.JsonPrimitive(Integer.valueOf(m.getStreamInterruptCount())));
            builder$iv.put("sortOrder", JsonElementKt.JsonPrimitive(Integer.valueOf(m.getSortOrder())));
            String it2 = m.getModelId();
            if (it2 != null) {
                builder$iv.put("modelId", JsonElementKt.JsonPrimitive(it2));
            }
            String it3 = m.getModelDisplayName();
            if (it3 != null) {
                builder$iv.put("modelDisplayName", JsonElementKt.JsonPrimitive(it3));
            }
            String it4 = m.getProviderType();
            if (it4 != null) {
                builder$iv.put("providerType", JsonElementKt.JsonPrimitive(it4));
            }
            String it5 = m.getProviderInstanceId();
            if (it5 != null) {
                builder$iv.put("providerInstanceId", JsonElementKt.JsonPrimitive(it5));
            }
            return builder$iv.build();
        }

        public final JsonElement markerRecord$app_githubDebug(CompactMarkerEntity c) {
            JsonNull jsonNullJsonPrimitive;
            JsonNull jsonNullJsonPrimitive2;
            JsonNull jsonNullJsonPrimitive3;
            JsonNull jsonNullJsonPrimitive4;
            Intrinsics.checkNotNullParameter(c, "c");
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            builder$iv.put("id", JsonElementKt.JsonPrimitive(c.getId()));
            builder$iv.put("sessionId", JsonElementKt.JsonPrimitive(c.getSessionId()));
            builder$iv.put(ShellService.KEY_COPY_SUMMARY, JsonElementKt.JsonPrimitive(c.getSummary()));
            builder$iv.put("firstKeptSortOrder", JsonElementKt.JsonPrimitive(Integer.valueOf(c.getFirstKeptSortOrder())));
            builder$iv.put("compactedCount", JsonElementKt.JsonPrimitive(Integer.valueOf(c.getCompactedCount())));
            builder$iv.put("createdAt", JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(c.getCreatedAt())));
            Number p0 = c.getUiBoundarySortOrder();
            if (p0 == null || (jsonNullJsonPrimitive = JsonElementKt.JsonPrimitive(p0)) == null) {
                jsonNullJsonPrimitive = JsonNull.INSTANCE;
            }
            builder$iv.put("uiBoundarySortOrder", jsonNullJsonPrimitive);
            String p1 = c.getBoundaryMessageId();
            if (p1 == null || (jsonNullJsonPrimitive2 = JsonElementKt.JsonPrimitive(p1)) == null) {
                jsonNullJsonPrimitive2 = JsonNull.INSTANCE;
            }
            builder$iv.put("boundaryMessageId", jsonNullJsonPrimitive2);
            String p2 = c.getFirstKeptMessageId();
            if (p2 == null || (jsonNullJsonPrimitive3 = JsonElementKt.JsonPrimitive(p2)) == null) {
                jsonNullJsonPrimitive3 = JsonNull.INSTANCE;
            }
            builder$iv.put("firstKeptMessageId", jsonNullJsonPrimitive3);
            String p3 = c.getLastCompactedMessageId();
            if (p3 == null || (jsonNullJsonPrimitive4 = JsonElementKt.JsonPrimitive(p3)) == null) {
                jsonNullJsonPrimitive4 = JsonNull.INSTANCE;
            }
            builder$iv.put("lastCompactedMessageId", jsonNullJsonPrimitive4);
            builder$iv.put("version", JsonElementKt.JsonPrimitive(Integer.valueOf(c.getVersion())));
            return builder$iv.build();
        }

        private final JsonElement parseParts(String partsJson) {
            JsonElement jsonOrNull = parseJsonOrNull(partsJson);
            return jsonOrNull == null ? BackupFormat.INSTANCE.getJson().parseToJsonElement("[]") : jsonOrNull;
        }

        private final JsonElement parseJsonOrNull(String raw) {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(BackupFormat.INSTANCE.getJson().parseToJsonElement(raw));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            return (JsonElement) objM13175constructorimpl;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x00db  */
        public final JsonElement sessionRecord$app_githubDebug(ChatSessionEntity s) {
            JsonNull jsonNullJsonPrimitive;
            JsonNull jsonNullJsonPrimitive2;
            JsonNull jsonNullJsonPrimitive3;
            JsonNull jsonNullJsonPrimitive4;
            JsonNull jsonNullJsonPrimitive5;
            JsonNull jsonNullJsonPrimitive6;
            JsonNull jsonNullJsonPrimitive7;
            JsonNull jsonNullJsonPrimitive8;
            JsonNull jsonNullJsonPrimitive9;
            JsonNull jsonNullJsonPrimitive10;
            Intrinsics.checkNotNullParameter(s, "s");
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonObjectBuilder builder$iv2 = new JsonObjectBuilder();
            builder$iv2.put("id", JsonElementKt.JsonPrimitive(s.getId()));
            String p0 = s.getTitle();
            if (p0 == null || (jsonNullJsonPrimitive = JsonElementKt.JsonPrimitive(p0)) == null) {
                jsonNullJsonPrimitive = JsonNull.INSTANCE;
            }
            builder$iv2.put(ChatSearchUnits.TITLE, jsonNullJsonPrimitive);
            String p1 = s.getCategory();
            if (p1 == null || (jsonNullJsonPrimitive2 = JsonElementKt.JsonPrimitive(p1)) == null) {
                jsonNullJsonPrimitive2 = JsonNull.INSTANCE;
            }
            builder$iv2.put("category", jsonNullJsonPrimitive2);
            builder$iv2.put("modelId", JsonElementKt.JsonPrimitive(s.getModelId()));
            builder$iv2.put("createdAt", JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(s.getCreatedAt())));
            builder$iv2.put("updatedAt", JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(s.getUpdatedAt())));
            String p2 = s.getLastMessage();
            if (p2 == null || (jsonNullJsonPrimitive3 = JsonElementKt.JsonPrimitive(p2)) == null) {
                jsonNullJsonPrimitive3 = JsonNull.INSTANCE;
            }
            builder$iv2.put("lastMessage", jsonNullJsonPrimitive3);
            String p3 = s.getSource();
            if (p3 == null || (jsonNullJsonPrimitive4 = JsonElementKt.JsonPrimitive(p3)) == null) {
                jsonNullJsonPrimitive4 = JsonNull.INSTANCE;
            }
            builder$iv2.put("source", jsonNullJsonPrimitive4);
            Long pinnedAt = s.getPinnedAt();
            if (pinnedAt != null) {
                long it = pinnedAt.longValue();
                jsonNullJsonPrimitive5 = JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(it));
                if (jsonNullJsonPrimitive5 == null) {
                    jsonNullJsonPrimitive5 = JsonNull.INSTANCE;
                }
            } else {
                jsonNullJsonPrimitive5 = JsonNull.INSTANCE;
            }
            builder$iv2.put("pinnedAt", jsonNullJsonPrimitive5);
            String p4 = s.getFolderId();
            if (p4 == null || (jsonNullJsonPrimitive6 = JsonElementKt.JsonPrimitive(p4)) == null) {
                jsonNullJsonPrimitive6 = JsonNull.INSTANCE;
            }
            builder$iv2.put("folderId", jsonNullJsonPrimitive6);
            String p5 = s.getParentSessionId();
            if (p5 == null || (jsonNullJsonPrimitive7 = JsonElementKt.JsonPrimitive(p5)) == null) {
                jsonNullJsonPrimitive7 = JsonNull.INSTANCE;
            }
            builder$iv2.put("parentSessionId", jsonNullJsonPrimitive7);
            String p6 = s.getParentToolUseId();
            if (p6 == null || (jsonNullJsonPrimitive8 = JsonElementKt.JsonPrimitive(p6)) == null) {
                jsonNullJsonPrimitive8 = JsonNull.INSTANCE;
            }
            builder$iv2.put("parentToolUseId", jsonNullJsonPrimitive8);
            Unit unit = Unit.INSTANCE;
            builder$iv.put("session", builder$iv2.build());
            builder$iv.put("memoryEnabled", JsonElementKt.JsonPrimitive(Boolean.valueOf(s.getMemoryEnabled() != 0)));
            String p7 = s.getModelBinding();
            if (p7 == null || (jsonNullJsonPrimitive9 = JsonElementKt.JsonPrimitive(p7)) == null) {
                jsonNullJsonPrimitive9 = JsonNull.INSTANCE;
            }
            builder$iv.put("modelBinding", jsonNullJsonPrimitive9);
            builder$iv.put("editCount", JsonElementKt.JsonPrimitive(Integer.valueOf(s.getEditCount())));
            String p8 = s.getThinkingOverride();
            if (p8 == null || (jsonNullJsonPrimitive10 = JsonElementKt.JsonPrimitive(p8)) == null) {
                jsonNullJsonPrimitive10 = JsonNull.INSTANCE;
            }
            builder$iv.put("thinkingOverride", jsonNullJsonPrimitive10);
            return builder$iv.build();
        }

        /* JADX WARN: Code duplicated, block: B:16:0x009b  */
        public final JsonElement folderRecord$app_githubDebug(FolderEntity f) {
            JsonNull jsonNullJsonPrimitive;
            JsonNull jsonNullJsonPrimitive2;
            JsonNull jsonNullJsonPrimitive3;
            JsonNull jsonNullJsonPrimitive4;
            JsonNull jsonNullJsonPrimitive5;
            Intrinsics.checkNotNullParameter(f, "f");
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            builder$iv.put("id", JsonElementKt.JsonPrimitive(f.getId()));
            builder$iv.put(HintConstants.AUTOFILL_HINT_NAME, JsonElementKt.JsonPrimitive(f.getName()));
            String p0 = f.getIcon();
            if (p0 == null || (jsonNullJsonPrimitive = JsonElementKt.JsonPrimitive(p0)) == null) {
                jsonNullJsonPrimitive = JsonNull.INSTANCE;
            }
            builder$iv.put("icon", jsonNullJsonPrimitive);
            String p1 = f.getColor();
            if (p1 == null || (jsonNullJsonPrimitive2 = JsonElementKt.JsonPrimitive(p1)) == null) {
                jsonNullJsonPrimitive2 = JsonNull.INSTANCE;
            }
            builder$iv.put("color", jsonNullJsonPrimitive2);
            builder$iv.put(HttpHeaders.ReferrerPolicyValues.ORIGIN, JsonElementKt.JsonPrimitive(f.getOrigin()));
            builder$iv.put("sortIndex", JsonElementKt.JsonPrimitive(Integer.valueOf(f.getSortIndex())));
            Long pinnedAt = f.getPinnedAt();
            if (pinnedAt != null) {
                long it = pinnedAt.longValue();
                jsonNullJsonPrimitive3 = JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(it));
                if (jsonNullJsonPrimitive3 == null) {
                    jsonNullJsonPrimitive3 = JsonNull.INSTANCE;
                }
            } else {
                jsonNullJsonPrimitive3 = JsonNull.INSTANCE;
            }
            builder$iv.put("pinnedAt", jsonNullJsonPrimitive3);
            String p2 = f.getDescription();
            if (p2 == null || (jsonNullJsonPrimitive4 = JsonElementKt.JsonPrimitive(p2)) == null) {
                jsonNullJsonPrimitive4 = JsonNull.INSTANCE;
            }
            builder$iv.put("desc", jsonNullJsonPrimitive4);
            String p3 = f.getDescription();
            if (p3 == null || (jsonNullJsonPrimitive5 = JsonElementKt.JsonPrimitive(p3)) == null) {
                jsonNullJsonPrimitive5 = JsonNull.INSTANCE;
            }
            builder$iv.put("description", jsonNullJsonPrimitive5);
            builder$iv.put("createdAt", JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(f.getCreatedAt())));
            builder$iv.put("updatedAt", JsonElementKt.JsonPrimitive(BackupExporter.INSTANCE.iso8601(f.getUpdatedAt())));
            return builder$iv.build();
        }

        public final String iso8601(long millis) {
            SimpleDateFormat $this$iso8601_u24lambda_u2433 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
            $this$iso8601_u24lambda_u2433.setTimeZone(TimeZone.getTimeZone("UTC"));
            String str = $this$iso8601_u24lambda_u2433.format(Long.valueOf(millis));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }
}
