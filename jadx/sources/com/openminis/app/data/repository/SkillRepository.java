package com.openminis.app.data.repository;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.view.PointerIconCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.ui.chat.ToolTextTail;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SkillRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u0091\u00012\u00020\u0001:\u0016\u0091\u0001\u0092\u0001\u0093\u0001\u0094\u0001\u0095\u0001\u0096\u0001\u0097\u0001\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J@\u0010)\u001a\u0004\u0018\u00010\u00102\u0006\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020$2\u0006\u0010,\u001a\u00020$2\b\b\u0002\u0010-\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010$J2\u00101\u001a\u0002022\u0006\u00103\u001a\u00020$2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010$J\u000e\u00104\u001a\u0002052\u0006\u00103\u001a\u00020$J\u0016\u00106\u001a\u0002052\u0006\u00103\u001a\u00020$2\u0006\u00107\u001a\u000202J\u0016\u00108\u001a\u0002022\u0006\u00109\u001a\u00020$2\u0006\u0010:\u001a\u00020$J\u001e\u0010;\u001a\u0002052\u0006\u0010:\u001a\u00020$2\u0006\u00109\u001a\u00020$2\u0006\u00107\u001a\u000202J\u000e\u0010<\u001a\u0002052\u0006\u0010:\u001a\u00020$J\u0016\u0010=\u001a\u0002052\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020$J\u0010\u0010@\u001a\u0004\u0018\u00010$2\u0006\u0010:\u001a\u00020$J\u000e\u0010A\u001a\u0002052\u0006\u00109\u001a\u00020$J\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u000e\u0010D\u001a\u00020E2\u0006\u00109\u001a\u00020$J\u0010\u0010F\u001a\u0004\u0018\u00010$2\u0006\u0010G\u001a\u00020$J&\u0010H\u001a\u0004\u0018\u00010\u00102\u0006\u0010I\u001a\u00020$2\b\b\u0002\u0010.\u001a\u00020/2\n\b\u0002\u00100\u001a\u0004\u0018\u00010$J\u000e\u0010J\u001a\u00020$2\u0006\u00103\u001a\u00020$J\u0010\u0010K\u001a\u0004\u0018\u00010\u00102\u0006\u0010L\u001a\u00020MJ\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u000f2\u0006\u0010L\u001a\u00020MH\u0002J\u0018\u0010P\u001a\u0004\u0018\u00010\u00102\u0006\u0010Q\u001a\u00020$H\u0086@¢\u0006\u0002\u0010RJ\u0016\u0010S\u001a\u00020T2\u0006\u00109\u001a\u00020$H\u0086@¢\u0006\u0002\u0010RJ\u0010\u0010U\u001a\u0004\u0018\u00010\u001c2\u0006\u00109\u001a\u00020$J\b\u0010V\u001a\u000205H\u0002J\u0014\u0010W\u001a\b\u0012\u0004\u0012\u00020$0\u000f2\u0006\u00109\u001a\u00020$J\u0016\u0010X\u001a\u00020$2\u0006\u00109\u001a\u00020$2\u0006\u0010Y\u001a\u00020$J\u0010\u0010Z\u001a\u0004\u0018\u00010\u00102\u0006\u00109\u001a\u00020$J\u0016\u0010[\u001a\u0002022\u0006\u00109\u001a\u00020$2\u0006\u0010\\\u001a\u00020$J\u0018\u0010]\u001a\u0004\u0018\u00010$2\u0006\u00109\u001a\u00020$2\u0006\u0010Y\u001a\u00020$J\u001e\u0010^\u001a\u0002022\u0006\u00109\u001a\u00020$2\u0006\u0010Y\u001a\u00020$2\u0006\u0010I\u001a\u00020$J&\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020b2\u0006\u0010c\u001a\u00020\u001c2\u0006\u0010d\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010eJV\u0010f\u001a\u0002052\u0006\u0010g\u001a\u00020$2\u0006\u0010h\u001a\u00020$2\u0006\u0010i\u001a\u00020$2\u0006\u0010j\u001a\u00020$2\u0006\u0010k\u001a\u00020\u001c2\u0006\u0010l\u001a\u00020$2\u0006\u0010d\u001a\u00020\u00102\u0006\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020pH\u0082@¢\u0006\u0002\u0010qJ \u0010r\u001a\u0004\u0018\u00010$2\u0006\u0010s\u001a\u00020$2\u0006\u0010o\u001a\u00020pH\u0082@¢\u0006\u0002\u0010tJ\u0018\u0010u\u001a\u0004\u0018\u00010v2\u0006\u0010w\u001a\u00020$H\u0082@¢\u0006\u0002\u0010RJ\u0012\u0010x\u001a\u0004\u0018\u00010b2\u0006\u0010Q\u001a\u00020$H\u0002J\u0012\u0010y\u001a\u0004\u0018\u00010$2\u0006\u0010Q\u001a\u00020$H\u0002J\u0010\u0010z\u001a\u00020$2\u0006\u0010Q\u001a\u00020$H\u0002J\u0012\u0010{\u001a\u0004\u0018\u00010$2\u0006\u0010w\u001a\u00020$H\u0002J\u0012\u0010|\u001a\u0004\u0018\u00010v2\u0006\u0010w\u001a\u00020$H\u0002J\b\u0010}\u001a\u000205H\u0002J\u0006\u0010~\u001a\u000205J\u001a\u0010\u007f\u001a\u0002052\u0007\u0010\u0080\u0001\u001a\u00020$2\t\b\u0002\u0010\u0081\u0001\u001a\u000202J\t\u0010\u0082\u0001\u001a\u000205H\u0002J,\u0010\u0083\u0001\u001a\u0002052 \u0010\u0084\u0001\u001a\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0085\u0001H\u0082\bJ\t\u0010\u0086\u0001\u001a\u000205H\u0002J\u0014\u0010\u0087\u0001\u001a\u0002022\t\b\u0002\u0010\u0088\u0001\u001a\u000202H\u0002J\u0011\u0010\u0089\u0001\u001a\u0002052\u0006\u0010d\u001a\u00020\u0010H\u0002J\u0011\u0010\u008a\u0001\u001a\u0002052\u0006\u0010d\u001a\u00020\u0010H\u0002J\u0011\u0010\u008b\u0001\u001a\u00020$2\u0006\u00103\u001a\u00020$H\u0002J\u0012\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\u0006\u0010I\u001a\u00020$J\u0011\u0010\u008e\u0001\u001a\u00020$2\u0006\u0010*\u001a\u00020$H\u0002J\u0012\u0010\u008f\u0001\u001a\u00020$2\u0007\u0010\u0090\u0001\u001a\u00020$H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0004\n\u0002\u0010(¨\u0006\u009c\u0001"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "baseHttpClient", "Lokhttp3/OkHttpClient;", "httpClient", "getHttpClient", "()Lokhttp3/OkHttpClient;", "backgroundScope", "Lkotlinx/coroutines/CoroutineScope;", "_skills", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/openminis/app/data/repository/SkillRepository$Skill;", Routes.SKILLS, "Lkotlinx/coroutines/flow/StateFlow;", "getSkills", "()Lkotlinx/coroutines/flow/StateFlow;", "db", "Landroid/database/sqlite/SQLiteDatabase;", "getDb", "()Landroid/database/sqlite/SQLiteDatabase;", "db$delegate", "Lkotlin/Lazy;", "skillsDir", "Ljava/io/File;", "getSkillsDir", "()Ljava/io/File;", "skillsLock", "mutationSeq", "", "reloadRequests", "Lkotlinx/coroutines/channels/Channel;", "", "forceReloadPending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lastDiskSignature", "Ljava/lang/Long;", "add", HintConstants.AUTOFILL_HINT_NAME, "description", ChatSearchUnits.BODY, "version", "source", "Lcom/openminis/app/data/repository/SkillRepository$ImportSource;", "sourceURL", "update", "", "id", "delete", "", "setEnabled", "enabled", "isEnabledForSession", "skillId", "sessionId", "setSessionOverride", "clearSessionOverrides", "renameSessionOverrides", "fromDraft", "toReal", "skillPromptFragment", "recordSkillUse", "normalizeUseCounts", "list", "usageFrequency", "Lcom/openminis/app/data/repository/SkillRepository$UsageFrequency;", "skillIdFromPath", "path", "importFromContent", "content", "skillMdPath", "importFromArchive", "input", "Ljava/io/InputStream;", "readZipEntries", "Lcom/openminis/app/data/repository/SkillRepository$ZipEntryData;", "importFromGitHub", "urlString", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateFromURL", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult;", "exportSkillToZip", "sweepStaleExports", "listSkillFiles", "skillFileHostPath", "relativePath", "rescanFromDisk", "renameSkill", "newName", "readSkillFile", "writeSkillFile", "downloadSiblingFiles", "Lcom/openminis/app/data/repository/SkillRepository$SiblingDownloadOutcome;", "ghInfo", "Lcom/openminis/app/data/repository/SkillRepository$GitHubInfo;", "destDir", KnowledgeIndex.SKILL, "(Lcom/openminis/app/data/repository/SkillRepository$GitHubInfo;Ljava/io/File;Lcom/openminis/app/data/repository/SkillRepository$Skill;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadGitHubDirectory", "user", "repo", "branch", "remotePath", "localDir", "relativeTo", "depth", "", "outcome", "Lcom/openminis/app/data/repository/SkillRepository$AggregateOutcome;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository$Skill;ILcom/openminis/app/data/repository/SkillRepository$AggregateOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchContentsWithRetry", "apiURL", "(Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository$AggregateOutcome;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchBytesWithRetry", "", ImagesContract.URL, "parseGitHubURL", "githubToRawURL", "normalizeURL", "httpGetString", "httpGetBytes", "installBundledSkills", "reloadFromDisk", "requestReload", HelperHandoff.KEY_REASON, "force", "startReloadWorker", "mutateSkills", "transform", "Lkotlin/Function1;", "loadAllCommitted", "loadAll", "requireSeq", "insertDb", "writeSkillMd", "readSkillMdBody", "parseSkillMdPublic", "Lcom/openminis/app/data/repository/SkillRepository$ParsedSkill;", "slugify", "escapeXml", "text", "Companion", "ImportSource", "Skill", "UsageFrequency", "ZipEntryData", "GitHubInfo", "UpdateResult", "SiblingDownloadOutcome", "AggregateOutcome", "ParsedSkill", "SkillDbHelper", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillRepository {
    private static final String DB_NAME = "skills.db";
    private static final int DB_VERSION = 3;
    private static final long EXPORT_TTL_MS = 86400000;
    private static final int MAX_SKILLS_IN_PROMPT = 20;
    private static final int MAX_SKILL_DESC_LENGTH = 200;
    private static final double NORMALIZE_THRESHOLD = 1000.0d;
    private static final int RECENT_SLOTS = 10;
    private static final long RECENT_WINDOW_MS = 604800000;
    private static final String TAG = "SkillRepository";
    private final MutableStateFlow<List<Skill>> _skills;
    private final CoroutineScope backgroundScope;
    private final OkHttpClient baseHttpClient;
    private final Context context;

    /* JADX INFO: renamed from: db$delegate, reason: from kotlin metadata */
    private final Lazy db;
    private final AtomicBoolean forceReloadPending;
    private volatile Long lastDiskSignature;
    private long mutationSeq;
    private final Channel<String> reloadRequests;
    private final StateFlow<List<Skill>> skills;
    private final Object skillsLock;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$downloadGitHubDirectory$1, reason: invalid class name */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository", f = "SkillRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, 1037, 1055}, m = "downloadGitHubDirectory", n = {"this", "user", "repo", "branch", "remotePath", "localDir", "relativeTo", KnowledgeIndex.SKILL, "outcome", "depth", "this", "user", "repo", "branch", "remotePath", "localDir", "relativeTo", KnowledgeIndex.SKILL, "outcome", "items", "depth", "i", "this", "user", "repo", "branch", "remotePath", "localDir", "relativeTo", KnowledgeIndex.SKILL, "outcome", "items", "relPath", "downloadURL", "depth", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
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

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkillRepository.this.downloadGitHubDirectory(null, null, null, null, null, null, null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$downloadSiblingFiles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository", f = "SkillRepository.kt", i = {0, 0}, l = {955}, m = "downloadSiblingFiles", n = {KnowledgeIndex.SKILL, "agg"}, s = {"L$0", "L$1"})
    static final class C15381 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15381(Continuation<? super C15381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkillRepository.this.downloadSiblingFiles(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$fetchBytesWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository", f = "SkillRepository.kt", i = {0, 0}, l = {1139}, m = "fetchBytesWithRetry", n = {"this", ImagesContract.URL}, s = {"L$0", "L$1"})
    static final class C15391 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15391(Continuation<? super C15391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkillRepository.this.fetchBytesWithRetry(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$fetchContentsWithRetry$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository", f = "SkillRepository.kt", i = {0, 0, 0, 0}, l = {1113}, m = "fetchContentsWithRetry", n = {"this", "apiURL", "outcome", "lastReason"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C15401 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15401(Continuation<? super C15401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SkillRepository.this.fetchContentsWithRetry(null, null, this);
        }
    }

    public SkillRepository(Context context) {
        Object objM13175constructorimpl;
        Object objM13175constructorimpl2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.baseHttpClient = new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).build();
        this.backgroundScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this._skills = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.skills = FlowKt.asStateFlow(this._skills);
        this.db = LazyKt.lazy(new Function0() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SkillRepository.db_delegate$lambda$0(this.f$0);
            }
        });
        this.skillsLock = new Object();
        this.reloadRequests = ChannelKt.Channel$default(-1, null, null, 6, null);
        this.forceReloadPending = new AtomicBoolean(false);
        try {
            Result.Companion companion = Result.INSTANCE;
            SkillRepository $this$_init__u24lambda_u241 = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(loadAll$default($this$_init__u24lambda_u241, false, 1, null)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            Log.e(TAG, "loadAll failed — continuing with " + this._skills.getValue().size() + " skill(s): " + it.getMessage(), it);
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            SkillRepository $this$_init__u24lambda_u243 = this;
            $this$_init__u24lambda_u243.installBundledSkills();
            objM13175constructorimpl2 = Result.m13175constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable it2 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl2);
        if (it2 != null) {
            Log.e(TAG, "installBundledSkills failed — continuing: " + it2.getMessage(), it2);
        }
        startReloadWorker();
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$Companion;", "", "<init>", "()V", "TAG", "", "DB_NAME", "DB_VERSION", "", "MAX_SKILLS_IN_PROMPT", "MAX_SKILL_DESC_LENGTH", "RECENT_WINDOW_MS", "", "RECENT_SLOTS", "NORMALIZE_THRESHOLD", "", "EXPORT_TTL_MS", "parseSkillMd", "Lcom/openminis/app/data/repository/SkillRepository$ParsedSkill;", "content", "parseSkillMd$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:45:0x0120  */
        /* JADX WARN: Code duplicated, block: B:46:0x0147  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final ParsedSkill parseSkillMd$app_githubDebug(String content) {
            String body;
            String resolved;
            Intrinsics.checkNotNullParameter(content, "content");
            String trimmed = StringsKt.trimStart((CharSequence) StringsKt.removePrefix(content, (CharSequence) "\ufeff")).toString();
            int i = 0;
            int i2 = 2;
            String resolved2 = null;
            if (!StringsKt.startsWith$default(trimmed, "---", false, 2, (Object) null)) {
                return null;
            }
            List<String> listLines = StringsKt.lines(trimmed);
            int frontmatterEndLine = -1;
            int size = listLines.size();
            for (int i3 = 1; i3 < size; i3++) {
                if (Intrinsics.areEqual(StringsKt.trim((CharSequence) listLines.get(i3)).toString(), "---")) {
                    frontmatterEndLine = i3;
                    break;
                }
            }
            if (frontmatterEndLine < 0) {
                return null;
            }
            String name = "";
            String description = "";
            String version = "1.0.0";
            int i4 = 1;
            while (i4 < frontmatterEndLine) {
                String line = listLines.get(i4);
                int colonIdx = StringsKt.indexOf$default((CharSequence) line, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                if (colonIdx >= 0) {
                    String strSubstring = line.substring(i, colonIdx);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String key = StringsKt.trim((CharSequence) strSubstring).toString().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(key, "toLowerCase(...)");
                    String strSubstring2 = line.substring(colonIdx + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    String rawValue = StringsKt.trim((CharSequence) strSubstring2).toString();
                    boolean isBlockScalar = StringsKt.startsWith$default(rawValue, "|", false, i2, (Object) resolved2) || StringsKt.startsWith$default(rawValue, ">", false, i2, (Object) resolved2);
                    if (isBlockScalar && i4 + 1 < frontmatterEndLine) {
                        boolean fold = StringsKt.startsWith$default(rawValue, ">", false, 2, (Object) resolved2);
                        List blockLines = new ArrayList();
                        int j = i4 + 1;
                        while (j < frontmatterEndLine) {
                            String next = listLines.get(j);
                            if (!(next.length() == 0) && !CharsKt.isWhitespace(next.charAt(0))) {
                                if (fold) {
                                    resolved = StringsKt.trim(CollectionsKt.joinToString$default(blockLines, StringUtils.LF, null, null, 0, null, null, 62, null), '\n');
                                } else {
                                    resolved = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(blockLines, StringUtils.SPACE, null, null, 0, null, null, 62, null)).toString();
                                }
                                i4 = j;
                            }
                            blockLines.add(StringsKt.trim((CharSequence) next).toString());
                            j++;
                            isBlockScalar = isBlockScalar;
                        }
                        if (fold) {
                            resolved = StringsKt.trim(CollectionsKt.joinToString$default(blockLines, StringUtils.LF, null, null, 0, null, null, 62, null), '\n');
                        } else {
                            resolved = StringsKt.trim((CharSequence) CollectionsKt.joinToString$default(blockLines, StringUtils.SPACE, null, null, 0, null, null, 62, null)).toString();
                        }
                        i4 = j;
                    } else {
                        resolved = rawValue;
                        i4++;
                    }
                    switch (key.hashCode()) {
                        case -1724546052:
                            if (key.equals("description")) {
                                description = resolved;
                                trimmed = trimmed;
                                i = 0;
                                i2 = 2;
                                resolved2 = null;
                            } else {
                                trimmed = trimmed;
                                i = 0;
                                i2 = 2;
                                resolved2 = null;
                            }
                            break;
                        case 3373707:
                            if (key.equals(HintConstants.AUTOFILL_HINT_NAME)) {
                                name = resolved;
                                trimmed = trimmed;
                                i = 0;
                                i2 = 2;
                                resolved2 = null;
                            } else {
                                trimmed = trimmed;
                                i = 0;
                                i2 = 2;
                                resolved2 = null;
                            }
                            break;
                        case 351608024:
                            if (key.equals("version")) {
                                version = resolved;
                                trimmed = trimmed;
                                i = 0;
                                i2 = 2;
                                resolved2 = null;
                            } else {
                                trimmed = trimmed;
                                i = 0;
                                i2 = 2;
                                resolved2 = null;
                            }
                            break;
                        default:
                            trimmed = trimmed;
                            i = 0;
                            i2 = 2;
                            resolved2 = null;
                            break;
                    }
                } else {
                    i4++;
                }
            }
            if (StringsKt.isBlank(name)) {
                return null;
            }
            int bodyStartLine = frontmatterEndLine + 1;
            if (bodyStartLine < listLines.size()) {
                body = StringsKt.trim(CollectionsKt.joinToString$default(listLines.subList(bodyStartLine, listLines.size()), StringUtils.LF, null, null, 0, null, null, 62, null), '\n');
            } else {
                body = "";
            }
            return new ParsedSkill(name, description, version, body);
        }
    }

    private final OkHttpClient getHttpClient() {
        return NetworkHttp.INSTANCE.client("default", this.baseHttpClient);
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$ImportSource;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "URL", "FILE", "BUNDLED", "SESSION", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ImportSource {
        URL(ImagesContract.URL),
        FILE("file"),
        BUNDLED("bundled"),
        SESSION("session");

        private final String value;
        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        ImportSource(String value) {
            this.value = value;
        }

        public final String getValue() {
            return this.value;
        }

        /* JADX INFO: compiled from: SkillRepository.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$ImportSource$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/data/repository/SkillRepository$ImportSource;", "value", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ImportSource from(String value) {
                ImportSource next;
                ImportSource it;
                Intrinsics.checkNotNullParameter(value, "value");
                Iterator<ImportSource> it2 = ImportSource.getEntries().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    it = next;
                } while (!Intrinsics.areEqual(it.getValue(), value));
                ImportSource importSource = next;
                return importSource == null ? ImportSource.FILE : importSource;
            }
        }

        public static EnumEntries<ImportSource> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0011HÆ\u0003Jy\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"¨\u00064"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$Skill;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "description", "version", "importSource", "Lcom/openminis/app/data/repository/SkillRepository$ImportSource;", "isEnabled", "", "installedAt", "", "updatedAt", ChatSearchUnits.BODY, "sourceURL", "useCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/openminis/app/data/repository/SkillRepository$ImportSource;ZJJLjava/lang/String;Ljava/lang/String;D)V", "getId", "()Ljava/lang/String;", "getName", "getDescription", "getVersion", "getImportSource", "()Lcom/openminis/app/data/repository/SkillRepository$ImportSource;", "()Z", "getInstalledAt", "()J", "getUpdatedAt", "getBody", "getSourceURL", "getUseCount", "()D", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Skill {
        public static final int $stable = 0;
        private final String body;
        private final String description;
        private final String id;
        private final ImportSource importSource;
        private final long installedAt;
        private final boolean isEnabled;
        private final String name;
        private final String sourceURL;
        private final long updatedAt;
        private final double useCount;
        private final String version;

        public static /* synthetic */ Skill copy$default(Skill skill, String str, String str2, String str3, String str4, ImportSource importSource, boolean z, long j, long j2, String str5, String str6, double d, int i, Object obj) {
            return skill.copy((i & 1) != 0 ? skill.id : str, (i & 2) != 0 ? skill.name : str2, (i & 4) != 0 ? skill.description : str3, (i & 8) != 0 ? skill.version : str4, (i & 16) != 0 ? skill.importSource : importSource, (i & 32) != 0 ? skill.isEnabled : z, (i & 64) != 0 ? skill.installedAt : j, (i & 128) != 0 ? skill.updatedAt : j2, (i & 256) != 0 ? skill.body : str5, (i & 512) != 0 ? skill.sourceURL : str6, (i & 1024) != 0 ? skill.useCount : d);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getSourceURL() {
            return this.sourceURL;
        }

        /* JADX INFO: renamed from: component11, reason: from getter */
        public final double getUseCount() {
            return this.useCount;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final ImportSource getImportSource() {
            return this.importSource;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsEnabled() {
            return this.isEnabled;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final long getInstalledAt() {
            return this.installedAt;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final Skill copy(String id, String name, String description, String version, ImportSource importSource, boolean isEnabled, long installedAt, long updatedAt, String body, String sourceURL, double useCount) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(importSource, "importSource");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Skill(id, name, description, version, importSource, isEnabled, installedAt, updatedAt, body, sourceURL, useCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Skill)) {
                return false;
            }
            Skill skill = (Skill) other;
            return Intrinsics.areEqual(this.id, skill.id) && Intrinsics.areEqual(this.name, skill.name) && Intrinsics.areEqual(this.description, skill.description) && Intrinsics.areEqual(this.version, skill.version) && this.importSource == skill.importSource && this.isEnabled == skill.isEnabled && this.installedAt == skill.installedAt && this.updatedAt == skill.updatedAt && Intrinsics.areEqual(this.body, skill.body) && Intrinsics.areEqual(this.sourceURL, skill.sourceURL) && Double.compare(this.useCount, skill.useCount) == 0;
        }

        public int hashCode() {
            return (((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + this.version.hashCode()) * 31) + this.importSource.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Long.hashCode(this.installedAt)) * 31) + Long.hashCode(this.updatedAt)) * 31) + this.body.hashCode()) * 31) + (this.sourceURL == null ? 0 : this.sourceURL.hashCode())) * 31) + Double.hashCode(this.useCount);
        }

        public String toString() {
            return "Skill(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", importSource=" + this.importSource + ", isEnabled=" + this.isEnabled + ", installedAt=" + this.installedAt + ", updatedAt=" + this.updatedAt + ", body=" + this.body + ", sourceURL=" + this.sourceURL + ", useCount=" + this.useCount + ")";
        }

        public Skill(String id, String name, String description, String version, ImportSource importSource, boolean isEnabled, long installedAt, long updatedAt, String body, String sourceURL, double useCount) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(importSource, "importSource");
            Intrinsics.checkNotNullParameter(body, "body");
            this.id = id;
            this.name = name;
            this.description = description;
            this.version = version;
            this.importSource = importSource;
            this.isEnabled = isEnabled;
            this.installedAt = installedAt;
            this.updatedAt = updatedAt;
            this.body = body;
            this.sourceURL = sourceURL;
            this.useCount = useCount;
        }

        public /* synthetic */ Skill(String str, String str2, String str3, String str4, ImportSource importSource, boolean z, long j, long j2, String str5, String str6, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? UUID.randomUUID().toString() : str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "1.0.0" : str4, (i & 16) != 0 ? ImportSource.FILE : importSource, (i & 32) != 0 ? true : z, (i & 64) != 0 ? System.currentTimeMillis() : j, (i & 128) != 0 ? System.currentTimeMillis() : j2, (i & 256) != 0 ? "" : str5, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? 0.0d : d);
        }

        public final String getId() {
            return this.id;
        }

        public final String getName() {
            return this.name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getVersion() {
            return this.version;
        }

        public final ImportSource getImportSource() {
            return this.importSource;
        }

        public final boolean isEnabled() {
            return this.isEnabled;
        }

        public final long getInstalledAt() {
            return this.installedAt;
        }

        public final long getUpdatedAt() {
            return this.updatedAt;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getSourceURL() {
            return this.sourceURL;
        }

        public final double getUseCount() {
            return this.useCount;
        }
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$UsageFrequency;", "", "<init>", "(Ljava/lang/String;I)V", "NEVER", "LOW", "REGULAR", "HIGH", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum UsageFrequency {
        NEVER,
        LOW,
        REGULAR,
        HIGH;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<UsageFrequency> getEntries() {
            return $ENTRIES;
        }
    }

    public final StateFlow<List<Skill>> getSkills() {
        return this.skills;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SQLiteDatabase getDb() {
        Object value = this.db.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SQLiteDatabase) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SQLiteDatabase db_delegate$lambda$0(SkillRepository this$0) {
        return new SkillDbHelper(this$0.context).getWritableDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File getSkillsDir() {
        return new File(this.context.getFilesDir(), "minis-global/skills");
    }

    public static /* synthetic */ Skill add$default(SkillRepository skillRepository, String str, String str2, String str3, String str4, ImportSource importSource, String str5, int i, Object obj) {
        if ((i & 8) != 0) {
            str4 = "1.0.0";
        }
        String str6 = str4;
        if ((i & 16) != 0) {
            importSource = ImportSource.FILE;
        }
        ImportSource importSource2 = importSource;
        if ((i & 32) != 0) {
            str5 = null;
        }
        return skillRepository.add(str, str2, str3, str6, importSource2, str5);
    }

    public final Skill add(String name, String description, String body, String version, ImportSource source, String sourceURL) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(source, "source");
        String id = slugify(name);
        if (StringsKt.isBlank(id)) {
            return null;
        }
        Iterable $this$any$iv = this._skills.getValue();
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Skill it = (Skill) element$iv;
                if (Intrinsics.areEqual(it.getId(), id)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return null;
        }
        Skill skill = new Skill(id, name, description, version, source, false, 0L, 0L, body, sourceURL, 0.0d, 1248, null);
        insertDb(skill);
        writeSkillMd(skill);
        synchronized (this.skillsLock) {
            MutableStateFlow mutableStateFlow = this._skills;
            List it2 = (List) this._skills.getValue();
            mutableStateFlow.setValue(CollectionsKt.plus((Collection<? extends Skill>) it2, skill));
            this.mutationSeq++;
        }
        Log.i(TAG, "Added skill: " + skill.getId());
        return skill;
    }

    public static /* synthetic */ boolean update$default(SkillRepository skillRepository, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        return skillRepository.update(str, str2, str3, str4);
    }

    public final boolean update(String id, String name, String description, String body) {
        Object next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<T> it = this._skills.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Skill) next).getId(), id));
        Skill current = (Skill) next;
        if (current == null) {
            return false;
        }
        Skill updated = Skill.copy$default(current, null, name == null ? current.getName() : name, description == null ? current.getDescription() : description, null, null, false, 0L, System.currentTimeMillis(), body == null ? current.getBody() : body, null, 0.0d, 1657, null);
        getDb().execSQL("UPDATE skills SET name=?, description=?, version=?, updated_at=? WHERE id=?", new Object[]{updated.getName(), updated.getDescription(), updated.getVersion(), Long.valueOf(updated.getUpdatedAt()), id});
        writeSkillMd(updated);
        synchronized (this.skillsLock) {
            int i = 0;
            MutableStateFlow mutableStateFlow = this._skills;
            Iterable list = (List) this._skills.getValue();
            Iterable $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Skill it2 = (Skill) item$iv$iv;
                int i2 = i;
                destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), id) ? updated : it2);
                i = i2;
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            this.mutationSeq++;
        }
        return true;
    }

    public final void delete(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        getDb().execSQL("DELETE FROM skills WHERE id=?", new String[]{id});
        getDb().execSQL("DELETE FROM session_skill_overrides WHERE skill_id=?", new String[]{id});
        File dir = new File(getSkillsDir(), id);
        FilesKt.deleteRecursively(dir);
        synchronized (this.skillsLock) {
            int i = 0;
            MutableStateFlow mutableStateFlow = this._skills;
            Iterable list = (List) this._skills.getValue();
            Iterable $this$filter$iv = list;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Skill it = (Skill) element$iv$iv;
                int i2 = i;
                if (!Intrinsics.areEqual(it.getId(), id)) {
                    destination$iv$iv.add(element$iv$iv);
                }
                i = i2;
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            this.mutationSeq++;
        }
        Log.i(TAG, "Deleted skill: " + id);
    }

    public final void setEnabled(String id, boolean enabled) {
        Intrinsics.checkNotNullParameter(id, "id");
        getDb().execSQL("UPDATE skills SET is_enabled=? WHERE id=?", new Object[]{Integer.valueOf(enabled ? 1 : 0), id});
        synchronized (this.skillsLock) {
            int i = 0;
            MutableStateFlow mutableStateFlow = this._skills;
            List<Skill> list = (List) this._skills.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Skill skill : list) {
                int i2 = i;
                arrayList.add(Intrinsics.areEqual(skill.getId(), id) ? Skill.copy$default(skill, null, null, null, null, null, enabled, 0L, 0L, null, null, 0.0d, 2015, null) : skill);
                i = i2;
            }
            mutableStateFlow.setValue(arrayList);
            this.mutationSeq++;
        }
    }

    public final boolean isEnabledForSession(String skillId, String sessionId) {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Cursor cursor = getDb().rawQuery("SELECT is_enabled FROM session_skill_overrides WHERE session_id=? AND skill_id=?", new String[]{sessionId, skillId});
        Intrinsics.checkNotNullExpressionValue(cursor, "rawQuery(...)");
        Object obj = null;
        Boolean override = cursor.moveToFirst() ? Boolean.valueOf(cursor.getInt(0) == 1) : null;
        cursor.close();
        if (override != null) {
            return override.booleanValue();
        }
        for (Object obj2 : this._skills.getValue()) {
            Skill it = (Skill) obj2;
            if (Intrinsics.areEqual(it.getId(), skillId)) {
                obj = obj2;
                break;
            }
        }
        Skill skill = (Skill) obj;
        if (skill != null) {
            return skill.isEnabled();
        }
        return false;
    }

    public final void setSessionOverride(String sessionId, String skillId, boolean enabled) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        getDb().execSQL("INSERT OR REPLACE INTO session_skill_overrides (session_id, skill_id, is_enabled) VALUES (?, ?, ?)", new Object[]{sessionId, skillId, Integer.valueOf(enabled ? 1 : 0)});
    }

    public final void clearSessionOverrides(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        getDb().execSQL("DELETE FROM session_skill_overrides WHERE session_id=?", new String[]{sessionId});
    }

    public final void renameSessionOverrides(String fromDraft, String toReal) {
        Intrinsics.checkNotNullParameter(fromDraft, "fromDraft");
        Intrinsics.checkNotNullParameter(toReal, "toReal");
        if (Intrinsics.areEqual(fromDraft, toReal)) {
            return;
        }
        getDb().execSQL("UPDATE OR REPLACE session_skill_overrides SET session_id=? WHERE session_id=?", new Object[]{toReal, fromDraft});
    }

    public final String skillPromptFragment(String sessionId) {
        List<Skill> selected;
        boolean hasMore;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Iterable $this$filter$iv = this._skills.getValue();
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (isEnabledForSession(((Skill) element$iv$iv).getId(), sessionId)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List enabled = (List) destination$iv$iv;
        if (enabled.isEmpty()) {
            return null;
        }
        int total = enabled.size();
        if (total <= 20) {
            List $this$sortedByDescending$iv = enabled;
            selected = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.data.repository.SkillRepository$skillPromptFragment$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SkillRepository.Skill it = (SkillRepository.Skill) t2;
                    SkillRepository.Skill it2 = (SkillRepository.Skill) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it.getUpdatedAt()), Long.valueOf(it2.getUpdatedAt()));
                }
            });
            hasMore = false;
        } else {
            final LinkedHashMap picked = new LinkedHashMap();
            List $this$filter$iv2 = enabled;
            Collection destination$iv$iv2 = new ArrayList();
            Iterator it = $this$filter$iv2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv2 = it.next();
                if (((Skill) element$iv$iv2).getImportSource() == ImportSource.BUNDLED) {
                    destination$iv$iv2.add(element$iv$iv2);
                }
            }
            Iterable $this$forEach$iv = (List) destination$iv$iv2;
            for (Object element$iv : $this$forEach$iv) {
                Skill it2 = (Skill) element$iv;
                picked.putIfAbsent(it2.getId(), it2);
            }
            final long cutoff = System.currentTimeMillis() - 604800000;
            int recentLimit = RangesKt.coerceAtLeast(Math.min(10, 20 - picked.size()), 0);
            Sequence $this$sortedByDescending$iv2 = SequencesKt.filter(CollectionsKt.asSequence(enabled), new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(SkillRepository.skillPromptFragment$lambda$19(cutoff, picked, (SkillRepository.Skill) obj));
                }
            });
            Sequence $this$forEach$iv2 = SequencesKt.take(SequencesKt.sortedWith($this$sortedByDescending$iv2, new Comparator() { // from class: com.openminis.app.data.repository.SkillRepository$skillPromptFragment$$inlined$sortedByDescending$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    SkillRepository.Skill it3 = (SkillRepository.Skill) t2;
                    SkillRepository.Skill it4 = (SkillRepository.Skill) t;
                    return ComparisonsKt.compareValues(Long.valueOf(it3.getUpdatedAt()), Long.valueOf(it4.getUpdatedAt()));
                }
            }), recentLimit);
            for (Object element$iv2 : $this$forEach$iv2) {
                Skill it3 = (Skill) element$iv2;
                picked.putIfAbsent(it3.getId(), it3);
            }
            if (picked.size() < 20) {
                int remaining = 20 - picked.size();
                Sequence $this$sortedByDescending$iv3 = SequencesKt.filter(CollectionsKt.asSequence(enabled), new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SkillRepository.skillPromptFragment$lambda$22(picked, (SkillRepository.Skill) obj));
                    }
                });
                Sequence $this$forEach$iv3 = SequencesKt.take(SequencesKt.sortedWith($this$sortedByDescending$iv3, new Comparator() { // from class: com.openminis.app.data.repository.SkillRepository$skillPromptFragment$$inlined$sortedByDescending$3
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        SkillRepository.Skill it4 = (SkillRepository.Skill) t2;
                        SkillRepository.Skill it5 = (SkillRepository.Skill) t;
                        return ComparisonsKt.compareValues(Double.valueOf(it4.getUseCount()), Double.valueOf(it5.getUseCount()));
                    }
                }), remaining);
                for (Object element$iv3 : $this$forEach$iv3) {
                    Skill it4 = (Skill) element$iv3;
                    picked.putIfAbsent(it4.getId(), it4);
                    remaining = remaining;
                }
            }
            Collection collectionValues = picked.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            selected = CollectionsKt.toList(collectionValues);
            hasMore = total > selected.size();
        }
        StringBuilder $this$skillPromptFragment_u24lambda_u2425 = new StringBuilder();
        $this$skillPromptFragment_u24lambda_u2425.append("<available_skills>\n");
        for (Skill skill : selected) {
            String desc = skill.getDescription();
            if (desc.length() > 200) {
                String strSubstring = desc.substring(0, 200);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                desc = strSubstring + ToolTextTail.ELLIPSIS;
            }
            $this$skillPromptFragment_u24lambda_u2425.append("  <skill>\n");
            $this$skillPromptFragment_u24lambda_u2425.append("    <name>").append(escapeXml(skill.getName())).append("</name>\n");
            $this$skillPromptFragment_u24lambda_u2425.append("    <description>").append(escapeXml(desc)).append("</description>\n");
            $this$skillPromptFragment_u24lambda_u2425.append("    <path>/var/minis/skills/").append(skill.getId()).append("/SKILL.md</path>\n");
            $this$skillPromptFragment_u24lambda_u2425.append("  </skill>\n");
        }
        $this$skillPromptFragment_u24lambda_u2425.append("</available_skills>");
        String xml = $this$skillPromptFragment_u24lambda_u2425.toString();
        StringBuilder $this$skillPromptFragment_u24lambda_u2429 = new StringBuilder();
        $this$skillPromptFragment_u24lambda_u2429.append("Skills:\n");
        $this$skillPromptFragment_u24lambda_u2429.append("Reusable instruction sets stored at /var/minis/skills/<name>/SKILL.md. Read the SKILL.md file to load full instructions before using a skill.\n\n");
        $this$skillPromptFragment_u24lambda_u2429.append(xml);
        if (hasMore) {
            Iterable $this$mapTo$iv = selected;
            Collection destination$iv = new HashSet(selected.size());
            for (Object item$iv : $this$mapTo$iv) {
                destination$iv.add(((Skill) item$iv).getId());
            }
            HashSet selectedIds = (HashSet) destination$iv;
            List $this$filter$iv3 = enabled;
            Collection destination$iv$iv3 = new ArrayList();
            for (Object element$iv$iv3 : $this$filter$iv3) {
                String xml2 = xml;
                if (!selectedIds.contains(((Skill) element$iv$iv3).getId())) {
                    destination$iv$iv3.add(element$iv$iv3);
                }
                xml = xml2;
            }
            List omitted = (List) destination$iv$iv3;
            int maxUndisclosed = RangesKt.coerceAtLeast(100 - selected.size(), 0);
            String names = CollectionsKt.joinToString$default(CollectionsKt.take(omitted, maxUndisclosed), ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SkillRepository.skillPromptFragment$lambda$29$lambda$28((SkillRepository.Skill) obj);
                }
            }, 30, null);
            $this$skillPromptFragment_u24lambda_u2429.append("\n\n");
            $this$skillPromptFragment_u24lambda_u2429.append(omitted.size()).append(" more skills not shown above: ").append(names);
            $this$skillPromptFragment_u24lambda_u2429.append(". List or search /var/minis/skills/ to find the rest.");
        }
        return $this$skillPromptFragment_u24lambda_u2429.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean skillPromptFragment$lambda$19(long $cutoff, LinkedHashMap $picked, Skill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUpdatedAt() > $cutoff && !$picked.containsKey(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean skillPromptFragment$lambda$22(LinkedHashMap $picked, Skill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !$picked.containsKey(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence skillPromptFragment$lambda$29$lambda$28(Skill it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public final void recordSkillUse(String skillId) {
        Object next;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Iterator<T> it = this._skills.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Skill) next).getId(), skillId));
        Skill current = (Skill) next;
        if (current == null) {
            return;
        }
        Skill bumped = Skill.copy$default(current, null, null, null, null, null, false, 0L, 0L, null, null, current.getUseCount() + 1.0d, 1023, null);
        getDb().execSQL("UPDATE skills SET use_count = use_count + 1 WHERE id=?", new Object[]{skillId});
        synchronized (this.skillsLock) {
            int i = 0;
            MutableStateFlow mutableStateFlow = this._skills;
            Iterable list = (List) this._skills.getValue();
            Iterable $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Skill it2 = (Skill) item$iv$iv;
                int i2 = i;
                destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), skillId) ? bumped : it2);
                i = i2;
            }
            List<Skill> listNormalizeUseCounts = (List) destination$iv$iv;
            if (bumped.getUseCount() > 1000.0d) {
                listNormalizeUseCounts = normalizeUseCounts(listNormalizeUseCounts);
            }
            mutableStateFlow.setValue(listNormalizeUseCounts);
            this.mutationSeq++;
        }
    }

    private final List<Skill> normalizeUseCounts(List<Skill> list) {
        Double dValueOf;
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            Skill it2 = (Skill) it.next();
            double useCount = it2.getUseCount();
            while (it.hasNext()) {
                Skill it3 = (Skill) it.next();
                useCount = Math.max(useCount, it3.getUseCount());
            }
            dValueOf = Double.valueOf(useCount);
        } else {
            dValueOf = null;
        }
        double maxCount = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
        if (maxCount <= 0.0d) {
            return list;
        }
        List<Skill> $this$map$iv = list;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            Skill it4 = (Skill) item$iv$iv;
            destination$iv$iv.add(Skill.copy$default(it4, null, null, null, null, null, false, 0L, 0L, null, null, (it4.getUseCount() / maxCount) * 100.0d, 1023, null));
        }
        List<Skill> scaled = (List) destination$iv$iv;
        getDb().beginTransaction();
        try {
            for (Skill s : scaled) {
                getDb().execSQL("UPDATE skills SET use_count=? WHERE id=?", new Object[]{Double.valueOf(s.getUseCount()), s.getId()});
            }
            getDb().setTransactionSuccessful();
            return scaled;
        } finally {
            getDb().endTransaction();
        }
    }

    public final UsageFrequency usageFrequency(String skillId) {
        Double dValueOf;
        Object next;
        Skill it;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Iterator<T> it2 = this._skills.getValue().iterator();
        do {
            dValueOf = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (Skill) next;
        } while (!Intrinsics.areEqual(it.getId(), skillId));
        Skill skill = (Skill) next;
        if (skill == null) {
            return UsageFrequency.NEVER;
        }
        if (skill.getUseCount() == 0.0d) {
            return UsageFrequency.NEVER;
        }
        Iterator<T> it3 = this._skills.getValue().iterator();
        if (it3.hasNext()) {
            Skill it4 = (Skill) it3.next();
            double useCount = it4.getUseCount();
            while (it3.hasNext()) {
                Skill it5 = (Skill) it3.next();
                useCount = Math.max(useCount, it5.getUseCount());
            }
            dValueOf = Double.valueOf(useCount);
        }
        double maxCount = dValueOf != null ? dValueOf.doubleValue() : 0.0d;
        if (maxCount <= 0.0d) {
            return UsageFrequency.NEVER;
        }
        double normalized = (skill.getUseCount() / maxCount) * 100.0d;
        if (normalized < 20.0d) {
            return UsageFrequency.LOW;
        }
        return normalized < 60.0d ? UsageFrequency.REGULAR : UsageFrequency.HIGH;
    }

    public final String skillIdFromPath(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        boolean z = false;
        if (!StringsKt.startsWith$default(path, "/var/minis/skills/", false, 2, (Object) null) || !StringsKt.endsWith$default(path, "/SKILL.md", false, 2, (Object) null)) {
            return null;
        }
        String rest = path.substring("/var/minis/skills/".length());
        Intrinsics.checkNotNullExpressionValue(rest, "substring(...)");
        int slash = StringsKt.indexOf$default((CharSequence) rest, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (slash <= 0) {
            return null;
        }
        String candidate = rest.substring(0, slash);
        Intrinsics.checkNotNullExpressionValue(candidate, "substring(...)");
        Iterable $this$any$iv = this._skills.getValue();
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                Skill it = (Skill) element$iv;
                if (Intrinsics.areEqual(it.getId(), candidate)) {
                    z = true;
                    break;
                }
            }
        }
        if (z) {
            return candidate;
        }
        return null;
    }

    public static /* synthetic */ Skill importFromContent$default(SkillRepository skillRepository, String str, ImportSource importSource, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            importSource = ImportSource.FILE;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return skillRepository.importFromContent(str, importSource, str2);
    }

    public final Skill importFromContent(String content, ImportSource source, String sourceURL) throws Throwable {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(source, "source");
        ParsedSkill parsed = INSTANCE.parseSkillMd$app_githubDebug(content);
        if (parsed == null) {
            return null;
        }
        String id = slugify(parsed.getName());
        if (!StringsKt.isBlank(id)) {
            Iterable<Skill> $this$any$iv = this._skills.getValue();
            boolean z = false;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                for (Skill it : $this$any$iv) {
                    if (Intrinsics.areEqual(it.getId(), id)) {
                        z = true;
                        break;
                    }
                }
            }
            if (z) {
                Iterable $this$first$iv = this._skills.getValue();
                for (Object element$iv : $this$first$iv) {
                    Skill it2 = (Skill) element$iv;
                    if (Intrinsics.areEqual(it2.getId(), id)) {
                        Skill current = (Skill) element$iv;
                        Skill replaced = Skill.copy$default(current, null, parsed.getName(), parsed.getDescription(), parsed.getVersion(), source, false, 0L, System.currentTimeMillis(), parsed.getBody(), sourceURL == null ? current.getSourceURL() : sourceURL, 0.0d, 1121, null);
                        getDb().execSQL("UPDATE skills SET name=?, description=?, version=?, import_source=?, source_url=?, updated_at=? WHERE id=?", new Object[]{replaced.getName(), replaced.getDescription(), replaced.getVersion(), replaced.getImportSource().getValue(), replaced.getSourceURL(), Long.valueOf(replaced.getUpdatedAt()), id});
                        writeSkillMd(replaced);
                        synchronized (this.skillsLock) {
                            try {
                                MutableStateFlow mutableStateFlow = this._skills;
                                Iterable list = (List) this._skills.getValue();
                                Iterable $this$map$iv = list;
                                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                for (Object item$iv$iv : $this$map$iv) {
                                    Skill it3 = (Skill) item$iv$iv;
                                    Skill current2 = current;
                                    try {
                                        destination$iv$iv.add(Intrinsics.areEqual(it3.getId(), id) ? replaced : it3);
                                        current = current2;
                                    } catch (Throwable th) {
                                        th = th;
                                        throw th;
                                    }
                                }
                                mutableStateFlow.setValue((List) destination$iv$iv);
                                this.mutationSeq++;
                                return replaced;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        return add(parsed.getName(), parsed.getDescription(), parsed.getBody(), parsed.getVersion(), source, sourceURL);
    }

    public final String skillMdPath(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return "/var/minis/skills/" + id + "/SKILL.md";
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0088 A[EDGE_INSN: B:104:0x0088->B:35:0x0088 BREAK  A[LOOP:0: B:8:0x001e->B:33:0x0080], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0080 A[LOOP:0: B:8:0x001e->B:33:0x0080, LOOP_END] */
    public final Skill importFromArchive(InputStream input) {
        boolean z;
        Object element$iv;
        Skill skill;
        String relativePath;
        Iterable $this$firstOrNull$iv;
        boolean z2;
        Intrinsics.checkNotNullParameter(input, "input");
        Object obj = null;
        try {
            List<ZipEntryData> zipEntries = readZipEntries(input);
            if (zipEntries.isEmpty()) {
                return null;
            }
            List<ZipEntryData> $this$firstOrNull$iv2 = zipEntries;
            Iterator it = $this$firstOrNull$iv2.iterator();
            while (true) {
                int i = 0;
                if (!it.hasNext()) {
                    z = true;
                    element$iv = null;
                    break;
                }
                element$iv = it.next();
                String name = ((ZipEntryData) element$iv).getName();
                if (Intrinsics.areEqual(name, "SKILL.md")) {
                    $this$firstOrNull$iv = $this$firstOrNull$iv2;
                    z = true;
                } else {
                    if (StringsKt.endsWith$default(name, "/SKILL.md", false, 2, obj)) {
                        String $this$count$iv = name;
                        int count$iv = 0;
                        while (i < $this$count$iv.length()) {
                            char element$iv2 = $this$count$iv.charAt(i);
                            Iterable $this$firstOrNull$iv3 = $this$firstOrNull$iv2;
                            char it2 = element$iv2 == '/' ? (char) 1 : (char) 0;
                            if (it2 != 0) {
                                count$iv++;
                            }
                            i++;
                            $this$firstOrNull$iv2 = $this$firstOrNull$iv3;
                        }
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        z = true;
                        if (count$iv == 1) {
                        }
                        if (z2) {
                            break;
                        }
                        $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                        obj = null;
                    } else {
                        $this$firstOrNull$iv = $this$firstOrNull$iv2;
                        z = true;
                    }
                    z2 = false;
                    if (z2) {
                        break;
                        break;
                    }
                    $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                    obj = null;
                }
                z2 = z;
                if (z2) {
                    break;
                    break;
                }
                $this$firstOrNull$iv2 = $this$firstOrNull$iv;
                obj = null;
            }
            ZipEntryData skillMdEntry = (ZipEntryData) element$iv;
            if (skillMdEntry == null) {
                return null;
            }
            try {
                String skillContent = new String(skillMdEntry.getData(), Charsets.UTF_8);
                if (StringsKt.isBlank(skillContent) || (skill = importFromContent$default(this, skillContent, ImportSource.FILE, null, 4, null)) == null) {
                    return null;
                }
                String prefix = Intrinsics.areEqual(skillMdEntry.getName(), "SKILL.md") ? "" : StringsKt.dropLast(skillMdEntry.getName(), 8);
                File skillDir = new File(getSkillsDir(), skill.getId());
                skillDir.mkdirs();
                for (ZipEntryData entry : zipEntries) {
                    if (entry.isDirectory()) {
                        z = true;
                    } else {
                        String relativePath2 = entry.getName();
                        if ((prefix.length() > 0 ? z : false) && StringsKt.startsWith$default(relativePath2, prefix, false, 2, (Object) null)) {
                            relativePath = StringsKt.drop(relativePath2, prefix.length());
                        } else {
                            relativePath = relativePath2;
                        }
                        if (Intrinsics.areEqual(relativePath, "SKILL.md") || StringsKt.startsWith$default(relativePath, ".", false, 2, (Object) null)) {
                            z = true;
                        } else if (relativePath.length() == 0) {
                            z = true;
                        } else if (StringsKt.contains$default((CharSequence) relativePath, (CharSequence) "..", false, 2, (Object) null)) {
                            z = true;
                        } else {
                            File destFile = new File(skillDir, relativePath);
                            File parentFile = destFile.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            try {
                                FilesKt.writeBytes(destFile, entry.getData());
                                Unit unit = Unit.INSTANCE;
                                z = true;
                            } catch (Exception e) {
                                Integer.valueOf(Log.w(TAG, "Failed to write " + relativePath + ": " + e.getMessage()));
                                z = true;
                            }
                        }
                    }
                }
                return skill;
            } catch (Exception e2) {
                return null;
            }
        } catch (Exception e3) {
            Log.w(TAG, "Failed to read zip archive: " + e3.getMessage());
            return null;
        }
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0007HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$ZipEntryData;", "", HintConstants.AUTOFILL_HINT_NAME, "", "isDirectory", "", "data", "", "<init>", "(Ljava/lang/String;Z[B)V", "getName", "()Ljava/lang/String;", "()Z", "getData", "()[B", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final /* data */ class ZipEntryData {
        private final byte[] data;
        private final boolean isDirectory;
        private final String name;

        public static /* synthetic */ ZipEntryData copy$default(ZipEntryData zipEntryData, String str, boolean z, byte[] bArr, int i, Object obj) {
            if ((i & 1) != 0) {
                str = zipEntryData.name;
            }
            if ((i & 2) != 0) {
                z = zipEntryData.isDirectory;
            }
            if ((i & 4) != 0) {
                bArr = zipEntryData.data;
            }
            return zipEntryData.copy(str, z, bArr);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsDirectory() {
            return this.isDirectory;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        public final ZipEntryData copy(String name, boolean isDirectory, byte[] data) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            return new ZipEntryData(name, isDirectory, data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ZipEntryData)) {
                return false;
            }
            ZipEntryData zipEntryData = (ZipEntryData) other;
            return Intrinsics.areEqual(this.name, zipEntryData.name) && this.isDirectory == zipEntryData.isDirectory && Intrinsics.areEqual(this.data, zipEntryData.data);
        }

        public int hashCode() {
            return (((this.name.hashCode() * 31) + Boolean.hashCode(this.isDirectory)) * 31) + Arrays.hashCode(this.data);
        }

        public String toString() {
            return "ZipEntryData(name=" + this.name + ", isDirectory=" + this.isDirectory + ", data=" + Arrays.toString(this.data) + ")";
        }

        public ZipEntryData(String name, boolean isDirectory, byte[] data) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(data, "data");
            this.name = name;
            this.isDirectory = isDirectory;
            this.data = data;
        }

        public final byte[] getData() {
            return this.data;
        }

        public final String getName() {
            return this.name;
        }

        public final boolean isDirectory() {
            return this.isDirectory;
        }
    }

    private final List<ZipEntryData> readZipEntries(InputStream input) {
        byte[] data;
        List out = new ArrayList();
        ZipInputStream zipInputStream = new ZipInputStream(input);
        try {
            ZipInputStream zis = zipInputStream;
            while (true) {
                ZipEntry entry = zis.getNextEntry();
                if (entry == null) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(zipInputStream, null);
                    return out;
                }
                String name = entry.getName();
                boolean isDir = entry.isDirectory();
                if (isDir) {
                    data = new byte[0];
                } else {
                    ByteArrayOutputStream buf = new ByteArrayOutputStream();
                    byte[] chunk = new byte[8192];
                    while (true) {
                        int n = zis.read(chunk);
                        if (n <= 0) {
                            break;
                        }
                        buf.write(chunk, 0, n);
                    }
                    data = buf.toByteArray();
                }
                Intrinsics.checkNotNull(name);
                Intrinsics.checkNotNull(data);
                out.add(new ZipEntryData(name, isDir, data));
                zis.closeEntry();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(zipInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$GitHubInfo;", "", "user", "", "repo", "branch", "dirPath", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUser", "()Ljava/lang/String;", "getRepo", "getBranch", "getDirPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GitHubInfo {
        public static final int $stable = 0;
        private final String branch;
        private final String dirPath;
        private final String repo;
        private final String user;

        public static /* synthetic */ GitHubInfo copy$default(GitHubInfo gitHubInfo, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = gitHubInfo.user;
            }
            if ((i & 2) != 0) {
                str2 = gitHubInfo.repo;
            }
            if ((i & 4) != 0) {
                str3 = gitHubInfo.branch;
            }
            if ((i & 8) != 0) {
                str4 = gitHubInfo.dirPath;
            }
            return gitHubInfo.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUser() {
            return this.user;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRepo() {
            return this.repo;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getBranch() {
            return this.branch;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDirPath() {
            return this.dirPath;
        }

        public final GitHubInfo copy(String user, String repo, String branch, String dirPath) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(repo, "repo");
            Intrinsics.checkNotNullParameter(branch, "branch");
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            return new GitHubInfo(user, repo, branch, dirPath);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GitHubInfo)) {
                return false;
            }
            GitHubInfo gitHubInfo = (GitHubInfo) other;
            return Intrinsics.areEqual(this.user, gitHubInfo.user) && Intrinsics.areEqual(this.repo, gitHubInfo.repo) && Intrinsics.areEqual(this.branch, gitHubInfo.branch) && Intrinsics.areEqual(this.dirPath, gitHubInfo.dirPath);
        }

        public int hashCode() {
            return (((((this.user.hashCode() * 31) + this.repo.hashCode()) * 31) + this.branch.hashCode()) * 31) + this.dirPath.hashCode();
        }

        public String toString() {
            return "GitHubInfo(user=" + this.user + ", repo=" + this.repo + ", branch=" + this.branch + ", dirPath=" + this.dirPath + ")";
        }

        public GitHubInfo(String user, String repo, String branch, String dirPath) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(repo, "repo");
            Intrinsics.checkNotNullParameter(branch, "branch");
            Intrinsics.checkNotNullParameter(dirPath, "dirPath");
            this.user = user;
            this.repo = repo;
            this.branch = branch;
            this.dirPath = dirPath;
        }

        public final String getUser() {
            return this.user;
        }

        public final String getRepo() {
            return this.repo;
        }

        public final String getBranch() {
            return this.branch;
        }

        public final String getDirPath() {
            return this.dirPath;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$importFromGitHub$2, reason: invalid class name */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/repository/SkillRepository$Skill;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository$importFromGitHub$2", f = "SkillRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Skill>, Object> {
        final /* synthetic */ String $urlString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$urlString = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkillRepository.this.new AnonymousClass2(this.$urlString, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Skill> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String content;
            Skill skill;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    String rawURL = SkillRepository.this.githubToRawURL(this.$urlString);
                    if (rawURL == null || (content = SkillRepository.this.httpGetString(rawURL)) == null || (skill = SkillRepository.this.importFromContent(content, ImportSource.URL, this.$urlString)) == null) {
                        return null;
                    }
                    GitHubInfo ghInfo = SkillRepository.this.parseGitHubURL(this.$urlString);
                    if (ghInfo == null) {
                        return skill;
                    }
                    File skillDir = new File(SkillRepository.this.getSkillsDir(), skill.getId());
                    BuildersKt__Builders_commonKt.launch$default(SkillRepository.this.backgroundScope, null, null, new AnonymousClass1(SkillRepository.this, ghInfo, skillDir, skill, null), 3, null);
                    return skill;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$importFromGitHub$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: SkillRepository.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository$importFromGitHub$2$1", f = "SkillRepository.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ GitHubInfo $ghInfo;
            final /* synthetic */ Skill $skill;
            final /* synthetic */ File $skillDir;
            int label;
            final /* synthetic */ SkillRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SkillRepository skillRepository, GitHubInfo gitHubInfo, File file, Skill skill, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = skillRepository;
                this.$ghInfo = gitHubInfo;
                this.$skillDir = file;
                this.$skill = skill;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$ghInfo, this.$skillDir, this.$skill, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object $result;
                Object $result2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        $result = obj;
                        this.label = 1;
                        Object objDownloadSiblingFiles = this.this$0.downloadSiblingFiles(this.$ghInfo, this.$skillDir, this.$skill, this);
                        if (objDownloadSiblingFiles == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = objDownloadSiblingFiles;
                        break;
                        break;
                    case 1:
                        $result2 = obj;
                        ResultKt.throwOnFailure($result2);
                        $result = $result2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                SiblingDownloadOutcome outcome = (SiblingDownloadOutcome) $result2;
                Skill bumped = Skill.copy$default(this.$skill, null, null, null, null, null, false, 0L, System.currentTimeMillis(), null, null, 0.0d, 1919, null);
                this.this$0.getDb().execSQL("UPDATE skills SET updated_at=? WHERE id=?", new Object[]{Boxing.boxLong(bumped.getUpdatedAt()), this.$skill.getId()});
                SkillRepository this_$iv = this.this$0;
                Skill skill = this.$skill;
                synchronized (this_$iv.skillsLock) {
                    try {
                        MutableStateFlow mutableStateFlow = this_$iv._skills;
                        Iterable list = (List) this_$iv._skills.getValue();
                        Iterable $this$map$iv = list;
                        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            Skill it = (Skill) item$iv$iv;
                            Object $result3 = $result;
                            try {
                                Object $result4 = it.getId();
                                Skill bumped2 = bumped;
                                if (Intrinsics.areEqual($result4, skill.getId())) {
                                    it = bumped2;
                                }
                                destination$iv$iv.add(it);
                                $result = $result3;
                                bumped = bumped2;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        }
                        mutableStateFlow.setValue((List) destination$iv$iv);
                        this_$iv.mutationSeq++;
                        if (!outcome.isComplete()) {
                            String id = this.$skill.getId();
                            String reason = outcome.getReason();
                            if (reason == null) {
                                reason = outcome.getFilesFailed() + " file(s) failed";
                            }
                            Log.w(SkillRepository.TAG, "importFromGitHub partial for " + id + ": " + reason);
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
    }

    public final Object importFromGitHub(String urlString, Continuation<? super Skill> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(urlString, null), continuation);
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$UpdateResult;", "", "<init>", "()V", "Success", "PartialSuccess", "Failure", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult$Failure;", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult$PartialSuccess;", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class UpdateResult {
        public static final int $stable = 0;

        public /* synthetic */ UpdateResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: SkillRepository.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$UpdateResult$Success;", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult;", KnowledgeIndex.SKILL, "Lcom/openminis/app/data/repository/SkillRepository$Skill;", "<init>", "(Lcom/openminis/app/data/repository/SkillRepository$Skill;)V", "getSkill", "()Lcom/openminis/app/data/repository/SkillRepository$Skill;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends UpdateResult {
            public static final int $stable = 0;
            private final Skill skill;

            public static /* synthetic */ Success copy$default(Success success, Skill skill, int i, Object obj) {
                if ((i & 1) != 0) {
                    skill = success.skill;
                }
                return success.copy(skill);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Skill getSkill() {
                return this.skill;
            }

            public final Success copy(Skill skill) {
                Intrinsics.checkNotNullParameter(skill, "skill");
                return new Success(skill);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.skill, ((Success) other).skill);
            }

            public int hashCode() {
                return this.skill.hashCode();
            }

            public String toString() {
                return "Success(skill=" + this.skill + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(Skill skill) {
                super(null);
                Intrinsics.checkNotNullParameter(skill, "skill");
                this.skill = skill;
            }

            public final Skill getSkill() {
                return this.skill;
            }
        }

        private UpdateResult() {
        }

        /* JADX INFO: compiled from: SkillRepository.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$UpdateResult$PartialSuccess;", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult;", KnowledgeIndex.SKILL, "Lcom/openminis/app/data/repository/SkillRepository$Skill;", HelperHandoff.KEY_REASON, "", "<init>", "(Lcom/openminis/app/data/repository/SkillRepository$Skill;Ljava/lang/String;)V", "getSkill", "()Lcom/openminis/app/data/repository/SkillRepository$Skill;", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class PartialSuccess extends UpdateResult {
            public static final int $stable = 0;
            private final String reason;
            private final Skill skill;

            public static /* synthetic */ PartialSuccess copy$default(PartialSuccess partialSuccess, Skill skill, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    skill = partialSuccess.skill;
                }
                if ((i & 2) != 0) {
                    str = partialSuccess.reason;
                }
                return partialSuccess.copy(skill, str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Skill getSkill() {
                return this.skill;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final PartialSuccess copy(Skill skill, String reason) {
                Intrinsics.checkNotNullParameter(skill, "skill");
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new PartialSuccess(skill, reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PartialSuccess)) {
                    return false;
                }
                PartialSuccess partialSuccess = (PartialSuccess) other;
                return Intrinsics.areEqual(this.skill, partialSuccess.skill) && Intrinsics.areEqual(this.reason, partialSuccess.reason);
            }

            public int hashCode() {
                return (this.skill.hashCode() * 31) + this.reason.hashCode();
            }

            public String toString() {
                return "PartialSuccess(skill=" + this.skill + ", reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PartialSuccess(Skill skill, String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(skill, "skill");
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.skill = skill;
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }

            public final Skill getSkill() {
                return this.skill;
            }
        }

        /* JADX INFO: compiled from: SkillRepository.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$UpdateResult$Failure;", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Failure extends UpdateResult {
            public static final int $stable = 0;
            private final String reason;

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failure.reason;
                }
                return failure.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getReason() {
                return this.reason;
            }

            public final Failure copy(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                return new Failure(reason);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.reason, ((Failure) other).reason);
            }

            public int hashCode() {
                return this.reason.hashCode();
            }

            public String toString() {
                return "Failure(reason=" + this.reason + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(String reason) {
                super(null);
                Intrinsics.checkNotNullParameter(reason, "reason");
                this.reason = reason;
            }

            public final String getReason() {
                return this.reason;
            }
        }
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$SiblingDownloadOutcome;", "", "filesWritten", "", "filesFailed", HelperHandoff.KEY_REASON, "", "<init>", "(IILjava/lang/String;)V", "getFilesWritten", "()I", "getFilesFailed", "getReason", "()Ljava/lang/String;", "isComplete", "", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SiblingDownloadOutcome {
        public static final int $stable = 0;
        private final int filesFailed;
        private final int filesWritten;
        private final String reason;

        public static /* synthetic */ SiblingDownloadOutcome copy$default(SiblingDownloadOutcome siblingDownloadOutcome, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = siblingDownloadOutcome.filesWritten;
            }
            if ((i3 & 2) != 0) {
                i2 = siblingDownloadOutcome.filesFailed;
            }
            if ((i3 & 4) != 0) {
                str = siblingDownloadOutcome.reason;
            }
            return siblingDownloadOutcome.copy(i, i2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getFilesWritten() {
            return this.filesWritten;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getFilesFailed() {
            return this.filesFailed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final SiblingDownloadOutcome copy(int filesWritten, int filesFailed, String reason) {
            return new SiblingDownloadOutcome(filesWritten, filesFailed, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SiblingDownloadOutcome)) {
                return false;
            }
            SiblingDownloadOutcome siblingDownloadOutcome = (SiblingDownloadOutcome) other;
            return this.filesWritten == siblingDownloadOutcome.filesWritten && this.filesFailed == siblingDownloadOutcome.filesFailed && Intrinsics.areEqual(this.reason, siblingDownloadOutcome.reason);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.filesWritten) * 31) + Integer.hashCode(this.filesFailed)) * 31) + (this.reason == null ? 0 : this.reason.hashCode());
        }

        public String toString() {
            return "SiblingDownloadOutcome(filesWritten=" + this.filesWritten + ", filesFailed=" + this.filesFailed + ", reason=" + this.reason + ")";
        }

        public SiblingDownloadOutcome(int filesWritten, int filesFailed, String reason) {
            this.filesWritten = filesWritten;
            this.filesFailed = filesFailed;
            this.reason = reason;
        }

        public final int getFilesWritten() {
            return this.filesWritten;
        }

        public final int getFilesFailed() {
            return this.filesFailed;
        }

        public final String getReason() {
            return this.reason;
        }

        public final boolean isComplete() {
            return this.filesFailed == 0 && this.reason == null;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$updateFromURL$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/repository/SkillRepository$UpdateResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository$updateFromURL$2", f = "SkillRepository.kt", i = {}, l = {730}, m = "invokeSuspend", n = {}, s = {})
    static final class C15422 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super UpdateResult>, Object> {
        final /* synthetic */ String $skillId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15422(String str, Continuation<? super C15422> continuation) {
            super(2, continuation);
            this.$skillId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SkillRepository.this.new C15422(this.$skillId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super UpdateResult> continuation) {
            return ((C15422) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004b  */
        /* JADX WARN: Code duplicated, block: B:18:0x0053  */
        /* JADX WARN: Code duplicated, block: B:20:0x005c  */
        /* JADX WARN: Code duplicated, block: B:22:0x0064  */
        /* JADX WARN: Code duplicated, block: B:28:0x0077  */
        /* JADX WARN: Code duplicated, block: B:30:0x007a  */
        /* JADX WARN: Code duplicated, block: B:32:0x0083  */
        /* JADX WARN: Code duplicated, block: B:34:0x008b  */
        /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
        /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:44:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
        /* JADX WARN: Code duplicated, block: B:48:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
        /* JADX WARN: Code duplicated, block: B:53:0x0122  */
        /* JADX WARN: Code duplicated, block: B:57:0x0143 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0144  */
        /* JADX WARN: Code duplicated, block: B:65:0x016b  */
        /* JADX WARN: Code duplicated, block: B:70:0x0182  */
        /* JADX WARN: Code duplicated, block: B:72:0x018a  */
        /* JADX WARN: Code duplicated, block: B:74:0x018d  */
        /* JADX WARN: Code duplicated, block: B:89:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:92:0x017d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:? A[LOOP:0: B:63:0x0165->B:93:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:97:0x014b A[SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object next;
            Skill existing;
            String urlString;
            String str;
            boolean z;
            String rawURL;
            String content;
            ParsedSkill parsed;
            boolean ok;
            GitHubInfo ghInfo;
            SiblingDownloadOutcome siblingOutcome;
            String str2;
            Iterator it;
            Object element$iv;
            Skill it2;
            Object objDownloadSiblingFiles;
            Skill it3;
            String str3;
            Skill fresh;
            Skill it4;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object obj = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Iterable iterable = (Iterable) SkillRepository.this._skills.getValue();
                    String str4 = this.$skillId;
                    Iterator it5 = iterable.iterator();
                    do {
                        if (it5.hasNext()) {
                            next = it5.next();
                            it3 = (Skill) next;
                        } else {
                            next = null;
                        }
                        existing = (Skill) next;
                        if (existing == null) {
                            return new UpdateResult.Failure("Skill not found");
                        }
                        if (existing.getImportSource() != ImportSource.URL) {
                            return new UpdateResult.Failure("Skill was not imported from a URL");
                        }
                        urlString = existing.getSourceURL();
                        str = urlString;
                        if (str != null || StringsKt.isBlank(str)) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            rawURL = SkillRepository.this.githubToRawURL(urlString);
                            if (rawURL == null) {
                                try {
                                    content = SkillRepository.this.httpGetString(rawURL);
                                    if (content == null) {
                                        return new UpdateResult.Failure("Download failed (HTTP error) for " + rawURL);
                                    }
                                    parsed = SkillRepository.INSTANCE.parseSkillMd$app_githubDebug(content);
                                    if (parsed == null) {
                                        return new UpdateResult.Failure("Downloaded SKILL.md is not valid (missing YAML frontmatter or 'name:' field)");
                                    }
                                    ok = SkillRepository.this.update(this.$skillId, parsed.getName(), parsed.getDescription(), parsed.getBody());
                                    if (!ok) {
                                        return new UpdateResult.Failure("Failed to write updated skill");
                                    }
                                    ghInfo = SkillRepository.this.parseGitHubURL(urlString);
                                    siblingOutcome = null;
                                    if (ghInfo != null) {
                                        File skillDir = new File(SkillRepository.this.getSkillsDir(), this.$skillId);
                                        Iterable $this$first$iv = (Iterable) SkillRepository.this._skills.getValue();
                                        str2 = this.$skillId;
                                        it = $this$first$iv.iterator();
                                        do {
                                            if (it.hasNext()) {
                                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                            }
                                            element$iv = it.next();
                                            it2 = (Skill) element$iv;
                                        } while (!Intrinsics.areEqual(it2.getId(), str2));
                                        Skill current = (Skill) element$iv;
                                        this.label = 1;
                                        objDownloadSiblingFiles = SkillRepository.this.downloadSiblingFiles(ghInfo, skillDir, current, this);
                                        if (objDownloadSiblingFiles == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        $result = objDownloadSiblingFiles;
                                        siblingOutcome = (SiblingDownloadOutcome) $result;
                                    }
                                    Iterable iterable2 = (Iterable) SkillRepository.this._skills.getValue();
                                    str3 = this.$skillId;
                                    for (Object obj2 : iterable2) {
                                        it4 = (Skill) obj2;
                                        if (Intrinsics.areEqual(it4.getId(), str3)) {
                                            obj = obj2;
                                            fresh = (Skill) obj;
                                            if (fresh == null) {
                                                return new UpdateResult.Failure("Skill disappeared during update");
                                            }
                                            if (siblingOutcome != null || siblingOutcome.isComplete()) {
                                                return new UpdateResult.Success(fresh);
                                            }
                                            String reason = siblingOutcome.getReason();
                                            if (reason == null) {
                                                reason = siblingOutcome.getFilesFailed() + " sibling file(s) failed to download";
                                            }
                                            return new UpdateResult.PartialSuccess(fresh, reason);
                                        }
                                    }
                                    fresh = (Skill) obj;
                                    if (fresh == null) {
                                        return new UpdateResult.Failure("Skill disappeared during update");
                                    }
                                    if (siblingOutcome != null) {
                                    }
                                    return new UpdateResult.Success(fresh);
                                } catch (Exception e) {
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "unknown";
                                    }
                                    return new UpdateResult.Failure("Network error: " + message);
                                }
                            }
                            return new UpdateResult.Failure("Could not build a raw download URL from " + urlString);
                        }
                        return new UpdateResult.Failure("No source URL on file. Re-import this skill from Omega Skills to enable updates.");
                    } while (!Intrinsics.areEqual(it3.getId(), str4));
                    existing = (Skill) next;
                    if (existing == null) {
                        return new UpdateResult.Failure("Skill not found");
                    }
                    if (existing.getImportSource() != ImportSource.URL) {
                        return new UpdateResult.Failure("Skill was not imported from a URL");
                    }
                    urlString = existing.getSourceURL();
                    str = urlString;
                    if (str != null) {
                        z = true;
                    } else {
                        z = true;
                    }
                    if (z) {
                        rawURL = SkillRepository.this.githubToRawURL(urlString);
                        if (rawURL == null) {
                            content = SkillRepository.this.httpGetString(rawURL);
                            if (content == null) {
                                return new UpdateResult.Failure("Download failed (HTTP error) for " + rawURL);
                            }
                            parsed = SkillRepository.INSTANCE.parseSkillMd$app_githubDebug(content);
                            if (parsed == null) {
                                return new UpdateResult.Failure("Downloaded SKILL.md is not valid (missing YAML frontmatter or 'name:' field)");
                            }
                            ok = SkillRepository.this.update(this.$skillId, parsed.getName(), parsed.getDescription(), parsed.getBody());
                            if (!ok) {
                                return new UpdateResult.Failure("Failed to write updated skill");
                            }
                            ghInfo = SkillRepository.this.parseGitHubURL(urlString);
                            siblingOutcome = null;
                            if (ghInfo != null) {
                                File skillDir2 = new File(SkillRepository.this.getSkillsDir(), this.$skillId);
                                Iterable $this$first$iv2 = (Iterable) SkillRepository.this._skills.getValue();
                                str2 = this.$skillId;
                                it = $this$first$iv2.iterator();
                                do {
                                    if (it.hasNext()) {
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                    element$iv = it.next();
                                    it2 = (Skill) element$iv;
                                } while (!Intrinsics.areEqual(it2.getId(), str2));
                                Skill current2 = (Skill) element$iv;
                                this.label = 1;
                                objDownloadSiblingFiles = SkillRepository.this.downloadSiblingFiles(ghInfo, skillDir2, current2, this);
                                if (objDownloadSiblingFiles == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                $result = objDownloadSiblingFiles;
                                siblingOutcome = (SiblingDownloadOutcome) $result;
                            }
                            Iterable iterable3 = (Iterable) SkillRepository.this._skills.getValue();
                            str3 = this.$skillId;
                            while (r0.hasNext()) {
                                it4 = (Skill) obj2;
                                if (Intrinsics.areEqual(it4.getId(), str3)) {
                                    obj = obj2;
                                    fresh = (Skill) obj;
                                    if (fresh == null) {
                                        return new UpdateResult.Failure("Skill disappeared during update");
                                    }
                                    if (siblingOutcome != null) {
                                    }
                                    return new UpdateResult.Success(fresh);
                                }
                            }
                            fresh = (Skill) obj;
                            if (fresh == null) {
                                return new UpdateResult.Failure("Skill disappeared during update");
                            }
                            if (siblingOutcome != null) {
                            }
                            return new UpdateResult.Success(fresh);
                        }
                        return new UpdateResult.Failure("Could not build a raw download URL from " + urlString);
                    }
                    return new UpdateResult.Failure("No source URL on file. Re-import this skill from Omega Skills to enable updates.");
                case 1:
                    ResultKt.throwOnFailure($result);
                    siblingOutcome = (SiblingDownloadOutcome) $result;
                    Iterable iterable4 = (Iterable) SkillRepository.this._skills.getValue();
                    str3 = this.$skillId;
                    while (r0.hasNext()) {
                        it4 = (Skill) obj2;
                        if (Intrinsics.areEqual(it4.getId(), str3)) {
                            obj = obj2;
                            fresh = (Skill) obj;
                            if (fresh == null) {
                                return new UpdateResult.Failure("Skill disappeared during update");
                            }
                            if (siblingOutcome != null) {
                                break;
                            }
                            return new UpdateResult.Success(fresh);
                        }
                    }
                    fresh = (Skill) obj;
                    if (fresh == null) {
                        return new UpdateResult.Failure("Skill disappeared during update");
                    }
                    if (siblingOutcome != null) {
                        break;
                    }
                    return new UpdateResult.Success(fresh);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object updateFromURL(String skillId, Continuation<? super UpdateResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15422(skillId, null), continuation);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x01fe */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File exportSkillToZip(String skillId) {
        SkillRepository skillRepository;
        Object next;
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        String name;
        Skill it;
        SkillRepository skillRepository2 = this;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Iterator<T> it2 = skillRepository2._skills.getValue().iterator();
        do {
            skillRepository = null;
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            it = (Skill) next;
        } while (!Intrinsics.areEqual(it.getId(), skillId));
        Skill skill = (Skill) next;
        File dir = new File(getSkillsDir(), skillId);
        if (!dir.isDirectory()) {
            Log.w(TAG, "exportSkillToZip: no directory for " + skillId);
            return null;
        }
        List<String> listListSkillFiles = listSkillFiles(skillId);
        if (listListSkillFiles.isEmpty()) {
            Log.w(TAG, "exportSkillToZip: " + skillId + " has no files to export");
            return null;
        }
        sweepStaleExports();
        File exportDir = new File(new File(skillRepository2.context.getCacheDir(), "share"), "skill-export-" + UUID.randomUUID());
        if (!exportDir.mkdirs() && !exportDir.isDirectory()) {
            Log.w(TAG, "exportSkillToZip: could not create " + exportDir);
            return null;
        }
        String string = StringsKt.trim((CharSequence) StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default((skill == null || (name = skill.getName()) == null) ? skillId : name, IOUtils.DIR_SEPARATOR_UNIX, Soundex.SILENT_MARKER, false, 4, (Object) null), AbstractJsonLexerKt.COLON, Soundex.SILENT_MARKER, false, 4, (Object) null), '\\', Soundex.SILENT_MARKER, false, 4, (Object) null)).toString();
        if (string.length() == 0) {
            string = KnowledgeIndex.SKILL;
        }
        String safeName = string;
        File zipFile = new File(exportDir, safeName + ".zip");
        try {
            OutputStream fileOutputStream = new FileOutputStream(zipFile);
            if (fileOutputStream instanceof BufferedOutputStream) {
                try {
                    bufferedOutputStream = (BufferedOutputStream) fileOutputStream;
                } catch (Exception e) {
                    e = e;
                    skillRepository2 = null;
                    Log.w(TAG, "exportSkillToZip failed for " + skillId + ": " + e.getMessage());
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        Result.m13175constructorimpl(Boolean.valueOf(zipFile.delete()));
                    } catch (Throwable th3) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th3));
                    }
                    return skillRepository2;
                }
            } else {
                bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 8192);
            }
            try {
                ZipOutputStream zipOutputStream = new ZipOutputStream(bufferedOutputStream);
                try {
                    ZipOutputStream zos = zipOutputStream;
                    Iterator<String> it3 = listListSkillFiles.iterator();
                    while (it3.hasNext()) {
                        try {
                            String rel = it3.next();
                            File src = new File(dir, rel);
                            if (src.isFile()) {
                                Iterator<String> it4 = it3;
                                zos.putNextEntry(new ZipEntry(StringsKt.replace$default(rel, File.separatorChar, IOUtils.DIR_SEPARATOR_UNIX, false, 4, (Object) null)));
                                InputStream fileInputStream = new FileInputStream(src);
                                if (fileInputStream instanceof BufferedInputStream) {
                                    try {
                                        bufferedInputStream = (BufferedInputStream) fileInputStream;
                                    } catch (Throwable th4) {
                                        skillRepository2 = null;
                                        th = th4;
                                        try {
                                            throw th;
                                        } catch (Throwable th5) {
                                            CloseableKt.closeFinally(zipOutputStream, th);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    bufferedInputStream = new BufferedInputStream(fileInputStream, 8192);
                                }
                                BufferedInputStream bufferedInputStream2 = bufferedInputStream;
                                try {
                                    BufferedInputStream it5 = bufferedInputStream2;
                                    Skill skill2 = skill;
                                    File dir2 = dir;
                                    try {
                                        ByteStreamsKt.copyTo$default(it5, zos, 0, 2, null);
                                        CloseableKt.closeFinally(bufferedInputStream2, null);
                                        zos.closeEntry();
                                        skill = skill2;
                                        dir = dir2;
                                        it3 = it4;
                                        skillRepository = null;
                                    } catch (Throwable th6) {
                                        th2 = th6;
                                        try {
                                            throw th2;
                                        } catch (Throwable th7) {
                                            CloseableKt.closeFinally(bufferedInputStream2, th2);
                                            throw th7;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th2 = th8;
                                }
                            } else {
                                skillRepository = null;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            skillRepository2 = null;
                        }
                    }
                    try {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(zipOutputStream, null);
                        try {
                            if (zipFile.isFile() && zipFile.length() > 0) {
                                Log.i(TAG, "exportSkillToZip: " + skillId + " -> " + zipFile.getName() + " (" + zipFile.length() + " bytes, " + listListSkillFiles.size() + " files)");
                                return zipFile;
                            }
                            Log.w(TAG, "exportSkillToZip: produced an empty zip for " + skillId);
                            zipFile.delete();
                            return null;
                        } catch (Exception e2) {
                            e = e2;
                            skillRepository2 = null;
                            Log.w(TAG, "exportSkillToZip failed for " + skillId + ": " + e.getMessage());
                            Result.Companion companion3 = Result.INSTANCE;
                            Result.m13175constructorimpl(Boolean.valueOf(zipFile.delete()));
                            return skillRepository2;
                        }
                    } catch (Throwable th10) {
                        skillRepository2 = null;
                        th = th10;
                        throw th;
                    }
                } catch (Throwable th11) {
                    skillRepository2 = skillRepository;
                    th = th11;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            skillRepository2 = null;
        }
    }

    private final void sweepStaleExports() {
        Object objM13175constructorimpl;
        File root = new File(this.context.getCacheDir(), "share");
        long now = System.currentTimeMillis();
        File[] entries = root.listFiles();
        if (entries == null) {
            return;
        }
        for (File entry : entries) {
            if (entry.isDirectory()) {
                String name = entry.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.startsWith$default(name, "skill-export-", false, 2, (Object) null) && now - entry.lastModified() >= 86400000) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SkillRepository skillRepository = this;
                        Intrinsics.checkNotNull(entry);
                        objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(FilesKt.deleteRecursively(entry)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13178exceptionOrNullimpl(objM13175constructorimpl) != null) {
                        Log.w(TAG, "sweepStaleExports: could not delete " + entry.getName());
                    }
                }
            }
        }
    }

    public final List<String> listSkillFiles(String skillId) {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        File dir = new File(getSkillsDir(), skillId);
        if (!dir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        final int rootLen = dir.getAbsolutePath().length() + 1;
        List files = SequencesKt.toList(SequencesKt.map(SequencesKt.filter(FilesKt.walkTopDown(dir), new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SkillRepository.listSkillFiles$lambda$52((File) obj));
            }
        }), new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRepository.listSkillFiles$lambda$53(rootLen, (File) obj);
            }
        }));
        return CollectionsKt.sortedWith(files, ComparisonsKt.compareBy(new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRepository.listSkillFiles$lambda$54((String) obj);
            }
        }, new Function1() { // from class: com.openminis.app.data.repository.SkillRepository$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillRepository.listSkillFiles$lambda$55((String) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean listSkillFiles$lambda$52(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isFile()) {
            return false;
        }
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return !StringsKt.startsWith$default(name, ".", false, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String listSkillFiles$lambda$53(int $rootLen, File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String absolutePath = it.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        String strSubstring = absolutePath.substring($rootLen);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable listSkillFiles$lambda$54(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.equals(it, "SKILL.md", true) ? 0 : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable listSkillFiles$lambda$55(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    public final String skillFileHostPath(String skillId, String relativePath) {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        String absolutePath = new File(new File(getSkillsDir(), skillId), relativePath).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return absolutePath;
    }

    public final Skill rescanFromDisk(String skillId) {
        Object next;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Iterator<T> it = this._skills.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Skill) next).getId(), skillId));
        Skill current = (Skill) next;
        if (current == null) {
            return null;
        }
        File file = new File(new File(getSkillsDir(), skillId), "SKILL.md");
        if (!file.exists()) {
            if (current.getImportSource() != ImportSource.BUNDLED) {
                delete(skillId);
                Log.i(TAG, "Rescan found no SKILL.md — removed orphan skill: " + skillId);
            }
            return null;
        }
        ParsedSkill parsed = INSTANCE.parseSkillMd$app_githubDebug(FilesKt.readText$default(file, null, 1, null));
        if (parsed == null) {
            return null;
        }
        Skill refreshed = Skill.copy$default(current, null, parsed.getName(), parsed.getDescription(), parsed.getVersion(), null, false, 0L, System.currentTimeMillis(), parsed.getBody(), null, 0.0d, 1649, null);
        getDb().execSQL("UPDATE skills SET name=?, description=?, version=?, updated_at=? WHERE id=?", new Object[]{refreshed.getName(), refreshed.getDescription(), refreshed.getVersion(), Long.valueOf(refreshed.getUpdatedAt()), skillId});
        synchronized (this.skillsLock) {
            MutableStateFlow mutableStateFlow = this._skills;
            Iterable list = (List) this._skills.getValue();
            Iterable $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Skill it2 = (Skill) item$iv$iv;
                destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), skillId) ? refreshed : it2);
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            this.mutationSeq++;
        }
        return refreshed;
    }

    public final boolean renameSkill(String skillId, String newName) {
        Object next;
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(newName, "newName");
        Iterator<T> it = this._skills.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Skill) next).getId(), skillId));
        Skill current = (Skill) next;
        if (current == null) {
            return false;
        }
        String trimmed = StringsKt.trim((CharSequence) newName).toString();
        if (StringsKt.isBlank(trimmed)) {
            return false;
        }
        File file = new File(new File(getSkillsDir(), skillId), "SKILL.md");
        if (file.exists()) {
            String original = FilesKt.readText$default(file, null, 1, null);
            String updated = new Regex("(?m)^name:\\s*.*$").replaceFirst(original, "name: " + trimmed);
            if (!Intrinsics.areEqual(updated, original)) {
                FilesKt.writeText$default(file, updated, null, 2, null);
            }
        }
        Skill refreshed = Skill.copy$default(current, null, trimmed, null, null, null, false, 0L, System.currentTimeMillis(), null, null, 0.0d, 1917, null);
        getDb().execSQL("UPDATE skills SET name=?, updated_at=? WHERE id=?", new Object[]{refreshed.getName(), Long.valueOf(refreshed.getUpdatedAt()), skillId});
        synchronized (this.skillsLock) {
            MutableStateFlow mutableStateFlow = this._skills;
            Iterable list = (List) this._skills.getValue();
            Iterable $this$map$iv = list;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                Skill it2 = (Skill) item$iv$iv;
                Iterable $this$mapTo$iv$iv2 = $this$mapTo$iv$iv;
                destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), skillId) ? refreshed : it2);
                $this$mapTo$iv$iv = $this$mapTo$iv$iv2;
            }
            mutableStateFlow.setValue((List) destination$iv$iv);
            this.mutationSeq++;
        }
        return true;
    }

    public final String readSkillFile(String skillId, String relativePath) {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (StringsKt.contains$default((CharSequence) relativePath, (CharSequence) "..", false, 2, (Object) null)) {
            return null;
        }
        File file = new File(new File(getSkillsDir(), skillId), relativePath);
        if (!file.isFile()) {
            return null;
        }
        try {
            return FilesKt.readText$default(file, null, 1, null);
        } catch (Exception e) {
            return null;
        }
    }

    public final boolean writeSkillFile(String skillId, String relativePath, String content) {
        Intrinsics.checkNotNullParameter(skillId, "skillId");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(content, "content");
        if (StringsKt.contains$default((CharSequence) relativePath, (CharSequence) "..", false, 2, (Object) null)) {
            return false;
        }
        File file = new File(new File(getSkillsDir(), skillId), relativePath);
        File parentFile = file.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            FilesKt.writeText$default(file, content, null, 2, null);
            if (StringsKt.equals(relativePath, "SKILL.md", true)) {
                rescanFromDisk(skillId);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object downloadSiblingFiles(GitHubInfo ghInfo, File file, Skill skill, Continuation<? super SiblingDownloadOutcome> continuation) {
        C15381 c15381;
        AggregateOutcome agg;
        Skill skill2;
        if (continuation instanceof C15381) {
            c15381 = (C15381) continuation;
            if ((c15381.label & Integer.MIN_VALUE) != 0) {
                c15381.label -= Integer.MIN_VALUE;
            } else {
                c15381 = new C15381(continuation);
            }
        } else {
            c15381 = new C15381(continuation);
        }
        Object $result = c15381.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15381.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                Log.i(TAG, "[siblings] start skill=" + skill.getId() + " dir=" + ghInfo.getDirPath() + " repo=" + ghInfo.getUser() + "/" + ghInfo.getRepo() + "@" + ghInfo.getBranch());
                AggregateOutcome agg2 = new AggregateOutcome();
                String user = ghInfo.getUser();
                String repo = ghInfo.getRepo();
                String branch = ghInfo.getBranch();
                String dirPath = ghInfo.getDirPath();
                c15381.L$0 = skill;
                c15381.L$1 = agg2;
                c15381.label = 1;
                if (downloadGitHubDirectory(user, repo, branch, dirPath, file, "", skill, 0, agg2, c15381) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                agg = agg2;
                skill2 = skill;
                break;
                break;
            case 1:
                agg = (AggregateOutcome) c15381.L$1;
                skill2 = (Skill) c15381.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String finalReason = agg.getFirstReason();
        Log.i(TAG, "[siblings] done skill=" + skill2.getId() + " written=" + agg.getFilesWritten() + " failed=" + agg.getFilesFailed() + " reason=" + (finalReason == null ? "(none)" : finalReason));
        return new SiblingDownloadOutcome(agg.getFilesWritten(), agg.getFilesFailed(), finalReason);
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eJ\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000eR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$AggregateOutcome;", "", "<init>", "()V", "filesWritten", "", "getFilesWritten", "()I", "setFilesWritten", "(I)V", "filesFailed", "getFilesFailed", "setFilesFailed", "firstReason", "", "getFirstReason", "()Ljava/lang/String;", "setFirstReason", "(Ljava/lang/String;)V", "recordFailure", "", HelperHandoff.KEY_REASON, "recordReason", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class AggregateOutcome {
        private int filesFailed;
        private int filesWritten;
        private String firstReason;

        public final int getFilesWritten() {
            return this.filesWritten;
        }

        public final void setFilesWritten(int i) {
            this.filesWritten = i;
        }

        public final int getFilesFailed() {
            return this.filesFailed;
        }

        public final void setFilesFailed(int i) {
            this.filesFailed = i;
        }

        public final String getFirstReason() {
            return this.firstReason;
        }

        public final void setFirstReason(String str) {
            this.firstReason = str;
        }

        public final void recordFailure(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.filesFailed++;
            if (this.firstReason == null) {
                this.firstReason = reason;
            }
        }

        public final void recordReason(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            if (this.firstReason == null) {
                this.firstReason = reason;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x0591  */
    /* JADX WARN: Code duplicated, block: B:30:0x0240  */
    /* JADX WARN: Code duplicated, block: B:32:0x0246  */
    /* JADX WARN: Code duplicated, block: B:33:0x025f  */
    /* JADX WARN: Code duplicated, block: B:35:0x027c  */
    /* JADX WARN: Code duplicated, block: B:36:0x027f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0283  */
    /* JADX WARN: Code duplicated, block: B:40:0x0295  */
    /* JADX WARN: Code duplicated, block: B:41:0x0298  */
    /* JADX WARN: Code duplicated, block: B:43:0x029c  */
    /* JADX WARN: Code duplicated, block: B:44:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:47:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:49:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x0336 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0337  */
    /* JADX WARN: Code duplicated, block: B:58:0x0361  */
    /* JADX WARN: Code duplicated, block: B:60:0x0373  */
    /* JADX WARN: Code duplicated, block: B:62:0x037c  */
    /* JADX WARN: Code duplicated, block: B:63:0x037e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0382  */
    /* JADX WARN: Code duplicated, block: B:69:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:74:0x0404  */
    /* JADX WARN: Code duplicated, block: B:76:0x0435 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:77:0x0436  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x044a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0491  */
    /* JADX WARN: Code duplicated, block: B:83:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:86:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:87:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:90:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:94:0x04f3 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:98:0x0537  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x056c -> B:101:0x0579). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0436 -> B:78:0x0446). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object downloadGitHubDirectory(java.lang.String r37, java.lang.String r38, java.lang.String r39, java.lang.String r40, java.io.File r41, java.lang.String r42, com.openminis.app.data.repository.SkillRepository.Skill r43, int r44, com.openminis.app.data.repository.SkillRepository.AggregateOutcome r45, kotlin.coroutines.Continuation<? super kotlin.Unit> r46) {
        /*
            Method dump skipped, instruction units count: 1562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.SkillRepository.downloadGitHubDirectory(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.io.File, java.lang.String, com.openminis.app.data.repository.SkillRepository$Skill, int, com.openminis.app.data.repository.SkillRepository$AggregateOutcome, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:100:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:102:0x0200  */
    /* JADX WARN: Code duplicated, block: B:117:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Code duplicated, block: B:26:0x00af A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #4 {all -> 0x00d2, blocks: (B:24:0x00a9, B:26:0x00af, B:36:0x00c6), top: B:117:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c6 A[Catch: all -> 0x00d2, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x00d2, blocks: (B:24:0x00a9, B:26:0x00af, B:36:0x00c6), top: B:117:0x00a9 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code duplicated, block: B:95:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:98:0x01f5 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v52, types: [T, java.lang.String] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x0200 -> B:103:0x0204). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchContentsWithRetry(java.lang.String r22, com.openminis.app.data.repository.SkillRepository.AggregateOutcome r23, kotlin.coroutines.Continuation<? super java.lang.String> r24) {
        /*
            Method dump skipped, instruction units count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.SkillRepository.fetchContentsWithRetry(java.lang.String, com.openminis.app.data.repository.SkillRepository$AggregateOutcome, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:108:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0093 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #7 {all -> 0x00a5, blocks: (B:24:0x008d, B:26:0x0093), top: B:110:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad A[Catch: all -> 0x014d, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x014d, blocks: (B:22:0x0082, B:35:0x00ad), top: B:118:0x0082 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bf A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #1 {all -> 0x00d3, blocks: (B:38:0x00b7, B:40:0x00bf, B:56:0x00e0), top: B:98:0x00b7 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:62:0x010c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:90:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:98:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x01c5 -> B:93:0x01c9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object fetchBytesWithRetry(java.lang.String r20, kotlin.coroutines.Continuation<? super byte[]> r21) {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.SkillRepository.fetchBytesWithRetry(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GitHubInfo parseGitHubURL(String urlString) {
        String normalized = normalizeURL(urlString);
        try {
            Uri uri = Uri.parse(normalized);
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            Iterable pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            Iterable $this$filter$iv = pathSegments;
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                String it2 = (String) element$iv$iv;
                Intrinsics.checkNotNull(it2);
                if (it2.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List parts = (List) destination$iv$iv;
            if (Intrinsics.areEqual(host, "raw.githubusercontent.com")) {
                if (parts.size() < 3) {
                    return null;
                }
                String user = (String) parts.get(0);
                String repo = (String) parts.get(1);
                String branch = (String) parts.get(2);
                List dirParts = CollectionsKt.toMutableList((Collection) CollectionsKt.drop(parts, 3));
                if (!dirParts.isEmpty() && StringsKt.equals((String) CollectionsKt.last(dirParts), "SKILL.md", true)) {
                    dirParts.remove(dirParts.size() - 1);
                }
                Intrinsics.checkNotNull(user);
                Intrinsics.checkNotNull(repo);
                Intrinsics.checkNotNull(branch);
                return new GitHubInfo(user, repo, branch, CollectionsKt.joinToString$default(dirParts, "/", null, null, 0, null, null, 62, null));
            }
            if (!Intrinsics.areEqual(host, "github.com") || parts.size() < 4) {
                return null;
            }
            String user2 = (String) parts.get(0);
            String repo2 = (String) parts.get(1);
            String branch2 = (String) parts.get(3);
            List dirParts2 = CollectionsKt.toMutableList((Collection) CollectionsKt.drop(parts, 4));
            if (!dirParts2.isEmpty() && StringsKt.equals((String) CollectionsKt.last(dirParts2), "SKILL.md", true)) {
                dirParts2.remove(dirParts2.size() - 1);
            }
            Intrinsics.checkNotNull(user2);
            Intrinsics.checkNotNull(repo2);
            Intrinsics.checkNotNull(branch2);
            return new GitHubInfo(user2, repo2, branch2, CollectionsKt.joinToString$default(dirParts2, "/", null, null, 0, null, null, 62, null));
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String githubToRawURL(String urlString) {
        String normalized = normalizeURL(urlString);
        try {
            Uri uri = Uri.parse(normalized);
            String host = uri.getHost();
            if (host == null) {
                return null;
            }
            Iterable pathSegments = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            Iterable $this$filter$iv = pathSegments;
            Collection destination$iv$iv = new ArrayList();
            Iterator it = $this$filter$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object element$iv$iv = it.next();
                String it2 = (String) element$iv$iv;
                Intrinsics.checkNotNull(it2);
                if (it2.length() > 0) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List parts = (List) destination$iv$iv;
            if (Intrinsics.areEqual(host, "raw.githubusercontent.com")) {
                String str = (String) CollectionsKt.lastOrNull(parts);
                if (str != null && StringsKt.equals(str, "SKILL.md", true)) {
                    return normalized;
                }
                String base = StringsKt.trimEnd(normalized, IOUtils.DIR_SEPARATOR_UNIX);
                return base + "/SKILL.md";
            }
            if (!Intrinsics.areEqual(host, "github.com") || parts.size() < 4) {
                return null;
            }
            String user = (String) parts.get(0);
            String repo = (String) parts.get(1);
            String branch = (String) parts.get(3);
            List pathParts = CollectionsKt.toMutableList((Collection) CollectionsKt.drop(parts, 4));
            String path = CollectionsKt.joinToString$default(pathParts, "/", null, null, 0, null, null, 62, null);
            if (!StringsKt.endsWith(path, "SKILL.md", true)) {
                path = path.length() == 0 ? "SKILL.md" : path + "/SKILL.md";
            }
            return "https://raw.githubusercontent.com/" + user + "/" + repo + "/" + branch + "/" + path;
        } catch (Exception e) {
            return null;
        }
    }

    private final String normalizeURL(String urlString) {
        String trimmed = StringsKt.trim((CharSequence) urlString).toString();
        if (StringsKt.startsWith$default(trimmed, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(trimmed, "https://", false, 2, (Object) null)) {
            return trimmed;
        }
        return "https://" + trimmed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String httpGetString(String url) {
        ResponseBody responseBodyBody;
        try {
            Request req = new Request.Builder().url(url).get().build();
            Response responseExecute = getHttpClient().newCall(req).execute();
            try {
                Response resp = responseExecute;
                String strString = (resp.isSuccessful() && (responseBodyBody = resp.body()) != null) ? responseBodyBody.string() : null;
                CloseableKt.closeFinally(responseExecute, null);
                return strString;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "httpGetString failed " + url + ": " + e.getMessage());
            return null;
        }
    }

    private final byte[] httpGetBytes(String url) {
        ResponseBody responseBodyBody;
        try {
            Request req = new Request.Builder().url(url).get().build();
            Response responseExecute = getHttpClient().newCall(req).execute();
            try {
                Response resp = responseExecute;
                byte[] bArrBytes = (resp.isSuccessful() && (responseBodyBody = resp.body()) != null) ? responseBodyBody.bytes() : null;
                CloseableKt.closeFinally(responseExecute, null);
                return bArrBytes;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(responseExecute, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.w(TAG, "httpGetBytes failed " + url + ": " + e.getMessage());
            return null;
        }
    }

    private final void installBundledSkills() {
        Object next;
        ParsedSkill parsed;
        Iterator<T> it = this._skills.getValue().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Skill) next).getId(), "skill-creator"));
        Skill existing = (Skill) next;
        if ((existing == null || existing.getVersion().compareTo("2.0.0") < 0) && (parsed = INSTANCE.parseSkillMd$app_githubDebug(SkillRepositoryKt.SKILL_CREATOR_CONTENT)) != null) {
            if (existing == null) {
                add$default(this, parsed.getName(), parsed.getDescription(), parsed.getBody(), null, ImportSource.BUNDLED, null, 40, null);
                Log.i(TAG, "Installed bundled skill: skill-creator (v2.0.0)");
                return;
            }
            Skill updated = Skill.copy$default(existing, null, null, parsed.getDescription(), "2.0.0", null, false, 0L, System.currentTimeMillis(), parsed.getBody(), null, 0.0d, 1651, null);
            getDb().execSQL("UPDATE skills SET description=?, version=?, updated_at=? WHERE id=?", new Object[]{updated.getDescription(), "2.0.0", Long.valueOf(updated.getUpdatedAt()), "skill-creator"});
            writeSkillMd(updated);
            synchronized (this.skillsLock) {
                int i = 0;
                MutableStateFlow mutableStateFlow = this._skills;
                Iterable list = (List) this._skills.getValue();
                Iterable $this$map$iv = list;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                for (Object item$iv$iv : $this$map$iv) {
                    Skill it2 = (Skill) item$iv$iv;
                    int i2 = i;
                    destination$iv$iv.add(Intrinsics.areEqual(it2.getId(), "skill-creator") ? updated : it2);
                    i = i2;
                }
                mutableStateFlow.setValue((List) destination$iv$iv);
                this.mutationSeq++;
            }
            Log.i(TAG, "Upgraded bundled skill: skill-creator → v2.0.0");
        }
    }

    public final void reloadFromDisk() {
        requestReload("reloadFromDisk", true);
    }

    public static /* synthetic */ void requestReload$default(SkillRepository skillRepository, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        skillRepository.requestReload(str, z);
    }

    public final void requestReload(String reason, boolean force) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (force) {
            this.forceReloadPending.set(true);
        }
        this.reloadRequests.mo14678trySendJP2dKIU(reason);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.repository.SkillRepository$startReloadWorker$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.repository.SkillRepository$startReloadWorker$1", f = "SkillRepository.kt", i = {0}, l = {1313}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C15411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C15411(Continuation<? super C15411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15411 c15411 = SkillRepository.this.new C15411(continuation);
            c15411.L$0 = obj;
            return c15411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15411) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0052 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:11:0x0053  */
        /* JADX WARN: Code duplicated, block: B:14:0x0060  */
        /* JADX WARN: Code duplicated, block: B:17:0x0083 A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:15:0x0074, B:17:0x0083, B:20:0x008a, B:26:0x00ec, B:22:0x0092, B:25:0x00a4), top: B:36:0x0074 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x0092 A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:15:0x0074, B:17:0x0083, B:20:0x008a, B:26:0x00ec, B:22:0x0092, B:25:0x00a4), top: B:36:0x0074 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:32:0x0104  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0053 -> B:12:0x0058). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 318
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.repository.SkillRepository.C15411.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void startReloadWorker() {
        BuildersKt__Builders_commonKt.launch$default(this.backgroundScope, null, null, new C15411(null), 3, null);
    }

    private final void mutateSkills(Function1<? super List<Skill>, ? extends List<Skill>> transform) {
        synchronized (this.skillsLock) {
            try {
                this._skills.setValue(transform.invoke(this._skills.getValue()));
                this.mutationSeq++;
                InlineMarker.finallyStart(1);
            } finally {
                InlineMarker.finallyStart(1);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadAllCommitted() {
        for (int i = 0; i < 3; i++) {
            if (loadAll(true)) {
                return;
            }
        }
        loadAll(false);
    }

    static /* synthetic */ boolean loadAll$default(SkillRepository skillRepository, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return skillRepository.loadAll(z);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:138:0x035d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0360  */
    /* JADX WARN: Code duplicated, block: B:145:0x0386  */
    /* JADX WARN: Code duplicated, block: B:147:0x038a A[Catch: all -> 0x03b6, TryCatch #11 {all -> 0x03b6, blocks: (B:136:0x0343, B:140:0x0362, B:142:0x0379, B:144:0x037f, B:147:0x038a, B:149:0x0391, B:129:0x0300), top: B:245:0x0343 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x038f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0226  */
    private final boolean loadAll(boolean requireSeq) {
        long j;
        Throwable th;
        int count$iv;
        Throwable th2;
        Object obj;
        Object objM13175constructorimpl;
        int missingCustom;
        boolean pruneAllowed;
        int i;
        String id;
        String body;
        int sourceUrlIdx;
        int useCountIdx;
        String description;
        String name;
        String version;
        boolean nameStale;
        boolean z;
        boolean descStale;
        String description2;
        Object objM13175constructorimpl2;
        String description3;
        String name2;
        String version2;
        boolean z2;
        String string;
        double d;
        synchronized (this.skillsLock) {
            j = this.mutationSeq;
        }
        long seqAtStart = j;
        List dbSkills = new ArrayList();
        boolean storageReady = getSkillsDir().isDirectory();
        Set<String> setSkillIdsOnDisk = SkillDiskSignature.INSTANCE.skillIdsOnDisk(getSkillsDir());
        List customIds = new ArrayList();
        Cursor cursorRawQuery = getDb().rawQuery("SELECT id, import_source FROM skills", null);
        try {
            Cursor c = cursorRawQuery;
            while (c.moveToNext()) {
                try {
                    ImportSource.Companion companion = ImportSource.INSTANCE;
                    String string2 = c.getString(1);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    if (companion.from(string2) != ImportSource.BUNDLED) {
                        String string3 = c.getString(0);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        customIds.add(string3);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th4;
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorRawQuery, null);
            List $this$count$iv = customIds;
            if (($this$count$iv instanceof Collection) && $this$count$iv.isEmpty()) {
                count$iv = 0;
            } else {
                count$iv = 0;
                for (Object element$iv : $this$count$iv) {
                    String it = (String) element$iv;
                    if (!setSkillIdsOnDisk.contains(it) && (count$iv = count$iv + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
            }
            int missingCustom2 = count$iv;
            boolean pruneAllowed2 = storageReady && !SkillDiskSignature.INSTANCE.breakerTripped(customIds.size(), missingCustom2);
            if (missingCustom2 > 0 && !pruneAllowed2) {
                if (storageReady) {
                    Log.e(TAG, "Circuit breaker tripped (" + missingCustom2 + " / " + customIds.size() + " missing). Keeping all orphan rows to prevent mass data wipe.");
                } else {
                    Log.w(TAG, "skillsDir unready, skipping orphan pruning for " + missingCustom2 + " skill(s)");
                }
            }
            Cursor cursorRawQuery2 = getDb().rawQuery("SELECT * FROM skills ORDER BY installed_at DESC", null);
            try {
                Cursor cursor = cursorRawQuery2;
                int i2 = 0;
                while (cursor.moveToNext()) {
                    try {
                        String id2 = cursor.getString(cursor.getColumnIndexOrThrow("id"));
                        ImportSource.Companion companion2 = ImportSource.INSTANCE;
                        String string4 = cursor.getString(cursor.getColumnIndexOrThrow("import_source"));
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        ImportSource importSource = companion2.from(string4);
                        try {
                            try {
                                if (importSource != ImportSource.BUNDLED) {
                                    id = id2;
                                    try {
                                        if (!setSkillIdsOnDisk.contains(id) && pruneAllowed2) {
                                            storageReady = storageReady;
                                            customIds = customIds;
                                            try {
                                                getDb().execSQL("DELETE FROM skills WHERE id=?", new String[]{id});
                                                getDb().execSQL("DELETE FROM session_skill_overrides WHERE skill_id=?", new String[]{id});
                                                Log.i(TAG, "Pruned orphan skill row (no SKILL.md on disk): " + id);
                                                storageReady = storageReady;
                                                customIds = customIds;
                                            } catch (Throwable th5) {
                                                t = th5;
                                                seqAtStart = seqAtStart;
                                                missingCustom = missingCustom2;
                                                pruneAllowed = pruneAllowed2;
                                                i = i2;
                                                try {
                                                    Log.e(TAG, "skipping unreadable skill row: " + t.getMessage(), t);
                                                    storageReady = storageReady;
                                                    customIds = customIds;
                                                    missingCustom2 = missingCustom;
                                                    pruneAllowed2 = pruneAllowed;
                                                    i2 = i;
                                                    seqAtStart = seqAtStart;
                                                } catch (Throwable th6) {
                                                    th2 = th6;
                                                    try {
                                                        throw th2;
                                                    } catch (Throwable th7) {
                                                        CloseableKt.closeFinally(cursorRawQuery2, th2);
                                                        throw th7;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        t = th8;
                                        storageReady = storageReady;
                                        customIds = customIds;
                                        seqAtStart = seqAtStart;
                                        missingCustom = missingCustom2;
                                        pruneAllowed = pruneAllowed2;
                                        i = i2;
                                    }
                                } else {
                                    id = id2;
                                }
                                if (descStale || nameStale) {
                                    missingCustom = missingCustom2;
                                    try {
                                        pruneAllowed = pruneAllowed2;
                                        try {
                                            description2 = description;
                                            File skillMd = new File(getSkillsDir(), id + "/SKILL.md");
                                            if (skillMd.exists()) {
                                                Companion companion3 = INSTANCE;
                                                try {
                                                    Result.Companion companion4 = Result.INSTANCE;
                                                    SkillRepository skillRepository = this;
                                                    i = i2;
                                                    try {
                                                        objM13175constructorimpl2 = Result.m13175constructorimpl(FilesKt.readText$default(skillMd, null, 1, null));
                                                    } catch (Throwable th9) {
                                                        th = th9;
                                                        Result.Companion companion5 = Result.INSTANCE;
                                                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                    }
                                                } catch (Throwable th10) {
                                                    th = th10;
                                                    i = i2;
                                                }
                                                try {
                                                    if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                                                        objM13175constructorimpl2 = null;
                                                    }
                                                    String str = (String) objM13175constructorimpl2;
                                                    if (str == null) {
                                                        str = "";
                                                    }
                                                    ParsedSkill reparsed = companion3.parseSkillMd$app_githubDebug(str);
                                                    if (reparsed != null) {
                                                        boolean changed = false;
                                                        if (descStale) {
                                                            try {
                                                                if (StringsKt.isBlank(reparsed.getDescription())) {
                                                                    description3 = description2;
                                                                } else {
                                                                    description3 = reparsed.getDescription();
                                                                    changed = true;
                                                                }
                                                            } catch (Throwable th11) {
                                                                t = th11;
                                                                seqAtStart = seqAtStart;
                                                                Log.e(TAG, "skipping unreadable skill row: " + t.getMessage(), t);
                                                                storageReady = storageReady;
                                                                customIds = customIds;
                                                                missingCustom2 = missingCustom;
                                                                pruneAllowed2 = pruneAllowed;
                                                                i2 = i;
                                                                seqAtStart = seqAtStart;
                                                            }
                                                        } else {
                                                            description3 = description2;
                                                        }
                                                        if (!nameStale || StringsKt.isBlank(reparsed.getName())) {
                                                            name2 = name;
                                                        } else {
                                                            name2 = reparsed.getName();
                                                            changed = true;
                                                        }
                                                        Intrinsics.checkNotNull(version);
                                                        if (StringsKt.isBlank(version)) {
                                                            changed = true;
                                                            version2 = reparsed.getVersion();
                                                        }
                                                        if (changed) {
                                                            version2 = version;
                                                            seqAtStart = seqAtStart;
                                                            getDb().execSQL("UPDATE skills SET name=?, description=?, version=?, updated_at=? WHERE id=?", new Object[]{name2, description3, version2, Long.valueOf(System.currentTimeMillis()), id});
                                                            Log.i(TAG, "Self-healed skill name/description for " + id);
                                                        } else {
                                                            version2 = version;
                                                            seqAtStart = seqAtStart;
                                                        }
                                                        Intrinsics.checkNotNull(name2);
                                                        Intrinsics.checkNotNull(description3);
                                                        Intrinsics.checkNotNull(version2);
                                                        if (cursor.getInt(cursor.getColumnIndexOrThrow("is_enabled")) == 1) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        long j2 = cursor.getLong(cursor.getColumnIndexOrThrow("installed_at"));
                                                        long j3 = cursor.getLong(cursor.getColumnIndexOrThrow("updated_at"));
                                                        if (sourceUrlIdx >= 0 || cursor.isNull(sourceUrlIdx)) {
                                                            string = null;
                                                        } else {
                                                            string = cursor.getString(sourceUrlIdx);
                                                        }
                                                        if (useCountIdx >= 0) {
                                                            d = cursor.getDouble(useCountIdx);
                                                        } else {
                                                            d = 0.0d;
                                                        }
                                                        dbSkills.add(new Skill(id, name2, description3, version2, importSource, z2, j2, j3, body, string, d));
                                                        storageReady = storageReady;
                                                        customIds = customIds;
                                                        missingCustom2 = missingCustom;
                                                        pruneAllowed2 = pruneAllowed;
                                                        i2 = i;
                                                        seqAtStart = seqAtStart;
                                                    }
                                                } catch (Throwable th12) {
                                                    t = th12;
                                                    seqAtStart = seqAtStart;
                                                }
                                            } else {
                                                i = i2;
                                            }
                                        } catch (Throwable th13) {
                                            t = th13;
                                            seqAtStart = seqAtStart;
                                            i = i2;
                                        }
                                    } catch (Throwable th14) {
                                        t = th14;
                                        seqAtStart = seqAtStart;
                                        pruneAllowed = pruneAllowed2;
                                        i = i2;
                                    }
                                } else {
                                    missingCustom = missingCustom2;
                                    pruneAllowed = pruneAllowed2;
                                    description2 = description;
                                    i = i2;
                                }
                                Intrinsics.checkNotNull(name2);
                                Intrinsics.checkNotNull(description3);
                                Intrinsics.checkNotNull(version2);
                                if (cursor.getInt(cursor.getColumnIndexOrThrow("is_enabled")) == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                long j4 = cursor.getLong(cursor.getColumnIndexOrThrow("installed_at"));
                                long j5 = cursor.getLong(cursor.getColumnIndexOrThrow("updated_at"));
                                if (sourceUrlIdx >= 0) {
                                    string = null;
                                } else {
                                    string = null;
                                }
                                if (useCountIdx >= 0) {
                                    d = cursor.getDouble(useCountIdx);
                                } else {
                                    d = 0.0d;
                                }
                                dbSkills.add(new Skill(id, name2, description3, version2, importSource, z2, j4, j5, body, string, d));
                                storageReady = storageReady;
                                customIds = customIds;
                                missingCustom2 = missingCustom;
                                pruneAllowed2 = pruneAllowed;
                                i2 = i;
                                seqAtStart = seqAtStart;
                            } catch (Throwable th15) {
                                t = th15;
                                Log.e(TAG, "skipping unreadable skill row: " + t.getMessage(), t);
                                storageReady = storageReady;
                                customIds = customIds;
                                missingCustom2 = missingCustom;
                                pruneAllowed2 = pruneAllowed;
                                i2 = i;
                                seqAtStart = seqAtStart;
                            }
                            Intrinsics.checkNotNull(id);
                            body = readSkillMdBody(id);
                            sourceUrlIdx = cursor.getColumnIndex("source_url");
                            useCountIdx = cursor.getColumnIndex("use_count");
                            description = cursor.getString(cursor.getColumnIndexOrThrow("description"));
                            name = cursor.getString(cursor.getColumnIndexOrThrow(HintConstants.AUTOFILL_HINT_NAME));
                            version = cursor.getString(cursor.getColumnIndexOrThrow("version"));
                            Intrinsics.checkNotNull(name);
                            nameStale = StringsKt.isBlank(name);
                            if (Intrinsics.areEqual(description, ">") || Intrinsics.areEqual(description, "|")) {
                                z = true;
                            } else {
                                Intrinsics.checkNotNull(description);
                                if (StringsKt.isBlank(description)) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                            }
                            descStale = z;
                            name2 = name;
                            version2 = version;
                            description3 = description2;
                        } catch (Throwable th16) {
                            t = th16;
                            seqAtStart = seqAtStart;
                            missingCustom = missingCustom2;
                            pruneAllowed = pruneAllowed2;
                            i = i2;
                        }
                    } catch (Throwable th17) {
                        t = th17;
                        seqAtStart = seqAtStart;
                        storageReady = storageReady;
                        customIds = customIds;
                        missingCustom = missingCustom2;
                        pruneAllowed = pruneAllowed2;
                        i = i2;
                    }
                }
                long seqAtStart2 = seqAtStart;
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorRawQuery2, null);
                List $this$mapTo$iv = dbSkills;
                Collection destination$iv = new HashSet(dbSkills.size());
                for (Object item$iv : $this$mapTo$iv) {
                    Skill it2 = (Skill) item$iv;
                    destination$iv.add(it2.getId());
                }
                HashSet known = (HashSet) destination$iv;
                for (String dirName : setSkillIdsOnDisk) {
                    File dir = new File(getSkillsDir(), dirName);
                    File skillMd2 = new File(dir, "SKILL.md");
                    if (!known.contains(dirName)) {
                        try {
                            Result.Companion companion6 = Result.INSTANCE;
                            SkillRepository skillRepository2 = this;
                            obj = null;
                            try {
                                objM13175constructorimpl = Result.m13175constructorimpl(INSTANCE.parseSkillMd$app_githubDebug(FilesKt.readText$default(skillMd2, null, 1, null)));
                            } catch (Throwable th18) {
                                th = th18;
                                Result.Companion companion7 = Result.INSTANCE;
                                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                            }
                        } catch (Throwable th19) {
                            th = th19;
                            obj = null;
                        }
                        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                            objM13175constructorimpl = obj;
                        }
                        ParsedSkill parsed = (ParsedSkill) objM13175constructorimpl;
                        if (parsed != null) {
                            String name3 = dir.getName();
                            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                            Skill skill = new Skill(name3, parsed.getName(), parsed.getDescription(), null, ImportSource.SESSION, false, 0L, 0L, parsed.getBody(), null, 0.0d, 1768, null);
                            insertDb(skill);
                            dbSkills.add(skill);
                            Log.i(TAG, "Auto-discovered skill: " + dir.getName());
                        }
                    }
                }
                synchronized (this.skillsLock) {
                    if (requireSeq) {
                        if (this.mutationSeq != seqAtStart2) {
                            return false;
                        }
                    }
                    this._skills.setValue(dbSkills);
                    Unit unit3 = Unit.INSTANCE;
                    return true;
                }
            } catch (Throwable th20) {
                th2 = th20;
            }
        } catch (Throwable th21) {
            th = th21;
        }
    }

    private final void insertDb(Skill skill) {
        getDb().execSQL("INSERT OR REPLACE INTO skills (id, name, description, version, import_source, source_url, is_enabled, installed_at, updated_at)\n               VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)", new Object[]{skill.getId(), skill.getName(), skill.getDescription(), skill.getVersion(), skill.getImportSource().getValue(), skill.getSourceURL(), Integer.valueOf(skill.isEnabled() ? 1 : 0), Long.valueOf(skill.getInstalledAt()), Long.valueOf(skill.getUpdatedAt())});
    }

    private final void writeSkillMd(Skill skill) {
        File dir = new File(getSkillsDir(), skill.getId());
        dir.mkdirs();
        StringBuilder $this$writeSkillMd_u24lambda_u2483 = new StringBuilder();
        $this$writeSkillMd_u24lambda_u2483.append("---").append('\n');
        $this$writeSkillMd_u24lambda_u2483.append("name: " + skill.getName()).append('\n');
        $this$writeSkillMd_u24lambda_u2483.append("description: " + skill.getDescription()).append('\n');
        $this$writeSkillMd_u24lambda_u2483.append("version: " + skill.getVersion()).append('\n');
        $this$writeSkillMd_u24lambda_u2483.append("---").append('\n');
        $this$writeSkillMd_u24lambda_u2483.append(skill.getBody());
        String content = $this$writeSkillMd_u24lambda_u2483.toString();
        FilesKt.writeText$default(new File(dir, "SKILL.md"), content, null, 2, null);
    }

    private final String readSkillMdBody(String id) {
        ParsedSkill parsed;
        String body;
        File file = new File(getSkillsDir(), id + "/SKILL.md");
        return (!file.exists() || (parsed = INSTANCE.parseSkillMd$app_githubDebug(FilesKt.readText$default(file, null, 1, null))) == null || (body = parsed.getBody()) == null) ? "" : body;
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$ParsedSkill;", "", HintConstants.AUTOFILL_HINT_NAME, "", "description", "version", ChatSearchUnits.BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getDescription", "getVersion", "getBody", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParsedSkill {
        public static final int $stable = 0;
        private final String body;
        private final String description;
        private final String name;
        private final String version;

        public static /* synthetic */ ParsedSkill copy$default(ParsedSkill parsedSkill, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = parsedSkill.name;
            }
            if ((i & 2) != 0) {
                str2 = parsedSkill.description;
            }
            if ((i & 4) != 0) {
                str3 = parsedSkill.version;
            }
            if ((i & 8) != 0) {
                str4 = parsedSkill.body;
            }
            return parsedSkill.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getVersion() {
            return this.version;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final ParsedSkill copy(String name, String description, String version, String body) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(body, "body");
            return new ParsedSkill(name, description, version, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedSkill)) {
                return false;
            }
            ParsedSkill parsedSkill = (ParsedSkill) other;
            return Intrinsics.areEqual(this.name, parsedSkill.name) && Intrinsics.areEqual(this.description, parsedSkill.description) && Intrinsics.areEqual(this.version, parsedSkill.version) && Intrinsics.areEqual(this.body, parsedSkill.body);
        }

        public int hashCode() {
            return (((((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.version.hashCode()) * 31) + this.body.hashCode();
        }

        public String toString() {
            return "ParsedSkill(name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", body=" + this.body + ")";
        }

        public ParsedSkill(String name, String description, String version, String body) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(version, "version");
            Intrinsics.checkNotNullParameter(body, "body");
            this.name = name;
            this.description = description;
            this.version = version;
            this.body = body;
        }

        public /* synthetic */ ParsedSkill(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i & 4) != 0 ? "1.0.0" : str3, str4);
        }

        public final String getName() {
            return this.name;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getVersion() {
            return this.version;
        }

        public final String getBody() {
            return this.body;
        }
    }

    public final ParsedSkill parseSkillMdPublic(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return INSTANCE.parseSkillMd$app_githubDebug(content);
    }

    private final String slugify(String name) {
        String lowerCase = name.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return StringsKt.trim(new Regex("[^a-z0-9]+").replace(lowerCase, "-"), Soundex.SILENT_MARKER);
    }

    private final String escapeXml(String text) {
        return StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(text, "&", "&amp;", false, 4, (Object) null), "<", "&lt;", false, 4, (Object) null), ">", "&gt;", false, 4, (Object) null);
    }

    /* JADX INFO: compiled from: SkillRepository.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/data/repository/SkillRepository$SkillDbHelper;", "Landroid/database/sqlite/SQLiteOpenHelper;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "onCreate", "", "db", "Landroid/database/sqlite/SQLiteDatabase;", "onUpgrade", "oldVersion", "", "newVersion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class SkillDbHelper extends SQLiteOpenHelper {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkillDbHelper(Context context) {
            super(context, SkillRepository.DB_NAME, (SQLiteDatabase.CursorFactory) null, 3);
            Intrinsics.checkNotNullParameter(context, "context");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("\n                CREATE TABLE skills (\n                    id TEXT PRIMARY KEY,\n                    name TEXT NOT NULL,\n                    description TEXT NOT NULL DEFAULT '',\n                    version TEXT NOT NULL DEFAULT '1.0.0',\n                    import_source TEXT NOT NULL DEFAULT 'file',\n                    source_url TEXT,\n                    is_enabled INTEGER NOT NULL DEFAULT 1,\n                    installed_at INTEGER NOT NULL,\n                    updated_at INTEGER NOT NULL,\n                    use_count REAL NOT NULL DEFAULT 0\n                )\n            ");
            db.execSQL("\n                CREATE TABLE session_skill_overrides (\n                    session_id TEXT NOT NULL,\n                    skill_id TEXT NOT NULL,\n                    is_enabled INTEGER NOT NULL,\n                    PRIMARY KEY (session_id, skill_id)\n                )\n            ");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            Intrinsics.checkNotNullParameter(db, "db");
            if (oldVersion < 2) {
                try {
                    db.execSQL("ALTER TABLE skills ADD COLUMN source_url TEXT");
                } catch (Exception e) {
                }
            }
            if (oldVersion < 3) {
                try {
                    db.execSQL("ALTER TABLE skills ADD COLUMN use_count REAL NOT NULL DEFAULT 0");
                } catch (Exception e2) {
                }
            }
        }
    }
}
