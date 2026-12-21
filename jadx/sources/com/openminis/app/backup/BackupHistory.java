package com.openminis.app.backup;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.EnumsKt;
import kotlinx.serialization.internal.LongSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: BackupHistory.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 82\u00020\u0001:\u0006345678B=\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012 \b\u0002\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\bJ\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\bH\u0002J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u0010#\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\b0$H\u0002J\u0016\u0010%\u001a\u00020\u00192\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\bH\u0002J\b\u0010'\u001a\u00020\u0019H\u0002J\r\u0010(\u001a\u00020\u0019H\u0000¢\u0006\u0002\b)J\u000e\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0010J\u000e\u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\"J\u0016\u0010.\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\"2\u0006\u00100\u001a\u00020\"J\u0006\u00101\u001a\u00020\u0019J\b\u00102\u001a\u00020\u0019H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00069"}, d2 = {"Lcom/openminis/app/backup/BackupHistory;", "", "dir", "Ljava/io/File;", "writer", "Ljava/util/concurrent/Executor;", "sanitize", "Lkotlin/Function1;", "", "Lcom/openminis/app/backup/BackupHistory$LogEntry;", "<init>", "(Ljava/io/File;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)V", "storeFile", "getStoreFile", "()Ljava/io/File;", "cache", "Lcom/openminis/app/backup/BackupHistory$Record;", "version", "", "writeLock", "writtenVersion", "writeQueued", "Ljava/util/concurrent/atomic/AtomicBoolean;", "writeHook", "Lkotlin/Function0;", "", "getWriteHook$app_githubDebug", "()Lkotlin/jvm/functions/Function0;", "setWriteHook$app_githubDebug", "(Lkotlin/jvm/functions/Function0;)V", "records", "clean", "keepBackup", "raw", "", "load", "Lkotlin/Pair;", "persist", "list", "writeLatest", "flushWrites", "flushWrites$app_githubDebug", "upsert", "record", "remove", "id", "renameDestination", MainScreenWatch.KEY_FROM, "to", "clear", "reconcileInterrupted", "Status", "LogEntry", "DestinationOutcome", "SkippedEntry", "Record", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupHistory {
    public static final String INTERRUPTED_MARKER = "interrupted";
    private static final Json JSON;
    private static final KSerializer<List<Record>> RECORD_LIST;
    public static final long RETENTION_MS = 2592000000L;
    private static final String STORE_NAME = "records.json";
    private static final String TAG = "Backup";
    private static final Executor WRITER;
    private static volatile BackupHistory instance;
    private volatile List<Record> cache;
    private final File dir;
    private final Function1<List<LogEntry>, List<LogEntry>> sanitize;
    private long version;
    private volatile Function0<Unit> writeHook;
    private final Object writeLock;
    private final AtomicBoolean writeQueued;
    private final Executor writer;
    private long writtenVersion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public BackupHistory(File dir, Executor writer, Function1<? super List<LogEntry>, ? extends List<LogEntry>> sanitize) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(sanitize, "sanitize");
        this.dir = dir;
        this.writer = writer;
        this.sanitize = sanitize;
        this.writeLock = new Object();
        this.writeQueued = new AtomicBoolean(false);
    }

    public /* synthetic */ BackupHistory(File file, Executor executor, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? WRITER : executor, (i & 4) != 0 ? new AnonymousClass1(BackupLogRules.INSTANCE) : anonymousClass1);
    }

    /* JADX INFO: renamed from: com.openminis.app.backup.BackupHistory$1, reason: invalid class name */
    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<List<? extends LogEntry>, List<? extends LogEntry>> {
        AnonymousClass1(Object obj) {
            super(1, obj, BackupLogRules.class, "sanitize", "sanitize(Ljava/util/List;)Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ List<? extends LogEntry> invoke(List<? extends LogEntry> list) {
            return invoke2((List<LogEntry>) list);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final List<LogEntry> invoke2(List<LogEntry> p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((BackupLogRules) this.receiver).sanitize(p0);
        }
    }

    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$Status;", "", "<init>", "(Ljava/lang/String;I)V", DebugCoroutineInfoImplKt.RUNNING, "SUCCEEDED", "COMPLETED_WITH_ISSUES", "FAILED", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public enum Status {
        RUNNING,
        SUCCEEDED,
        COMPLETED_WITH_ISSUES,
        FAILED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.openminis.app.backup.BackupHistory$Status$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BackupHistory.Status._init_$_anonymous_();
            }
        });

        /* JADX INFO: compiled from: BackupHistory.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$Status$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupHistory$Status;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final /* synthetic */ KSerializer get$cachedSerializer() {
                return (KSerializer) Status.$cachedSerializer$delegate.getValue();
            }

            public final KSerializer<Status> serializer() {
                return get$cachedSerializer();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return EnumsKt.createSimpleEnumSerializer("com.openminis.app.backup.BackupHistory.Status", values());
        }

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB=\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\fHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0014¨\u0006("}, d2 = {"Lcom/openminis/app/backup/BackupHistory$LogEntry;", "", MainScreenWatch.KEY_AT, "", "message", "", "isProblem", "", "isTransient", "<init>", "(JLjava/lang/String;ZZ)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(IJLjava/lang/String;ZZLkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getAt", "()J", "getMessage", "()Ljava/lang/String;", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class LogEntry {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final long at;
        private final boolean isProblem;
        private final boolean isTransient;
        private final String message;

        public static /* synthetic */ LogEntry copy$default(LogEntry logEntry, long j, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = logEntry.at;
            }
            long j2 = j;
            if ((i & 2) != 0) {
                str = logEntry.message;
            }
            String str2 = str;
            if ((i & 4) != 0) {
                z = logEntry.isProblem;
            }
            boolean z3 = z;
            if ((i & 8) != 0) {
                z2 = logEntry.isTransient;
            }
            return logEntry.copy(j2, str2, z3, z2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getAt() {
            return this.at;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsProblem() {
            return this.isProblem;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getIsTransient() {
            return this.isTransient;
        }

        public final LogEntry copy(long at, String message, boolean isProblem, boolean isTransient) {
            Intrinsics.checkNotNullParameter(message, "message");
            return new LogEntry(at, message, isProblem, isTransient);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogEntry)) {
                return false;
            }
            LogEntry logEntry = (LogEntry) other;
            return this.at == logEntry.at && Intrinsics.areEqual(this.message, logEntry.message) && this.isProblem == logEntry.isProblem && this.isTransient == logEntry.isTransient;
        }

        public int hashCode() {
            return (((((Long.hashCode(this.at) * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.isProblem)) * 31) + Boolean.hashCode(this.isTransient);
        }

        public String toString() {
            return "LogEntry(at=" + this.at + ", message=" + this.message + ", isProblem=" + this.isProblem + ", isTransient=" + this.isTransient + ")";
        }

        /* JADX INFO: compiled from: BackupHistory.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$LogEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupHistory$LogEntry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<LogEntry> serializer() {
                return BackupHistory$LogEntry$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ LogEntry(int seen0, long at, String message, boolean isProblem, boolean isTransient, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupHistory$LogEntry$$serializer.INSTANCE.getDescriptor());
            }
            this.at = at;
            this.message = message;
            if ((seen0 & 4) == 0) {
                this.isProblem = false;
            } else {
                this.isProblem = isProblem;
            }
            if ((seen0 & 8) == 0) {
                this.isTransient = false;
            } else {
                this.isTransient = isTransient;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(LogEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeLongElement(serialDesc, 0, self.at);
            output.encodeStringElement(serialDesc, 1, self.message);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.isProblem) {
                output.encodeBooleanElement(serialDesc, 2, self.isProblem);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.isTransient) {
                output.encodeBooleanElement(serialDesc, 3, self.isTransient);
            }
        }

        public LogEntry(long at, String message, boolean isProblem, boolean isTransient) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.at = at;
            this.message = message;
            this.isProblem = isProblem;
            this.isTransient = isTransient;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ LogEntry(long j, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z3;
            boolean z4;
            if ((i & 4) == 0) {
                z3 = z;
            } else {
                z3 = false;
            }
            if ((i & 8) == 0) {
                z4 = z2;
            } else {
                z4 = false;
            }
            this(j, str, z3, z4);
        }

        public final long getAt() {
            return this.at;
        }

        public final String getMessage() {
            return this.message;
        }

        public final boolean isProblem() {
            return this.isProblem;
        }

        public final boolean isTransient() {
            return this.isTransient;
        }
    }

    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002)*B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nBK\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u000fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JA\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u00052\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001J%\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'H\u0001¢\u0006\u0002\b(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011¨\u0006+"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "", HintConstants.AUTOFILL_HINT_NAME, "", "succeeded", "", "detail", "kind", "path", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getName", "()Ljava/lang/String;", "getSucceeded", "()Z", "getDetail", "getKind", "getPath", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class DestinationOutcome {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String detail;
        private final String kind;
        private final String name;
        private final String path;
        private final boolean succeeded;

        public static /* synthetic */ DestinationOutcome copy$default(DestinationOutcome destinationOutcome, String str, boolean z, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = destinationOutcome.name;
            }
            if ((i & 2) != 0) {
                z = destinationOutcome.succeeded;
            }
            boolean z2 = z;
            if ((i & 4) != 0) {
                str2 = destinationOutcome.detail;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = destinationOutcome.kind;
            }
            String str6 = str3;
            if ((i & 16) != 0) {
                str4 = destinationOutcome.path;
            }
            return destinationOutcome.copy(str, z2, str5, str6, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getSucceeded() {
            return this.succeeded;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDetail() {
            return this.detail;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getKind() {
            return this.kind;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        public final DestinationOutcome copy(String name, boolean succeeded, String detail, String kind, String path) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new DestinationOutcome(name, succeeded, detail, kind, path);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DestinationOutcome)) {
                return false;
            }
            DestinationOutcome destinationOutcome = (DestinationOutcome) other;
            return Intrinsics.areEqual(this.name, destinationOutcome.name) && this.succeeded == destinationOutcome.succeeded && Intrinsics.areEqual(this.detail, destinationOutcome.detail) && Intrinsics.areEqual(this.kind, destinationOutcome.kind) && Intrinsics.areEqual(this.path, destinationOutcome.path);
        }

        public int hashCode() {
            return (((((((this.name.hashCode() * 31) + Boolean.hashCode(this.succeeded)) * 31) + (this.detail == null ? 0 : this.detail.hashCode())) * 31) + (this.kind == null ? 0 : this.kind.hashCode())) * 31) + (this.path != null ? this.path.hashCode() : 0);
        }

        public String toString() {
            return "DestinationOutcome(name=" + this.name + ", succeeded=" + this.succeeded + ", detail=" + this.detail + ", kind=" + this.kind + ", path=" + this.path + ")";
        }

        /* JADX INFO: compiled from: BackupHistory.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$DestinationOutcome$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<DestinationOutcome> serializer() {
                return BackupHistory$DestinationOutcome$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ DestinationOutcome(int seen0, String name, boolean succeeded, String detail, String kind, String path, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupHistory$DestinationOutcome$$serializer.INSTANCE.getDescriptor());
            }
            this.name = name;
            this.succeeded = succeeded;
            if ((seen0 & 4) == 0) {
                this.detail = null;
            } else {
                this.detail = detail;
            }
            if ((seen0 & 8) == 0) {
                this.kind = null;
            } else {
                this.kind = kind;
            }
            if ((seen0 & 16) == 0) {
                this.path = null;
            } else {
                this.path = path;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(DestinationOutcome self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.name);
            output.encodeBooleanElement(serialDesc, 1, self.succeeded);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.detail != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.detail);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.kind != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.kind);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 4) || self.path != null) {
                output.encodeNullableSerializableElement(serialDesc, 4, StringSerializer.INSTANCE, self.path);
            }
        }

        public DestinationOutcome(String name, boolean succeeded, String detail, String kind, String path) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.succeeded = succeeded;
            this.detail = detail;
            this.kind = kind;
            this.path = path;
        }

        public /* synthetic */ DestinationOutcome(String str, boolean z, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4);
        }

        public final String getName() {
            return this.name;
        }

        public final boolean getSucceeded() {
            return this.succeeded;
        }

        public final String getDetail() {
            return this.detail;
        }

        public final String getKind() {
            return this.kind;
        }

        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002&'B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\nHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J%\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0001¢\u0006\u0002\b%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000f¨\u0006("}, d2 = {"Lcom/openminis/app/backup/BackupHistory$SkippedEntry;", "", "path", "", "size", "", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;JLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;JLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getPath", "()Ljava/lang/String;", "getSize", "()J", "getReason", "fileName", "getFileName", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class SkippedEntry {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String path;
        private final String reason;
        private final long size;

        public static /* synthetic */ SkippedEntry copy$default(SkippedEntry skippedEntry, String str, long j, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = skippedEntry.path;
            }
            if ((i & 2) != 0) {
                j = skippedEntry.size;
            }
            if ((i & 4) != 0) {
                str2 = skippedEntry.reason;
            }
            return skippedEntry.copy(str, j, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getSize() {
            return this.size;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final SkippedEntry copy(String path, long size, String reason) {
            Intrinsics.checkNotNullParameter(path, "path");
            return new SkippedEntry(path, size, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SkippedEntry)) {
                return false;
            }
            SkippedEntry skippedEntry = (SkippedEntry) other;
            return Intrinsics.areEqual(this.path, skippedEntry.path) && this.size == skippedEntry.size && Intrinsics.areEqual(this.reason, skippedEntry.reason);
        }

        public int hashCode() {
            return (((this.path.hashCode() * 31) + Long.hashCode(this.size)) * 31) + (this.reason == null ? 0 : this.reason.hashCode());
        }

        public String toString() {
            return "SkippedEntry(path=" + this.path + ", size=" + this.size + ", reason=" + this.reason + ")";
        }

        /* JADX INFO: compiled from: BackupHistory.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$SkippedEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupHistory$SkippedEntry;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<SkippedEntry> serializer() {
                return BackupHistory$SkippedEntry$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ SkippedEntry(int seen0, String path, long size, String reason, SerializationConstructorMarker serializationConstructorMarker) {
            if (3 != (seen0 & 3)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 3, BackupHistory$SkippedEntry$$serializer.INSTANCE.getDescriptor());
            }
            this.path = path;
            this.size = size;
            if ((seen0 & 4) == 0) {
                this.reason = null;
            } else {
                this.reason = reason;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(SkippedEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
            output.encodeStringElement(serialDesc, 0, self.path);
            output.encodeLongElement(serialDesc, 1, self.size);
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.reason != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, StringSerializer.INSTANCE, self.reason);
            }
        }

        public SkippedEntry(String path, long size, String reason) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.size = size;
            this.reason = reason;
        }

        public /* synthetic */ SkippedEntry(String str, long j, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, j, (i & 4) != 0 ? null : str2);
        }

        public final String getPath() {
            return this.path;
        }

        public final long getSize() {
            return this.size;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getFileName() {
            return StringsKt.substringAfterLast$default(this.path, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        }
    }

    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 V2\u00020\u0001:\u0002UVB«\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0019\u0010\u001aB·\u0001\b\u0010\u0012\u0006\u0010\u001b\u001a\u00020\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000b\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000b\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u0019\u0010\u001eJ\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010%J\t\u0010=\u001a\u00020\tHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003J\t\u0010?\u001a\u00020\rHÆ\u0003J\t\u0010@\u001a\u00020\u0006HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bHÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00150\u000bHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00170\u000bHÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¸\u0001\u0010G\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b2\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010HJ\u0013\u0010I\u001a\u00020\r2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010K\u001a\u00020\u0010HÖ\u0001J\t\u0010L\u001a\u00020\u0003HÖ\u0001J%\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00002\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020SH\u0001¢\u0006\u0002\bTR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010#R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000b¢\u0006\b\n\u0000\u001a\u0004\b2\u0010*R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u000b¢\u0006\b\n\u0000\u001a\u0004\b3\u0010*R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010 R\u0013\u00105\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b6\u0010%R\u0011\u00107\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b8\u0010,¨\u0006W"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$Record;", "", "id", "", "backupId", "startedAt", "", "finishedAt", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/backup/BackupHistory$Status;", "categories", "", "encrypted", "", "totalBytes", "skippedFiles", "", "skippedEntries", "Lcom/openminis/app/backup/BackupHistory$SkippedEntry;", "packageName", "destinations", "Lcom/openminis/app/backup/BackupHistory$DestinationOutcome;", "log", "Lcom/openminis/app/backup/BackupHistory$LogEntry;", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/openminis/app/backup/BackupHistory$Status;Ljava/util/List;ZJILjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "seen0", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/openminis/app/backup/BackupHistory$Status;Ljava/util/List;ZJILjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getId", "()Ljava/lang/String;", "getBackupId", "getStartedAt", "()J", "getFinishedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatus", "()Lcom/openminis/app/backup/BackupHistory$Status;", "getCategories", "()Ljava/util/List;", "getEncrypted", "()Z", "getTotalBytes", "getSkippedFiles", "()I", "getSkippedEntries", "getPackageName", "getDestinations", "getLog", "getErrorMessage", "durationMillis", "getDurationMillis", "hasProblems", "getHasProblems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/openminis/app/backup/BackupHistory$Status;Ljava/util/List;ZJILjava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/openminis/app/backup/BackupHistory$Record;", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_githubDebug", "$serializer", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Serializable
    public static final /* data */ class Record {
        private final String backupId;
        private final List<String> categories;
        private final List<DestinationOutcome> destinations;
        private final boolean encrypted;
        private final String errorMessage;
        private final Long finishedAt;
        private final String id;
        private final List<LogEntry> log;
        private final String packageName;
        private final List<SkippedEntry> skippedEntries;
        private final int skippedFiles;
        private final long startedAt;
        private final Status status;
        private final long totalBytes;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;
        private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, Status.INSTANCE.serializer(), new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, new ArrayListSerializer(BackupHistory$SkippedEntry$$serializer.INSTANCE), null, new ArrayListSerializer(BackupHistory$DestinationOutcome$$serializer.INSTANCE), new ArrayListSerializer(BackupHistory$LogEntry$$serializer.INSTANCE), null};

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Record copy$default(Record record, String str, String str2, long j, Long l, Status status, List list, boolean z, long j2, int i, List list2, String str3, List list3, List list4, String str4, int i2, Object obj) {
            return record.copy((i2 & 1) != 0 ? record.id : str, (i2 & 2) != 0 ? record.backupId : str2, (i2 & 4) != 0 ? record.startedAt : j, (i2 & 8) != 0 ? record.finishedAt : l, (i2 & 16) != 0 ? record.status : status, (i2 & 32) != 0 ? record.categories : list, (i2 & 64) != 0 ? record.encrypted : z, (i2 & 128) != 0 ? record.totalBytes : j2, (i2 & 256) != 0 ? record.skippedFiles : i, (i2 & 512) != 0 ? record.skippedEntries : list2, (i2 & 1024) != 0 ? record.packageName : str3, (i2 & 2048) != 0 ? record.destinations : list3, (i2 & 4096) != 0 ? record.log : list4, (i2 & 8192) != 0 ? record.errorMessage : str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public final List<SkippedEntry> component10() {
            return this.skippedEntries;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public final List<DestinationOutcome> component12() {
            return this.destinations;
        }

        public final List<LogEntry> component13() {
            return this.log;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getBackupId() {
            return this.backupId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getStartedAt() {
            return this.startedAt;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Long getFinishedAt() {
            return this.finishedAt;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Status getStatus() {
            return this.status;
        }

        public final List<String> component6() {
            return this.categories;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getEncrypted() {
            return this.encrypted;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getTotalBytes() {
            return this.totalBytes;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        public final Record copy(String id, String backupId, long startedAt, Long finishedAt, Status status, List<String> categories, boolean encrypted, long totalBytes, int skippedFiles, List<SkippedEntry> skippedEntries, String packageName, List<DestinationOutcome> destinations, List<LogEntry> log, String errorMessage) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(categories, "categories");
            Intrinsics.checkNotNullParameter(skippedEntries, "skippedEntries");
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            Intrinsics.checkNotNullParameter(log, "log");
            return new Record(id, backupId, startedAt, finishedAt, status, categories, encrypted, totalBytes, skippedFiles, skippedEntries, packageName, destinations, log, errorMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Record)) {
                return false;
            }
            Record record = (Record) other;
            return Intrinsics.areEqual(this.id, record.id) && Intrinsics.areEqual(this.backupId, record.backupId) && this.startedAt == record.startedAt && Intrinsics.areEqual(this.finishedAt, record.finishedAt) && this.status == record.status && Intrinsics.areEqual(this.categories, record.categories) && this.encrypted == record.encrypted && this.totalBytes == record.totalBytes && this.skippedFiles == record.skippedFiles && Intrinsics.areEqual(this.skippedEntries, record.skippedEntries) && Intrinsics.areEqual(this.packageName, record.packageName) && Intrinsics.areEqual(this.destinations, record.destinations) && Intrinsics.areEqual(this.log, record.log) && Intrinsics.areEqual(this.errorMessage, record.errorMessage);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.id.hashCode() * 31) + this.backupId.hashCode()) * 31) + Long.hashCode(this.startedAt)) * 31) + (this.finishedAt == null ? 0 : this.finishedAt.hashCode())) * 31) + this.status.hashCode()) * 31) + this.categories.hashCode()) * 31) + Boolean.hashCode(this.encrypted)) * 31) + Long.hashCode(this.totalBytes)) * 31) + Integer.hashCode(this.skippedFiles)) * 31) + this.skippedEntries.hashCode()) * 31) + (this.packageName == null ? 0 : this.packageName.hashCode())) * 31) + this.destinations.hashCode()) * 31) + this.log.hashCode()) * 31) + (this.errorMessage != null ? this.errorMessage.hashCode() : 0);
        }

        public String toString() {
            return "Record(id=" + this.id + ", backupId=" + this.backupId + ", startedAt=" + this.startedAt + ", finishedAt=" + this.finishedAt + ", status=" + this.status + ", categories=" + this.categories + ", encrypted=" + this.encrypted + ", totalBytes=" + this.totalBytes + ", skippedFiles=" + this.skippedFiles + ", skippedEntries=" + this.skippedEntries + ", packageName=" + this.packageName + ", destinations=" + this.destinations + ", log=" + this.log + ", errorMessage=" + this.errorMessage + ")";
        }

        /* JADX INFO: compiled from: BackupHistory.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$Record$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/openminis/app/backup/BackupHistory$Record;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final KSerializer<Record> serializer() {
                return BackupHistory$Record$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Record(int seen0, String id, String backupId, long startedAt, Long finishedAt, Status status, List categories, boolean encrypted, long totalBytes, int skippedFiles, List skippedEntries, String packageName, List destinations, List log, String errorMessage, SerializationConstructorMarker serializationConstructorMarker) {
            if (22 != (seen0 & 22)) {
                PluginExceptionsKt.throwMissingFieldException(seen0, 22, BackupHistory$Record$$serializer.INSTANCE.getDescriptor());
            }
            if ((seen0 & 1) == 0) {
                this.id = UUID.randomUUID().toString();
            } else {
                this.id = id;
            }
            this.backupId = backupId;
            this.startedAt = startedAt;
            if ((seen0 & 8) == 0) {
                this.finishedAt = null;
            } else {
                this.finishedAt = finishedAt;
            }
            this.status = status;
            if ((seen0 & 32) == 0) {
                this.categories = CollectionsKt.emptyList();
            } else {
                this.categories = categories;
            }
            if ((seen0 & 64) == 0) {
                this.encrypted = false;
            } else {
                this.encrypted = encrypted;
            }
            if ((seen0 & 128) == 0) {
                this.totalBytes = 0L;
            } else {
                this.totalBytes = totalBytes;
            }
            if ((seen0 & 256) == 0) {
                this.skippedFiles = 0;
            } else {
                this.skippedFiles = skippedFiles;
            }
            if ((seen0 & 512) == 0) {
                this.skippedEntries = CollectionsKt.emptyList();
            } else {
                this.skippedEntries = skippedEntries;
            }
            if ((seen0 & 1024) == 0) {
                this.packageName = null;
            } else {
                this.packageName = packageName;
            }
            if ((seen0 & 2048) == 0) {
                this.destinations = CollectionsKt.emptyList();
            } else {
                this.destinations = destinations;
            }
            if ((seen0 & 4096) == 0) {
                this.log = CollectionsKt.emptyList();
            } else {
                this.log = log;
            }
            if ((seen0 & 8192) == 0) {
                this.errorMessage = null;
            } else {
                this.errorMessage = errorMessage;
            }
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$app_githubDebug(Record self, CompositeEncoder output, SerialDescriptor serialDesc) {
            KSerializer<Object>[] kSerializerArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.id, UUID.randomUUID().toString())) {
                output.encodeStringElement(serialDesc, 0, self.id);
            }
            output.encodeStringElement(serialDesc, 1, self.backupId);
            output.encodeLongElement(serialDesc, 2, self.startedAt);
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.finishedAt != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, LongSerializer.INSTANCE, self.finishedAt);
            }
            output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.status);
            if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.categories, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.categories);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 6) || self.encrypted) {
                output.encodeBooleanElement(serialDesc, 6, self.encrypted);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 7) || self.totalBytes != 0) {
                output.encodeLongElement(serialDesc, 7, self.totalBytes);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 8) || self.skippedFiles != 0) {
                output.encodeIntElement(serialDesc, 8, self.skippedFiles);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.skippedEntries, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 9, kSerializerArr[9], self.skippedEntries);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 10) || self.packageName != null) {
                output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.packageName);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.destinations, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 11, kSerializerArr[11], self.destinations);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.log, CollectionsKt.emptyList())) {
                output.encodeSerializableElement(serialDesc, 12, kSerializerArr[12], self.log);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 13) || self.errorMessage != null) {
                output.encodeNullableSerializableElement(serialDesc, 13, StringSerializer.INSTANCE, self.errorMessage);
            }
        }

        public Record(String id, String backupId, long startedAt, Long finishedAt, Status status, List<String> categories, boolean encrypted, long totalBytes, int skippedFiles, List<SkippedEntry> skippedEntries, String packageName, List<DestinationOutcome> destinations, List<LogEntry> log, String errorMessage) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(backupId, "backupId");
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(categories, "categories");
            Intrinsics.checkNotNullParameter(skippedEntries, "skippedEntries");
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            Intrinsics.checkNotNullParameter(log, "log");
            this.id = id;
            this.backupId = backupId;
            this.startedAt = startedAt;
            this.finishedAt = finishedAt;
            this.status = status;
            this.categories = categories;
            this.encrypted = encrypted;
            this.totalBytes = totalBytes;
            this.skippedFiles = skippedFiles;
            this.skippedEntries = skippedEntries;
            this.packageName = packageName;
            this.destinations = destinations;
            this.log = log;
            this.errorMessage = errorMessage;
        }

        public /* synthetic */ Record(String str, String str2, long j, Long l, Status status, List list, boolean z, long j2, int i, List list2, String str3, List list3, List list4, String str4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? UUID.randomUUID().toString() : str, str2, j, (i2 & 8) != 0 ? null : l, status, (i2 & 32) != 0 ? CollectionsKt.emptyList() : list, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? 0L : j2, (i2 & 256) != 0 ? 0 : i, (i2 & 512) != 0 ? CollectionsKt.emptyList() : list2, (i2 & 1024) != 0 ? null : str3, (i2 & 2048) != 0 ? CollectionsKt.emptyList() : list3, (i2 & 4096) != 0 ? CollectionsKt.emptyList() : list4, (i2 & 8192) != 0 ? null : str4);
        }

        public final String getId() {
            return this.id;
        }

        public final String getBackupId() {
            return this.backupId;
        }

        public final long getStartedAt() {
            return this.startedAt;
        }

        public final Long getFinishedAt() {
            return this.finishedAt;
        }

        public final Status getStatus() {
            return this.status;
        }

        public final List<String> getCategories() {
            return this.categories;
        }

        public final boolean getEncrypted() {
            return this.encrypted;
        }

        public final long getTotalBytes() {
            return this.totalBytes;
        }

        public final int getSkippedFiles() {
            return this.skippedFiles;
        }

        public final List<SkippedEntry> getSkippedEntries() {
            return this.skippedEntries;
        }

        public final String getPackageName() {
            return this.packageName;
        }

        public final List<DestinationOutcome> getDestinations() {
            return this.destinations;
        }

        public final List<LogEntry> getLog() {
            return this.log;
        }

        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final Long getDurationMillis() {
            Long l = this.finishedAt;
            if (l == null) {
                return null;
            }
            long it = l.longValue();
            return Long.valueOf(it - this.startedAt);
        }

        public final boolean getHasProblems() {
            boolean z;
            Iterable $this$any$iv = this.destinations;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        DestinationOutcome it2 = (DestinationOutcome) element$iv;
                        if (!it2.getSucceeded()) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            return z || this.skippedFiles > 0;
        }
    }

    private final File getStoreFile() {
        File $this$_get_storeFile__u24lambda_u240 = this.dir;
        $this$_get_storeFile__u24lambda_u240.mkdirs();
        return new File($this$_get_storeFile__u24lambda_u240, STORE_NAME);
    }

    public final Function0<Unit> getWriteHook$app_githubDebug() {
        return this.writeHook;
    }

    public final void setWriteHook$app_githubDebug(Function0<Unit> function0) {
        this.writeHook = function0;
    }

    public final synchronized List<Record> records() {
        List<Record> list = this.cache;
        if (list != null) {
            return list;
        }
        Pair<String, List<Record>> pairLoad = load();
        String raw = pairLoad.component1();
        List<Record> listComponent2 = pairLoad.component2();
        long cutoff = System.currentTimeMillis() - RETENTION_MS;
        List<Record> $this$filter$iv = listComponent2;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Record it = (Record) element$iv$iv;
            if (it.getStartedAt() >= cutoff) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        List<Record> listSortedWith = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.backup.BackupHistory$records$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                BackupHistory.Record it2 = (BackupHistory.Record) t2;
                BackupHistory.Record it3 = (BackupHistory.Record) t;
                return ComparisonsKt.compareValues(Long.valueOf(it2.getStartedAt()), Long.valueOf(it3.getStartedAt()));
            }
        });
        List<Record> listClean = clean(listSortedWith);
        if (listClean != listSortedWith && raw != null) {
            keepBackup(raw);
        }
        if (listClean != listSortedWith || listSortedWith.size() != listComponent2.size()) {
            persist(listClean);
        }
        this.cache = listClean;
        return listClean;
    }

    private final List<Record> clean(List<Record> records) {
        Object objM13175constructorimpl;
        Record recordCopy$default;
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupHistory $this$clean_u24lambda_u245 = this;
            boolean changed = false;
            List<Record> $this$map$iv = records;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Record r = (Record) item$iv$iv;
                List<LogEntry> listInvoke = $this$clean_u24lambda_u245.sanitize.invoke(r.getLog());
                if (Intrinsics.areEqual(listInvoke, r.getLog())) {
                    recordCopy$default = r;
                } else {
                    changed = true;
                    recordCopy$default = Record.copy$default(r, null, null, 0L, null, null, null, false, 0L, 0, null, null, null, listInvoke, null, 12287, null);
                }
                destination$iv$iv.add(recordCopy$default);
            }
            List out = (List) destination$iv$iv;
            if (!changed) {
                out = records;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(out);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.error(TAG, "[Backup] history log cleanup failed, kept as is: " + it.getMessage());
            objM13175constructorimpl = records;
        }
        return (List) objM13175constructorimpl;
    }

    private final void keepBackup(final String raw) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            final BackupHistory $this$keepBackup_u24lambda_u2410 = this;
            $this$keepBackup_u24lambda_u2410.writer.execute(new Runnable() { // from class: com.openminis.app.backup.BackupHistory$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BackupHistory.keepBackup$lambda$10$lambda$9(this.f$0, raw);
                }
            });
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.error(TAG, "[Backup] history .bak not scheduled: " + it.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void keepBackup$lambda$10$lambda$9(BackupHistory $this_runCatching, String $raw) {
        Object objM13175constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            File tmp = new File($this_runCatching.dir, "records.json.bak.tmp");
            FilesKt.writeText$default(tmp, $raw, null, 2, null);
            Files.move(tmp.toPath(), new File($this_runCatching.dir, "records.json.bak").toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            AppLogger.INSTANCE.info(TAG, "[Backup] history log cleaned; original kept as records.json.bak");
            objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.error(TAG, "[Backup] history .bak write failed: " + it.getMessage());
        }
    }

    private final Pair<String, List<Record>> load() {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        File f = getStoreFile();
        if (!f.exists()) {
            return TuplesKt.to(null, CollectionsKt.emptyList());
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BackupHistory backupHistory = this;
            objM13175constructorimpl = Result.m13175constructorimpl(FilesKt.readText$default(f, null, 1, null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.error(TAG, "[Backup] history read failed: " + it.getMessage());
            return TuplesKt.to(null, CollectionsKt.emptyList());
        }
        String text = (String) objM13175constructorimpl;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            BackupHistory backupHistory2 = this;
            objM13175constructorimpl2 = Result.m13175constructorimpl((List) JSON.decodeFromString(RECORD_LIST, text));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable e = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
        if (e != null) {
            File aside = new File(this.dir, "records.json.corrupt-" + System.currentTimeMillis());
            boolean moved = f.renameTo(aside);
            AppLogger.INSTANCE.error(TAG, "[Backup] history file does not decode (" + e.getClass().getSimpleName() + ReadableCore.listSeparatorKey + text.length() + " chars); kept as " + aside.getName() + " (moved=" + moved + "), starting empty");
            objM13175constructorimpl2 = CollectionsKt.emptyList();
        }
        return TuplesKt.to(text, objM13175constructorimpl2);
    }

    private final synchronized void persist(List<Record> list) {
        Object objM13175constructorimpl;
        this.cache = list;
        this.version++;
        if (this.writeQueued.compareAndSet(false, true)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                final BackupHistory $this$persist_u24lambda_u2417 = this;
                $this$persist_u24lambda_u2417.writer.execute(new Runnable() { // from class: com.openminis.app.backup.BackupHistory$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.writeLatest();
                    }
                });
                objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
            if (it != null) {
                this.writeQueued.set(false);
                AppLogger.INSTANCE.error(TAG, "[Backup] history write not scheduled: " + it.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void writeLatest() {
        Pair pair;
        Object objM13175constructorimpl;
        synchronized (this.writeLock) {
            this.writeQueued.set(false);
            synchronized (this) {
                pair = TuplesKt.to(this.cache, Long.valueOf(this.version));
            }
            List snapshot = (List) pair.component1();
            long v = ((Number) pair.component2()).longValue();
            if (snapshot != null && v > this.writtenVersion) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    BackupHistory $this$writeLatest_u24lambda_u2424_u24lambda_u2422 = this;
                    Function0<Unit> function0 = $this$writeLatest_u24lambda_u2424_u24lambda_u2422.writeHook;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    byte[] bytes = JSON.encodeToString(RECORD_LIST, snapshot).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    File $this$writeLatest_u24lambda_u2424_u24lambda_u2422_u24lambda_u2420 = $this$writeLatest_u24lambda_u2424_u24lambda_u2422.dir;
                    $this$writeLatest_u24lambda_u2424_u24lambda_u2422_u24lambda_u2420.mkdirs();
                    File tmp = new File($this$writeLatest_u24lambda_u2424_u24lambda_u2422_u24lambda_u2420, "records.json.tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(tmp);
                    try {
                        FileOutputStream out = fileOutputStream;
                        out.write(bytes);
                        out.getFD().sync();
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(fileOutputStream, null);
                        Files.move(tmp.toPath(), $this$writeLatest_u24lambda_u2424_u24lambda_u2422.getStoreFile().toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        $this$writeLatest_u24lambda_u2424_u24lambda_u2422.writtenVersion = v;
                        objM13175constructorimpl = Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.closeFinally(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                if (it != null) {
                    AppLogger.INSTANCE.error(TAG, "[Backup] history write failed: " + it.getMessage());
                }
            }
            Unit unit2 = Unit.INSTANCE;
        }
    }

    public final void flushWrites$app_githubDebug() {
        writeLatest();
    }

    public final synchronized void upsert(Record record) {
        Intrinsics.checkNotNullParameter(record, "record");
        List cur = CollectionsKt.toMutableList((Collection) records());
        int index$iv = 0;
        Iterator it = cur.iterator();
        while (true) {
            if (it.hasNext()) {
                Object item$iv = it.next();
                Record it2 = (Record) item$iv;
                if (Intrinsics.areEqual(it2.getId(), record.getId())) {
                    break;
                } else {
                    index$iv++;
                }
            } else {
                index$iv = -1;
                break;
            }
        }
        int i = index$iv;
        if (i >= 0) {
            cur.set(i, record);
        } else {
            cur.add(0, record);
        }
        List $this$sortedByDescending$iv = cur;
        persist(CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.backup.BackupHistory$upsert$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                BackupHistory.Record it3 = (BackupHistory.Record) t2;
                BackupHistory.Record it4 = (BackupHistory.Record) t;
                return ComparisonsKt.compareValues(Long.valueOf(it3.getStartedAt()), Long.valueOf(it4.getStartedAt()));
            }
        }));
    }

    public final synchronized void remove(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Iterable $this$filterNot$iv = records();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterNot$iv) {
            Record it = (Record) element$iv$iv;
            if (!Intrinsics.areEqual(it.getId(), id)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        persist((List) destination$iv$iv);
    }

    public final synchronized void renameDestination(String from, String to) {
        boolean z;
        boolean z2;
        boolean z3;
        Collection destination$iv$iv;
        Record recordCopy$default;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        Iterable iterableRecords = records();
        Iterable $this$none$iv = iterableRecords;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            Iterator it = $this$none$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                }
                Object element$iv = it.next();
                Iterable $this$any$iv = ((Record) element$iv).getDestinations();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it2 = $this$any$iv.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z2 = false;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        DestinationOutcome it3 = (DestinationOutcome) element$iv2;
                        if (Intrinsics.areEqual(it3.getName(), from)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                }
                if (z2) {
                    z = false;
                    break;
                }
            }
        } else {
            z = true;
        }
        if (z) {
            return;
        }
        Iterable $this$map$iv = iterableRecords;
        int i = 10;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Collection destination$iv$iv3 = destination$iv$iv2;
        for (Object item$iv$iv : $this$map$iv) {
            Record r = (Record) item$iv$iv;
            Iterable $this$none$iv2 = r.getDestinations();
            if (!($this$none$iv2 instanceof Collection) || !((Collection) $this$none$iv2).isEmpty()) {
                Iterator it4 = $this$none$iv2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        z3 = true;
                        break;
                    }
                    Object element$iv3 = it4.next();
                    DestinationOutcome it5 = (DestinationOutcome) element$iv3;
                    if (Intrinsics.areEqual(it5.getName(), from)) {
                        z3 = false;
                        break;
                    }
                }
            } else {
                z3 = true;
            }
            if (z3) {
                destination$iv$iv = destination$iv$iv3;
                recordCopy$default = r;
            } else {
                Iterable $this$map$iv2 = r.getDestinations();
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, i));
                Collection destination$iv$iv5 = destination$iv$iv4;
                for (Object item$iv$iv2 : $this$map$iv2) {
                    DestinationOutcome it6 = (DestinationOutcome) item$iv$iv2;
                    destination$iv$iv5.add(Intrinsics.areEqual(it6.getName(), from) ? DestinationOutcome.copy$default(it6, to, false, null, null, null, 30, null) : it6);
                    destination$iv$iv5 = destination$iv$iv5;
                    destination$iv$iv3 = destination$iv$iv3;
                    $this$map$iv2 = $this$map$iv2;
                }
                destination$iv$iv = destination$iv$iv3;
                recordCopy$default = Record.copy$default(r, null, null, 0L, null, null, null, false, 0L, 0, null, null, (List) destination$iv$iv5, null, null, 14335, null);
            }
            destination$iv$iv.add(recordCopy$default);
            destination$iv$iv3 = destination$iv$iv;
            i = 10;
        }
        persist((List) destination$iv$iv3);
    }

    public final synchronized void clear() {
        persist(CollectionsKt.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void reconcileInterrupted() {
        Record recordCopy$default;
        Iterable iterableRecords = records();
        Iterable $this$none$iv = iterableRecords;
        boolean z = true;
        if (!($this$none$iv instanceof Collection) || !((Collection) $this$none$iv).isEmpty()) {
            for (Object element$iv : $this$none$iv) {
                if (((Record) element$iv).getStatus() == Status.RUNNING) {
                    z = false;
                    break;
                }
            }
        }
        if (z) {
            return;
        }
        Iterable $this$map$iv = iterableRecords;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Record it = (Record) item$iv$iv;
            if (it.getStatus() != Status.RUNNING) {
                recordCopy$default = it;
            } else {
                Status status = Status.FAILED;
                Long finishedAt = it.getFinishedAt();
                long jLongValue = finishedAt != null ? finishedAt.longValue() : System.currentTimeMillis();
                String errorMessage = it.getErrorMessage();
                if (errorMessage == null) {
                    errorMessage = INTERRUPTED_MARKER;
                }
                recordCopy$default = Record.copy$default(it, null, null, 0L, Long.valueOf(jLongValue), status, null, false, 0L, 0, null, null, null, null, errorMessage, 8167, null);
            }
            destination$iv$iv.add(recordCopy$default);
        }
        persist((List) destination$iv$iv);
    }

    /* JADX INFO: compiled from: BackupHistory.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/backup/BackupHistory$Companion;", "", "<init>", "()V", "TAG", "", "RETENTION_MS", "", "INTERRUPTED_MARKER", "STORE_NAME", "WRITER", "Ljava/util/concurrent/Executor;", "JSON", "Lkotlinx/serialization/json/Json;", "RECORD_LIST", "Lkotlinx/serialization/KSerializer;", "", "Lcom/openminis/app/backup/BackupHistory$Record;", "instance", "Lcom/openminis/app/backup/BackupHistory;", "get", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BackupHistory get(Context context) {
            BackupHistory it;
            Intrinsics.checkNotNullParameter(context, "context");
            BackupHistory backupHistory = BackupHistory.instance;
            if (backupHistory == null) {
                synchronized (this) {
                    it = BackupHistory.instance;
                    if (it == null) {
                        it = new BackupHistory(new File(context.getApplicationContext().getFilesDir(), "backup-history"), null, null, 6, null);
                        it.reconcileInterrupted();
                        Companion companion = BackupHistory.INSTANCE;
                        BackupHistory.instance = it;
                    }
                }
                return it;
            }
            return backupHistory;
        }
    }

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.openminis.app.backup.BackupHistory$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return BackupHistory.WRITER$lambda$36(runnable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        WRITER = executorServiceNewSingleThreadExecutor;
        JSON = JsonKt.Json$default(null, new Function1() { // from class: com.openminis.app.backup.BackupHistory$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BackupHistory.JSON$lambda$37((JsonBuilder) obj);
            }
        }, 1, null);
        RECORD_LIST = BuiltinSerializersKt.ListSerializer(Record.INSTANCE.serializer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread WRITER$lambda$36(Runnable r) {
        Thread $this$WRITER_u24lambda_u2436_u24lambda_u2435 = new Thread(r, "BackupHistoryWriter");
        $this$WRITER_u24lambda_u2436_u24lambda_u2435.setDaemon(true);
        return $this$WRITER_u24lambda_u2436_u24lambda_u2435;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit JSON$lambda$37(JsonBuilder Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.setIgnoreUnknownKeys(true);
        Json.setEncodeDefaults(true);
        return Unit.INSTANCE;
    }
}
