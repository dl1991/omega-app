package com.mibot.cap.web;

import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.webkit.ProxyConfig;
import coil.util.Utils;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.google.mlkit.common.MlKitException;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.cap.web.DownloadAddressPolicy;
import com.mibot.core.cap.web.DownloadInfo;
import com.mibot.core.cap.web.WebUrlPolicy;
import com.mibot.core.remote.RemoteStatus;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.openminis.app.provider.StopReasons;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.SSLException;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.Call;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.acra.ACRAConstants;
import org.apache.commons.compress.archivers.ArchiveStreamFactory;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: WebDownloads.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0003\\]^B\u0099\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0010\u0012\u0016\b\u0002\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJA\u0010#\u001a\u00020$2\u001e\u0010%\u001a\u001a\b\u0001\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\f0&\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0014\u0010'\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020$0\u000b¢\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010+J}\u0010,\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\b\u00101\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f26\b\u0002\u00103\u001a0\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001050&\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u000104¢\u0006\u0002\u00107J\\\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f24\u00103\u001a0\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001050&\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u000104H\u0082@¢\u0006\u0002\u0010;J6\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u0010>\u001a\u0002062\n\b\u0002\u00102\u001a\u0004\u0018\u00010\fJg\u0010?\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\f22\u0010@\u001a.\b\u0001\u0012\u0004\u0012\u00020\u0010\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u000206\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u0001050&\u0012\u0006\u0012\u0004\u0018\u00010\u000104¢\u0006\u0002\u0010AJ.\u0010B\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\b\u00100\u001a\u0004\u0018\u00010\f2\b\u00102\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010C\u001a\u00020$2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010>\u001a\u000206H\u0002J$\u0010D\u001a\u00020\f2\u0006\u0010-\u001a\u00020\f2\b\u0010/\u001a\u0004\u0018\u00010\f2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\fJ\f\u0010E\u001a\b\u0012\u0004\u0012\u00020G0FJ\u0006\u0010H\u001a\u00020\u0013J\u0014\u0010I\u001a\b\u0012\u0004\u0012\u00020G0F2\u0006\u0010H\u001a\u00020\u0013J,\u0010J\u001a\u0004\u0018\u00010\f2\u0006\u0010-\u001a\u00020\f2\u0006\u0010.\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u00010\f2\u0006\u00109\u001a\u00020\u001dH\u0002J \u0010K\u001a\u00020\f2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020\u00132\u0006\u0010O\u001a\u00020\u0010H\u0002J\u0010\u0010P\u001a\u00020\f2\u0006\u0010L\u001a\u00020QH\u0002J\u001a\u0010R\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010T\u001a\u00020U2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020\u0010H\u0002J\u0010\u0010W\u001a\u00020$2\u0006\u00109\u001a\u00020\u001dH\u0002J\"\u0010X\u001a\u00020\f2\u0006\u0010S\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u0010Y\u001a\u00020\fH\u0002J\"\u0010Z\u001a\u00020\u001d2\u0006\u0010S\u001a\u00020\f2\b\u00100\u001a\u0004\u0018\u00010\f2\u0006\u0010Y\u001a\u00020\fH\u0002J\u0018\u0010[\u001a\u00020$2\u0006\u00109\u001a\u00020\u001d2\u0006\u0010Y\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/mibot/cap/web/WebDownloads;", "", "workspaceDir", "Ljava/io/File;", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "tree", "Lcom/mibot/core/workspace/SandboxTree;", ProxyConfig.MATCH_HTTP, "Lokhttp3/OkHttpClient;", "cookies", "Lkotlin/Function1;", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "maxBytes", "", "maxBlobBytes", "maxFiles", "", "maxTotalBytes", "timeoutMs", "addressRefusal", "dns", "Lokhttp3/Dns;", "<init>", "(Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;Lcom/mibot/core/workspace/SandboxTree;Lokhttp3/OkHttpClient;Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineScope;JJIJJLkotlin/jvm/functions/Function1;Lokhttp3/Dns;)V", "entries", "", "Lcom/mibot/cap/web/WebDownloads$Entry;", "files", "totalBytes", "client", "naming", "Ljava/util/concurrent/atomic/AtomicInteger;", "withPageName", "", "pageName", "Lkotlin/coroutines/Continuation;", "then", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "awaitNamed", "capMs", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", RootControl.KEY_START, ImagesContract.URL, "ua", "contentDisposition", "mime", "referer", "suggested", "viaPage", "Lkotlin/Function2;", "Lkotlin/Pair;", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "fallBack", "entry", HelperHandoff.KEY_REASON, "(Lcom/mibot/cap/web/WebDownloads$Entry;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "save", "sourceUrl", "bytes", "startFrom", "read", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Ljava/lang/String;", "localName", "write", "dataUrl", "list", "", "Lcom/mibot/core/cap/web/DownloadInfo;", "count", "since", "fetch", "failureOf", "e", "Ljava/io/IOException;", "hops", "deadline", "networkError", "", "reserve", HintConstants.AUTOFILL_HINT_NAME, "charge", "", "n", "done", "failed", "error", "failedEntry", "fail", "Entry", "BlobRefused", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebDownloads {
    public static final String BLOCKED_ADDRESS = "blocked_address";
    public static final String BLOCKED_REDIRECT = "blocked_redirect";
    private static final int BUFFER = 65536;
    private static final String DIR = "downloads";
    public static final String DONE = "done";
    public static final String DOWNLOAD_LIMIT = "download_limit";
    public static final String FAILED = "failed";
    private static final String FALLBACK = "download";
    private static final int MAX_ERROR_DETAIL = 120;
    private static final int MAX_EXT_BYTES = 20;
    private static final int MAX_NAME_BYTES = 200;
    public static final int MAX_NAME_CHARS = 80;
    private static final int MAX_REDIRECTS = 10;
    private static final int MAX_SAME_NAME = 999;
    private static final long NAMING_POLL_MS = 20;
    public static final String NETWORK_ERROR = "network_error";
    public static final String RUNNING = "running";
    private static final String SANDBOX_DIR = "/workspace/downloads";
    private static final String TAG = "MikaDownloads";
    public static final String TIMED_OUT = "timed_out";
    public static final String TLS_ERROR = "tls_error";
    public static final String TOO_LARGE = "too_large";
    public static final String UNSAFE_PATH = "unsafe_path";
    private final Function1<String, String> addressRefusal;
    private final OkHttpClient client;
    private final Function1<String, String> cookies;
    private final List<Entry> entries;
    private int files;
    private final WorkspaceFileGate gate;
    private final long maxBlobBytes;
    private final long maxBytes;
    private final int maxFiles;
    private final long maxTotalBytes;
    private final AtomicInteger naming;
    private final CoroutineScope scope;
    private final long timeoutMs;
    private long totalBytes;
    private final SandboxTree tree;
    private final File workspaceDir;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex FILENAME_STAR = new Regex("filename\\*\\s*=\\s*([^']*)'[^']*'([^;]+)", RegexOption.IGNORE_CASE);
    private static final Regex FILENAME_QUOTED = new Regex("filename\\s*=\\s*\"((?:[^\"\\\\]|\\\\.)*)\"", RegexOption.IGNORE_CASE);
    private static final Regex FILENAME_TOKEN = new Regex("filename\\s*=\\s*([^;\\s]+)", RegexOption.IGNORE_CASE);
    private static final Regex UNSAFE_CHARS = new Regex("[\\u0000-\\u001f\\u007f-\\u009f\\u061c\\u200b-\\u200f\\u202a-\\u202e\\u2066-\\u2069\\ufeff]");
    private static final Map<String, String> MIME_EXT = MapsKt.mapOf(TuplesKt.to("application/pdf", "pdf"), TuplesKt.to("text/csv", "csv"), TuplesKt.to("text/plain", "txt"), TuplesKt.to("application/json", "json"), TuplesKt.to("application/zip", ArchiveStreamFactory.ZIP), TuplesKt.to("image/png", "png"), TuplesKt.to(Utils.MIME_TYPE_JPEG, "jpg"), TuplesKt.to("image/gif", "gif"), TuplesKt.to(Utils.MIME_TYPE_WEBP, "webp"), TuplesKt.to("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "xlsx"), TuplesKt.to("application/vnd.openxmlformats-officedocument.wordprocessingml.document", "docx"), TuplesKt.to("application/vnd.ms-excel", "xls"), TuplesKt.to("application/msword", "doc"), TuplesKt.to("text/html", "html"));

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$fallBack$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebDownloads", f = "WebDownloads.kt", i = {0, 0, 0}, l = {153, 157}, m = "fallBack", n = {"this", "entry", HelperHandoff.KEY_REASON}, s = {"L$0", "L$1", "L$2"})
    static final class C10111 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C10111(Continuation<? super C10111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebDownloads.this.fallBack(null, null, null, null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WebDownloads(File workspaceDir, WorkspaceFileGate gate, SandboxTree tree, OkHttpClient http, Function1<? super String, String> cookies, CoroutineScope scope, long maxBytes, long maxBlobBytes, int maxFiles, long maxTotalBytes, long timeoutMs, Function1<? super String, String> addressRefusal, Dns dns) {
        Intrinsics.checkNotNullParameter(workspaceDir, "workspaceDir");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(http, "http");
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(addressRefusal, "addressRefusal");
        Intrinsics.checkNotNullParameter(dns, "dns");
        this.workspaceDir = workspaceDir;
        this.gate = gate;
        this.tree = tree;
        this.cookies = cookies;
        this.scope = scope;
        this.maxBytes = maxBytes;
        this.maxBlobBytes = maxBlobBytes;
        this.maxFiles = maxFiles;
        this.maxTotalBytes = maxTotalBytes;
        this.timeoutMs = timeoutMs;
        this.addressRefusal = addressRefusal;
        this.entries = new ArrayList();
        OkHttpClient.Builder this_$iv = http.newBuilder().followRedirects(false).followSslRedirects(false).dns(dns);
        this.client = this_$iv.addNetworkInterceptor(new Interceptor() { // from class: com.mibot.cap.web.WebDownloads$special$$inlined$-addNetworkInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request req = chain.request();
                String c = (String) this.this$0.cookies.invoke(req.url().getUrl());
                String str = c;
                return chain.proceed(str == null || str.length() == 0 ? req : req.newBuilder().header(HttpHeaders.COOKIE, c).build());
            }
        }).build();
        this.naming = new AtomicInteger();
    }

    public /* synthetic */ WebDownloads(File file, WorkspaceFileGate workspaceFileGate, SandboxTree sandboxTree, OkHttpClient okHttpClient, Function1 function1, CoroutineScope coroutineScope, long j, long j2, int i, long j3, long j4, Function1 function2, Dns dns, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, workspaceFileGate, sandboxTree, okHttpClient, function1, coroutineScope, (i2 & 64) != 0 ? 209715200L : j, (i2 & 128) != 0 ? 20971520L : j2, (i2 & 256) != 0 ? 50 : i, (i2 & 512) != 0 ? 1073741824L : j3, (i2 & 1024) != 0 ? 600000L : j4, (i2 & 2048) != 0 ? new AnonymousClass1(DownloadAddressPolicy.INSTANCE) : function2, (i2 & 4096) != 0 ? DownloadAddressPolicy.guardedDns$default(DownloadAddressPolicy.INSTANCE, null, 1, null) : dns);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$1, reason: invalid class name */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, String> {
        AnonymousClass1(Object obj) {
            super(1, obj, DownloadAddressPolicy.class, StopReasons.REFUSAL, "refusal(Ljava/lang/String;)Ljava/lang/String;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final String invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return ((DownloadAddressPolicy) this.receiver).refusal(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u000f¨\u0006&"}, d2 = {"Lcom/mibot/cap/web/WebDownloads$Entry;", "", "file", "", "mime", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFile", "()Ljava/lang/String;", "getMime", "bytes", "", "getBytes", "()J", "setBytes", "(J)V", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "(Ljava/lang/String;)V", "error", "getError", "setError", "gated", "Lcom/mibot/core/workspace/GatedFile;", "getGated", "()Lcom/mibot/core/workspace/GatedFile;", "setGated", "(Lcom/mibot/core/workspace/GatedFile;)V", "counted", "", "getCounted", "()Z", "setCounted", "(Z)V", "charged", "getCharged", "setCharged", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final class Entry {
        private volatile long bytes;
        private long charged;
        private boolean counted;
        private volatile String error;
        private final String file;
        private GatedFile gated;
        private final String mime;
        private volatile String status;

        public Entry(String file, String mime) {
            Intrinsics.checkNotNullParameter(file, "file");
            this.file = file;
            this.mime = mime;
            this.status = "running";
        }

        public final String getFile() {
            return this.file;
        }

        public final String getMime() {
            return this.mime;
        }

        public final long getBytes() {
            return this.bytes;
        }

        public final void setBytes(long j) {
            this.bytes = j;
        }

        public final String getStatus() {
            return this.status;
        }

        public final void setStatus(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.status = str;
        }

        public final String getError() {
            return this.error;
        }

        public final void setError(String str) {
            this.error = str;
        }

        public final GatedFile getGated() {
            return this.gated;
        }

        public final void setGated(GatedFile gatedFile) {
            this.gated = gatedFile;
        }

        public final boolean getCounted() {
            return this.counted;
        }

        public final void setCounted(boolean z) {
            this.counted = z;
        }

        public final long getCharged() {
            return this.charged;
        }

        public final void setCharged(long j) {
            this.charged = j;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$withPageName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$withPageName$1", f = "WebDownloads.kt", i = {}, l = {MlKitException.NOT_ENOUGH_SPACE, 102}, m = "invokeSuspend", n = {}, s = {})
    static final class C10151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Continuation<? super String>, Object> $pageName;
        final /* synthetic */ Function1<String, Unit> $then;
        int label;
        final /* synthetic */ WebDownloads this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10151(Function1<? super Continuation<? super String>, ? extends Object> function1, WebDownloads webDownloads, Function1<? super String, Unit> function2, Continuation<? super C10151> continuation) {
            super(2, continuation);
            this.$pageName = function1;
            this.this$0 = webDownloads;
            this.$then = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10151(this.$pageName, this.this$0, this.$then, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x005d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x005e  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            String str;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                try {
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure(obj);
                            Function1<Continuation<? super String>, Object> function1 = this.$pageName;
                            this.label = 1;
                            Object objInvoke = function1.invoke(this);
                            if (objInvoke == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            obj2 = objInvoke;
                            try {
                                try {
                                    obj = (String) obj2;
                                    obj = obj;
                                    str = obj;
                                } catch (Throwable th) {
                                    th = th;
                                    this.this$0.naming.decrementAndGet();
                                    throw th;
                                }
                                break;
                            } catch (CancellationException e) {
                                throw e;
                            } catch (Exception e2) {
                                obj = obj;
                                obj = obj;
                                str = 0;
                            }
                            this.label = 2;
                            if (this.this$0.tree.shared(new C01631(this.$then, str, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.this$0.naming.decrementAndGet();
                            return Unit.INSTANCE;
                        case 1:
                            ResultKt.throwOnFailure(obj);
                            obj2 = obj;
                            obj = (String) obj2;
                            obj = obj;
                            str = obj;
                            this.label = 2;
                            if (this.this$0.tree.shared(new C01631(this.$then, str, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.this$0.naming.decrementAndGet();
                            return Unit.INSTANCE;
                        case 2:
                            ResultKt.throwOnFailure(obj);
                            this.this$0.naming.decrementAndGet();
                            return Unit.INSTANCE;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    this.this$0.naming.decrementAndGet();
                    throw th;
                }
            } catch (CancellationException e3) {
                throw e3;
            } catch (Exception e4) {
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$withPageName$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebDownloads.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$withPageName$1$1", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01631 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ String $name;
            final /* synthetic */ Function1<String, Unit> $then;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C01631(Function1<? super String, Unit> function1, String str, Continuation<? super C01631> continuation) {
                super(1, continuation);
                this.$then = function1;
                this.$name = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01631(this.$then, this.$name, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C01631) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.$then.invoke(this.$name);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final void withPageName(Function1<? super Continuation<? super String>, ? extends Object> pageName, Function1<? super String, Unit> then) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(then, "then");
        this.naming.incrementAndGet();
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10151(pageName, this, then, null), 3, null);
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$awaitNamed$2, reason: invalid class name */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$awaitNamed$2", f = "WebDownloads.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebDownloads.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (WebDownloads.this.naming.get() > 0) {
                this.label = 1;
                if (DelayKt.delay(20L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Object awaitNamed(long capMs, Continuation<? super Unit> continuation) {
        return TimeoutKt.withTimeoutOrNull(capMs, new AnonymousClass2(null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String start$default(WebDownloads webDownloads, String str, String str2, String str3, String str4, String str5, String str6, Function2 function2, int i, Object obj) {
        String str7;
        Function2 function3;
        if ((i & 32) == 0) {
            str7 = str6;
        } else {
            str7 = null;
        }
        if ((i & 64) == 0) {
            function3 = function2;
        } else {
            function3 = null;
        }
        return webDownloads.start(str, str2, str3, str4, str5, str7, function3);
    }

    public final String start(String url, String ua, String contentDisposition, String mime, String referer, String suggested, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> viaPage) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(ua, "ua");
        String name = INSTANCE.fileName(contentDisposition, url, mime, suggested);
        if (WebUrlPolicy.INSTANCE.checkNavigable(url) != null || (!StringsKt.startsWith(url, "http://", true) && !StringsKt.startsWith(url, "https://", true))) {
            return failed(name, mime, "not_a_web_address");
        }
        if (this.addressRefusal.invoke(url) != null) {
            return failed(name, mime, BLOCKED_ADDRESS);
        }
        Entry entry = reserve(name, mime);
        if (Intrinsics.areEqual(entry.getStatus(), "failed")) {
            return entry.getFile();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10131(entry, url, viaPage, ua, referer, null), 3, null);
        return entry.getFile();
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$start$1", f = "WebDownloads.kt", i = {}, l = {133, 141}, m = "invokeSuspend", n = {}, s = {})
    static final class C10131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $entry;
        final /* synthetic */ String $referer;
        final /* synthetic */ String $ua;
        final /* synthetic */ String $url;
        final /* synthetic */ Function2<Long, Continuation<? super Pair<byte[], String>>, Object> $viaPage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10131(Entry entry, String str, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function2, String str2, String str3, Continuation<? super C10131> continuation) {
            super(2, continuation);
            this.$entry = entry;
            this.$url = str;
            this.$viaPage = function2;
            this.$ua = str2;
            this.$referer = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WebDownloads.this.new C10131(this.$entry, this.$url, this.$viaPage, this.$ua, this.$referer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:29:0x0085 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:30:0x0086  */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        this.label = 1;
                        Object objShared = WebDownloads.this.tree.shared(new WebDownloads$start$1$unreached$1(WebDownloads.this, this.$url, this.$ua, this.$referer, this.$entry, null), this);
                        if (objShared == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objShared;
                        try {
                            $result = (String) $result;
                            break;
                        } catch (CancellationException e) {
                            e = e;
                            WebDownloads.this.fail(this.$entry, RemoteStatus.CANCELLED);
                            throw e;
                        } catch (Exception e2) {
                            $result = e2;
                            $result = $result;
                            Log.w(WebDownloads.TAG, "download failed", (Throwable) $result);
                            String strNetworkError = WebDownloads.this.networkError((Throwable) $result);
                            $result = $result;
                            $result = strNetworkError;
                        }
                        if ($result != null) {
                            this.label = 2;
                            if (WebDownloads.this.fallBack(this.$entry, this.$url, $result, this.$viaPage, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = $result;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        $result = (String) $result;
                        if ($result != null) {
                            this.label = 2;
                            if (WebDownloads.this.fallBack(this.$entry, this.$url, $result, this.$viaPage, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result = $result;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e3) {
                e = e3;
            } catch (Exception e4) {
                $result = e4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:51:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object fallBack(Entry entry, String url, String reason, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        C10111 c10111;
        WebDownloads webDownloads;
        Pair pair;
        String reason2;
        Entry entry2;
        WebDownloads webDownloads2;
        Object objInvoke;
        Pair got;
        SandboxTree sandboxTree;
        C10122 c10122;
        if (continuation instanceof C10111) {
            c10111 = (C10111) continuation;
            if ((c10111.label & Integer.MIN_VALUE) != 0) {
                c10111.label -= Integer.MIN_VALUE;
            } else {
                c10111 = new C10111(continuation);
            }
        } else {
            c10111 = new C10111(continuation);
        }
        Object $result = c10111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c10111.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                webDownloads = this;
                if (function2 != null) {
                    boolean z = false;
                    if (StringsKt.startsWith$default(reason, TLS_ERROR, false, 2, (Object) null) && webDownloads.addressRefusal.invoke(url) == null) {
                        z = true;
                    }
                    if (!z) {
                        function2 = null;
                    }
                } else {
                    function2 = null;
                }
                Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function3 = function2;
                if (function3 != null) {
                    try {
                        Long lBoxLong = Boxing.boxLong(webDownloads.maxBlobBytes);
                        c10111.L$0 = webDownloads;
                        c10111.L$1 = entry;
                        c10111.L$2 = reason;
                        c10111.label = 1;
                        objInvoke = function3.invoke(lBoxLong, c10111);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        reason2 = reason;
                        entry2 = entry;
                        webDownloads2 = webDownloads;
                        pair = (Pair) objInvoke;
                        webDownloads = webDownloads2;
                        entry = entry2;
                        reason = reason2;
                    } catch (CancellationException e) {
                        e = e;
                        entry2 = entry;
                        webDownloads2 = webDownloads;
                        webDownloads2.fail(entry2, RemoteStatus.CANCELLED);
                        throw e;
                    } catch (Exception e2) {
                        reason2 = reason;
                        entry2 = entry;
                        webDownloads2 = webDownloads;
                        webDownloads = webDownloads2;
                        pair = null;
                    }
                } else {
                    pair = null;
                }
                got = pair;
                if (got == null) {
                    webDownloads.fail(entry, reason);
                    return Unit.INSTANCE;
                }
                if (((byte[]) got.getFirst()).length > webDownloads.maxBlobBytes) {
                    webDownloads.fail(entry, TOO_LARGE);
                    return Unit.INSTANCE;
                }
                sandboxTree = webDownloads.tree;
                c10122 = webDownloads.new C10122(entry, got, null);
                c10111.L$0 = null;
                c10111.L$1 = null;
                c10111.L$2 = null;
                c10111.label = 2;
                if (sandboxTree.shared(c10122, c10111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                reason2 = (String) c10111.L$2;
                entry2 = (Entry) c10111.L$1;
                webDownloads2 = (WebDownloads) c10111.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    pair = (Pair) objInvoke;
                    webDownloads = webDownloads2;
                } catch (CancellationException e3) {
                    e = e3;
                    webDownloads2.fail(entry2, RemoteStatus.CANCELLED);
                    throw e;
                } catch (Exception e4) {
                    webDownloads = webDownloads2;
                    pair = null;
                }
                entry = entry2;
                reason = reason2;
                got = pair;
                if (got == null) {
                    webDownloads.fail(entry, reason);
                    return Unit.INSTANCE;
                }
                if (((byte[]) got.getFirst()).length > webDownloads.maxBlobBytes) {
                    webDownloads.fail(entry, TOO_LARGE);
                    return Unit.INSTANCE;
                }
                sandboxTree = webDownloads.tree;
                c10122 = webDownloads.new C10122(entry, got, null);
                c10111.L$0 = null;
                c10111.L$1 = null;
                c10111.L$2 = null;
                c10111.label = 2;
                if (sandboxTree.shared(c10122, c10111) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 2:
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$fallBack$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$fallBack$2", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C10122 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $entry;
        final /* synthetic */ Pair<byte[], String> $got;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10122(Entry entry, Pair<byte[], String> pair, Continuation<? super C10122> continuation) {
            super(1, continuation);
            this.$entry = entry;
            this.$got = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return WebDownloads.this.new C10122(this.$entry, this.$got, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C10122) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    WebDownloads.this.write(this.$entry, this.$got.getFirst());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public static /* synthetic */ String save$default(WebDownloads webDownloads, String str, String str2, String str3, byte[] bArr, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        return webDownloads.save(str, str2, str3, bArr, str4);
    }

    public final String save(String sourceUrl, String contentDisposition, String mime, byte[] bytes, String suggested) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String name = localName(sourceUrl, contentDisposition, mime, suggested);
        if (bytes.length > this.maxBlobBytes) {
            return failed(name, mime, TOO_LARGE);
        }
        Entry entry = reserve(name, mime);
        if (Intrinsics.areEqual(entry.getStatus(), "failed")) {
            return entry.getFile();
        }
        write(entry, bytes);
        return entry.getFile();
    }

    public static /* synthetic */ String startFrom$default(WebDownloads webDownloads, String str, String str2, String str3, String str4, Function2 function2, int i, Object obj) {
        String str5;
        if ((i & 8) == 0) {
            str5 = str4;
        } else {
            str5 = null;
        }
        return webDownloads.startFrom(str, str2, str3, str5, function2);
    }

    public final String startFrom(String sourceUrl, String contentDisposition, String mime, String suggested, Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> read) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(read, "read");
        String name = localName(sourceUrl, contentDisposition, mime, suggested);
        Entry entry = reserve(name, mime);
        if (Intrinsics.areEqual(entry.getStatus(), "failed")) {
            return entry.getFile();
        }
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C10141(read, this, entry, null), 3, null);
        return entry.getFile();
    }

    /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$startFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$startFrom$1", f = "WebDownloads.kt", i = {}, l = {183, 185}, m = "invokeSuspend", n = {}, s = {})
    static final class C10141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Entry $entry;
        final /* synthetic */ Function2<Long, Continuation<? super Pair<byte[], String>>, Object> $read;
        int label;
        final /* synthetic */ WebDownloads this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C10141(Function2<? super Long, ? super Continuation<? super Pair<byte[], String>>, ? extends Object> function2, WebDownloads webDownloads, Entry entry, Continuation<? super C10141> continuation) {
            super(2, continuation);
            this.$read = function2;
            this.this$0 = webDownloads;
            this.$entry = entry;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C10141(this.$read, this.this$0, this.$entry, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C10141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0047 A[Catch: Exception -> 0x0090, BlobRefused -> 0x0093, CancellationException -> 0x0096, TryCatch #3 {BlobRefused -> 0x0093, CancellationException -> 0x0096, Exception -> 0x0090, blocks: (B:20:0x0043, B:22:0x0047, B:24:0x0051, B:26:0x0063, B:28:0x006f), top: B:46:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0051 A[Catch: Exception -> 0x0090, BlobRefused -> 0x0093, CancellationException -> 0x0096, TryCatch #3 {BlobRefused -> 0x0093, CancellationException -> 0x0096, Exception -> 0x0090, blocks: (B:20:0x0043, B:22:0x0047, B:24:0x0051, B:26:0x0063, B:28:0x006f), top: B:46:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0063 A[Catch: Exception -> 0x0090, BlobRefused -> 0x0093, CancellationException -> 0x0096, TryCatch #3 {BlobRefused -> 0x0093, CancellationException -> 0x0096, Exception -> 0x0090, blocks: (B:20:0x0043, B:22:0x0047, B:24:0x0051, B:26:0x0063, B:28:0x006f), top: B:46:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x006f A[Catch: Exception -> 0x0090, BlobRefused -> 0x0093, CancellationException -> 0x0096, TRY_LEAVE, TryCatch #3 {BlobRefused -> 0x0093, CancellationException -> 0x0096, Exception -> 0x0090, blocks: (B:20:0x0043, B:22:0x0047, B:24:0x0051, B:26:0x0063, B:28:0x006f), top: B:46:0x0043 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x008d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x008e  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Pair got;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Function2<Long, Continuation<? super Pair<byte[], String>>, Object> function2 = this.$read;
                        Long lBoxLong = Boxing.boxLong(this.this$0.maxBlobBytes);
                        this.label = 1;
                        Object objInvoke = function2.invoke(lBoxLong, this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objInvoke;
                        try {
                            got = (Pair) $result;
                            if (got == null) {
                                this.this$0.fail(this.$entry, BlobChunks.UNREADABLE);
                                return Unit.INSTANCE;
                            }
                            if (((byte[]) got.getFirst()).length > this.this$0.maxBlobBytes) {
                                this.this$0.fail(this.$entry, WebDownloads.TOO_LARGE);
                                return Unit.INSTANCE;
                            }
                            this.label = 2;
                            if (this.this$0.tree.shared(new C01621(this.this$0, this.$entry, got, null), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        } catch (BlobRefused e) {
                            e = e;
                            this.this$0.fail(this.$entry, e.getReason());
                        } catch (CancellationException e2) {
                            e = e2;
                            this.this$0.fail(this.$entry, RemoteStatus.CANCELLED);
                            throw e;
                        } catch (Exception e3) {
                            e = e3;
                            Log.w(WebDownloads.TAG, "blob download failed", e);
                            this.this$0.fail(this.$entry, BlobChunks.UNREADABLE);
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        got = (Pair) $result;
                        if (got == null) {
                            this.this$0.fail(this.$entry, BlobChunks.UNREADABLE);
                            return Unit.INSTANCE;
                        }
                        if (((byte[]) got.getFirst()).length > this.this$0.maxBlobBytes) {
                            this.this$0.fail(this.$entry, WebDownloads.TOO_LARGE);
                            return Unit.INSTANCE;
                        }
                        this.label = 2;
                        if (this.this$0.tree.shared(new C01621(this.this$0, this.$entry, got, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (BlobRefused e4) {
                e = e4;
            } catch (CancellationException e5) {
                e = e5;
            } catch (Exception e6) {
                e = e6;
            }
        }

        /* JADX INFO: renamed from: com.mibot.cap.web.WebDownloads$startFrom$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: WebDownloads.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.web.WebDownloads$startFrom$1$1", f = "WebDownloads.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01621 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
            final /* synthetic */ Entry $entry;
            final /* synthetic */ Pair<byte[], String> $got;
            int label;
            final /* synthetic */ WebDownloads this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C01621(WebDownloads webDownloads, Entry entry, Pair<byte[], String> pair, Continuation<? super C01621> continuation) {
                super(1, continuation);
                this.this$0 = webDownloads;
                this.$entry = entry;
                this.$got = pair;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new C01621(this.this$0, this.$entry, this.$got, continuation);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((C01621) create(continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.this$0.write(this.$entry, this.$got.getFirst());
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/mibot/cap/web/WebDownloads$BlobRefused;", "Ljava/lang/Exception;", "Lkotlin/Exception;", HelperHandoff.KEY_REASON, "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BlobRefused extends Exception {
        public static final int $stable = 0;
        private final String reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BlobRefused(String reason) {
            super(reason);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }
    }

    private final String localName(String sourceUrl, String contentDisposition, String mime, String suggested) {
        Companion companion = INSTANCE;
        boolean z = true;
        if (!StringsKt.startsWith(sourceUrl, "blob:", true) && !StringsKt.startsWith(sourceUrl, "data:", true)) {
            z = false;
        }
        String str = !z ? sourceUrl : null;
        if (str == null) {
            str = "";
        }
        return companion.fileName(contentDisposition, str, mime, suggested);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void write(Entry entry, byte[] bytes) {
        try {
            if (!charge(entry, bytes.length)) {
                fail(entry, DOWNLOAD_LIMIT);
                return;
            }
            GatedFile gated = entry.getGated();
            Intrinsics.checkNotNull(gated);
            gated.write(bytes);
            entry.setBytes(bytes.length);
            done(entry);
        } catch (IOException e) {
            fail(entry, "write_failed");
        }
    }

    public static /* synthetic */ String dataUrl$default(WebDownloads webDownloads, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        return webDownloads.dataUrl(str, str2, str3);
    }

    public final String dataUrl(String url, String contentDisposition, String suggested) {
        String strSubstring;
        String strSubstring2;
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(url, "url");
        int comma = StringsKt.indexOf$default((CharSequence) url, AbstractJsonLexerKt.COMMA, 0, false, 6, (Object) null);
        if (comma < 0) {
            strSubstring = "";
        } else {
            strSubstring = url.substring(0, comma);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        String header = strSubstring;
        String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.removePrefix(header, (CharSequence) "data:"), ';', (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringBefore$default)) {
            strSubstringBefore$default = null;
        }
        String mime = strSubstringBefore$default;
        boolean base64 = StringsKt.endsWith(header, ";base64", true);
        long payloadLength = comma < 0 ? 0L : (url.length() - comma) - 1;
        long j = this.maxBlobBytes;
        long limit = base64 ? ((j * ((long) 4)) / ((long) 3)) + ((long) 8) : j * ((long) 3);
        if (payloadLength > limit) {
            return failed(INSTANCE.fileName(contentDisposition, "", mime, suggested), mime, TOO_LARGE);
        }
        if (comma < 0) {
            strSubstring2 = "";
        } else {
            strSubstring2 = url.substring(comma + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        }
        String payload = strSubstring2;
        try {
            Result.Companion companion = Result.INSTANCE;
            WebDownloads webDownloads = this;
            objM13175constructorimpl = Result.m13175constructorimpl(base64 ? Base64.getDecoder().decode(payload) : INSTANCE.decodeDataPayload(payload));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        byte[] bytes = (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        if (bytes == null) {
            return failed(INSTANCE.fileName(contentDisposition, "", mime, suggested), mime, "bad_data_url");
        }
        return save(url, contentDisposition, mime, bytes, suggested);
    }

    public final List<DownloadInfo> list() {
        ArrayList arrayList;
        synchronized (this.entries) {
            int i = 0;
            Iterable $this$map$iv = this.entries;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            for (Object item$iv$iv : $this$map$iv) {
                Entry it = (Entry) item$iv$iv;
                destination$iv$iv.add(new DownloadInfo(it.getFile(), it.getBytes(), it.getMime(), it.getStatus(), it.getError()));
                i = i;
            }
            arrayList = (List) destination$iv$iv;
        }
        return arrayList;
    }

    public final int count() {
        int size;
        synchronized (this.entries) {
            size = this.entries.size();
        }
        return size;
    }

    public final List<DownloadInfo> since(int count) {
        return CollectionsKt.drop(list(), count);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 7 */
    public final String fetch(String url, String ua, String referer, Entry entry) throws IOException {
        Response resp;
        byte[] bArrCopyOf;
        HttpUrl next;
        long jNanoTime = System.nanoTime();
        long j = this.timeoutMs;
        long j2 = DurationKt.NANOS_IN_MILLIS;
        long deadline = jNanoTime + (j * j2);
        HttpUrl current = HttpUrl.INSTANCE.parse(url);
        String str = null;
        if (current == null) {
            fail(entry, "not_a_web_address");
            Unit unit = Unit.INSTANCE;
            return null;
        }
        int hops = 0;
        HttpUrl current2 = current;
        while (true) {
            long left = (deadline - System.nanoTime()) / j2;
            if (left <= 0) {
                fail(entry, TIMED_OUT);
                Unit unit2 = Unit.INSTANCE;
                return str;
            }
            Request.Builder $this$fetch_u24lambda_u2412 = new Request.Builder().url(current2).header(HttpHeaders.USER_AGENT, ua);
            if (referer != null) {
                $this$fetch_u24lambda_u2412.header(HttpHeaders.REFERER, referer);
            }
            Request req = $this$fetch_u24lambda_u2412.build();
            Call call = this.client.newCall(req);
            call.timeout().timeout(left, TimeUnit.MILLISECONDS);
            try {
                Response resp2 = call.execute();
                try {
                    if (resp2.isRedirect()) {
                        try {
                            String it = Response.header$default(resp2, HttpHeaders.LOCATION, null, 2, null);
                            if (it != null && (next = resp2.request().url().resolve(it)) != null) {
                                hops++;
                                if (hops > 10) {
                                    fail(entry, "too_many_redirects");
                                    Unit unit3 = Unit.INSTANCE;
                                    resp2.close();
                                    return null;
                                }
                                if (this.addressRefusal.invoke(next.getUrl()) != null) {
                                    fail(entry, BLOCKED_REDIRECT);
                                    Unit unit4 = Unit.INSTANCE;
                                    resp2.close();
                                    return null;
                                }
                                current2 = next;
                                resp2.close();
                                str = null;
                            }
                            fail(entry, "http_" + resp2.code());
                            Unit unit5 = Unit.INSTANCE;
                            resp2.close();
                            return null;
                        } catch (Throwable th) {
                            e = th;
                            resp = resp2;
                        }
                    } else {
                        resp = resp2;
                        try {
                            try {
                                if (!resp.isSuccessful()) {
                                    fail(entry, "http_" + resp.code());
                                    Unit unit6 = Unit.INSTANCE;
                                    resp.close();
                                    return null;
                                }
                                ResponseBody body = resp.body();
                                if (body == null) {
                                    fail(entry, "empty_response");
                                    Unit unit7 = Unit.INSTANCE;
                                    resp.close();
                                    return null;
                                }
                                try {
                                    if (body.getContentLength() > this.maxBytes) {
                                        try {
                                            fail(entry, TOO_LARGE);
                                            Unit unit8 = Unit.INSTANCE;
                                            resp.close();
                                            return null;
                                        } catch (Throwable th2) {
                                            e = th2;
                                        }
                                    } else {
                                        GatedFile gated = entry.getGated();
                                        if (gated == null) {
                                            resp.close();
                                            return null;
                                        }
                                        InputStream input = body.byteStream();
                                        byte[] buf = new byte[65536];
                                        long total = 0;
                                        while (true) {
                                            try {
                                                int n = input.read(buf);
                                                if (n < 0) {
                                                    done(entry);
                                                    Unit unit9 = Unit.INSTANCE;
                                                    resp.close();
                                                    return null;
                                                }
                                                long total2 = total + ((long) n);
                                                HttpUrl current3 = current2;
                                                int hops2 = hops;
                                                try {
                                                    if (total2 > this.maxBytes) {
                                                        fail(entry, TOO_LARGE);
                                                        Unit unit10 = Unit.INSTANCE;
                                                        resp.close();
                                                        return null;
                                                    }
                                                    if (!charge(entry, n)) {
                                                        fail(entry, DOWNLOAD_LIMIT);
                                                        Unit unit11 = Unit.INSTANCE;
                                                        resp.close();
                                                        return null;
                                                    }
                                                    if (n == buf.length) {
                                                        bArrCopyOf = buf;
                                                    } else {
                                                        bArrCopyOf = Arrays.copyOf(buf, n);
                                                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                                                    }
                                                    gated.write(bArrCopyOf);
                                                    entry.setBytes(total2);
                                                    if (System.nanoTime() > deadline) {
                                                        fail(entry, TIMED_OUT);
                                                        Unit unit12 = Unit.INSTANCE;
                                                        resp.close();
                                                        return null;
                                                    }
                                                    total = total2;
                                                    hops = hops2;
                                                    current2 = current3;
                                                } catch (Throwable th3) {
                                                    e = th3;
                                                }
                                            } catch (IOException e) {
                                                try {
                                                    fail(entry, failureOf(e, hops, deadline));
                                                    Unit unit13 = Unit.INSTANCE;
                                                    resp.close();
                                                    return null;
                                                } catch (Throwable th4) {
                                                    e = th4;
                                                }
                                            } catch (Throwable th5) {
                                                e = th5;
                                            }
                                        }
                                    }
                                } catch (Throwable th6) {
                                    e = th6;
                                }
                            } catch (Throwable th7) {
                                e = th7;
                            }
                        } catch (Throwable th8) {
                            e = th8;
                        }
                    }
                } catch (Throwable th9) {
                    e = th9;
                    resp = resp2;
                }
                resp.close();
                throw e;
            } catch (IOException e2) {
                int hops3 = hops;
                String reason = failureOf(e2, hops3, deadline);
                if (StringsKt.startsWith$default(reason, TLS_ERROR, false, 2, (Object) null) && hops3 == 0) {
                    return reason;
                }
                fail(entry, reason);
                Unit unit14 = Unit.INSTANCE;
                return null;
            }
        }
    }

    private final String failureOf(IOException e, int hops, long deadline) {
        boolean z;
        Sequence $this$any$iv = SequencesKt.generateSequence(e, (Function1<? super IOException, ? extends IOException>) new Function1() { // from class: com.mibot.cap.web.WebDownloads$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebDownloads.failureOf$lambda$26((Throwable) obj);
            }
        });
        Iterator it = $this$any$iv.iterator();
        while (true) {
            if (it.hasNext()) {
                Object element$iv = it.next();
                Throwable it2 = (Throwable) element$iv;
                if (it2 instanceof DownloadAddressPolicy.BlockedAddress) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            return hops == 0 ? BLOCKED_ADDRESS : BLOCKED_REDIRECT;
        }
        if (System.nanoTime() >= deadline || (e instanceof InterruptedIOException)) {
            return TIMED_OUT;
        }
        return networkError(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable failureOf$lambda$26(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String networkError(Throwable e) {
        Sequence<String> sequenceLineSequence;
        String str;
        String it;
        List chain = SequencesKt.toList(SequencesKt.generateSequence(e, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.mibot.cap.web.WebDownloads$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WebDownloads.networkError$lambda$28((Throwable) obj);
            }
        }));
        Throwable root = (Throwable) CollectionsKt.last(chain);
        String message = root.getMessage();
        String it2 = (message == null || (sequenceLineSequence = StringsKt.lineSequence(message)) == null || (str = (String) SequencesKt.firstOrNull(sequenceLineSequence)) == null || (it = StringsKt.take(str, 120)) == null) ? null : ": " + it;
        if (it2 == null) {
            it2 = "";
        }
        List $this$any$iv = chain;
        boolean z = false;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            for (Object element$iv : $this$any$iv) {
                if (((Throwable) element$iv) instanceof SSLException) {
                    z = true;
                    break;
                }
            }
        }
        String kind = z ? TLS_ERROR : NETWORK_ERROR;
        return kind + " (" + root.getClass().getSimpleName() + it2 + ")";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable networkError$lambda$28(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    private final Entry reserve(String name, String mime) {
        synchronized (this.entries) {
            if (this.files >= this.maxFiles) {
                return failedEntry(name, mime, DOWNLOAD_LIMIT);
            }
            Pair<String, GatedFile> pairCreateNumbered = null;
            try {
                this.workspaceDir.mkdirs();
                pairCreateNumbered = this.gate.createNumbered(this.workspaceDir, DIR, name, 999);
            } catch (SandboxError e) {
            } catch (IOException e2) {
            }
            if (pairCreateNumbered == null) {
                return failedEntry(name, mime, UNSAFE_PATH);
            }
            this.files++;
            Entry it = new Entry("/workspace/downloads/" + ((Object) pairCreateNumbered.getFirst()), mime);
            it.setGated(pairCreateNumbered.getSecond());
            it.setCounted(true);
            this.entries.add(it);
            return it;
        }
    }

    private final boolean charge(Entry entry, long n) {
        synchronized (this.entries) {
            if (this.totalBytes + n > this.maxTotalBytes) {
                return false;
            }
            this.totalBytes += n;
            entry.setCharged(entry.getCharged() + n);
            return true;
        }
    }

    private final void done(Entry entry) {
        synchronized (entry) {
            if (Intrinsics.areEqual(entry.getStatus(), "running")) {
                entry.setStatus("done");
                GatedFile gated = entry.getGated();
                if (gated != null) {
                    gated.close();
                }
                entry.setGated(null);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    private final String failed(String name, String mime, String error) {
        return failedEntry(name, mime, error).getFile();
    }

    private final Entry failedEntry(String name, String mime, String error) {
        Entry it = new Entry("/workspace/downloads/" + name, mime);
        it.setStatus("failed");
        it.setError(error);
        synchronized (this.entries) {
            this.entries.add(it);
            Unit unit = Unit.INSTANCE;
        }
        return it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(Entry entry, String error) {
        synchronized (entry) {
            if (Intrinsics.areEqual(entry.getStatus(), "running")) {
                entry.setStatus("failed");
                entry.setError(error);
                GatedFile g = entry.getGated();
                if (g != null) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        WebDownloads webDownloads = this;
                        g.delete();
                        Result.m13175constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    g.close();
                }
                entry.setGated(null);
                Unit unit = Unit.INSTANCE;
                synchronized (this.entries) {
                    if (entry.getCounted()) {
                        entry.setCounted(false);
                        this.files--;
                        this.totalBytes -= entry.getCharged();
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    /* JADX INFO: compiled from: WebDownloads.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0005H\u0002J.\u0010(\u001a\u00020\u00052\b\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0005J\u0010\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0011X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050$X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/mibot/cap/web/WebDownloads$Companion;", "", "<init>", "()V", DebugCoroutineInfoImplKt.RUNNING, "", "DONE", "FAILED", "TOO_LARGE", "UNSAFE_PATH", "BLOCKED_ADDRESS", "BLOCKED_REDIRECT", "DOWNLOAD_LIMIT", "TIMED_OUT", "NETWORK_ERROR", "TLS_ERROR", "MAX_ERROR_DETAIL", "", "MAX_REDIRECTS", "MAX_NAME_CHARS", "TAG", "DIR", "SANDBOX_DIR", "BUFFER", "MAX_SAME_NAME", "MAX_NAME_BYTES", "MAX_EXT_BYTES", "FALLBACK", "NAMING_POLL_MS", "", "FILENAME_STAR", "Lkotlin/text/Regex;", "FILENAME_QUOTED", "FILENAME_TOKEN", "UNSAFE_CHARS", "MIME_EXT", "", "decodeDataPayload", "", "payload", "fileName", "contentDisposition", ImagesContract.URL, "mime", "suggested", "clean", "raw", "fitBytes", HintConstants.AUTOFILL_HINT_NAME, "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private static final int decodeDataPayload$hex(char c) {
            if ('0' <= c && c < ':') {
                return c - '0';
            }
            if ('a' <= c && c < 'g') {
                return (c - 'a') + 10;
            }
            if ('A' <= c && c < 'G') {
                return (c - 'A') + 10;
            }
            return -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final byte[] decodeDataPayload(String payload) {
            ByteArrayOutputStream out = new ByteArrayOutputStream(payload.length());
            int start = 0;
            while (start < payload.length()) {
                if (payload.charAt(start) != '%') {
                    int it = StringsKt.indexOf$default((CharSequence) payload, '%', start, false, 4, (Object) null);
                    if (it < 0) {
                        it = payload.length();
                    }
                    String strSubstring = payload.substring(start, it);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    byte[] bytes = strSubstring.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    out.write(bytes);
                    start = it;
                } else {
                    boolean z = false;
                    if (!(start + 2 < payload.length())) {
                        throw new IllegalArgumentException("incomplete percent escape".toString());
                    }
                    int high = decodeDataPayload$hex(payload.charAt(start + 1));
                    int low = decodeDataPayload$hex(payload.charAt(start + 2));
                    if (high >= 0 && low >= 0) {
                        z = true;
                    }
                    if (!z) {
                        throw new IllegalArgumentException("invalid percent escape".toString());
                    }
                    out.write((high << 4) | low);
                    start += 3;
                }
            }
            byte[] byteArray = out.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            return byteArray;
        }

        public static /* synthetic */ String fileName$default(Companion companion, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 8) != 0) {
                str4 = null;
            }
            return companion.fileName(str, str2, str3, str4);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0080  */
        /* JADX WARN: Code duplicated, block: B:26:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
        public final String fileName(String contentDisposition, String url, String mime, String suggested) {
            String strReplace;
            Object objM13175constructorimpl;
            String fromUrl;
            String strSubstringBefore$default;
            String string;
            String it;
            Object objM13175constructorimpl2;
            MatchResult matchResultFind$default;
            MatchResult matchResultFind$default2;
            List<String> groupValues;
            List<String> groupValues2;
            String str;
            Object objM13175constructorimpl3;
            Intrinsics.checkNotNullParameter(url, "url");
            String lowerCase = null;
            if (contentDisposition != null) {
                MatchResult m = Regex.find$default(WebDownloads.FILENAME_STAR, contentDisposition, 0, 2, null);
                if (m != null) {
                    String str2 = m.getGroupValues().get(1);
                    if (StringsKt.isBlank(str2)) {
                        str2 = ACRAConstants.UTF8;
                    }
                    String charset = str2;
                    Companion companion = WebDownloads.INSTANCE;
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(URLDecoder.decode(StringsKt.replace$default(StringsKt.trim((CharSequence) m.getGroupValues().get(2)).toString(), "+", "%2B", false, 4, (Object) null), charset));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM13175constructorimpl3 = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl3)) {
                        objM13175constructorimpl3 = null;
                    }
                    strReplace = (String) objM13175constructorimpl3;
                    if (strReplace == null) {
                        matchResultFind$default = Regex.find$default(WebDownloads.FILENAME_QUOTED, contentDisposition, 0, 2, null);
                        if (matchResultFind$default != null || (groupValues2 = matchResultFind$default.getGroupValues()) == null || (str = groupValues2.get(1)) == null) {
                            matchResultFind$default2 = Regex.find$default(WebDownloads.FILENAME_TOKEN, contentDisposition, 0, 2, null);
                            if (matchResultFind$default2 != null || (groupValues = matchResultFind$default2.getGroupValues()) == null) {
                                strReplace = null;
                            } else {
                                strReplace = groupValues.get(1);
                            }
                        } else {
                            strReplace = new Regex("\\\\(.)").replace(str, "$1");
                        }
                    }
                } else {
                    matchResultFind$default = Regex.find$default(WebDownloads.FILENAME_QUOTED, contentDisposition, 0, 2, null);
                    if (matchResultFind$default != null) {
                        matchResultFind$default2 = Regex.find$default(WebDownloads.FILENAME_TOKEN, contentDisposition, 0, 2, null);
                        if (matchResultFind$default2 != null) {
                            strReplace = null;
                        } else {
                            strReplace = null;
                        }
                    } else {
                        matchResultFind$default2 = Regex.find$default(WebDownloads.FILENAME_TOKEN, contentDisposition, 0, 2, null);
                        if (matchResultFind$default2 != null) {
                            strReplace = null;
                        } else {
                            strReplace = null;
                        }
                    }
                }
            } else {
                strReplace = null;
            }
            String fromHeader = strReplace;
            try {
                Result.Companion companion4 = Result.INSTANCE;
                Companion companion5 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(new URI(url).getRawPath());
            } catch (Throwable th2) {
                Result.Companion companion6 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String str3 = (String) objM13175constructorimpl;
            if (str3 == null || (it = StringsKt.substringAfterLast$default(str3, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null)) == null) {
                fromUrl = null;
            } else {
                Companion companion7 = WebDownloads.INSTANCE;
                try {
                    Result.Companion companion8 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(URLDecoder.decode(StringsKt.replace$default(it, "+", "%2B", false, 4, (Object) null), ACRAConstants.UTF8));
                } catch (Throwable th3) {
                    Result.Companion companion9 = Result.INSTANCE;
                    objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th3));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl2)) {
                    objM13175constructorimpl2 = null;
                }
                fromUrl = (String) objM13175constructorimpl2;
            }
            String strClean = clean(fromHeader == null ? "" : fromHeader);
            if (strClean.length() == 0) {
                strClean = WebDownloads.INSTANCE.clean(suggested == null ? "" : suggested);
            }
            String strClean2 = strClean;
            if (strClean2.length() == 0) {
                strClean2 = WebDownloads.INSTANCE.clean(fromUrl != null ? fromUrl : "");
            }
            String str4 = strClean2;
            if (str4.length() == 0) {
                str4 = WebDownloads.FALLBACK;
            }
            Object name = str4;
            if (!StringsKt.contains$default((CharSequence) name, '.', false, 2, (Object) null)) {
                Map map = WebDownloads.MIME_EXT;
                if (mime != null && (strSubstringBefore$default = StringsKt.substringBefore$default(mime, ';', (String) null, 2, (Object) null)) != null && (string = StringsKt.trim((CharSequence) strSubstringBefore$default).toString()) != null) {
                    lowerCase = string.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                String it2 = (String) map.get(lowerCase);
                if (it2 != null) {
                    name = name + "." + it2;
                }
            }
            return fitBytes((String) name);
        }

        private final String clean(String raw) {
            String last = StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(raw, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null), '\\', (String) null, 2, (Object) null);
            boolean z = true;
            String it = StringsKt.trim((CharSequence) StringsKt.trimStart(StringsKt.trim((CharSequence) WebDownloads.UNSAFE_CHARS.replace(last, "")).toString(), '.')).toString();
            if (!Intrinsics.areEqual(it, ".") && !Intrinsics.areEqual(it, "..")) {
                z = false;
            }
            String str = z ? null : it;
            return str == null ? "" : str;
        }

        private static final int fitBytes$chars(String t) {
            return t.codePointCount(0, t.length());
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0043  */
        private final String fitBytes(String name) {
            boolean z;
            byte[] bytes = name.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            if (bytes.length <= 200 && fitBytes$chars(name) <= 80) {
                return name;
            }
            String it = StringsKt.substringAfterLast(name, '.', "");
            if (it.length() > 0) {
                byte[] bytes2 = it.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                if (bytes2.length <= 20) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!z) {
                it = null;
            }
            String str = it != null ? "." + it : null;
            String ext = str != null ? str : "";
            String base = StringsKt.removeSuffix(name, (CharSequence) ext);
            while (true) {
                byte[] bytes3 = (base + ext).getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                if (bytes3.length <= 200 && fitBytes$chars(base + ext) <= 80) {
                    break;
                }
                if (!(base.length() > 0)) {
                    break;
                }
                String strSubstring = base.substring(0, base.offsetByCodePoints(base.length(), -1));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                base = strSubstring;
            }
            String str2 = base + ext;
            if (str2.length() == 0) {
                str2 = WebDownloads.FALLBACK;
            }
            return str2;
        }
    }
}
