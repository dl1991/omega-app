package com.openminis.app.backup;

import android.content.Context;
import android.util.Base64;
import com.mibot.cap.web.BlobChunks;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.skills.PersonalSkill;
import com.openminis.app.MinisApp;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.db.AppDatabase;
import com.openminis.app.data.db.ChatDao;
import com.openminis.app.data.model.ModelEntry;
import com.openminis.app.data.model.ModelGroup;
import com.openminis.app.data.model.ProviderConfig;
import com.openminis.app.data.model.ProviderInstance;
import com.openminis.app.data.model.ProviderType;
import com.openminis.app.data.model.SubAgentDefinition;
import com.openminis.app.data.repository.EnvVarRepository;
import com.openminis.app.data.repository.ProviderRepository;
import com.openminis.app.data.repository.SkillRepository;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.scheduled.ScheduledTask;
import com.openminis.app.scheduled.ScheduledTaskStore;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.compress.archivers.tar.TarConstants;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: BackupImporter.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 D2\u00020\u0001:\u0006?@ABCDB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007JP\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u0014JJ\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0082@¢\u0006\u0002\u0010\u0014J<\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fH\u0082@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u001e\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002J\u0010\u0010!\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0010\u0010\"\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0016\u0010'\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010(J\"\u0010)\u001a\u00020\u00112\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100+H\u0082@¢\u0006\u0002\u0010,J\u001c\u0010-\u001a\u00020\u00112\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100+H\u0002J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0012\u0010/\u001a\u0004\u0018\u0001002\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J\u0018\u00101\u001a\u00020\u00112\u0006\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u000204H\u0002J\u0018\u00105\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u00106\u001a\u000207H\u0002J\u0016\u00108\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0019\u001a\u00020\u000bH\u0002J-\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u00102\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\u00110\u000fH\u0082\bJ\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020=0\u001b2\u0006\u0010:\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\u0004\u0018\u00010$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006E"}, d2 = {"Lcom/openminis/app/backup/BackupImporter;", "", "context", "Landroid/content/Context;", "db", "Lcom/openminis/app/data/db/AppDatabase;", "<init>", "(Landroid/content/Context;Lcom/openminis/app/data/db/AppDatabase;)V", "import", "Lcom/openminis/app/backup/BackupImporter$Report;", "packageRoot", "Ljava/io/File;", "options", "Lcom/openminis/app/backup/BackupImporter$Options;", "onProgress", "Lkotlin/Function1;", "", "", "onCount", "Lcom/openminis/app/backup/BackupImporter$Progress;", "(Ljava/io/File;Lcom/openminis/app/backup/BackupImporter$Options;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importBody", "extractedRoot", "importChats", "Lcom/openminis/app/backup/BackupImporter$CategoryReport;", "root", "fileIndex", "", "Lcom/openminis/app/backup/BackupFileIndexEntry;", "", "(Ljava/io/File;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "importSharedFiles", "importSkills", "importMemory", "importMcpServers", KnowledgeIndex.APP, "Lcom/openminis/app/MinisApp;", "getApp", "()Lcom/openminis/app/MinisApp;", "importProviders", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rewriteSessionGroupBindings", "rewrites", "", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rewriteScheduledTaskGroupBindings", "importEnvironmentVariables", "readSecrets", "Lcom/openminis/app/backup/BackupSecrets;", "applyFileResult", "report", "files", "Lcom/openminis/app/backup/BackupRestoreFiles$Result;", "decryptMembers", "keys", "Lcom/openminis/app/backup/BackupCrypto$Keys;", "readFileIndex", "readJsonl", "dataDir", "baseName", "onRecord", "Lcom/openminis/app/backup/BackupImporter$Envelope;", "readJsonlList", "Options", "CategoryReport", "Progress", "Report", "Envelope", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupImporter {
    private static final String TAG = "Restore";
    private static final long XSESSION_DIAG_AUTO_WINDOW_MS = 900000;
    private final Context context;
    private final AppDatabase db;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Mutex activityLock = MutexKt.Mutex$default(false, 1, null);
    private static final List<BackupCategory> ORDER = CollectionsKt.listOf((Object[]) new BackupCategory[]{BackupCategory.CHATS, BackupCategory.SHARED_FILES, BackupCategory.SKILLS, BackupCategory.MEMORY, BackupCategory.MCP_SERVERS, BackupCategory.PROVIDERS, BackupCategory.ENVIRONMENT_VARIABLES});

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BackupCategory.values().length];
            try {
                iArr[BackupCategory.CHATS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[BackupCategory.SHARED_FILES.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[BackupCategory.SKILLS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[BackupCategory.MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[BackupCategory.MCP_SERVERS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[BackupCategory.PROVIDERS.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[BackupCategory.ENVIRONMENT_VARIABLES.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$import$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter", f = "BackupImporter.kt", i = {0, 0, 0, 0, 0, 0, 1}, l = {1325, TarConstants.CHKSUM_OFFSET}, m = "import", n = {"this", "packageRoot", "options", "onProgress", "onCount", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupImporter.this.m9486import(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importBody$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter", f = "BackupImporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {241, 246}, m = "importBody", n = {"this", "onProgress", "onCount", "manifest", "report", "keys", "work", "fileIndex", "category", "total", "started", "this", "onProgress", "onCount", "manifest", "report", "keys", "work", "fileIndex", "category", "total", "started"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "J$0"})
    static final class C14311 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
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

        C14311(Continuation<? super C14311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupImporter.this.importBody(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importChats$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter", f = "BackupImporter.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6}, l = {328, 330, 373, 482, 545, 583, 594}, m = "importChats", n = {"this", "root", "fileIndex", "onCount", "report", "dao", "dataDir", "reader$iv", "this", "root", "fileIndex", "onCount", "report", "dao", "dataDir", "reader$iv", "d", "this", "root", "fileIndex", "onCount", "report", "dao", "dataDir", "restoredSessionIds", "newlyInsertedSessionIds", "this", "root", "fileIndex", "report", "dao", "dataDir", "restoredSessionIds", "newlyInsertedSessionIds", "orphanedMessages", "orphanSessionIds", "this", "root", "fileIndex", "report", "dao", "restoredSessionIds", "newlyInsertedSessionIds", "this", "root", "fileIndex", "report", "dao", "newlyInsertedSessionIds", "newlyInsertedSessionIds", "e"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$9", "L$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1"})
    static final class C14321 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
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

        C14321(Continuation<? super C14321> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupImporter.this.importChats(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importProviders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter", f = "BackupImporter.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {776}, m = "importProviders", n = {"this", "root", "report", "repo", "config", "merge", "groupIdRewrites"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"})
    static final class C14331 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        C14331(Continuation<? super C14331> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupImporter.this.importProviders(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$rewriteSessionGroupBindings$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter", f = "BackupImporter.kt", i = {0, 0, 0, 1, 1, 1}, l = {859, 862}, m = "rewriteSessionGroupBindings", n = {"rewrites", "dao", "n", "rewrites", "dao", "n"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
    static final class C14341 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C14341(Continuation<? super C14341> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BackupImporter.this.rewriteSessionGroupBindings(null, this);
        }
    }

    public BackupImporter(Context context, AppDatabase db) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(db, "db");
        this.context = context;
        this.db = db;
    }

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\bHÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Options;", "", "categories", "", "Lcom/openminis/app/backup/BackupCategory;", "skipIntegrityCheck", "", "passphrase", "", "<init>", "(Ljava/util/Set;ZLjava/lang/String;)V", "getCategories", "()Ljava/util/Set;", "getSkipIntegrityCheck", "()Z", "getPassphrase", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Options {
        public static final int $stable = 8;
        private final Set<BackupCategory> categories;
        private final String passphrase;
        private final boolean skipIntegrityCheck;

        public Options() {
            this(null, false, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Options copy$default(Options options, Set set, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                set = options.categories;
            }
            if ((i & 2) != 0) {
                z = options.skipIntegrityCheck;
            }
            if ((i & 4) != 0) {
                str = options.passphrase;
            }
            return options.copy(set, z, str);
        }

        public final Set<BackupCategory> component1() {
            return this.categories;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSkipIntegrityCheck() {
            return this.skipIntegrityCheck;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPassphrase() {
            return this.passphrase;
        }

        public final Options copy(Set<? extends BackupCategory> categories, boolean skipIntegrityCheck, String passphrase) {
            return new Options(categories, skipIntegrityCheck, passphrase);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return Intrinsics.areEqual(this.categories, options.categories) && this.skipIntegrityCheck == options.skipIntegrityCheck && Intrinsics.areEqual(this.passphrase, options.passphrase);
        }

        public int hashCode() {
            return ((((this.categories == null ? 0 : this.categories.hashCode()) * 31) + Boolean.hashCode(this.skipIntegrityCheck)) * 31) + (this.passphrase != null ? this.passphrase.hashCode() : 0);
        }

        public String toString() {
            return "Options(categories=" + this.categories + ", skipIntegrityCheck=" + this.skipIntegrityCheck + ", passphrase=" + this.passphrase + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Options(Set<? extends BackupCategory> set, boolean skipIntegrityCheck, String passphrase) {
            this.categories = set;
            this.skipIntegrityCheck = skipIntegrityCheck;
            this.passphrase = passphrase;
        }

        public /* synthetic */ Options(Set set, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : set, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str);
        }

        public final Set<BackupCategory> getCategories() {
            return this.categories;
        }

        public final boolean getSkipIntegrityCheck() {
            return this.skipIntegrityCheck;
        }

        public final String getPassphrase() {
            return this.passphrase;
        }
    }

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010!\n\u0002\b=\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u000bHÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010:J\u000f\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0003J¸\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015HÆ\u0001¢\u0006\u0002\u0010QJ\u0013\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u0005HÖ\u0001J\t\u0010V\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u0010\u001dR\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010\u001dR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u0010\u001dR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001b\"\u0004\b5\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0019\"\u0004\b7\u00108R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010=\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0015¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?¨\u0006W"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$CategoryReport;", "", "category", "", PersonalSkill.SOURCE_IMPORTED, "", "updated", "skipped", BlobChunks.UNREADABLE, "filesWritten", "bytesWritten", "", "sizeSkippedInPackage", "notDownloadedInPackage", "missingBlobs", "rejectedPaths", "credentialsRestored", "credentialsKept", "failed", "declaredAccounted", "warnings", "", "<init>", "(Ljava/lang/String;IIIIIJIIIIIILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getCategory", "()Ljava/lang/String;", "getImported", "()I", "setImported", "(I)V", "getUpdated", "setUpdated", "getSkipped", "setSkipped", "getUnreadable", "setUnreadable", "getFilesWritten", "setFilesWritten", "getBytesWritten", "()J", "setBytesWritten", "(J)V", "getSizeSkippedInPackage", "setSizeSkippedInPackage", "getNotDownloadedInPackage", "setNotDownloadedInPackage", "getMissingBlobs", "setMissingBlobs", "getRejectedPaths", "setRejectedPaths", "getCredentialsRestored", "setCredentialsRestored", "getCredentialsKept", "setCredentialsKept", "getFailed", "setFailed", "(Ljava/lang/String;)V", "getDeclaredAccounted", "()Ljava/lang/Integer;", "setDeclaredAccounted", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getWarnings", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "copy", "(Ljava/lang/String;IIIIIJIIIIIILjava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/openminis/app/backup/BackupImporter$CategoryReport;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CategoryReport {
        public static final int $stable = 8;
        private long bytesWritten;
        private final String category;
        private int credentialsKept;
        private int credentialsRestored;
        private Integer declaredAccounted;
        private String failed;
        private int filesWritten;
        private int imported;
        private int missingBlobs;
        private int notDownloadedInPackage;
        private int rejectedPaths;
        private int sizeSkippedInPackage;
        private int skipped;
        private int unreadable;
        private int updated;
        private final List<String> warnings;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCategory() {
            return this.category;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final int getMissingBlobs() {
            return this.missingBlobs;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final int getRejectedPaths() {
            return this.rejectedPaths;
        }

        /* JADX INFO: renamed from: component12, reason: from getter */
        public final int getCredentialsRestored() {
            return this.credentialsRestored;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final int getCredentialsKept() {
            return this.credentialsKept;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getFailed() {
            return this.failed;
        }

        /* JADX INFO: renamed from: component15, reason: from getter */
        public final Integer getDeclaredAccounted() {
            return this.declaredAccounted;
        }

        public final List<String> component16() {
            return this.warnings;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getImported() {
            return this.imported;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getUpdated() {
            return this.updated;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getSkipped() {
            return this.skipped;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getUnreadable() {
            return this.unreadable;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getFilesWritten() {
            return this.filesWritten;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getBytesWritten() {
            return this.bytesWritten;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getSizeSkippedInPackage() {
            return this.sizeSkippedInPackage;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getNotDownloadedInPackage() {
            return this.notDownloadedInPackage;
        }

        public final CategoryReport copy(String category, int imported, int updated, int skipped, int unreadable, int filesWritten, long bytesWritten, int sizeSkippedInPackage, int notDownloadedInPackage, int missingBlobs, int rejectedPaths, int credentialsRestored, int credentialsKept, String failed, Integer declaredAccounted, List<String> warnings) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(warnings, "warnings");
            return new CategoryReport(category, imported, updated, skipped, unreadable, filesWritten, bytesWritten, sizeSkippedInPackage, notDownloadedInPackage, missingBlobs, rejectedPaths, credentialsRestored, credentialsKept, failed, declaredAccounted, warnings);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryReport)) {
                return false;
            }
            CategoryReport categoryReport = (CategoryReport) other;
            return Intrinsics.areEqual(this.category, categoryReport.category) && this.imported == categoryReport.imported && this.updated == categoryReport.updated && this.skipped == categoryReport.skipped && this.unreadable == categoryReport.unreadable && this.filesWritten == categoryReport.filesWritten && this.bytesWritten == categoryReport.bytesWritten && this.sizeSkippedInPackage == categoryReport.sizeSkippedInPackage && this.notDownloadedInPackage == categoryReport.notDownloadedInPackage && this.missingBlobs == categoryReport.missingBlobs && this.rejectedPaths == categoryReport.rejectedPaths && this.credentialsRestored == categoryReport.credentialsRestored && this.credentialsKept == categoryReport.credentialsKept && Intrinsics.areEqual(this.failed, categoryReport.failed) && Intrinsics.areEqual(this.declaredAccounted, categoryReport.declaredAccounted) && Intrinsics.areEqual(this.warnings, categoryReport.warnings);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((this.category.hashCode() * 31) + Integer.hashCode(this.imported)) * 31) + Integer.hashCode(this.updated)) * 31) + Integer.hashCode(this.skipped)) * 31) + Integer.hashCode(this.unreadable)) * 31) + Integer.hashCode(this.filesWritten)) * 31) + Long.hashCode(this.bytesWritten)) * 31) + Integer.hashCode(this.sizeSkippedInPackage)) * 31) + Integer.hashCode(this.notDownloadedInPackage)) * 31) + Integer.hashCode(this.missingBlobs)) * 31) + Integer.hashCode(this.rejectedPaths)) * 31) + Integer.hashCode(this.credentialsRestored)) * 31) + Integer.hashCode(this.credentialsKept)) * 31) + (this.failed == null ? 0 : this.failed.hashCode())) * 31) + (this.declaredAccounted != null ? this.declaredAccounted.hashCode() : 0)) * 31) + this.warnings.hashCode();
        }

        public String toString() {
            return "CategoryReport(category=" + this.category + ", imported=" + this.imported + ", updated=" + this.updated + ", skipped=" + this.skipped + ", unreadable=" + this.unreadable + ", filesWritten=" + this.filesWritten + ", bytesWritten=" + this.bytesWritten + ", sizeSkippedInPackage=" + this.sizeSkippedInPackage + ", notDownloadedInPackage=" + this.notDownloadedInPackage + ", missingBlobs=" + this.missingBlobs + ", rejectedPaths=" + this.rejectedPaths + ", credentialsRestored=" + this.credentialsRestored + ", credentialsKept=" + this.credentialsKept + ", failed=" + this.failed + ", declaredAccounted=" + this.declaredAccounted + ", warnings=" + this.warnings + ")";
        }

        public CategoryReport(String category, int imported, int updated, int skipped, int unreadable, int filesWritten, long bytesWritten, int sizeSkippedInPackage, int notDownloadedInPackage, int missingBlobs, int rejectedPaths, int credentialsRestored, int credentialsKept, String failed, Integer declaredAccounted, List<String> warnings) {
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(warnings, "warnings");
            this.category = category;
            this.imported = imported;
            this.updated = updated;
            this.skipped = skipped;
            this.unreadable = unreadable;
            this.filesWritten = filesWritten;
            this.bytesWritten = bytesWritten;
            this.sizeSkippedInPackage = sizeSkippedInPackage;
            this.notDownloadedInPackage = notDownloadedInPackage;
            this.missingBlobs = missingBlobs;
            this.rejectedPaths = rejectedPaths;
            this.credentialsRestored = credentialsRestored;
            this.credentialsKept = credentialsKept;
            this.failed = failed;
            this.declaredAccounted = declaredAccounted;
            this.warnings = warnings;
        }

        public /* synthetic */ CategoryReport(String str, int i, int i2, int i3, int i4, int i5, long j, int i6, int i7, int i8, int i9, int i10, int i11, String str2, Integer num, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i12 & 2) != 0 ? 0 : i, (i12 & 4) != 0 ? 0 : i2, (i12 & 8) != 0 ? 0 : i3, (i12 & 16) != 0 ? 0 : i4, (i12 & 32) != 0 ? 0 : i5, (i12 & 64) != 0 ? 0L : j, (i12 & 128) != 0 ? 0 : i6, (i12 & 256) != 0 ? 0 : i7, (i12 & 512) != 0 ? 0 : i8, (i12 & 1024) != 0 ? 0 : i9, (i12 & 2048) != 0 ? 0 : i10, (i12 & 4096) == 0 ? i11 : 0, (i12 & 8192) != 0 ? null : str2, (i12 & 16384) != 0 ? null : num, (i12 & 32768) != 0 ? new ArrayList() : list);
        }

        public final String getCategory() {
            return this.category;
        }

        public final int getImported() {
            return this.imported;
        }

        public final void setImported(int i) {
            this.imported = i;
        }

        public final int getUpdated() {
            return this.updated;
        }

        public final void setUpdated(int i) {
            this.updated = i;
        }

        public final int getSkipped() {
            return this.skipped;
        }

        public final void setSkipped(int i) {
            this.skipped = i;
        }

        public final int getUnreadable() {
            return this.unreadable;
        }

        public final void setUnreadable(int i) {
            this.unreadable = i;
        }

        public final int getFilesWritten() {
            return this.filesWritten;
        }

        public final void setFilesWritten(int i) {
            this.filesWritten = i;
        }

        public final long getBytesWritten() {
            return this.bytesWritten;
        }

        public final void setBytesWritten(long j) {
            this.bytesWritten = j;
        }

        public final int getSizeSkippedInPackage() {
            return this.sizeSkippedInPackage;
        }

        public final void setSizeSkippedInPackage(int i) {
            this.sizeSkippedInPackage = i;
        }

        public final int getNotDownloadedInPackage() {
            return this.notDownloadedInPackage;
        }

        public final void setNotDownloadedInPackage(int i) {
            this.notDownloadedInPackage = i;
        }

        public final int getMissingBlobs() {
            return this.missingBlobs;
        }

        public final void setMissingBlobs(int i) {
            this.missingBlobs = i;
        }

        public final int getRejectedPaths() {
            return this.rejectedPaths;
        }

        public final void setRejectedPaths(int i) {
            this.rejectedPaths = i;
        }

        public final int getCredentialsRestored() {
            return this.credentialsRestored;
        }

        public final void setCredentialsRestored(int i) {
            this.credentialsRestored = i;
        }

        public final int getCredentialsKept() {
            return this.credentialsKept;
        }

        public final void setCredentialsKept(int i) {
            this.credentialsKept = i;
        }

        public final String getFailed() {
            return this.failed;
        }

        public final void setFailed(String str) {
            this.failed = str;
        }

        public final Integer getDeclaredAccounted() {
            return this.declaredAccounted;
        }

        public final void setDeclaredAccounted(Integer num) {
            this.declaredAccounted = num;
        }

        public final List<String> getWarnings() {
            return this.warnings;
        }
    }

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000eJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Progress;", "", "categoryKey", "", "done", "", "total", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getCategoryKey", "()Ljava/lang/String;", "getDone", "()I", "getTotal", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ILjava/lang/Integer;)Lcom/openminis/app/backup/BackupImporter$Progress;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Progress {
        public static final int $stable = 0;
        private final String categoryKey;
        private final int done;
        private final Integer total;

        public static /* synthetic */ Progress copy$default(Progress progress, String str, int i, Integer num, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = progress.categoryKey;
            }
            if ((i2 & 2) != 0) {
                i = progress.done;
            }
            if ((i2 & 4) != 0) {
                num = progress.total;
            }
            return progress.copy(str, i, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCategoryKey() {
            return this.categoryKey;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getDone() {
            return this.done;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getTotal() {
            return this.total;
        }

        public final Progress copy(String categoryKey, int done, Integer total) {
            Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
            return new Progress(categoryKey, done, total);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Progress)) {
                return false;
            }
            Progress progress = (Progress) other;
            return Intrinsics.areEqual(this.categoryKey, progress.categoryKey) && this.done == progress.done && Intrinsics.areEqual(this.total, progress.total);
        }

        public int hashCode() {
            return (((this.categoryKey.hashCode() * 31) + Integer.hashCode(this.done)) * 31) + (this.total == null ? 0 : this.total.hashCode());
        }

        public String toString() {
            return "Progress(categoryKey=" + this.categoryKey + ", done=" + this.done + ", total=" + this.total + ")";
        }

        public Progress(String categoryKey, int done, Integer total) {
            Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
            this.categoryKey = categoryKey;
            this.done = done;
            this.total = total;
        }

        public /* synthetic */ Progress(String str, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : num);
        }

        public final String getCategoryKey() {
            return this.categoryKey;
        }

        public final int getDone() {
            return this.done;
        }

        public final Integer getTotal() {
            return this.total;
        }
    }

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b/\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00102\u001a\u00020\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u00106\u001a\u00020\nHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\fHÆ\u0003J\t\u00108\u001a\u00020\u000eHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0011HÆ\u0003Jy\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010<\u001a\u00020\u000e2\b\u0010=\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010>\u001a\u00020\nHÖ\u0001J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b+\u0010\u001bR\u0011\u0010,\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b-\u0010\u001bR\u0011\u0010.\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b/\u0010\u001bR\u0011\u00100\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b1\u0010\u001b¨\u0006@"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Report;", "", "backupId", "", "createdAt", "sourcePlatform", "categories", "", "Lcom/openminis/app/backup/BackupImporter$CategoryReport;", "integrityChecked", "", "integrityFailed", "", "wasEncrypted", "", "warnings", "durationMillis", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILjava/util/List;ZLjava/util/List;J)V", "getBackupId", "()Ljava/lang/String;", "getCreatedAt", "getSourcePlatform", "getCategories", "()Ljava/util/List;", "getIntegrityChecked", "()I", "setIntegrityChecked", "(I)V", "getIntegrityFailed", "setIntegrityFailed", "(Ljava/util/List;)V", "getWasEncrypted", "()Z", "setWasEncrypted", "(Z)V", "getWarnings", "getDurationMillis", "()J", "setDurationMillis", "(J)V", "totalImported", "getTotalImported", "totalUpdated", "getTotalUpdated", "totalSkipped", "getTotalSkipped", "totalMissingBlobs", "getTotalMissingBlobs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final String backupId;
        private final List<CategoryReport> categories;
        private final String createdAt;
        private long durationMillis;
        private int integrityChecked;
        private List<String> integrityFailed;
        private final String sourcePlatform;
        private final List<String> warnings;
        private boolean wasEncrypted;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getBackupId() {
            return this.backupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCreatedAt() {
            return this.createdAt;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSourcePlatform() {
            return this.sourcePlatform;
        }

        public final List<CategoryReport> component4() {
            return this.categories;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getIntegrityChecked() {
            return this.integrityChecked;
        }

        public final List<String> component6() {
            return this.integrityFailed;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getWasEncrypted() {
            return this.wasEncrypted;
        }

        public final List<String> component8() {
            return this.warnings;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final Report copy(String backupId, String createdAt, String sourcePlatform, List<CategoryReport> categories, int integrityChecked, List<String> integrityFailed, boolean wasEncrypted, List<String> warnings, long durationMillis) {
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(categories, "categories");
            Intrinsics.checkNotNullParameter(integrityFailed, "integrityFailed");
            Intrinsics.checkNotNullParameter(warnings, "warnings");
            return new Report(backupId, createdAt, sourcePlatform, categories, integrityChecked, integrityFailed, wasEncrypted, warnings, durationMillis);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return Intrinsics.areEqual(this.backupId, report.backupId) && Intrinsics.areEqual(this.createdAt, report.createdAt) && Intrinsics.areEqual(this.sourcePlatform, report.sourcePlatform) && Intrinsics.areEqual(this.categories, report.categories) && this.integrityChecked == report.integrityChecked && Intrinsics.areEqual(this.integrityFailed, report.integrityFailed) && this.wasEncrypted == report.wasEncrypted && Intrinsics.areEqual(this.warnings, report.warnings) && this.durationMillis == report.durationMillis;
        }

        public int hashCode() {
            return (((((((((((((((this.backupId.hashCode() * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.sourcePlatform != null ? this.sourcePlatform.hashCode() : 0)) * 31) + this.categories.hashCode()) * 31) + Integer.hashCode(this.integrityChecked)) * 31) + this.integrityFailed.hashCode()) * 31) + Boolean.hashCode(this.wasEncrypted)) * 31) + this.warnings.hashCode()) * 31) + Long.hashCode(this.durationMillis);
        }

        public String toString() {
            return "Report(backupId=" + this.backupId + ", createdAt=" + this.createdAt + ", sourcePlatform=" + this.sourcePlatform + ", categories=" + this.categories + ", integrityChecked=" + this.integrityChecked + ", integrityFailed=" + this.integrityFailed + ", wasEncrypted=" + this.wasEncrypted + ", warnings=" + this.warnings + ", durationMillis=" + this.durationMillis + ")";
        }

        public Report(String backupId, String createdAt, String sourcePlatform, List<CategoryReport> categories, int integrityChecked, List<String> integrityFailed, boolean wasEncrypted, List<String> warnings, long durationMillis) {
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(categories, "categories");
            Intrinsics.checkNotNullParameter(integrityFailed, "integrityFailed");
            Intrinsics.checkNotNullParameter(warnings, "warnings");
            this.backupId = backupId;
            this.createdAt = createdAt;
            this.sourcePlatform = sourcePlatform;
            this.categories = categories;
            this.integrityChecked = integrityChecked;
            this.integrityFailed = integrityFailed;
            this.wasEncrypted = wasEncrypted;
            this.warnings = warnings;
            this.durationMillis = durationMillis;
        }

        public /* synthetic */ Report(String str, String str2, String str3, List list, int i, List list2, boolean z, List list3, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i2 & 8) != 0 ? new ArrayList() : list, (i2 & 16) != 0 ? 0 : i, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? new ArrayList() : list3, (i2 & 256) != 0 ? 0L : j);
        }

        public final String getBackupId() {
            return this.backupId;
        }

        public final String getCreatedAt() {
            return this.createdAt;
        }

        public final String getSourcePlatform() {
            return this.sourcePlatform;
        }

        public final List<CategoryReport> getCategories() {
            return this.categories;
        }

        public final int getIntegrityChecked() {
            return this.integrityChecked;
        }

        public final void setIntegrityChecked(int i) {
            this.integrityChecked = i;
        }

        public final List<String> getIntegrityFailed() {
            return this.integrityFailed;
        }

        public final void setIntegrityFailed(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.integrityFailed = list;
        }

        public final boolean getWasEncrypted() {
            return this.wasEncrypted;
        }

        public final void setWasEncrypted(boolean z) {
            this.wasEncrypted = z;
        }

        public final List<String> getWarnings() {
            return this.warnings;
        }

        public final long getDurationMillis() {
            return this.durationMillis;
        }

        public final void setDurationMillis(long j) {
            this.durationMillis = j;
        }

        public final int getTotalImported() {
            int imported = 0;
            for (CategoryReport it : this.categories) {
                imported += it.getImported();
            }
            return imported;
        }

        public final int getTotalUpdated() {
            int updated = 0;
            for (CategoryReport it : this.categories) {
                updated += it.getUpdated();
            }
            return updated;
        }

        public final int getTotalSkipped() {
            int skipped = 0;
            for (CategoryReport it : this.categories) {
                skipped += it.getSkipped();
            }
            return skipped;
        }

        public final int getTotalMissingBlobs() {
            int missingBlobs = 0;
            for (CategoryReport it : this.categories) {
                missingBlobs += it.getMissingBlobs();
            }
            return missingBlobs;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object import$default(BackupImporter backupImporter, File file, Options options, Function1 function1, Function1 function2, Continuation continuation, int i, Object obj) {
        Options options2;
        if ((i & 2) != 0) {
            options2 = new Options(null, false, null, 7, null);
        } else {
            options2 = options;
        }
        return backupImporter.m9486import(file, options2, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : function2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: import, reason: not valid java name */
    public final Object m9486import(File packageRoot, Options options, Function1<? super String, Unit> function1, Function1<? super Progress, Unit> function2, Continuation<? super Report> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Function1<? super Progress, Unit> function3;
        Function1<? super String, Unit> function4;
        Options options2;
        File packageRoot2;
        BackupImporter backupImporter;
        Mutex $this$withLock_u24default$iv;
        Object packageRoot3;
        Options options3;
        Mutex $this$withLock_u24default$iv2;
        Object objImportBody;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object $result = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object owner$iv = null;
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Mutex $this$withLock_u24default$iv3 = activityLock;
                anonymousClass2.L$0 = this;
                anonymousClass2.L$1 = packageRoot;
                anonymousClass2.L$2 = options;
                anonymousClass2.L$3 = function1;
                anonymousClass2.L$4 = function2;
                anonymousClass2.L$5 = $this$withLock_u24default$iv3;
                anonymousClass2.label = 1;
                if ($this$withLock_u24default$iv3.lock(null, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                function3 = function2;
                function4 = function1;
                options2 = options;
                packageRoot2 = packageRoot;
                backupImporter = this;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv3;
                packageRoot3 = null;
                options3 = null;
                try {
                    anonymousClass2.L$0 = $this$withLock_u24default$iv;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.L$3 = null;
                    anonymousClass2.L$4 = null;
                    anonymousClass2.L$5 = null;
                    anonymousClass2.label = 2;
                    objImportBody = backupImporter.importBody(packageRoot2, options2, function4, function3, anonymousClass2);
                    if (objImportBody == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv = packageRoot3;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    try {
                        Report report = (Report) objImportBody;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        return report;
                    } catch (Throwable th) {
                        th = th;
                        $this$withLock_u24default$iv2.unlock(owner$iv);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    owner$iv = packageRoot3;
                    $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    throw th;
                }
            case 1:
                Mutex $this$withLock_u24default$iv4 = (Mutex) anonymousClass2.L$5;
                Function1<? super Progress, Unit> function5 = (Function1) anonymousClass2.L$4;
                Function1<? super String, Unit> function6 = (Function1) anonymousClass2.L$3;
                Options options4 = (Options) anonymousClass2.L$2;
                File packageRoot4 = (File) anonymousClass2.L$1;
                BackupImporter backupImporter2 = (BackupImporter) anonymousClass2.L$0;
                ResultKt.throwOnFailure($result);
                function3 = function5;
                function4 = function6;
                options2 = options4;
                packageRoot2 = packageRoot4;
                backupImporter = backupImporter2;
                options3 = null;
                packageRoot3 = null;
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                anonymousClass2.L$0 = $this$withLock_u24default$iv;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.L$3 = null;
                anonymousClass2.L$4 = null;
                anonymousClass2.L$5 = null;
                anonymousClass2.label = 2;
                objImportBody = backupImporter.importBody(packageRoot2, options2, function4, function3, anonymousClass2);
                if (objImportBody == coroutine_suspended) {
                    return coroutine_suspended;
                }
                owner$iv = packageRoot3;
                $this$withLock_u24default$iv2 = $this$withLock_u24default$iv;
                Report report2 = (Report) objImportBody;
                $this$withLock_u24default$iv2.unlock(owner$iv);
                return report2;
            case 2:
                $this$withLock_u24default$iv2 = (Mutex) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    options3 = null;
                    objImportBody = $result;
                    Report report3 = (Report) objImportBody;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    return report3;
                } catch (Throwable th3) {
                    th = th3;
                    $this$withLock_u24default$iv2.unlock(owner$iv);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0115: MOVE (r50 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY] A[D('total' java.lang.Integer)]), block:B:21:0x0107 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x011b: MOVE (r51 I:??[OBJECT, ARRAY]) = (r17 I:??[OBJECT, ARRAY] A[D('category' com.openminis.app.backup.BackupCategory)]), block:B:21:0x0107 */
    /* JADX WARN: Not initialized variable reg: 18, insn: 0x0107: MOVE (r2 I:??[OBJECT, ARRAY]) = (r18 I:??[OBJECT, ARRAY]), block:B:21:0x0107 */
    /* JADX WARN: Not initialized variable reg: 19, insn: 0x0109: MOVE (r9 I:??[OBJECT, ARRAY]) = (r19 I:??[OBJECT, ARRAY] A[D('fileIndex' java.util.List)]), block:B:21:0x0107 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x010b: MOVE (r11 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY] A[D('work' java.io.File)]), block:B:21:0x0107 */
    /* JADX WARN: Not initialized variable reg: 22, insn: 0x010d: MOVE (r13 I:??[OBJECT, ARRAY]) = (r22 I:??[OBJECT, ARRAY] A[D('report' com.openminis.app.backup.BackupImporter$Report)]), block:B:21:0x0107 */
    /* JADX WARN: Not initialized variable reg: 24, insn: 0x0111: MOVE (r10 I:??[OBJECT, ARRAY]) = (r24 I:??[OBJECT, ARRAY] A[D('onCount' kotlin.jvm.functions.Function1)]), block:B:21:0x0107 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x03d6 -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x03ef -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x043f -> B:284:0x0450). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:134:0x048a -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:135:0x049b -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x04b2 -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:138:0x04d3 -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:149:0x0531 -> B:160:0x0573). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x0605 -> B:173:0x0614). Please report as a decompilation issue!!! */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21881. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object importBody(java.io.File r53, com.openminis.app.backup.BackupImporter.Options r54, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r55, kotlin.jvm.functions.Function1<? super com.openminis.app.backup.BackupImporter.Progress, kotlin.Unit> r56, kotlin.coroutines.Continuation<? super com.openminis.app.backup.BackupImporter.Report> r57) {
        /*
            Method dump skipped, instruction units count: 2188
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.importBody(java.io.File, com.openminis.app.backup.BackupImporter$Options, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit importBody$lambda$4(Function1 $onCount, BackupCategory $category, Integer $total, int done) {
        if ($onCount != null) {
            $onCount.invoke(new Progress($category.getKey(), done, $total));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x040b A[Catch: all -> 0x04c7, TRY_LEAVE, TryCatch #13 {all -> 0x04c7, blocks: (B:98:0x0401, B:100:0x040b, B:111:0x0488, B:113:0x048c, B:114:0x0498, B:119:0x04c1, B:120:0x04c6), top: B:240:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0436 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:103:0x0437  */
    /* JADX WARN: Code duplicated, block: B:106:0x0458 A[Catch: all -> 0x0481, TryCatch #10 {all -> 0x0481, blocks: (B:104:0x044e, B:106:0x0458, B:107:0x0464), top: B:234:0x044e }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0464 A[Catch: all -> 0x0481, TRY_LEAVE, TryCatch #10 {all -> 0x0481, blocks: (B:104:0x044e, B:106:0x0458, B:107:0x0464), top: B:234:0x044e }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0488 A[Catch: all -> 0x04c7, TRY_ENTER, TryCatch #13 {all -> 0x04c7, blocks: (B:98:0x0401, B:100:0x040b, B:111:0x0488, B:113:0x048c, B:114:0x0498, B:119:0x04c1, B:120:0x04c6), top: B:240:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x048c A[Catch: all -> 0x04c7, TryCatch #13 {all -> 0x04c7, blocks: (B:98:0x0401, B:100:0x040b, B:111:0x0488, B:113:0x048c, B:114:0x0498, B:119:0x04c1, B:120:0x04c6), top: B:240:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0498 A[Catch: all -> 0x04c7, TryCatch #13 {all -> 0x04c7, blocks: (B:98:0x0401, B:100:0x040b, B:111:0x0488, B:113:0x048c, B:114:0x0498, B:119:0x04c1, B:120:0x04c6), top: B:240:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:119:0x04c1 A[Catch: all -> 0x04c7, TryCatch #13 {all -> 0x04c7, blocks: (B:98:0x0401, B:100:0x040b, B:111:0x0488, B:113:0x048c, B:114:0x0498, B:119:0x04c1, B:120:0x04c6), top: B:240:0x0401 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0393 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x0368 A[Catch: all -> 0x04ff, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x04ff, blocks: (B:67:0x0340, B:74:0x0368, B:77:0x0375), top: B:233:0x0340 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0373  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:85:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:90:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:91:0x03ae A[Catch: all -> 0x04d1, TryCatch #19 {all -> 0x04d1, blocks: (B:79:0x037b, B:81:0x0393, B:86:0x03a1, B:88:0x03a7, B:91:0x03ae, B:94:0x03c9), top: B:225:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:93:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:94:0x03c9 A[Catch: all -> 0x04d1, TRY_LEAVE, TryCatch #19 {all -> 0x04d1, blocks: (B:79:0x037b, B:81:0x0393, B:86:0x03a1, B:88:0x03a7, B:91:0x03ae, B:94:0x03c9), top: B:225:0x037b }] */
    /* JADX WARN: Code duplicated, block: B:96:0x03ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:97:0x03ef  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0097: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY] A[D('newlyInsertedSessionIds' java.util.List)]), block:B:20:0x0095 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0437 -> B:234:0x044e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x0329 -> B:233:0x0340). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object importChats(java.io.File r42, java.util.List<com.openminis.app.backup.BackupFileIndexEntry> r43, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r44, kotlin.coroutines.Continuation<? super com.openminis.app.backup.BackupImporter.CategoryReport> r45) {
        /*
            Method dump skipped, instruction units count: 2116
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.importChats(java.io.File, java.util.List, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object importChats$default(BackupImporter backupImporter, File file, List list, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        return backupImporter.importChats(file, list, function1, continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importChats$3, reason: invalid class name */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter$importChats$3", f = "BackupImporter.kt", i = {0, 0, 1, 1, 1}, l = {400, 402}, m = "invokeSuspend", n = {"reader$iv", "id", "reader$iv", "id", "d"}, s = {"L$7", "L$8", "L$7", "L$8", "L$9"})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatDao $dao;
        final /* synthetic */ File $dataDir;
        final /* synthetic */ List<String> $newlyInsertedSessionIds;
        final /* synthetic */ long $nowMs;
        final /* synthetic */ CategoryReport $report;
        final /* synthetic */ Set<String> $restoredSessionIds;
        final /* synthetic */ Ref.IntRef $sessionsSeen;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(File file, Ref.IntRef intRef, Set<String> set, CategoryReport categoryReport, ChatDao chatDao, List<String> list, long j, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$dataDir = file;
            this.$sessionsSeen = intRef;
            this.$restoredSessionIds = set;
            this.$report = categoryReport;
            this.$dao = chatDao;
            this.$newlyInsertedSessionIds = list;
            this.$nowMs = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BackupImporter.this.new AnonymousClass3(this.$dataDir, this.$sessionsSeen, this.$restoredSessionIds, this.$report, this.$dao, this.$newlyInsertedSessionIds, this.$nowMs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x039c  */
        /* JADX WARN: Code duplicated, block: B:107:0x0403  */
        /* JADX WARN: Code duplicated, block: B:111:0x0431  */
        /* JADX WARN: Code duplicated, block: B:114:0x0437 A[Catch: all -> 0x0474, TryCatch #3 {all -> 0x0474, blocks: (B:75:0x02de, B:77:0x02e8, B:112:0x0433, B:114:0x0437, B:115:0x0447, B:117:0x044f, B:120:0x046e, B:121:0x0473), top: B:146:0x02de }] */
        /* JADX WARN: Code duplicated, block: B:115:0x0447 A[Catch: all -> 0x0474, TryCatch #3 {all -> 0x0474, blocks: (B:75:0x02de, B:77:0x02e8, B:112:0x0433, B:114:0x0437, B:115:0x0447, B:117:0x044f, B:120:0x046e, B:121:0x0473), top: B:146:0x02de }] */
        /* JADX WARN: Code duplicated, block: B:117:0x044f A[Catch: all -> 0x0474, TryCatch #3 {all -> 0x0474, blocks: (B:75:0x02de, B:77:0x02e8, B:112:0x0433, B:114:0x0437, B:115:0x0447, B:117:0x044f, B:120:0x046e, B:121:0x0473), top: B:146:0x02de }] */
        /* JADX WARN: Code duplicated, block: B:120:0x046e A[Catch: all -> 0x0474, TryCatch #3 {all -> 0x0474, blocks: (B:75:0x02de, B:77:0x02e8, B:112:0x0433, B:114:0x0437, B:115:0x0447, B:117:0x044f, B:120:0x046e, B:121:0x0473), top: B:146:0x02de }] */
        /* JADX WARN: Code duplicated, block: B:129:0x048c  */
        /* JADX WARN: Code duplicated, block: B:144:0x0337 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:164:0x0212 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:172:0x0182 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:33:0x017f  */
        /* JADX WARN: Code duplicated, block: B:38:0x01ca  */
        /* JADX WARN: Code duplicated, block: B:40:0x01e7  */
        /* JADX WARN: Code duplicated, block: B:41:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:50:0x0228 A[Catch: all -> 0x04a0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x04a0, blocks: (B:46:0x020c, B:48:0x0212, B:50:0x0228, B:53:0x0235, B:55:0x023b, B:57:0x0253, B:59:0x0259, B:61:0x025f, B:63:0x026d, B:64:0x0274, B:67:0x027d, B:69:0x0294, B:71:0x02a9), top: B:141:0x020c }] */
        /* JADX WARN: Code duplicated, block: B:52:0x0233  */
        /* JADX WARN: Code duplicated, block: B:57:0x0253 A[Catch: Exception -> 0x047c, all -> 0x04a0, TryCatch #0 {all -> 0x04a0, blocks: (B:46:0x020c, B:48:0x0212, B:50:0x0228, B:53:0x0235, B:55:0x023b, B:57:0x0253, B:59:0x0259, B:61:0x025f, B:63:0x026d, B:64:0x0274, B:67:0x027d, B:69:0x0294, B:71:0x02a9), top: B:141:0x020c }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0258  */
        /* JADX WARN: Code duplicated, block: B:63:0x026d A[Catch: all -> 0x04a0, TryCatch #0 {all -> 0x04a0, blocks: (B:46:0x020c, B:48:0x0212, B:50:0x0228, B:53:0x0235, B:55:0x023b, B:57:0x0253, B:59:0x0259, B:61:0x025f, B:63:0x026d, B:64:0x0274, B:67:0x027d, B:69:0x0294, B:71:0x02a9), top: B:141:0x020c }] */
        /* JADX WARN: Code duplicated, block: B:66:0x027a  */
        /* JADX WARN: Code duplicated, block: B:67:0x027d A[Catch: all -> 0x04a0, TryCatch #0 {all -> 0x04a0, blocks: (B:46:0x020c, B:48:0x0212, B:50:0x0228, B:53:0x0235, B:55:0x023b, B:57:0x0253, B:59:0x0259, B:61:0x025f, B:63:0x026d, B:64:0x0274, B:67:0x027d, B:69:0x0294, B:71:0x02a9), top: B:141:0x020c }] */
        /* JADX WARN: Code duplicated, block: B:69:0x0294 A[Catch: all -> 0x04a0, TryCatch #0 {all -> 0x04a0, blocks: (B:46:0x020c, B:48:0x0212, B:50:0x0228, B:53:0x0235, B:55:0x023b, B:57:0x0253, B:59:0x0259, B:61:0x025f, B:63:0x026d, B:64:0x0274, B:67:0x027d, B:69:0x0294, B:71:0x02a9), top: B:141:0x020c }] */
        /* JADX WARN: Code duplicated, block: B:71:0x02a9 A[Catch: all -> 0x04a0, TRY_LEAVE, TryCatch #0 {all -> 0x04a0, blocks: (B:46:0x020c, B:48:0x0212, B:50:0x0228, B:53:0x0235, B:55:0x023b, B:57:0x0253, B:59:0x0259, B:61:0x025f, B:63:0x026d, B:64:0x0274, B:67:0x027d, B:69:0x0294, B:71:0x02a9), top: B:141:0x020c }] */
        /* JADX WARN: Code duplicated, block: B:73:0x02cc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:74:0x02cd  */
        /* JADX WARN: Code duplicated, block: B:77:0x02e8 A[Catch: all -> 0x0474, TRY_LEAVE, TryCatch #3 {all -> 0x0474, blocks: (B:75:0x02de, B:77:0x02e8, B:112:0x0433, B:114:0x0437, B:115:0x0447, B:117:0x044f, B:120:0x046e, B:121:0x0473), top: B:146:0x02de }] */
        /* JADX WARN: Code duplicated, block: B:79:0x0313 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:80:0x0314  */
        /* JADX WARN: Code duplicated, block: B:87:0x034a A[Catch: all -> 0x0425, TRY_ENTER, TryCatch #5 {all -> 0x0425, blocks: (B:81:0x032d, B:88:0x0355, B:91:0x0361, B:87:0x034a), top: B:150:0x032d }] */
        /* JADX WARN: Code duplicated, block: B:90:0x035e A[Catch: all -> 0x0343, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0343, blocks: (B:83:0x0337, B:90:0x035e), top: B:144:0x0337 }] */
        /* JADX WARN: Code duplicated, block: B:94:0x0382  */
        /* JADX WARN: Code duplicated, block: B:99:0x0395 A[Catch: all -> 0x03ed, TryCatch #10 {all -> 0x03ed, blocks: (B:97:0x038b, B:99:0x0395, B:101:0x039d), top: B:160:0x038b }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x01f8 -> B:141:0x020c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x0314 -> B:150:0x032d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r34) {
            /*
                Method dump skipped, instruction units count: 1268
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importChats$4, reason: invalid class name */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter$importChats$4", f = "BackupImporter.kt", i = {0}, l = {529}, m = "invokeSuspend", n = {"reader$iv"}, s = {"L$9"})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatDao $dao;
        final /* synthetic */ File $dataDir;
        final /* synthetic */ Function1<Integer, Unit> $onCount;
        final /* synthetic */ Set<String> $orphanSessionIds;
        final /* synthetic */ Ref.IntRef $orphanedMessages;
        final /* synthetic */ CategoryReport $report;
        final /* synthetic */ Set<String> $restoredSessionIds;
        final /* synthetic */ Ref.IntRef $seen;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(File file, Ref.IntRef intRef, Function1<? super Integer, Unit> function1, CategoryReport categoryReport, Set<String> set, Ref.IntRef intRef2, Set<String> set2, ChatDao chatDao, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$dataDir = file;
            this.$seen = intRef;
            this.$onCount = function1;
            this.$report = categoryReport;
            this.$restoredSessionIds = set;
            this.$orphanedMessages = intRef2;
            this.$orphanSessionIds = set2;
            this.$dao = chatDao;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BackupImporter.this.new AnonymousClass4(this.$dataDir, this.$seen, this.$onCount, this.$report, this.$restoredSessionIds, this.$orphanedMessages, this.$orphanSessionIds, this.$dao, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:127:0x0112 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:30:0x010f  */
        /* JADX WARN: Code duplicated, block: B:50:0x01c1 A[Catch: all -> 0x02cf, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x02cf, blocks: (B:43:0x019c, B:50:0x01c1, B:53:0x01ce), top: B:116:0x019c }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01cc  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ec A[Catch: all -> 0x02ae, Exception -> 0x02b7, TryCatch #2 {Exception -> 0x02b7, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x01f1  */
        /* JADX WARN: Code duplicated, block: B:63:0x0206 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:64:0x0208 A[Catch: all -> 0x02ae, TryCatch #6 {all -> 0x02ae, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2, B:61:0x01f8, B:64:0x0208, B:65:0x0211, B:66:0x0218, B:69:0x021f, B:71:0x0229, B:72:0x0233, B:74:0x023d, B:76:0x025e), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:69:0x021f A[Catch: all -> 0x02ae, TryCatch #6 {all -> 0x02ae, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2, B:61:0x01f8, B:64:0x0208, B:65:0x0211, B:66:0x0218, B:69:0x021f, B:71:0x0229, B:72:0x0233, B:74:0x023d, B:76:0x025e), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x0229 A[Catch: all -> 0x02ae, TryCatch #6 {all -> 0x02ae, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2, B:61:0x01f8, B:64:0x0208, B:65:0x0211, B:66:0x0218, B:69:0x021f, B:71:0x0229, B:72:0x0233, B:74:0x023d, B:76:0x025e), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:72:0x0233 A[Catch: all -> 0x02ae, TryCatch #6 {all -> 0x02ae, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2, B:61:0x01f8, B:64:0x0208, B:65:0x0211, B:66:0x0218, B:69:0x021f, B:71:0x0229, B:72:0x0233, B:74:0x023d, B:76:0x025e), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:74:0x023d A[Catch: all -> 0x02ae, TryCatch #6 {all -> 0x02ae, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2, B:61:0x01f8, B:64:0x0208, B:65:0x0211, B:66:0x0218, B:69:0x021f, B:71:0x0229, B:72:0x0233, B:74:0x023d, B:76:0x025e), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:76:0x025e A[Catch: all -> 0x02ae, TRY_LEAVE, TryCatch #6 {all -> 0x02ae, blocks: (B:55:0x01d4, B:57:0x01ec, B:59:0x01f2, B:61:0x01f8, B:64:0x0208, B:65:0x0211, B:66:0x0218, B:69:0x021f, B:71:0x0229, B:72:0x0233, B:74:0x023d, B:76:0x025e), top: B:108:0x01d4 }] */
        /* JADX WARN: Code duplicated, block: B:78:0x027b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:79:0x027c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0189 -> B:116:0x019c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0253 -> B:82:0x02a5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x027c -> B:112:0x028d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 750
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence importChats$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.take(it, 8);
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importChats$6, reason: invalid class name */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter$importChats$6", f = "BackupImporter.kt", i = {0}, l = {558}, m = "invokeSuspend", n = {"reader$iv"}, s = {"L$6"})
    static final class AnonymousClass6 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatDao $dao;
        final /* synthetic */ File $dataDir;
        final /* synthetic */ CategoryReport $report;
        final /* synthetic */ Set<String> $restoredSessionIds;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass6(File file, Set<String> set, CategoryReport categoryReport, ChatDao chatDao, Continuation<? super AnonymousClass6> continuation) {
            super(1, continuation);
            this.$dataDir = file;
            this.$restoredSessionIds = set;
            this.$report = categoryReport;
            this.$dao = chatDao;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return BackupImporter.this.new AnonymousClass6(this.$dataDir, this.$restoredSessionIds, this.$report, this.$dao, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass6) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:102:0x01d4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:110:0x0185 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:121:0x016f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:0x025e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:127:0x00f2 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:30:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:35:0x0133  */
        /* JADX WARN: Code duplicated, block: B:37:0x0150  */
        /* JADX WARN: Code duplicated, block: B:38:0x0153  */
        /* JADX WARN: Code duplicated, block: B:47:0x017b A[Catch: all -> 0x0261, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0261, blocks: (B:43:0x0169, B:45:0x016f, B:47:0x017b, B:49:0x0185, B:51:0x019f, B:53:0x01a5, B:55:0x01ab, B:58:0x01b2, B:61:0x01bc, B:63:0x01c7), top: B:104:0x0169 }] */
        /* JADX WARN: Code duplicated, block: B:51:0x019f A[Catch: Exception -> 0x025a, all -> 0x0261, TryCatch #1 {all -> 0x0261, blocks: (B:43:0x0169, B:45:0x016f, B:47:0x017b, B:49:0x0185, B:51:0x019f, B:53:0x01a5, B:55:0x01ab, B:58:0x01b2, B:61:0x01bc, B:63:0x01c7), top: B:104:0x0169 }] */
        /* JADX WARN: Code duplicated, block: B:52:0x01a4  */
        /* JADX WARN: Code duplicated, block: B:57:0x01b1 A[ADDED_TO_REGION, REMOVE] */
        /* JADX WARN: Code duplicated, block: B:58:0x01b2 A[Catch: all -> 0x0261, TryCatch #1 {all -> 0x0261, blocks: (B:43:0x0169, B:45:0x016f, B:47:0x017b, B:49:0x0185, B:51:0x019f, B:53:0x01a5, B:55:0x01ab, B:58:0x01b2, B:61:0x01bc, B:63:0x01c7), top: B:104:0x0169 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01c7 A[Catch: all -> 0x0261, TRY_LEAVE, TryCatch #1 {all -> 0x0261, blocks: (B:43:0x0169, B:45:0x016f, B:47:0x017b, B:49:0x0185, B:51:0x019f, B:53:0x01a5, B:55:0x01ab, B:58:0x01b2, B:61:0x01bc, B:63:0x01c7), top: B:104:0x0169 }] */
        /* JADX WARN: Code duplicated, block: B:67:0x01ee A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:68:0x01ef  */
        /* JADX WARN: Code duplicated, block: B:79:0x0239 A[Catch: all -> 0x024f, TRY_LEAVE, TryCatch #8 {all -> 0x024f, blocks: (B:77:0x0233, B:79:0x0239), top: B:118:0x0233 }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0244  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0160 -> B:104:0x0169). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x01d1 -> B:83:0x024c). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x01ef -> B:116:0x01fb). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x021c -> B:76:0x0226). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 634
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.AnonymousClass6.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupImporter$importChats$7, reason: invalid class name */
    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.backup.BackupImporter$importChats$7", f = "BackupImporter.kt", i = {0, 1, 1}, l = {585, 587, 588}, m = "invokeSuspend", n = {"sid", "sid", "preview"}, s = {"L$1", "L$1", "L$2"})
    static final class AnonymousClass7 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ ChatDao $dao;
        final /* synthetic */ Set<String> $restoredSessionIds;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass7(Set<String> set, ChatDao chatDao, Continuation<? super AnonymousClass7> continuation) {
            super(1, continuation);
            this.$restoredSessionIds = set;
            this.$dao = chatDao;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass7(this.$restoredSessionIds, this.$dao, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass7) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0056  */
        /* JADX WARN: Code duplicated, block: B:14:0x0075 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:15:0x0076  */
        /* JADX WARN: Code duplicated, block: B:19:0x0081  */
        /* JADX WARN: Code duplicated, block: B:21:0x0089  */
        /* JADX WARN: Code duplicated, block: B:24:0x00a2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:31:0x00ca A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00ab -> B:10:0x0050). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00cb -> B:10:0x0050). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instruction units count: 224
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.AnonymousClass7.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File importChats$lambda$10(File $sessionsRoot, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        List parts = StringsKt.split$default((CharSequence) path, new char[]{IOUtils.DIR_SEPARATOR_UNIX}, false, 0, 6, (Object) null);
        if (parts.size() < 3 || !Intrinsics.areEqual(parts.get(0), "chats")) {
            return null;
        }
        return new File($sessionsRoot, CollectionsKt.joinToString$default(CollectionsKt.drop(parts, 1), "/", null, null, 0, null, null, 62, null));
    }

    private final CategoryReport importSharedFiles(File root, List<BackupFileIndexEntry> fileIndex) {
        CategoryReport report = new CategoryReport(BackupCategory.SHARED_FILES.getKey(), 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, null, null, null, 65534, null);
        final File dest = new File(this.context.getFilesDir(), "minis-global/shared");
        BackupRestoreFiles.Result files = BackupRestoreFiles.INSTANCE.restore(root, fileIndex, BackupCategory.SHARED_FILES, dest, new Function1() { // from class: com.openminis.app.backup.BackupImporter$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupImporter.importSharedFiles$lambda$14(dest, (String) obj);
            }
        });
        applyFileResult(report, files);
        return report;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File importSharedFiles$lambda$14(File $dest, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt.startsWith$default(path, "shared/", false, 2, (Object) null)) {
            return new File($dest, StringsKt.removePrefix(path, (CharSequence) "shared/"));
        }
        return null;
    }

    private final CategoryReport importSkills(File root, List<BackupFileIndexEntry> fileIndex) {
        SkillRepository skillRepository;
        CategoryReport report = new CategoryReport(BackupCategory.SKILLS.getKey(), 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, null, null, null, 65534, null);
        final File dest = new File(this.context.getFilesDir(), "minis-global/skills");
        BackupRestoreFiles.Result files = BackupRestoreFiles.INSTANCE.restore(root, fileIndex, BackupCategory.SKILLS, dest, new Function1() { // from class: com.openminis.app.backup.BackupImporter$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupImporter.importSkills$lambda$15(dest, (String) obj);
            }
        });
        applyFileResult(report, files);
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupImporter $this$importSkills_u24lambda_u2416 = this;
            Context applicationContext = $this$importSkills_u24lambda_u2416.context.getApplicationContext();
            Unit unit = null;
            MinisApp minisApp = applicationContext instanceof MinisApp ? (MinisApp) applicationContext : null;
            if (minisApp != null && (skillRepository = minisApp.getSkillRepository()) != null) {
                skillRepository.requestReload("backup_restore", true);
                unit = Unit.INSTANCE;
            }
            Result.m13175constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return report;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File importSkills$lambda$15(File $dest, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (StringsKt.startsWith$default(path, "skills/", false, 2, (Object) null)) {
            return new File($dest, StringsKt.removePrefix(path, (CharSequence) "skills/"));
        }
        return null;
    }

    private final CategoryReport importMemory(File root) throws IOException {
        File it;
        CategoryReport report = new CategoryReport(BackupCategory.MEMORY.getKey(), 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, null, null, null, 65534, null);
        File src = new File(root, "data/memory");
        if (!src.isDirectory()) {
            return report;
        }
        File dest = new File(this.context.getFilesDir(), "minis-global/memory");
        dest.mkdirs();
        File destRoot = dest.getCanonicalFile();
        for (File file : SequencesKt.filter(FilesKt.walkTopDown(src), new Function1() { // from class: com.openminis.app.backup.BackupImporter$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupImporter.importMemory$lambda$18((File) obj));
            }
        })) {
            String path = FilesKt.relativeTo(file, src).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            String rel = StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null);
            File out = new File(dest, rel);
            File it2 = out.getParentFile();
            if (it2 != null) {
                it2.mkdirs();
                it = it2.getCanonicalFile();
            } else {
                it = null;
            }
            File parent = it;
            if (parent != null) {
                if (!Intrinsics.areEqual(parent.getPath(), destRoot.getPath())) {
                    String path2 = parent.getPath();
                    Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                    if (!StringsKt.startsWith$default(path2, destRoot.getPath() + File.separator, false, 2, (Object) null)) {
                    }
                }
                FilesKt.copyTo$default(file, out, true, 0, 4, null);
                report.setFilesWritten(report.getFilesWritten() + 1);
                report.setBytesWritten(report.getBytesWritten() + file.length());
            }
            report.setRejectedPaths(report.getRejectedPaths() + 1);
        }
        return report;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean importMemory$lambda$18(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final CategoryReport importMcpServers(File root) {
        CategoryReport report = new CategoryReport(BackupCategory.MCP_SERVERS.getKey(), 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, null, null, null, 65534, null);
        File src = new File(root, "data/mcp_servers.json");
        if (!src.isFile()) {
            return report;
        }
        File dest = new File(this.context.getFilesDir(), "minis-global/mcp-servers/servers.json");
        File parentFile = dest.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        FilesKt.copyTo$default(src, dest, true, 0, 4, null);
        report.setFilesWritten(1);
        report.setBytesWritten(src.length());
        report.setImported(1);
        return report;
    }

    private final MinisApp getApp() {
        Context applicationContext = this.context.getApplicationContext();
        if (applicationContext instanceof MinisApp) {
            return (MinisApp) applicationContext;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:106:0x0321  */
    /* JADX WARN: Code duplicated, block: B:109:0x037e  */
    /* JADX WARN: Code duplicated, block: B:112:0x038e  */
    /* JADX WARN: Code duplicated, block: B:119:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:122:0x03dc A[LOOP:4: B:120:0x03d6->B:122:0x03dc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0217 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x03a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x039a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x015e A[LOOP:0: B:34:0x0158->B:36:0x015e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:42:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:58:0x0207  */
    /* JADX WARN: Code duplicated, block: B:60:0x020b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0213  */
    /* JADX WARN: Code duplicated, block: B:67:0x0231  */
    /* JADX WARN: Code duplicated, block: B:71:0x027b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0289  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:93:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ee  */
    public final Object importProviders(File file, Continuation<? super CategoryReport> continuation) {
        C14331 c14331;
        BackupImporter backupImporter;
        File root;
        CategoryReport report;
        ProviderRepository providerRepositoryOrNull;
        ProviderRepository repo;
        ProviderConfig config;
        ProviderRepository.RestoreMergeOutcome merge;
        Map<String, String> groupIdRewrites;
        Map<String, String> map;
        ProviderConfig config2;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        List ruleRecords;
        int $i$f$mapNotNull;
        Collection destination$iv$iv3;
        int $i$f$mapNotNullTo;
        int $i$f$forEach;
        List<SubAgentDefinition> listRewriteSubAgents;
        BackupSecrets secrets;
        Set credentialsWritten;
        BackupProviderMerge.Result m;
        Collection destination$iv$iv4;
        int restored;
        int kept;
        JsonObject it;
        int $i$f$mapNotNull2;
        int $i$f$mapNotNullTo2;
        int $i$f$forEach2;
        SubAgentDefinition subAgentDefinitionFromRecord;
        Object objM13175constructorimpl;
        BackupSubAgentRecord r;
        JsonObject it2;
        C14331 c14332;
        Object $result;
        BackupThinkingRuleRecord backupThinkingRuleRecord;
        Object objM13175constructorimpl2;
        if (continuation instanceof C14331) {
            c14331 = (C14331) continuation;
            if ((c14331.label & Integer.MIN_VALUE) != 0) {
                c14331.label -= Integer.MIN_VALUE;
            } else {
                c14331 = new C14331(continuation);
            }
        } else {
            c14331 = new C14331(continuation);
        }
        C14331 c14333 = c14331;
        Object $result2 = c14333.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c14333.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                backupImporter = this;
                root = file;
                report = new CategoryReport(BackupCategory.PROVIDERS.getKey(), 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, null, null, null, 65534, null);
                MinisApp app = backupImporter.getApp();
                if (app == null || (providerRepositoryOrNull = app.getProviderRepositoryOrNull()) == null) {
                    report.setFailed("provider repository unavailable");
                    return report;
                }
                repo = providerRepositoryOrNull;
                File configFile = new File(root, "data/provider_config.json");
                if (!configFile.isFile()) {
                    return report;
                }
                try {
                    Companion.LenientProviderConfig parsed = INSTANCE.parseProviderConfigLeniently$app_githubDebug(FilesKt.readText$default(configFile, null, 1, null));
                    config = parsed.getConfig();
                    report.setUnreadable(report.getUnreadable() + parsed.getDroppedInstances());
                    CollectionsKt.addAll(report.getWarnings(), INSTANCE.providerConfigWarnings$app_githubDebug(parsed, null));
                    if (parsed.getDroppedInstances() > 0) {
                        AppLogger.INSTANCE.warning(TAG, "[Restore] provider_config.json: dropped " + parsed.getDroppedInstances() + " undecodable instance(s), kept " + config.getInstances().size());
                    }
                    merge = repo.mergeBackupProviderConfig(config);
                    groupIdRewrites = merge.getGroupIdRewrites();
                    if (!groupIdRewrites.isEmpty()) {
                        c14333.L$0 = backupImporter;
                        c14333.L$1 = root;
                        c14333.L$2 = report;
                        c14333.L$3 = repo;
                        c14333.L$4 = config;
                        c14333.L$5 = merge;
                        c14333.L$6 = groupIdRewrites;
                        c14333.label = 1;
                        if (backupImporter.rewriteSessionGroupBindings(groupIdRewrites, c14333) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        map = groupIdRewrites;
                        config2 = config;
                        backupImporter.rewriteScheduledTaskGroupBindings(map);
                        groupIdRewrites = map;
                        config = config2;
                    }
                    Iterable $this$map$iv = config.getInstances();
                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    for (Object item$iv$iv : $this$map$iv) {
                        ProviderInstance it3 = (ProviderInstance) item$iv$iv;
                        destination$iv$iv.add(it3.getId());
                    }
                    report.setDeclaredAccounted(Boxing.boxInt(CollectionsKt.distinct((List) destination$iv$iv).size()));
                    Iterable $this$forEach$iv$iv$iv = backupImporter.readJsonlList(new File(root, "data"), "thinking_rules");
                    destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$forEach$iv$iv$iv) {
                        Envelope env = (Envelope) element$iv$iv;
                        it2 = env.getObj();
                        if (it2 != null) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                c14332 = c14333;
                                try {
                                    $result = $result2;
                                    try {
                                        objM13175constructorimpl2 = Result.m13175constructorimpl((BackupThinkingRuleRecord) BackupFormat.INSTANCE.getJson().decodeFromJsonElement(BackupThinkingRuleRecord.INSTANCE.serializer(), it2));
                                    } catch (Throwable th) {
                                        th = th;
                                        Result.Companion companion2 = Result.INSTANCE;
                                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    $result = $result2;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c14332 = c14333;
                                $result = $result2;
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                objM13175constructorimpl2 = null;
                            }
                            backupThinkingRuleRecord = (BackupThinkingRuleRecord) objM13175constructorimpl2;
                        } else {
                            c14332 = c14333;
                            $result = $result2;
                            backupThinkingRuleRecord = null;
                        }
                        if (backupThinkingRuleRecord != null) {
                            destination$iv$iv2.add(backupThinkingRuleRecord);
                        }
                        $result2 = $result;
                        c14333 = c14332;
                        break;
                    }
                    ruleRecords = (List) destination$iv$iv2;
                    if (!ruleRecords.isEmpty()) {
                        Pair<Integer, Integer> pairRestoreBackupThinkingRules = repo.restoreBackupThinkingRules(ruleRecords);
                        int written = pairRestoreBackupThinkingRules.component1().intValue();
                        int skipped = pairRestoreBackupThinkingRules.component2().intValue();
                        report.setImported(report.getImported() + written);
                        report.setSkipped(report.getSkipped() + skipped);
                    }
                    Iterable $this$forEach$iv$iv$iv2 = backupImporter.readJsonlList(new File(root, "data"), "sub_agents");
                    $i$f$mapNotNull = 0;
                    destination$iv$iv3 = new ArrayList();
                    $i$f$mapNotNullTo = 0;
                    $i$f$forEach = 0;
                    for (Object element$iv$iv2 : $this$forEach$iv$iv$iv2) {
                        Envelope env2 = (Envelope) element$iv$iv2;
                        it = env2.getObj();
                        if (it != null) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                $i$f$mapNotNull2 = $i$f$mapNotNull;
                                try {
                                    $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                                    try {
                                        $i$f$forEach2 = $i$f$forEach;
                                        try {
                                            objM13175constructorimpl = Result.m13175constructorimpl((BackupSubAgentRecord) BackupFormat.INSTANCE.getJson().decodeFromJsonElement(BackupSubAgentRecord.INSTANCE.serializer(), it));
                                        } catch (Throwable th4) {
                                            th = th4;
                                            Result.Companion companion4 = Result.INSTANCE;
                                            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        $i$f$forEach2 = $i$f$forEach;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                                    $i$f$forEach2 = $i$f$forEach;
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                $i$f$mapNotNull2 = $i$f$mapNotNull;
                                $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                                $i$f$forEach2 = $i$f$forEach;
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            r = (BackupSubAgentRecord) objM13175constructorimpl;
                            if (r != null) {
                                subAgentDefinitionFromRecord = BackupSubAgentMapping.INSTANCE.fromRecord(r);
                            } else {
                                subAgentDefinitionFromRecord = null;
                            }
                        } else {
                            $i$f$mapNotNull2 = $i$f$mapNotNull;
                            $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                            $i$f$forEach2 = $i$f$forEach;
                            subAgentDefinitionFromRecord = null;
                        }
                        if (subAgentDefinitionFromRecord != null) {
                            destination$iv$iv3.add(subAgentDefinitionFromRecord);
                        }
                        $i$f$forEach = $i$f$forEach2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                        break;
                    }
                    List it4 = (List) destination$iv$iv3;
                    listRewriteSubAgents = BackupProviderMerge.INSTANCE.rewriteSubAgents(it4, groupIdRewrites);
                    if (!listRewriteSubAgents.isEmpty()) {
                        Pair<Integer, Integer> pairRestoreBackupSubAgents = repo.restoreBackupSubAgents(listRewriteSubAgents);
                        int written2 = pairRestoreBackupSubAgents.component1().intValue();
                        int skipped2 = pairRestoreBackupSubAgents.component2().intValue();
                        report.setImported(report.getImported() + written2);
                        report.setSkipped(report.getSkipped() + skipped2);
                        AppLogger.INSTANCE.info(TAG, "[Restore] sub agents: " + written2 + " applied, " + skipped2 + " skipped (local newer, unchanged or same name)");
                    }
                    secrets = backupImporter.readSecrets(root);
                    credentialsWritten = new LinkedHashSet();
                    if (secrets != null) {
                        restored = 0;
                        kept = 0;
                        for (BackupSecrets.ProviderSecret s : secrets.getProviders()) {
                            if (repo.restoreBackupProviderSecret(s)) {
                                restored++;
                                credentialsWritten.add(s.getInstanceId());
                            } else {
                                Boxing.boxInt(kept);
                                kept++;
                            }
                        }
                        report.setCredentialsRestored(restored);
                        report.setCredentialsKept(kept);
                    }
                    m = merge.getMerge();
                    if (m != null) {
                        BackupProviderMerge backupProviderMerge = BackupProviderMerge.INSTANCE;
                        Iterable $this$map$iv2 = config.getInstances();
                        destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        for (Object item$iv$iv2 : $this$map$iv2) {
                            ProviderInstance it5 = (ProviderInstance) item$iv$iv2;
                            destination$iv$iv4.add(it5.getId());
                        }
                        BackupProviderMerge.RestoreCounts c = backupProviderMerge.counts(m, (List) destination$iv$iv4, credentialsWritten);
                        report.setImported(report.getImported() + c.getImported());
                        report.setUpdated(report.getUpdated() + c.getUpdated());
                        report.setSkipped(report.getSkipped() + c.getSkipped());
                        AppLogger.INSTANCE.info(TAG, "[Restore] providers counted: instances new=" + m.getInstancesAdded().size() + " changed=" + (c.getUpdated() - m.getGroupsChanged()) + " upToDate=" + c.getSkipped() + " credentialsWritten=" + credentialsWritten.size() + " groups new=" + m.getGroupsAdded() + " changed=" + m.getGroupsChanged() + " (mergedByName=" + m.getGroupIdRewrites().size() + ")");
                    }
                    return report;
                } catch (Exception e) {
                    report.setUnreadable(report.getUnreadable() + 1);
                    AppLogger.INSTANCE.error(TAG, "[Restore] provider_config.json unreadable: " + Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName() + ": " + e.getMessage());
                    CollectionsKt.addAll(report.getWarnings(), INSTANCE.providerConfigWarnings$app_githubDebug(null, e));
                    return report;
                }
            case 1:
                map = (Map) c14333.L$6;
                merge = (ProviderRepository.RestoreMergeOutcome) c14333.L$5;
                config2 = (ProviderConfig) c14333.L$4;
                repo = (ProviderRepository) c14333.L$3;
                report = (CategoryReport) c14333.L$2;
                root = (File) c14333.L$1;
                backupImporter = (BackupImporter) c14333.L$0;
                ResultKt.throwOnFailure($result2);
                backupImporter.rewriteScheduledTaskGroupBindings(map);
                groupIdRewrites = map;
                config = config2;
                Iterable $this$map$iv3 = config.getInstances();
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                while (r17.hasNext()) {
                    ProviderInstance it6 = (ProviderInstance) item$iv$iv;
                    destination$iv$iv.add(it6.getId());
                }
                report.setDeclaredAccounted(Boxing.boxInt(CollectionsKt.distinct((List) destination$iv$iv).size()));
                Iterable $this$forEach$iv$iv$iv3 = backupImporter.readJsonlList(new File(root, "data"), "thinking_rules");
                destination$iv$iv2 = new ArrayList();
                while (r18.hasNext()) {
                    Envelope env3 = (Envelope) element$iv$iv;
                    it2 = env3.getObj();
                    if (it2 != null) {
                        Result.Companion companion5 = Result.INSTANCE;
                        c14332 = c14333;
                        $result = $result2;
                        objM13175constructorimpl2 = Result.m13175constructorimpl((BackupThinkingRuleRecord) BackupFormat.INSTANCE.getJson().decodeFromJsonElement(BackupThinkingRuleRecord.INSTANCE.serializer(), it2));
                        if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                            objM13175constructorimpl2 = null;
                        }
                        backupThinkingRuleRecord = (BackupThinkingRuleRecord) objM13175constructorimpl2;
                    } else {
                        c14332 = c14333;
                        $result = $result2;
                        backupThinkingRuleRecord = null;
                    }
                    if (backupThinkingRuleRecord != null) {
                        destination$iv$iv2.add(backupThinkingRuleRecord);
                    }
                    $result2 = $result;
                    c14333 = c14332;
                }
                ruleRecords = (List) destination$iv$iv2;
                if (!ruleRecords.isEmpty()) {
                    Pair<Integer, Integer> pairRestoreBackupThinkingRules2 = repo.restoreBackupThinkingRules(ruleRecords);
                    int written3 = pairRestoreBackupThinkingRules2.component1().intValue();
                    int skipped3 = pairRestoreBackupThinkingRules2.component2().intValue();
                    report.setImported(report.getImported() + written3);
                    report.setSkipped(report.getSkipped() + skipped3);
                }
                Iterable $this$forEach$iv$iv$iv4 = backupImporter.readJsonlList(new File(root, "data"), "sub_agents");
                $i$f$mapNotNull = 0;
                destination$iv$iv3 = new ArrayList();
                $i$f$mapNotNullTo = 0;
                $i$f$forEach = 0;
                while (r8.hasNext()) {
                    Envelope env4 = (Envelope) element$iv$iv2;
                    it = env4.getObj();
                    if (it != null) {
                        Result.Companion companion6 = Result.INSTANCE;
                        $i$f$mapNotNull2 = $i$f$mapNotNull;
                        $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                        $i$f$forEach2 = $i$f$forEach;
                        objM13175constructorimpl = Result.m13175constructorimpl((BackupSubAgentRecord) BackupFormat.INSTANCE.getJson().decodeFromJsonElement(BackupSubAgentRecord.INSTANCE.serializer(), it));
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = null;
                        }
                        r = (BackupSubAgentRecord) objM13175constructorimpl;
                        if (r != null) {
                            subAgentDefinitionFromRecord = BackupSubAgentMapping.INSTANCE.fromRecord(r);
                        } else {
                            subAgentDefinitionFromRecord = null;
                        }
                    } else {
                        $i$f$mapNotNull2 = $i$f$mapNotNull;
                        $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                        $i$f$forEach2 = $i$f$forEach;
                        subAgentDefinitionFromRecord = null;
                    }
                    if (subAgentDefinitionFromRecord != null) {
                        destination$iv$iv3.add(subAgentDefinitionFromRecord);
                    }
                    $i$f$forEach = $i$f$forEach2;
                    $i$f$mapNotNull = $i$f$mapNotNull2;
                    $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                }
                List it7 = (List) destination$iv$iv3;
                listRewriteSubAgents = BackupProviderMerge.INSTANCE.rewriteSubAgents(it7, groupIdRewrites);
                if (!listRewriteSubAgents.isEmpty()) {
                    Pair<Integer, Integer> pairRestoreBackupSubAgents2 = repo.restoreBackupSubAgents(listRewriteSubAgents);
                    int written4 = pairRestoreBackupSubAgents2.component1().intValue();
                    int skipped4 = pairRestoreBackupSubAgents2.component2().intValue();
                    report.setImported(report.getImported() + written4);
                    report.setSkipped(report.getSkipped() + skipped4);
                    AppLogger.INSTANCE.info(TAG, "[Restore] sub agents: " + written4 + " applied, " + skipped4 + " skipped (local newer, unchanged or same name)");
                }
                secrets = backupImporter.readSecrets(root);
                credentialsWritten = new LinkedHashSet();
                if (secrets != null) {
                    restored = 0;
                    kept = 0;
                    while (r4.hasNext()) {
                        if (repo.restoreBackupProviderSecret(s)) {
                            restored++;
                            credentialsWritten.add(s.getInstanceId());
                        } else {
                            Boxing.boxInt(kept);
                            kept++;
                        }
                    }
                    report.setCredentialsRestored(restored);
                    report.setCredentialsKept(kept);
                }
                m = merge.getMerge();
                if (m != null) {
                    BackupProviderMerge backupProviderMerge2 = BackupProviderMerge.INSTANCE;
                    Iterable $this$map$iv4 = config.getInstances();
                    destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                    while (r9.hasNext()) {
                        ProviderInstance it8 = (ProviderInstance) item$iv$iv2;
                        destination$iv$iv4.add(it8.getId());
                    }
                    BackupProviderMerge.RestoreCounts c2 = backupProviderMerge2.counts(m, (List) destination$iv$iv4, credentialsWritten);
                    report.setImported(report.getImported() + c2.getImported());
                    report.setUpdated(report.getUpdated() + c2.getUpdated());
                    report.setSkipped(report.getSkipped() + c2.getSkipped());
                    AppLogger.INSTANCE.info(TAG, "[Restore] providers counted: instances new=" + m.getInstancesAdded().size() + " changed=" + (c2.getUpdated() - m.getGroupsChanged()) + " upToDate=" + c2.getSkipped() + " credentialsWritten=" + credentialsWritten.size() + " groups new=" + m.getGroupsAdded() + " changed=" + m.getGroupsChanged() + " (mergedByName=" + m.getGroupIdRewrites().size() + ")");
                }
                return report;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0079  */
    /* JADX WARN: Code duplicated, block: B:19:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00db -> B:31:0x00de). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:22:0x00a4
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object rewriteSessionGroupBindings(java.util.Map<java.lang.String, java.lang.String> r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.rewriteSessionGroupBindings(java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void rewriteScheduledTaskGroupBindings(final Map<String, String> rewrites) {
        ScheduledTaskStore store = new ScheduledTaskStore(this.context);
        int n = 0;
        for (ScheduledTask t : store.all()) {
            String binding = BackupProviderMerge.INSTANCE.rewriteBindingJson(t.getModelBinding(), rewrites);
            String modelId = BackupProviderMerge.INSTANCE.rewriteLegacyModelId(t.getModelId(), rewrites);
            if (!Intrinsics.areEqual(binding, t.getModelBinding()) || !Intrinsics.areEqual(modelId, t.getModelId())) {
                store.update(t.getId(), new Function1() { // from class: com.openminis.app.backup.BackupImporter$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BackupImporter.rewriteScheduledTaskGroupBindings$lambda$32(rewrites, (ScheduledTask) obj);
                    }
                });
                n++;
            }
        }
        AppLogger.INSTANCE.info(TAG, "[Restore] scheduled tasks rewritten to merged groups: " + n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScheduledTask rewriteScheduledTaskGroupBindings$lambda$32(Map $rewrites, ScheduledTask cur) {
        Intrinsics.checkNotNullParameter(cur, "cur");
        return cur.copy((872415231 & 1) != 0 ? cur.id : null, (872415231 & 2) != 0 ? cur.label : null, (872415231 & 4) != 0 ? cur.timeOfDayHour : 0, (872415231 & 8) != 0 ? cur.timeOfDayMinute : 0, (872415231 & 16) != 0 ? cur.repeatMode : null, (872415231 & 32) != 0 ? cur.customDays : null, (872415231 & 64) != 0 ? cur.prompt : null, (872415231 & 128) != 0 ? cur.targetMode : null, (872415231 & 256) != 0 ? cur.modelId : BackupProviderMerge.INSTANCE.rewriteLegacyModelId(cur.getModelId(), $rewrites), (872415231 & 512) != 0 ? cur.modelBinding : BackupProviderMerge.INSTANCE.rewriteBindingJson(cur.getModelBinding(), $rewrites), (872415231 & 1024) != 0 ? cur.thinkingLevel : null, (872415231 & 2048) != 0 ? cur.prefillToolCall : null, (872415231 & 4096) != 0 ? cur.enabled : false, (872415231 & 8192) != 0 ? cur.createdAt : 0L, (872415231 & 16384) != 0 ? cur.startDateMs : null, (32768 & 872415231) != 0 ? cur.endDateMs : null, (872415231 & 65536) != 0 ? cur.lastFiredAt : null, (872415231 & 131072) != 0 ? cur.lastResultPreview : null, (872415231 & 262144) != 0 ? cur.lastResultSessionId : null, (872415231 & 524288) != 0 ? cur.runHistory : null, (872415231 & 1048576) != 0 ? cur.fireCount : null, (872415231 & 2097152) != 0 ? cur.triggerKind : null, (872415231 & 4194304) != 0 ? cur.delaySec : null, (872415231 & 8388608) != 0 ? cur.intervalSec : null, (872415231 & 16777216) != 0 ? cur.maxFires : null, (872415231 & 33554432) != 0 ? cur.onCompletionOf : null, (872415231 & 67108864) != 0 ? cur.anchorMs : null, (872415231 & 134217728) != 0 ? cur.triggeredCount : null, (872415231 & 268435456) != 0 ? cur.creatorSessionId : null, (872415231 & 536870912) != 0 ? cur.runNowSlotMs : null);
    }

    private final CategoryReport importEnvironmentVariables(File root) {
        LinkedHashMap destination$iv$iv;
        Object element$iv;
        Iterable envVars;
        File metaFile;
        Object objM13175constructorimpl;
        CategoryReport report = new CategoryReport(BackupCategory.ENVIRONMENT_VARIABLES.getKey(), 0, 0, 0, 0, 0, 0L, 0, 0, 0, 0, 0, 0, null, null, null, 65534, null);
        MinisApp it = getApp();
        if (it != null) {
            EnvVarRepository envVarRepository = it.subsystemsReady() ? it.getEnvVarRepository() : null;
            if (envVarRepository != null) {
                EnvVarRepository repo = envVarRepository;
                File metaFile2 = new File(root, "data/env_vars.json");
                if (!metaFile2.isFile()) {
                    return report;
                }
                try {
                    List metas = (List) BackupFormat.INSTANCE.getJson().decodeFromString(BuiltinSerializersKt.ListSerializer(BackupEnvVarMeta.INSTANCE.serializer()), FilesKt.readText$default(metaFile2, null, 1, null));
                    BackupSecrets secrets = readSecrets(root);
                    if (secrets == null || (envVars = secrets.getEnvVars()) == null) {
                        destination$iv$iv = MapsKt.emptyMap();
                    } else {
                        Iterable $this$associate$iv = envVars;
                        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associate$iv, 10)), 16);
                        destination$iv$iv = new LinkedHashMap(capacity$iv);
                        for (Object element$iv$iv : $this$associate$iv) {
                            BackupSecrets.EnvVarSecret s = (BackupSecrets.EnvVarSecret) element$iv$iv;
                            String name = s.getName();
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                BackupImporter backupImporter = this;
                                byte[] bArrDecode = Base64.decode(s.getValue(), 2);
                                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                                metaFile = metaFile2;
                                try {
                                    objM13175constructorimpl = Result.m13175constructorimpl(new String(bArrDecode, Charsets.UTF_8));
                                } catch (Throwable th) {
                                    th = th;
                                    Result.Companion companion2 = Result.INSTANCE;
                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                metaFile = metaFile2;
                            }
                            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                                objM13175constructorimpl = null;
                            }
                            Pair pair = TuplesKt.to(name, objM13175constructorimpl);
                            destination$iv$iv.put(pair.getFirst(), pair.getSecond());
                            metaFile2 = metaFile;
                        }
                    }
                    Map valuesByName = destination$iv$iv;
                    Iterator it2 = metas.iterator();
                    while (it2.hasNext()) {
                        BackupEnvVarMeta meta = (BackupEnvVarMeta) it2.next();
                        String restored = (String) valuesByName.get(meta.getKey());
                        Iterable $this$firstOrNull$iv = repo.getEntries().getValue();
                        Iterator it3 = $this$firstOrNull$iv.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                element$iv = it3.next();
                                it2 = it2;
                                if (StringsKt.equals(((EnvVarRepository.EnvVarEntry) element$iv).getKey(), meta.getKey(), true)) {
                                    break;
                                }
                                it2 = it2;
                            } else {
                                it2 = it2;
                                element$iv = null;
                                break;
                            }
                        }
                        EnvVarRepository.EnvVarEntry existing = (EnvVarRepository.EnvVarEntry) element$iv;
                        if (existing != null) {
                            String current = repo.getValue(existing.getKey());
                            String str = current;
                            if (str == null || str.length() == 0) {
                                String str2 = restored;
                                if (!(str2 == null || str2.length() == 0) && repo.update(existing.getId(), existing.getKey(), restored, existing.getNote())) {
                                    report.setImported(report.getImported() + 1);
                                } else {
                                    report.setSkipped(report.getSkipped() + 1);
                                }
                            } else {
                                report.setSkipped(report.getSkipped() + 1);
                            }
                        } else {
                            String str3 = restored;
                            if (str3 == null || str3.length() == 0) {
                                report.setSkipped(report.getSkipped() + 1);
                            } else if (repo.add(meta.getKey(), restored, meta.getNote(), meta.getEnabled())) {
                                report.setImported(report.getImported() + 1);
                            } else {
                                report.setSkipped(report.getSkipped() + 1);
                            }
                        }
                    }
                    return report;
                } catch (Exception e) {
                    report.setUnreadable(report.getUnreadable() + 1);
                    return report;
                }
            }
        }
        report.setFailed("env-var repository unavailable");
        return report;
    }

    private final BackupSecrets readSecrets(File root) {
        Object objM13175constructorimpl;
        File f = new File(root, "secrets.json");
        if (!f.isFile()) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupImporter backupImporter = this;
            objM13175constructorimpl = Result.m13175constructorimpl((BackupSecrets) BackupFormat.INSTANCE.getJson().decodeFromString(BackupSecrets.INSTANCE.serializer(), FilesKt.readText$default(f, null, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        return (BackupSecrets) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }

    private final void applyFileResult(CategoryReport report, BackupRestoreFiles.Result files) {
        report.setFilesWritten(report.getFilesWritten() + files.getWritten());
        report.setBytesWritten(report.getBytesWritten() + files.getBytes());
        report.setMissingBlobs(report.getMissingBlobs() + files.getMissingBlobs());
        report.setSizeSkippedInPackage(report.getSizeSkippedInPackage() + files.getSizeSkippedInPackage());
        report.setNotDownloadedInPackage(report.getNotDownloadedInPackage() + files.getNotDownloadedInPackage());
        report.setRejectedPaths(report.getRejectedPaths() + files.getRejectedPaths());
    }

    private final File decryptMembers(File root, BackupCrypto.Keys keys) throws IOException {
        File work = new File(this.context.getCacheDir(), "restore-work");
        FilesKt.deleteRecursively(work);
        work.mkdirs();
        File base = root.getCanonicalFile();
        Intrinsics.checkNotNull(base);
        for (File file : SequencesKt.filter(FilesKt.walkTopDown(base), new Function1() { // from class: com.openminis.app.backup.BackupImporter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(BackupImporter.decryptMembers$lambda$40((File) obj));
            }
        })) {
            String path = FilesKt.relativeTo(file, base).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            String rel = StringsKt.replace$default(path, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null);
            File $this$decryptMembers_u24lambda_u2441 = new File(work, StringsKt.removeSuffix(rel, (CharSequence) ".enc"));
            File parentFile = $this$decryptMembers_u24lambda_u2441.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (StringsKt.endsWith$default(rel, ".enc", false, 2, (Object) null)) {
                String logical = StringsKt.removeSuffix(rel, (CharSequence) ".enc");
                byte[] key = Intrinsics.areEqual(logical, "secrets.json") ? keys.getSecretsKey() : keys.getDataKey();
                BackupCrypto.INSTANCE.decryptFile(file, $this$decryptMembers_u24lambda_u2441, key, rel);
            } else {
                FilesKt.copyTo$default(file, $this$decryptMembers_u24lambda_u2441, true, 0, 4, null);
            }
        }
        return work;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean decryptMembers$lambda$40(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private final List<BackupFileIndexEntry> readFileIndex(File root) {
        Object objM13175constructorimpl;
        BackupFileIndexEntry backupFileIndexEntry;
        File file = new File(root, "files.index.jsonl");
        if (!file.isFile()) {
            return CollectionsKt.emptyList();
        }
        BackupFileIndexEntry backupFileIndexEntry2 = null;
        Iterable $this$mapNotNull$iv = FilesKt.readLines$default(file, null, 1, null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String line = (String) element$iv$iv$iv;
            if (StringsKt.isBlank(line)) {
                backupFileIndexEntry = backupFileIndexEntry2;
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BackupImporter backupImporter = this;
                    objM13175constructorimpl = Result.m13175constructorimpl((BackupFileIndexEntry) BackupFormat.INSTANCE.getJson().decodeFromString(BackupFileIndexEntry.INSTANCE.serializer(), line));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                backupFileIndexEntry = (BackupFileIndexEntry) objM13175constructorimpl;
            }
            if (backupFileIndexEntry != null) {
                destination$iv$iv.add(backupFileIndexEntry);
            }
            backupFileIndexEntry2 = null;
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0088  */
    /* JADX WARN: Code duplicated, block: B:71:0x008b A[SYNTHETIC] */
    private final void readJsonl(File dataDir, String baseName, Function1<? super Envelope, Unit> onRecord) {
        File[] fileArr;
        int $i$f$readJsonl;
        int $i$f$readJsonl2;
        int i;
        int $i$f$readJsonl3 = 0;
        File[] fileArrListFiles = dataDir.listFiles();
        int i2 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        File[] fileArr2 = fileArrListFiles;
        int length = fileArr2.length;
        int i3 = 0;
        while (i3 < length) {
            File file = fileArr2[i3];
            if (file.isFile()) {
                if (Intrinsics.areEqual(file.getName(), baseName + ".jsonl")) {
                    fileArr = fileArrListFiles;
                    $i$f$readJsonl = $i$f$readJsonl3;
                    $i$f$readJsonl2 = 0;
                } else {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    fileArr = fileArrListFiles;
                    $i$f$readJsonl = $i$f$readJsonl3;
                    $i$f$readJsonl2 = 0;
                    if (StringsKt.startsWith$default(name, baseName + "-", false, 2, (Object) null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".jsonl", false, 2, (Object) null)) {
                        }
                        if (i != 0) {
                            destination$iv$iv.add(file);
                        }
                        i3++;
                        i2 = $i$f$readJsonl2;
                        $i$f$readJsonl3 = $i$f$readJsonl;
                        fileArrListFiles = fileArr;
                    }
                }
                i = 1;
                if (i != 0) {
                    destination$iv$iv.add(file);
                }
                i3++;
                i2 = $i$f$readJsonl2;
                $i$f$readJsonl3 = $i$f$readJsonl;
                fileArrListFiles = fileArr;
            } else {
                fileArr = fileArrListFiles;
                $i$f$readJsonl = $i$f$readJsonl3;
                $i$f$readJsonl2 = i2;
            }
            i = $i$f$readJsonl2;
            if (i != 0) {
                destination$iv$iv.add(file);
            }
            i3++;
            i2 = $i$f$readJsonl2;
            $i$f$readJsonl3 = $i$f$readJsonl;
            fileArrListFiles = fileArr;
        }
        Iterable $this$sortedBy$iv = (List) destination$iv$iv;
        List<File> shards = CollectionsKt.sortedWith($this$sortedBy$iv, new BackupImporter$readJsonl$$inlined$sortedBy$1());
        for (File shard : shards) {
            Intrinsics.checkNotNull(shard);
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(shard), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader reader = bufferedReader;
                while (true) {
                    String line = reader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!StringsKt.isBlank(line)) {
                        try {
                            JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(BackupFormat.INSTANCE.getJson().parseToJsonElement(line)).get((Object) "d");
                            Envelope envelope = new Envelope(jsonElement != null ? JsonElementKt.getJsonObject(jsonElement) : null);
                            try {
                                onRecord.invoke(envelope);
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    InlineMarker.finallyStart(1);
                                    CloseableKt.closeFinally(bufferedReader, th2);
                                    InlineMarker.finallyEnd(1);
                                    throw th3;
                                }
                            }
                        } catch (Exception e) {
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                InlineMarker.finallyStart(1);
                CloseableKt.closeFinally(bufferedReader, null);
                InlineMarker.finallyEnd(1);
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a3 A[SYNTHETIC] */
    private final List<Envelope> readJsonlList(File dataDir, String baseName) {
        File[] fileArr;
        int i;
        BackupImporter this_$iv;
        int $i$f$readJsonl;
        int $i$f$readJsonl2;
        int i2;
        List out = new ArrayList();
        int i3 = 0;
        BackupImporter this_$iv2 = this;
        int $i$f$readJsonl3 = 0;
        File[] fileArrListFiles = dataDir.listFiles();
        int i4 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv$iv = new ArrayList();
        File[] fileArr2 = fileArrListFiles;
        int length = fileArr2.length;
        int i5 = 0;
        while (i5 < length) {
            File file = fileArr2[i5];
            if (file.isFile()) {
                fileArr = fileArrListFiles;
                if (Intrinsics.areEqual(file.getName(), baseName + ".jsonl")) {
                    i = i3;
                    this_$iv = this_$iv2;
                    $i$f$readJsonl = $i$f$readJsonl3;
                    $i$f$readJsonl2 = 0;
                } else {
                    String name = file.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    i = i3;
                    this_$iv = this_$iv2;
                    $i$f$readJsonl = $i$f$readJsonl3;
                    $i$f$readJsonl2 = 0;
                    if (StringsKt.startsWith$default(name, baseName + "-", false, 2, (Object) null)) {
                        String name2 = file.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                        if (StringsKt.endsWith$default(name2, ".jsonl", false, 2, (Object) null)) {
                        }
                        if (i2 != 0) {
                            destination$iv$iv$iv.add(file);
                        }
                        i5++;
                        i4 = $i$f$readJsonl2;
                        $i$f$readJsonl3 = $i$f$readJsonl;
                        fileArrListFiles = fileArr;
                        i3 = i;
                        this_$iv2 = this_$iv;
                    }
                }
                i2 = 1;
                if (i2 != 0) {
                    destination$iv$iv$iv.add(file);
                }
                i5++;
                i4 = $i$f$readJsonl2;
                $i$f$readJsonl3 = $i$f$readJsonl;
                fileArrListFiles = fileArr;
                i3 = i;
                this_$iv2 = this_$iv;
            } else {
                fileArr = fileArrListFiles;
                i = i3;
                this_$iv = this_$iv2;
                $i$f$readJsonl = $i$f$readJsonl3;
                $i$f$readJsonl2 = i4;
            }
            i2 = $i$f$readJsonl2;
            if (i2 != 0) {
                destination$iv$iv$iv.add(file);
            }
            i5++;
            i4 = $i$f$readJsonl2;
            $i$f$readJsonl3 = $i$f$readJsonl;
            fileArrListFiles = fileArr;
            i3 = i;
            this_$iv2 = this_$iv;
        }
        Iterable $this$sortedBy$iv$iv = (List) destination$iv$iv$iv;
        List<File> shards$iv = CollectionsKt.sortedWith($this$sortedBy$iv$iv, new BackupImporter$readJsonl$$inlined$sortedBy$1());
        for (File shard$iv : shards$iv) {
            Intrinsics.checkNotNull(shard$iv);
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(shard$iv), Charsets.UTF_8);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                BufferedReader reader$iv = bufferedReader;
                while (true) {
                    String line$iv = reader$iv.readLine();
                    if (line$iv == null) {
                        break;
                    }
                    if (!StringsKt.isBlank(line$iv)) {
                        try {
                            JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(BackupFormat.INSTANCE.getJson().parseToJsonElement(line$iv)).get((Object) "d");
                            Envelope envelope$iv = new Envelope(jsonElement != null ? JsonElementKt.getJsonObject(jsonElement) : null);
                            out.add(envelope$iv);
                        } catch (Exception e) {
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(bufferedReader, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th2;
                }
            }
        }
        return out;
    }

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Envelope;", "", "obj", "Lkotlinx/serialization/json/JsonObject;", "<init>", "(Lkotlinx/serialization/json/JsonObject;)V", "getObj", "()Lkotlinx/serialization/json/JsonObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Envelope {
        private final JsonObject obj;

        public Envelope(JsonObject obj) {
            this.obj = obj;
        }

        public final JsonObject getObj() {
            return this.obj;
        }
    }

    /* JADX INFO: compiled from: BackupImporter.kt */
    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002,-B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJl\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\"\u0010\u0011\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00122\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012H\u0080@¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\"J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u0012\u0010'\u001a\u0004\u0018\u00010\u00052\u0006\u0010%\u001a\u00020&H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006."}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Companion;", "", "<init>", "()V", "TAG", "", "shortfallWarning", "r", "Lcom/openminis/app/backup/BackupImporter$CategoryReport;", "declared", "", "shortfallWarning$app_githubDebug", "(Lcom/openminis/app/backup/BackupImporter$CategoryReport;Ljava/lang/Integer;)Ljava/lang/String;", "deleteEmptySessions", "", "sessionIds", "", "messageCount", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "delete", "", "deleteEmptySessions$app_githubDebug", "(Ljava/util/Collection;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "XSESSION_DIAG_AUTO_WINDOW_MS", "", "providerConfigWarnings", "parsed", "Lcom/openminis/app/backup/BackupImporter$Companion$LenientProviderConfig;", "failure", "", "providerConfigWarnings$app_githubDebug", "parseProviderConfigLeniently", "text", "parseProviderConfigLeniently$app_githubDebug", "decodeLocatingFailure", "Lcom/openminis/app/data/model/ProviderConfig;", "root", "Lkotlinx/serialization/json/JsonObject;", "locateFailure", "activityLock", "Lkotlinx/coroutines/sync/Mutex;", "ORDER", "Lcom/openminis/app/backup/BackupCategory;", "LenientProviderConfig", "ProviderConfigDecodeException", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String shortfallWarning$app_githubDebug(CategoryReport r, Integer declared) {
            Intrinsics.checkNotNullParameter(r, "r");
            if (declared == null) {
                return null;
            }
            Integer declaredAccounted = r.getDeclaredAccounted();
            int accounted = declaredAccounted != null ? declaredAccounted.intValue() : r.getImported() + r.getUpdated();
            if (accounted >= declared.intValue()) {
                return null;
            }
            String verb = r.getDeclaredAccounted() != null ? "accounted for" : "wrote";
            return "[Restore] " + r.getCategory() + ": SHORT — package declared " + declared + ReadableCore.listSeparatorKey + verb + StringUtils.SPACE + accounted + " (skipped=" + r.getSkipped() + ", unreadable=" + r.getUnreadable() + ")";
        }

        /* JADX WARN: Code duplicated, block: B:25:0x008d  */
        /* JADX WARN: Code duplicated, block: B:28:0x00af A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:29:0x00b0  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:42:0x00ef A[Catch: all -> 0x004a, TRY_ENTER, TryCatch #1 {all -> 0x004a, blocks: (B:13:0x0045, B:45:0x010b, B:42:0x00ef), top: B:54:0x0045 }] */
        /* JADX WARN: Code duplicated, block: B:44:0x010a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:50:0x0122  */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e7 -> B:23:0x0087). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00ed -> B:23:0x0087). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x0108 -> B:45:0x010b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object deleteEmptySessions$app_githubDebug(java.util.Collection<java.lang.String> r10, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super java.lang.Integer>, ? extends java.lang.Object> r11, kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r12, kotlin.coroutines.Continuation<? super java.util.List<java.lang.String>> r13) {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.backup.BackupImporter.Companion.deleteEmptySessions$app_githubDebug(java.util.Collection, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
        }

        /* JADX INFO: compiled from: BackupImporter.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0081\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Companion$LenientProviderConfig;", "", "config", "Lcom/openminis/app/data/model/ProviderConfig;", "droppedInstances", "", "dropReasons", "", "", "<init>", "(Lcom/openminis/app/data/model/ProviderConfig;ILjava/util/List;)V", "getConfig", "()Lcom/openminis/app/data/model/ProviderConfig;", "getDroppedInstances", "()I", "getDropReasons", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class LenientProviderConfig {
            public static final int $stable = 8;
            private final ProviderConfig config;
            private final List<String> dropReasons;
            private final int droppedInstances;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ LenientProviderConfig copy$default(LenientProviderConfig lenientProviderConfig, ProviderConfig providerConfig, int i, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    providerConfig = lenientProviderConfig.config;
                }
                if ((i2 & 2) != 0) {
                    i = lenientProviderConfig.droppedInstances;
                }
                if ((i2 & 4) != 0) {
                    list = lenientProviderConfig.dropReasons;
                }
                return lenientProviderConfig.copy(providerConfig, i, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final ProviderConfig getConfig() {
                return this.config;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getDroppedInstances() {
                return this.droppedInstances;
            }

            public final List<String> component3() {
                return this.dropReasons;
            }

            public final LenientProviderConfig copy(ProviderConfig config, int droppedInstances, List<String> dropReasons) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(dropReasons, "dropReasons");
                return new LenientProviderConfig(config, droppedInstances, dropReasons);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LenientProviderConfig)) {
                    return false;
                }
                LenientProviderConfig lenientProviderConfig = (LenientProviderConfig) other;
                return Intrinsics.areEqual(this.config, lenientProviderConfig.config) && this.droppedInstances == lenientProviderConfig.droppedInstances && Intrinsics.areEqual(this.dropReasons, lenientProviderConfig.dropReasons);
            }

            public int hashCode() {
                return (((this.config.hashCode() * 31) + Integer.hashCode(this.droppedInstances)) * 31) + this.dropReasons.hashCode();
            }

            public String toString() {
                return "LenientProviderConfig(config=" + this.config + ", droppedInstances=" + this.droppedInstances + ", dropReasons=" + this.dropReasons + ")";
            }

            public LenientProviderConfig(ProviderConfig config, int droppedInstances, List<String> dropReasons) {
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(dropReasons, "dropReasons");
                this.config = config;
                this.droppedInstances = droppedInstances;
                this.dropReasons = dropReasons;
            }

            public /* synthetic */ LenientProviderConfig(ProviderConfig providerConfig, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(providerConfig, i, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list);
            }

            public final ProviderConfig getConfig() {
                return this.config;
            }

            public final int getDroppedInstances() {
                return this.droppedInstances;
            }

            public final List<String> getDropReasons() {
                return this.dropReasons;
            }
        }

        public final List<String> providerConfigWarnings$app_githubDebug(LenientProviderConfig parsed, Throwable failure) {
            String message;
            if (failure != null) {
                if (failure instanceof ProviderConfigDecodeException) {
                    message = ((ProviderConfigDecodeException) failure).getMessage();
                } else {
                    String simpleName = Reflection.getOrCreateKotlinClass(failure.getClass()).getSimpleName();
                    String message2 = failure.getMessage();
                    message = simpleName + ": " + (message2 != null ? StringsKt.trim((CharSequence) message2).toString() : null);
                }
                return CollectionsKt.listOf("Providers: provider_config.json could not be read, so no provider was restored (" + message + ")");
            }
            List<String> dropReasons = parsed != null ? parsed.getDropReasons() : null;
            if (dropReasons == null) {
                dropReasons = CollectionsKt.emptyList();
            }
            List<String> list = dropReasons;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add("Providers: a provider in the backup could not be read and was skipped (" + ((String) it.next()) + ")");
            }
            return arrayList;
        }

        public final LenientProviderConfig parseProviderConfigLeniently$app_githubDebug(String text) {
            JsonObject normalized;
            Object decodes;
            String id;
            String message;
            JsonPrimitive jsonPrimitive;
            JsonPrimitive jsonPrimitive2;
            Intrinsics.checkNotNullParameter(text, "text");
            JsonObject root = JsonElementKt.getJsonObject(BackupFormat.INSTANCE.getJson().parseToJsonElement(text));
            Object obj = root.get("instances");
            JsonArray rawInstances = obj instanceof JsonArray ? (JsonArray) obj : null;
            if (rawInstances == null) {
                return new LenientProviderConfig(decodeLocatingFailure(root), 0, null, 4, null);
            }
            Iterable $this$map$iv = ProviderType.getEntries();
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                ProviderType it = (ProviderType) item$iv$iv;
                destination$iv$iv.add(it.name());
            }
            Set knownTypes = CollectionsKt.toSet((List) destination$iv$iv);
            List kept = new ArrayList();
            List reasons = new ArrayList();
            Iterator<JsonElement> it2 = rawInstances.iterator();
            int dropped = 0;
            while (it2.hasNext()) {
                JsonElement element = it2.next();
                JsonObject jsonObject = element instanceof JsonObject ? (JsonObject) element : null;
                if (jsonObject != null) {
                    JsonObject obj2 = jsonObject;
                    Object obj3 = obj2.get((Object) "providerType");
                    JsonPrimitive jsonPrimitive3 = obj3 instanceof JsonPrimitive ? (JsonPrimitive) obj3 : null;
                    String rawType = jsonPrimitive3 != null ? JsonElementKt.getContentOrNull(jsonPrimitive3) : null;
                    if (rawType == null || knownTypes.contains(rawType)) {
                        rawInstances = rawInstances;
                        normalized = obj2;
                    } else {
                        AppLogger appLogger = AppLogger.INSTANCE;
                        JsonElement jsonElement = (JsonElement) obj2.get((Object) "id");
                        appLogger.warning(BackupImporter.TAG, "[Restore] provider instance " + ((jsonElement == null || (jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement)) == null) ? null : JsonElementKt.getContentOrNull(jsonPrimitive2)) + ": unknown providerType '" + rawType + "' — importing as unsupported");
                        normalized = new JsonObject(MapsKt.plus(obj2, TuplesKt.to("providerType", JsonElementKt.JsonPrimitive("unsupported"))));
                    }
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Companion companion2 = this;
                        decodes = Result.m13175constructorimpl((ProviderInstance) BackupFormat.INSTANCE.getJson().decodeFromJsonElement(ProviderInstance.INSTANCE.serializer(), normalized));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        decodes = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13182isSuccessimpl(decodes)) {
                        kept.add(normalized);
                        rawInstances = rawInstances;
                        knownTypes = knownTypes;
                        it2 = it2;
                    } else {
                        dropped++;
                        Throwable e = Result.m13178exceptionOrNullimpl(decodes);
                        JsonElement jsonElement2 = (JsonElement) obj2.get((Object) "id");
                        if (jsonElement2 == null || (jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2)) == null || (id = JsonElementKt.getContentOrNull(jsonPrimitive)) == null) {
                            id = "?";
                        }
                        reasons.add("instance " + id + ": " + (e != null ? Reflection.getOrCreateKotlinClass(e.getClass()).getSimpleName() : null) + ": " + ((e == null || (message = e.getMessage()) == null) ? null : StringsKt.trim((CharSequence) message).toString()));
                        AppLogger.INSTANCE.warning(BackupImporter.TAG, "[Restore] provider instance dropped (undecodable): " + CollectionsKt.last(reasons));
                        rawInstances = rawInstances;
                        knownTypes = knownTypes;
                        it2 = it2;
                    }
                } else {
                    dropped++;
                    reasons.add("an entry of instances is not an object");
                }
            }
            JsonObject patched = new JsonObject(MapsKt.plus(root, TuplesKt.to("instances", new JsonArray(kept))));
            return new LenientProviderConfig(decodeLocatingFailure(patched), dropped, reasons);
        }

        /* JADX INFO: compiled from: BackupImporter.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b\u0001\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/openminis/app/backup/BackupImporter$Companion$ProviderConfigDecodeException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "path", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "getPath", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class ProviderConfigDecodeException extends Exception {
            public static final int $stable = 0;
            private final String path;

            /* JADX WARN: Illegal instructions before constructor call */
            public ProviderConfigDecodeException(String path, Throwable cause) {
                String it;
                Intrinsics.checkNotNullParameter(cause, "cause");
                String simpleName = Reflection.getOrCreateKotlinClass(cause.getClass()).getSimpleName();
                String message = cause.getMessage();
                super(simpleName + ": " + (message != null ? StringsKt.trim((CharSequence) message).toString() : null) + ((path == null || (it = new StringBuilder().append(" (at ").append(path).append(")").toString()) == null) ? "" : it), cause);
                this.path = path;
            }

            public final String getPath() {
                return this.path;
            }
        }

        private final ProviderConfig decodeLocatingFailure(JsonObject root) throws ProviderConfigDecodeException {
            try {
                return (ProviderConfig) BackupFormat.INSTANCE.getJson().decodeFromJsonElement(ProviderConfig.INSTANCE.serializer(), root);
            } catch (Exception e) {
                throw new ProviderConfigDecodeException(locateFailure(root), e);
            }
        }

        private final String locateFailure(JsonObject root) {
            List sections;
            Object objM13175constructorimpl;
            List sections2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("modelEntries", ModelEntry.INSTANCE.serializer()), TuplesKt.to("modelGroups", ModelGroup.INSTANCE.serializer()), TuplesKt.to("subAgents", SubAgentDefinition.INSTANCE.serializer())});
            Iterator it = sections2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    return null;
                }
                Pair pair = (Pair) it.next();
                String key = (String) pair.component1();
                KSerializer serializer = (KSerializer) pair.component2();
                Object obj = root.get((Object) key);
                Iterable items = obj instanceof JsonArray ? (JsonArray) obj : null;
                if (items != null) {
                    Iterable $this$forEachIndexed$iv = items;
                    int index$iv = 0;
                    for (Object item$iv : $this$forEachIndexed$iv) {
                        int index$iv2 = index$iv + 1;
                        if (index$iv < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        JsonElement item = (JsonElement) item$iv;
                        int index = index$iv;
                        Companion companion = BackupImporter.INSTANCE;
                        try {
                            Result.Companion companion2 = Result.INSTANCE;
                            sections = sections2;
                            try {
                                objM13175constructorimpl = Result.m13175constructorimpl(BackupFormat.INSTANCE.getJson().decodeFromJsonElement(serializer, item));
                            } catch (Throwable th) {
                                th = th;
                                Result.Companion companion3 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sections = sections2;
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            return "$." + key + "[" + index + "]";
                        }
                        index$iv = index$iv2;
                        sections2 = sections;
                    }
                }
            }
        }
    }
}
