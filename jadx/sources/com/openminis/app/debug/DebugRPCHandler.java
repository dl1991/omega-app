package com.openminis.app.debug;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.CalendarContract;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.View;
import androidx.autofill.HintConstants;
import androidx.browser.trusted.sharing.ShareTarget;
import androidx.core.app.NotificationCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.android.gms.common.internal.ImagesContract;
import com.mibot.cap.phone.a11y.SystemPickers;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.phone.shell.ShellService;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.mcp.McpRpc;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.AppBuildInfo;
import com.openminis.app.BuildConfig;
import com.openminis.app.MinisApp;
import com.openminis.app.config.ConfigBridge;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.UpdateChecker;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.ExecutionCoordinator;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.sandbox.PRootKernel;
import com.openminis.app.sandbox.RootfsManager;
import com.openminis.app.sandbox.ShellExecutionStrategy;
import com.openminis.app.sandbox.offload.CalendarOffloadHandler;
import com.openminis.app.sandbox.offload.ModelUseOffloadHandler;
import com.openminis.app.sandbox.offload.SessionsOffloadHandler;
import com.openminis.app.sandbox.offload.ShizukuOffloadHandler;
import com.openminis.app.speech.RecognitionError;
import com.openminis.app.speech.SpeechRecognitionManager;
import com.openminis.app.terminal.MinisOpenUrlBroker;
import com.openminis.app.terminal.MinisUrlMarker;
import com.openminis.app.ui.chat.ToolDurationWire;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import com.openminis.app.ui.chat.share.ChatShareDebugRpc;
import com.openminis.app.ui.chat.voice.VoiceSendGate;
import com.openminis.app.ui.components.ModelSearch;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DebugRPCHandler.kt */
/* JADX INFO: loaded from: classes27.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b.\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0001ZB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u000eJ\b\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0016\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010 \u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010!\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u00072\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'H\u0002J\u0010\u0010)\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010*\u001a\u00020\rH\u0002J\u0010\u0010+\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u000e\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00130-H\u0002J\u0010\u0010.\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010/\u001a\u00020\u00072\u0006\u00100\u001a\u00020\u0013H\u0002J\u0010\u00101\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u00102\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u00103\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u00104\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0010\u00105\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u00106\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0010\u00107\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020\rH\u0002J\u0010\u0010:\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010;\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010<\u001a\u00020\rH\u0002J\u001a\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00012\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010@\u001a\u00020\u00072\u0006\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020\u0007J\"\u0010C\u001a\u00020\u00072\u0006\u0010A\u001a\u00020'2\u0006\u0010B\u001a\u00020\u00072\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u0002J\u0010\u0010D\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010E\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u000e\u0010F\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010GJ\u0016\u0010H\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0010\u0010I\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010J\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u0010K\u001a\u00020#2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u0010L\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0016\u0010M\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\b\u0010N\u001a\u00020\rH\u0002J\u0010\u0010O\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010P\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0015J\u0010\u0010Q\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010R\u001a\u00020\rH\u0002J\u0010\u0010S\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010T\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010U\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010V\u001a\u00020\r2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00070-H\u0002J\u0010\u0010X\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010Y\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/openminis/app/debug/DebugRPCHandler;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "", "json", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "method", "params", "Lorg/json/JSONObject;", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleAppInfo", "dirSize", "", "dir", "Ljava/io/File;", "handleScreenshot", "(Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureActivityScreenshot", "Landroid/graphics/Bitmap;", MainScreenWatch.KEY_ACTIVITY, "Landroid/app/Activity;", "scale", "", "(Landroid/app/Activity;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canvasCapture", "view", "Landroid/view/View;", "handleLS", "handleRawLS", "listFlat", "Lorg/json/JSONArray;", "listRecursive", "virtualPath", "maxDepth", "", "depth", "handleReadFile", "handleLogsList", "handleLogsRead", "crashFiles", "", "handleCrashList", "crashSummary", "f", "handleCrashRead", "handleTap", "handleScroll", "handleInputText", "handleVoiceInjectFailedAudio", "handleSetClipboard", "handleLLMRequests", "formatLLMRequestsText", "raw", "handleAgentTrace", "handleLogsSetEnabled", "metaObject", "successResponse", "result", "id", "errorJSON", "code", "message", "errorResponse", "handleFetch", "handleShellExecute", "handleUpdateCheck", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleUpdateDownload", "handleUpdateInstall", "handleViewTree", "handleSearch", "handleInspect", "handleHighlight", "handleCloudSync", "handleWriteFile", "handleScreenshotCapture", "handleScreenshotGet", "handlePermissionsList", "handleShizukuExec", "handleModelUseExec", "handleCalendarExec", "calendarDebugLocal", "argv", "handleSessionsExec", "handleMinisConfigExec", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DebugRPCHandler {
    private static WeakReference<Activity> currentActivity;
    private final Context context;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Regex CRASH_NAME = new Regex("^(native-)?crash-.*\\.log$");

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0, 0}, l = {64}, m = "handle", n = {"this", "id"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handle(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleHighlight$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {}, l = {1137}, m = "handleHighlight", n = {}, s = {})
    static final class C15671 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15671(Continuation<? super C15671> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleHighlight(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleInputText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0}, l = {694}, m = "handleInputText", n = {"text"}, s = {"L$0"})
    static final class C15681 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15681(Continuation<? super C15681> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleInputText(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleInspect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0}, l = {1125}, m = "handleInspect", n = {"address"}, s = {"L$0"})
    static final class C15701 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C15701(Continuation<? super C15701> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleInspect(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleScreenshot$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {}, l = {297}, m = "handleScreenshot", n = {}, s = {})
    static final class C15721 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15721(Continuation<? super C15721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleScreenshot(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleScreenshotCapture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {}, l = {1226}, m = "handleScreenshotCapture", n = {}, s = {})
    static final class C15731 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15731(Continuation<? super C15731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleScreenshotCapture(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleScroll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0, 0, 0, 0}, l = {648}, m = "handleScroll", n = {"x", "y", "deltaX", "deltaY"}, s = {"F$0", "F$1", "F$2", "F$3"})
    static final class C15741 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        float F$3;
        int label;
        /* synthetic */ Object result;

        C15741(Continuation<? super C15741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleScroll(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleSetClipboard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0, 0, 1}, l = {757, 765}, m = "handleSetClipboard", n = {"this", "text", "text"}, s = {"L$0", "L$1", "L$0"})
    static final class C15761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C15761(Continuation<? super C15761> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleSetClipboard(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleShellExecute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0, 0, 0, 0}, l = {1009}, m = "handleShellExecute", n = {"session", "requested", "previousStrategy", "capturedUrls"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class C15781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15781(Continuation<? super C15781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleShellExecute(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleTap$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {0, 0}, l = {617}, m = "handleTap", n = {"x", "y"}, s = {"F$0", "F$1"})
    static final class C15791 extends ContinuationImpl {
        float F$0;
        float F$1;
        int label;
        /* synthetic */ Object result;

        C15791(Continuation<? super C15791> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleTap(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleUpdateCheck$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {}, l = {1040}, m = "handleUpdateCheck", n = {}, s = {})
    static final class C15811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15811(Continuation<? super C15811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleUpdateCheck(this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleUpdateDownload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {}, l = {1070}, m = "handleUpdateDownload", n = {}, s = {})
    static final class C15821 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15821(Continuation<? super C15821> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleUpdateDownload(null, this);
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleViewTree$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler", f = "DebugRPCHandler.kt", i = {}, l = {1105}, m = "handleViewTree", n = {}, s = {})
    static final class C15831 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C15831(Continuation<? super C15831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DebugRPCHandler.this.handleViewTree(null, this);
        }
    }

    public DebugRPCHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/openminis/app/debug/DebugRPCHandler$Companion;", "", "<init>", "()V", "currentActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "getCurrentActivity", "()Ljava/lang/ref/WeakReference;", "setCurrentActivity", "(Ljava/lang/ref/WeakReference;)V", "CRASH_NAME", "Lkotlin/text/Regex;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WeakReference<Activity> getCurrentActivity() {
            return DebugRPCHandler.currentActivity;
        }

        public final void setCurrentActivity(WeakReference<Activity> weakReference) {
            DebugRPCHandler.currentActivity = weakReference;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handle(String json, Continuation<? super String> continuation) {
        AnonymousClass1 anonymousClass1;
        DebugRPCHandler debugRPCHandler;
        Exception e;
        Object id;
        RPCException e2;
        Object objDispatch;
        String message;
        String message2;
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
                try {
                    JSONObject parsed = new JSONObject(json);
                    Object id2 = parsed.opt("id");
                    String jsonrpc = parsed.optString("jsonrpc");
                    if (!Intrinsics.areEqual(jsonrpc, "2.0")) {
                        return errorResponse(McpRpc.INVALID_REQUEST, "Invalid Request: missing jsonrpc 2.0", id2);
                    }
                    String method = parsed.optString("method");
                    Intrinsics.checkNotNull(method);
                    if (method.length() == 0) {
                        return errorResponse(McpRpc.INVALID_REQUEST, "Invalid Request: missing method", id2);
                    }
                    JSONObject params = parsed.optJSONObject("params");
                    if (params == null) {
                        params = new JSONObject();
                    }
                    try {
                        anonymousClass1.L$0 = this;
                        anonymousClass1.L$1 = id2;
                        anonymousClass1.label = 1;
                        objDispatch = dispatch(method, params, anonymousClass1);
                        if (objDispatch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        debugRPCHandler = this;
                        id = id2;
                        Object result = objDispatch;
                        return debugRPCHandler.successResponse(result, id);
                    } catch (RPCException e3) {
                        debugRPCHandler = this;
                        e2 = e3;
                        id = id2;
                        int code = e2.getCode();
                        message2 = e2.getMessage();
                        if (message2 == null) {
                            message2 = "Unknown error";
                        }
                        return debugRPCHandler.errorResponse(code, message2, id);
                    } catch (Exception e4) {
                        debugRPCHandler = this;
                        e = e4;
                        id = id2;
                        message = e.getMessage();
                        if (message == null) {
                            message = "Internal error";
                        }
                        return debugRPCHandler.errorResponse(-32000, message, id);
                    }
                } catch (Exception e5) {
                    return errorResponse(McpRpc.PARSE_ERROR, "Parse error", null);
                }
            case 1:
                id = anonymousClass1.L$1;
                debugRPCHandler = (DebugRPCHandler) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objDispatch = $result;
                    Object result2 = objDispatch;
                    return debugRPCHandler.successResponse(result2, id);
                } catch (RPCException e6) {
                    e2 = e6;
                    int code2 = e2.getCode();
                    message2 = e2.getMessage();
                    if (message2 == null) {
                        message2 = "Unknown error";
                    }
                    return debugRPCHandler.errorResponse(code2, message2, id);
                } catch (Exception e7) {
                    e = e7;
                    message = e.getMessage();
                    if (message == null) {
                        message = "Internal error";
                    }
                    return debugRPCHandler.errorResponse(-32000, message, id);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object dispatch(String method, JSONObject params, Continuation<Object> continuation) throws JSONException, RPCException {
        if (Intrinsics.areEqual(method, "rpc.discover")) {
            return DebugMethodRegistry.INSTANCE.discover();
        }
        if (Intrinsics.areEqual(method, "debug.appInfo")) {
            return handleAppInfo();
        }
        if (Intrinsics.areEqual(method, "debug.limits.get")) {
            return LoadTestDebugMethods.INSTANCE.limitsGet();
        }
        if (Intrinsics.areEqual(method, "debug.limits.set")) {
            return LoadTestDebugMethods.INSTANCE.limitsSet(params);
        }
        if (Intrinsics.areEqual(method, "debug.loadtest.snapshot")) {
            return LoadTestDebugMethods.INSTANCE.snapshot(this.context);
        }
        if (Intrinsics.areEqual(method, "debug.loadtest.seedSession")) {
            return LoadTestDebugMethods.INSTANCE.seedSession(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.screenshot")) {
            return handleScreenshot(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.ls")) {
            return handleLS(params);
        }
        if (Intrinsics.areEqual(method, "debug.rawLs")) {
            return handleRawLS(params);
        }
        if (Intrinsics.areEqual(method, "debug.readFile")) {
            return handleReadFile(params);
        }
        if (Intrinsics.areEqual(method, "debug.logs.list")) {
            return handleLogsList();
        }
        if (Intrinsics.areEqual(method, "debug.backup.export")) {
            return BackupDebugMethods.INSTANCE.backupExport(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.backup.restore")) {
            return BackupDebugMethods.INSTANCE.backupRestore(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.backup.upload")) {
            return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(params, null), continuation);
        }
        if (Intrinsics.areEqual(method, "debug.backup.remotes.addWebdav")) {
            return BackupDebugMethods.INSTANCE.remotesAddWebdav(this.context, params);
        }
        if (Intrinsics.areEqual(method, "debug.backup.remotes.remove")) {
            return BackupDebugMethods.INSTANCE.remotesRemove(this.context, params);
        }
        if (NetDebugMethods.INSTANCE.getNames().contains(method)) {
            return NetDebugMethods.INSTANCE.dispatch(this.context, method, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.subAgents.list")) {
            return BackupDebugMethods.INSTANCE.subAgentsList(this.context);
        }
        if (Intrinsics.areEqual(method, "debug.subAgents.upsert")) {
            return BackupDebugMethods.INSTANCE.subAgentsUpsert(this.context, params);
        }
        if (Intrinsics.areEqual(method, "debug.subAgents.delete")) {
            return BackupDebugMethods.INSTANCE.subAgentsDelete(this.context, params);
        }
        if (Intrinsics.areEqual(method, "debug.logs.read")) {
            return handleLogsRead(params);
        }
        if (Intrinsics.areEqual(method, "debug.logs.setEnabled")) {
            return handleLogsSetEnabled(params);
        }
        if (Intrinsics.areEqual(method, "debug.crash.list")) {
            return handleCrashList(params);
        }
        if (Intrinsics.areEqual(method, "debug.crash.read")) {
            return handleCrashRead(params);
        }
        if (Intrinsics.areEqual(method, "debug.tap")) {
            return handleTap(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.scroll")) {
            return handleScroll(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.inputText")) {
            return handleInputText(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.setClipboard")) {
            return handleSetClipboard(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.voice.injectFailedAudio")) {
            return handleVoiceInjectFailedAudio(params);
        }
        if (Intrinsics.areEqual(method, "debug.llmRequests")) {
            return handleLLMRequests(params);
        }
        if (Intrinsics.areEqual(method, "debug.llmRequests.clear")) {
            LLMRequestLog.INSTANCE.clear();
            JSONObject jSONObjectPut = new JSONObject().put("cleared", true);
            Intrinsics.checkNotNull(jSONObjectPut);
            return jSONObjectPut;
        }
        if (Intrinsics.areEqual(method, "debug.agentTrace")) {
            return handleAgentTrace(params);
        }
        if (Intrinsics.areEqual(method, "debug.fetch")) {
            return handleFetch(params);
        }
        if (Intrinsics.areEqual(method, "debug.shellExecute")) {
            return handleShellExecute(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.update.check")) {
            return handleUpdateCheck(continuation);
        }
        if (Intrinsics.areEqual(method, "debug.update.download")) {
            return handleUpdateDownload(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.update.install")) {
            return handleUpdateInstall(params);
        }
        if (Intrinsics.areEqual(method, "debug.permissions.list")) {
            return handlePermissionsList();
        }
        if (Intrinsics.areEqual(method, "debug.viewTree")) {
            return handleViewTree(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.search")) {
            return handleSearch(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.inspect")) {
            return handleInspect(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.highlight")) {
            return handleHighlight(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.cloudSync")) {
            return handleCloudSync();
        }
        if (Intrinsics.areEqual(method, "debug.writeFile")) {
            return handleWriteFile(params);
        }
        if (Intrinsics.areEqual(method, "debug.screenshot.capture")) {
            return handleScreenshotCapture(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.screenshot.list")) {
            return DebugScreenshotRing.INSTANCE.listJson();
        }
        if (Intrinsics.areEqual(method, "debug.screenshot.get")) {
            return handleScreenshotGet(params);
        }
        if (Intrinsics.areEqual(method, "debug.screenshot.clear")) {
            JSONObject jSONObjectPut2 = new JSONObject().put("cleared", DebugScreenshotRing.INSTANCE.clearAll());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            return jSONObjectPut2;
        }
        if (Intrinsics.areEqual(method, "debug.browser.listTabs")) {
            return BrowserDebugMethods.INSTANCE.listTabs(this.context);
        }
        if (Intrinsics.areEqual(method, "debug.browser.pageInfo")) {
            return BrowserDebugMethods.INSTANCE.pageInfo(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.browser.executeJS")) {
            return BrowserDebugMethods.INSTANCE.executeJS(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.browser.getReadable")) {
            return BrowserDebugMethods.INSTANCE.getReadable(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.browser.getText")) {
            return BrowserDebugMethods.INSTANCE.getText(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.browser.screenshot")) {
            return BrowserDebugMethods.INSTANCE.screenshot(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.browser.cookies")) {
            return BrowserDebugMethods.INSTANCE.cookies(params, continuation);
        }
        if (Intrinsics.areEqual(method, "provider.types")) {
            return ProviderDebugMethods.INSTANCE.types();
        }
        if (Intrinsics.areEqual(method, "provider.instances.list")) {
            return ProviderDebugMethods.INSTANCE.instancesList(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.models.list")) {
            return ProviderDebugMethods.INSTANCE.modelsList(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.groups.list")) {
            return ProviderDebugMethods.INSTANCE.groupsList(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.quickTest")) {
            return ProviderDebugMethods.INSTANCE.quickTest(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "provider.export")) {
            return ProviderDebugMethods.INSTANCE.export(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.import")) {
            return ProviderDebugMethods.INSTANCE.m9683import(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.instances.create")) {
            return ProviderMutationMethods.INSTANCE.instancesCreate(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.instances.update")) {
            return ProviderMutationMethods.INSTANCE.instancesUpdate(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.instances.delete")) {
            return ProviderMutationMethods.INSTANCE.instancesDelete(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.instances.test")) {
            return ProviderMutationMethods.INSTANCE.instancesTest(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "provider.models.add")) {
            return ProviderMutationMethods.INSTANCE.modelsAdd(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.models.update")) {
            return ProviderMutationMethods.INSTANCE.modelsUpdate(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.models.delete")) {
            return ProviderMutationMethods.INSTANCE.modelsDelete(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.models.refresh")) {
            return ProviderMutationMethods.INSTANCE.modelsRefresh(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "provider.models.setAgentLoop")) {
            return ProviderMutationMethods.INSTANCE.modelsSetAgentLoop(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.groups.create")) {
            return ProviderMutationMethods.INSTANCE.groupsCreate(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.groups.update")) {
            return ProviderMutationMethods.INSTANCE.groupsUpdate(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.groups.delete")) {
            return ProviderMutationMethods.INSTANCE.groupsDelete(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.groups.setDefault")) {
            return ProviderMutationMethods.INSTANCE.groupsSetDefault(this.context, params);
        }
        if (Intrinsics.areEqual(method, "provider.groups.setAgentLoop")) {
            return ProviderMutationMethods.INSTANCE.groupsSetAgentLoop(this.context, params);
        }
        if (Intrinsics.areEqual(method, "chat.sessions.list")) {
            return ChatDebugMethods.INSTANCE.sessionsList(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.sessions.get")) {
            return ChatDebugMethods.INSTANCE.sessionsGet(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.sessions.usage")) {
            return ChatDebugMethods.INSTANCE.sessionsUsage(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.messages.list")) {
            return ChatDebugMethods.INSTANCE.messagesList(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.models.list")) {
            return ChatDebugMethods.INSTANCE.modelsList(this.context, params);
        }
        if (Intrinsics.areEqual(method, "chat.prompt")) {
            return ChatMutationMethods.INSTANCE.prompt(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.uiPrompt")) {
            return ChatMutationMethods.INSTANCE.uiPrompt(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.chat.usageHint")) {
            return UsageHintDebugMethods.INSTANCE.show(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.retry")) {
            return ChatMutationMethods.INSTANCE.retry(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.rerunFromToolBlock")) {
            return ChatMutationMethods.INSTANCE.rerunFromToolBlock(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.session.status")) {
            return ChatMutationMethods.INSTANCE.status(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.session.cancel")) {
            return ChatMutationMethods.INSTANCE.cancel(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.session.selectModel")) {
            return ChatMutationMethods.INSTANCE.selectModel(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.session.delete")) {
            return ChatMutationMethods.INSTANCE.delete(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "scheduled.runAgentChild")) {
            return ChatMutationMethods.INSTANCE.runScheduledAgentChild(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.compact.before")) {
            return ChatMutationMethods.INSTANCE.compactBefore(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.compact.markers.list")) {
            return ChatMutationMethods.INSTANCE.compactMarkersList(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "chat.compact.revert")) {
            return ChatMutationMethods.INSTANCE.compactRevert(this.context, params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.shizuku.exec")) {
            return handleShizukuExec(params);
        }
        if (Intrinsics.areEqual(method, "debug.chatShare.openPicker")) {
            return ChatShareDebugRpc.INSTANCE.openPicker(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.chatExport.render")) {
            return ChatShareDebugRpc.INSTANCE.render(params, continuation);
        }
        if (Intrinsics.areEqual(method, "debug.modelUse.exec")) {
            return handleModelUseExec(params);
        }
        if (Intrinsics.areEqual(method, "debug.sessions.exec")) {
            return handleSessionsExec(params);
        }
        if (Intrinsics.areEqual(method, "debug.calendar.exec")) {
            return handleCalendarExec(params);
        }
        if (Intrinsics.areEqual(method, "debug.minisConfig.exec")) {
            return handleMinisConfigExec(params);
        }
        throw new RPCException(McpRpc.METHOD_NOT_FOUND, "Method not found: " + method + ". Call 'rpc.discover' to list available methods.");
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$dispatch$2, reason: invalid class name */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler$dispatch$2", f = "DebugRPCHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
        final /* synthetic */ JSONObject $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(JSONObject jSONObject, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$params = jSONObject;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugRPCHandler.this.new AnonymousClass2(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return BackupDebugMethods.INSTANCE.backupUpload(DebugRPCHandler.this.context, this.$params);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final JSONObject handleAppInfo() throws JSONException {
        File filesDir = this.context.getFilesDir();
        JSONObject $this$handleAppInfo_u24lambda_u241 = new JSONObject();
        $this$handleAppInfo_u24lambda_u241.put("platform", SystemPickers.SYSTEM_PACKAGE);
        $this$handleAppInfo_u24lambda_u241.put("sdkVersion", Build.VERSION.SDK_INT);
        $this$handleAppInfo_u24lambda_u241.put("device", Build.MANUFACTURER + StringUtils.SPACE + Build.MODEL);
        $this$handleAppInfo_u24lambda_u241.put("androidVersion", Build.VERSION.RELEASE);
        $this$handleAppInfo_u24lambda_u241.put("prootBooted", PRootKernel.INSTANCE.isBooted());
        $this$handleAppInfo_u24lambda_u241.put("filesDir", filesDir.getAbsolutePath());
        $this$handleAppInfo_u24lambda_u241.put("logFiles", AppLogger.INSTANCE.listLogFiles().size());
        $this$handleAppInfo_u24lambda_u241.put("totalLogSize", AppLogger.INSTANCE.totalSize());
        JSONObject $this$handleAppInfo_u24lambda_u241_u24lambda_u240 = new JSONObject();
        Intrinsics.checkNotNull(filesDir);
        $this$handleAppInfo_u24lambda_u241_u24lambda_u240.put("filesDir", dirSize(filesDir));
        $this$handleAppInfo_u24lambda_u241_u24lambda_u240.put(Routes.SESSION_LIST, dirSize(new File(filesDir, SessionStorage.SESSIONS_DIR)));
        $this$handleAppInfo_u24lambda_u241_u24lambda_u240.put("global", dirSize(new File(filesDir, "minis-global")));
        Unit unit = Unit.INSTANCE;
        $this$handleAppInfo_u24lambda_u241.put("diskUsage", $this$handleAppInfo_u24lambda_u241_u24lambda_u240);
        return $this$handleAppInfo_u24lambda_u241;
    }

    private final long dirSize(File dir) {
        return SessionStorage.INSTANCE.directorySize(dir);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handleScreenshot(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15721 c15721;
        Activity activity;
        Object objWithContext;
        if (continuation instanceof C15721) {
            c15721 = (C15721) continuation;
            if ((c15721.label & Integer.MIN_VALUE) != 0) {
                c15721.label -= Integer.MIN_VALUE;
            } else {
                c15721 = new C15721(continuation);
            }
        } else {
            c15721 = new C15721(continuation);
        }
        Object $result = c15721.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15721.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                float scale = (float) params.optDouble("scale", 1.0d);
                WeakReference<Activity> weakReference = currentActivity;
                if (weakReference == null || (activity = weakReference.get()) == null) {
                    throw new RPCException(-32000, "No active Activity for screenshot");
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                DebugRPCHandler$handleScreenshot$bitmap$1 debugRPCHandler$handleScreenshot$bitmap$1 = new DebugRPCHandler$handleScreenshot$bitmap$1(this, activity, scale, null);
                c15721.label = 1;
                objWithContext = BuildersKt.withContext(main, debugRPCHandler$handleScreenshot$bitmap$1, c15721);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Bitmap bitmap = (Bitmap) objWithContext;
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, baos);
        bitmap.recycle();
        byte[] pngBytes = baos.toByteArray();
        String base64 = Base64.encodeToString(pngBytes, 2);
        JSONObject $this$handleScreenshot_u24lambda_u242 = new JSONObject();
        $this$handleScreenshot_u24lambda_u242.put("base64", base64);
        $this$handleScreenshot_u24lambda_u242.put("size", pngBytes.length);
        $this$handleScreenshot_u24lambda_u242.put("encoding", "png");
        return $this$handleScreenshot_u24lambda_u242;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object captureActivityScreenshot(Activity activity, final float scale, Continuation<? super Bitmap> continuation) {
        CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellable$iv.initCancellability();
        final CancellableContinuationImpl cont = cancellable$iv;
        final View rootView = activity.getWindow().getDecorView().getRootView();
        int width = RangesKt.coerceAtLeast((int) (rootView.getWidth() * scale), 1);
        int height = RangesKt.coerceAtLeast((int) (rootView.getHeight() * scale), 1);
        final Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        PixelCopy.request(activity.getWindow(), bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.openminis.app.debug.DebugRPCHandler$captureActivityScreenshot$2$1
            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
            public final void onPixelCopyFinished(int result) {
                if (result == 0) {
                    CancellableContinuation<Bitmap> cancellableContinuation = cont;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m13175constructorimpl(bitmap));
                    return;
                }
                CancellableContinuation<Bitmap> cancellableContinuation2 = cont;
                DebugRPCHandler debugRPCHandler = this;
                View view = rootView;
                Intrinsics.checkNotNull(view);
                Bitmap bitmapCanvasCapture = debugRPCHandler.canvasCapture(view, scale);
                Result.Companion companion2 = Result.INSTANCE;
                cancellableContinuation2.resumeWith(Result.m13175constructorimpl(bitmapCanvasCapture));
            }
        }, new Handler(Looper.getMainLooper()));
        Object result = cancellable$iv.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap canvasCapture(View view, float scale) {
        int width = RangesKt.coerceAtLeast((int) (view.getWidth() * scale), 1);
        int height = RangesKt.coerceAtLeast((int) (view.getHeight() * scale), 1);
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmap);
        if (!(scale == 1.0f)) {
            canvas.scale(scale, scale);
        }
        view.draw(canvas);
        return bitmap;
    }

    private final Object handleLS(JSONObject params) throws RPCException {
        String path = params.optString("path", "/");
        Intrinsics.checkNotNull(path);
        if (StringsKt.contains$default((CharSequence) path, (CharSequence) "..", false, 2, (Object) null)) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid path: '..' not allowed");
        }
        boolean recursive = params.optBoolean("recursive", false);
        int maxDepth = params.optInt("maxDepth", 3);
        File hostFile = PRootKernel.INSTANCE.resolveHostPath(path);
        if (hostFile == null) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Cannot resolve path: " + path);
        }
        if (!hostFile.isDirectory()) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Not a directory: " + path);
        }
        if (recursive) {
            return listRecursive(hostFile, path, maxDepth, 0);
        }
        return listFlat(hostFile);
    }

    private final Object handleRawLS(JSONObject params) throws JSONException, RPCException {
        JSONArray jSONArrayListFlat;
        String subPath = params.optString("path", SessionStorage.SESSIONS_DIR);
        Intrinsics.checkNotNull(subPath);
        if (StringsKt.contains$default((CharSequence) subPath, (CharSequence) "..", false, 2, (Object) null)) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid path: '..' not allowed");
        }
        boolean recursive = params.optBoolean("recursive", true);
        int maxDepth = params.optInt("maxDepth", 4);
        File base = this.context.getFilesDir();
        File target = ((subPath.length() == 0) || Intrinsics.areEqual(subPath, "/")) ? base : new File(base, subPath);
        if (!target.exists()) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Not found: " + target.getAbsolutePath());
        }
        if (!target.isDirectory()) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Not a directory: " + target.getAbsolutePath());
        }
        JSONObject root = new JSONObject();
        root.put("root", target.getAbsolutePath());
        if (recursive) {
            Intrinsics.checkNotNull(target);
            String absolutePath = target.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            jSONArrayListFlat = listRecursive(target, absolutePath, maxDepth, 0);
        } else {
            Intrinsics.checkNotNull(target);
            jSONArrayListFlat = listFlat(target);
        }
        root.put("entries", jSONArrayListFlat);
        return root;
    }

    private final JSONArray listFlat(File dir) throws JSONException {
        File[] files = dir.listFiles();
        if (files == null) {
            return new JSONArray();
        }
        JSONArray array = new JSONArray();
        for (File file : ArraysKt.sortedWith(files, new Comparator() { // from class: com.openminis.app.debug.DebugRPCHandler$listFlat$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t;
                File it2 = (File) t2;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        })) {
            JSONObject $this$listFlat_u24lambda_u245 = new JSONObject();
            $this$listFlat_u24lambda_u245.put(HintConstants.AUTOFILL_HINT_NAME, file.getName());
            $this$listFlat_u24lambda_u245.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, file.isDirectory() ? "directory" : "file");
            $this$listFlat_u24lambda_u245.put("size", file.length());
            $this$listFlat_u24lambda_u245.put("modified", file.lastModified());
            array.put($this$listFlat_u24lambda_u245);
        }
        return array;
    }

    private final JSONArray listRecursive(File dir, String virtualPath, int maxDepth, int depth) throws JSONException {
        List<File> files;
        String name;
        StringBuilder sbAppend;
        JSONArray array = new JSONArray();
        Object[] $this$sortedBy$iv = dir.listFiles();
        if ($this$sortedBy$iv == null || (files = ArraysKt.sortedWith($this$sortedBy$iv, new Comparator() { // from class: com.openminis.app.debug.DebugRPCHandler$listRecursive$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t;
                File it2 = (File) t2;
                return ComparisonsKt.compareValues(it.getName(), it2.getName());
            }
        })) == null) {
            return array;
        }
        for (File file : files) {
            if (Intrinsics.areEqual(virtualPath, "/")) {
                name = file.getName();
                sbAppend = new StringBuilder();
            } else {
                name = file.getName();
                sbAppend = new StringBuilder().append(virtualPath);
            }
            String childPath = sbAppend.append("/").append(name).toString();
            JSONObject entry = new JSONObject();
            entry.put(HintConstants.AUTOFILL_HINT_NAME, file.getName());
            entry.put("path", childPath);
            entry.put(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, file.isDirectory() ? "directory" : "file");
            entry.put("size", file.length());
            entry.put("modified", file.lastModified());
            if (file.isDirectory() && depth < maxDepth) {
                Intrinsics.checkNotNull(file);
                entry.put("children", listRecursive(file, childPath, maxDepth, depth + 1));
            }
            array.put(entry);
        }
        return array;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ba A[LOOP:0: B:28:0x0086->B:50:0x00ba, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x010d  */
    /* JADX WARN: Code duplicated, block: B:85:0x00b8 A[SYNTHETIC] */
    private final JSONObject handleReadFile(JSONObject params) throws JSONException, RPCException {
        Throwable th;
        FileInputStream stream;
        boolean isText;
        JSONObject $this$handleReadFile_u24lambda_u2410;
        boolean z;
        int limit;
        byte it;
        String path = params.optString("path");
        Intrinsics.checkNotNull(path);
        if (path.length() == 0) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'path' is required");
        }
        if (StringsKt.contains$default((CharSequence) path, (CharSequence) "..", false, 2, (Object) null)) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid path: '..' not allowed");
        }
        File hostFile = PRootKernel.INSTANCE.resolveHostPath(path);
        if (hostFile == null) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Cannot resolve path: " + path);
        }
        if (!hostFile.exists()) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "File not found: " + path);
        }
        long fileSize = hostFile.length();
        long offset = params.optLong("offset", 0L);
        int limit2 = params.optInt("limit", 524288);
        boolean forceBase64 = params.optBoolean("base64", false);
        FileInputStream fileInputStream = new FileInputStream(hostFile);
        try {
            FileInputStream stream2 = fileInputStream;
            if (offset > 0) {
                stream = stream2;
                try {
                    stream.skip(offset);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th3;
                    }
                }
            } else {
                stream = stream2;
            }
            byte[] bytes = stream.readNBytes(limit2);
            CloseableKt.closeFinally(fileInputStream, null);
            if (!forceBase64) {
                Intrinsics.checkNotNull(bytes);
                int length = bytes.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = true;
                        break;
                    }
                    byte element$iv = bytes[i];
                    if (9 <= element$iv && element$iv < 14) {
                        limit = limit2;
                    } else {
                        limit = limit2;
                        if (!(32 <= element$iv && element$iv < 127) && (element$iv & 255) <= 127) {
                            it = 0;
                        }
                        if (it == 0) {
                            z = false;
                            break;
                        }
                        i++;
                        limit2 = limit;
                    }
                    it = 1;
                    if (it == 0) {
                        z = false;
                        break;
                    }
                    i++;
                    limit2 = limit;
                }
                boolean z2 = z;
                isText = z2;
                $this$handleReadFile_u24lambda_u2410 = new JSONObject();
                $this$handleReadFile_u24lambda_u2410.put("size", fileSize);
                if (isText) {
                    Intrinsics.checkNotNull(bytes);
                    $this$handleReadFile_u24lambda_u2410.put("content", new String(bytes, Charsets.UTF_8));
                    $this$handleReadFile_u24lambda_u2410.put("encoding", "utf8");
                } else {
                    $this$handleReadFile_u24lambda_u2410.put("content", Base64.encodeToString(bytes, 2));
                    $this$handleReadFile_u24lambda_u2410.put("encoding", "base64");
                }
                $this$handleReadFile_u24lambda_u2410.put("bytesRead", bytes.length);
                if (((long) bytes.length) + offset < fileSize) {
                    $this$handleReadFile_u24lambda_u2410.put("truncated", true);
                }
                return $this$handleReadFile_u24lambda_u2410;
            }
            isText = z2;
            $this$handleReadFile_u24lambda_u2410 = new JSONObject();
            $this$handleReadFile_u24lambda_u2410.put("size", fileSize);
            if (isText) {
                Intrinsics.checkNotNull(bytes);
                $this$handleReadFile_u24lambda_u2410.put("content", new String(bytes, Charsets.UTF_8));
                $this$handleReadFile_u24lambda_u2410.put("encoding", "utf8");
            } else {
                $this$handleReadFile_u24lambda_u2410.put("content", Base64.encodeToString(bytes, 2));
                $this$handleReadFile_u24lambda_u2410.put("encoding", "base64");
            }
            $this$handleReadFile_u24lambda_u2410.put("bytesRead", bytes.length);
            if (((long) bytes.length) + offset < fileSize) {
                $this$handleReadFile_u24lambda_u2410.put("truncated", true);
            }
            return $this$handleReadFile_u24lambda_u2410;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    private final JSONObject handleLogsList() throws JSONException {
        List<File> listListLogFiles = AppLogger.INSTANCE.listLogFiles();
        JSONArray array = new JSONArray();
        for (File file : listListLogFiles) {
            JSONObject $this$handleLogsList_u24lambda_u2411 = new JSONObject();
            $this$handleLogsList_u24lambda_u2411.put(HintConstants.AUTOFILL_HINT_NAME, file.getName());
            $this$handleLogsList_u24lambda_u2411.put("size", file.length());
            $this$handleLogsList_u24lambda_u2411.put("modified", file.lastModified());
            array.put($this$handleLogsList_u24lambda_u2411);
        }
        JSONObject $this$handleLogsList_u24lambda_u2412 = new JSONObject();
        $this$handleLogsList_u24lambda_u2412.put("totalSize", AppLogger.INSTANCE.totalSize());
        $this$handleLogsList_u24lambda_u2412.put("files", array);
        return $this$handleLogsList_u24lambda_u2412;
    }

    private final JSONObject handleLogsRead(JSONObject params) throws JSONException, RPCException {
        String name = params.optString(HintConstants.AUTOFILL_HINT_NAME);
        Intrinsics.checkNotNull(name);
        if (name.length() == 0) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'name' is required");
        }
        if (StringsKt.contains$default((CharSequence) name, (CharSequence) "/", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "..", false, 2, (Object) null)) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'name' must be a filename");
        }
        String content = AppLogger.INSTANCE.readLog(name);
        if (content == null) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Log file not found: " + name);
        }
        int offset = params.optInt("offset", 0);
        int limit = params.optInt("limit", 524288);
        String sliced = content.substring(RangesKt.coerceAtMost(offset, content.length()), RangesKt.coerceAtMost(offset + limit, content.length()));
        Intrinsics.checkNotNullExpressionValue(sliced, "substring(...)");
        JSONObject $this$handleLogsRead_u24lambda_u2413 = new JSONObject();
        $this$handleLogsRead_u24lambda_u2413.put(HintConstants.AUTOFILL_HINT_NAME, name);
        $this$handleLogsRead_u24lambda_u2413.put("size", content.length());
        $this$handleLogsRead_u24lambda_u2413.put("content", sliced);
        $this$handleLogsRead_u24lambda_u2413.put("bytesRead", sliced.length());
        if (sliced.length() < content.length() - offset) {
            $this$handleLogsRead_u24lambda_u2413.put("truncated", true);
        }
        return $this$handleLogsRead_u24lambda_u2413;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004f  */
    private final List<File> crashFiles() {
        boolean z;
        File dir = new File(this.context.getFilesDir(), Routes.LOGS);
        if (!dir.isDirectory()) {
            return CollectionsKt.emptyList();
        }
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                Regex regex = CRASH_NAME;
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (regex.matches(name)) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                destination$iv$iv.add(file);
            }
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv;
        return CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.openminis.app.debug.DebugRPCHandler$crashFiles$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                File it = (File) t2;
                File it2 = (File) t;
                return ComparisonsKt.compareValues(Long.valueOf(it.lastModified()), Long.valueOf(it2.lastModified()));
            }
        });
    }

    private final JSONObject handleCrashList(JSONObject params) throws JSONException {
        int limit = RangesKt.coerceIn(params.optInt("limit", 20), 1, 200);
        List<File> listCrashFiles = crashFiles();
        JSONArray array = new JSONArray();
        for (File f : CollectionsKt.take(listCrashFiles, limit)) {
            JSONObject $this$handleCrashList_u24lambda_u2416 = new JSONObject();
            $this$handleCrashList_u24lambda_u2416.put(HintConstants.AUTOFILL_HINT_NAME, f.getName());
            $this$handleCrashList_u24lambda_u2416.put("size", f.length());
            $this$handleCrashList_u24lambda_u2416.put("modified", f.lastModified());
            String name = f.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            $this$handleCrashList_u24lambda_u2416.put("native", StringsKt.startsWith$default(name, "native-crash-", false, 2, (Object) null));
            $this$handleCrashList_u24lambda_u2416.put(ShellService.KEY_COPY_SUMMARY, crashSummary(f));
            array.put($this$handleCrashList_u24lambda_u2416);
        }
        JSONObject $this$handleCrashList_u24lambda_u2417 = new JSONObject();
        $this$handleCrashList_u24lambda_u2417.put("count", listCrashFiles.size());
        $this$handleCrashList_u24lambda_u2417.put("returned", array.length());
        $this$handleCrashList_u24lambda_u2417.put("crashes", array);
        return $this$handleCrashList_u24lambda_u2417;
    }

    private final String crashSummary(File f) {
        Object element$iv;
        String str;
        Object element$iv2;
        String string;
        String it;
        try {
            try {
                Reader inputStreamReader = new InputStreamReader(new FileInputStream(f), Charsets.UTF_8);
                Reader $this$useLines$iv = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                BufferedReader bufferedReader = $this$useLines$iv instanceof BufferedReader ? (BufferedReader) $this$useLines$iv : new BufferedReader($this$useLines$iv, 8192);
                try {
                    BufferedReader it$iv = bufferedReader;
                    List list = SequencesKt.toList(SequencesKt.take(TextStreamsKt.lineSequence(it$iv), 400));
                    String str2 = null;
                    CloseableKt.closeFinally(bufferedReader, null);
                    List lines = list;
                    int index$iv = 0;
                    Iterator it2 = lines.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            index$iv = -1;
                            break;
                        }
                        Object item$iv = it2.next();
                        String it3 = (String) item$iv;
                        if (StringsKt.startsWith$default(it3, "--- Stack Trace ---", false, 2, (Object) null)) {
                            break;
                        }
                        index$iv++;
                    }
                    int i = index$iv;
                    List body = i >= 0 ? CollectionsKt.drop(lines, i + 1) : lines;
                    List $this$firstOrNull$iv = body;
                    Iterator it4 = $this$firstOrNull$iv.iterator();
                    do {
                        if (!it4.hasNext()) {
                            element$iv = null;
                            break;
                        }
                        element$iv = it4.next();
                        it = (String) element$iv;
                    } while (StringsKt.isBlank(it));
                    String str3 = (String) element$iv;
                    String head = str3 != null ? StringsKt.trim((CharSequence) str3).toString() : null;
                    String str4 = "";
                    if (head == null) {
                        head = "";
                    }
                    List $this$firstOrNull$iv2 = body;
                    Iterator it5 = $this$firstOrNull$iv2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            str = str2;
                            element$iv2 = str;
                            break;
                        }
                        element$iv2 = it5.next();
                        String it6 = (String) element$iv2;
                        List lines2 = lines;
                        str = null;
                        if (StringsKt.startsWith$default(StringsKt.trimStart((CharSequence) it6).toString(), "at com.openminis", false, 2, (Object) null)) {
                            break;
                        }
                        str2 = null;
                        lines = lines2;
                    }
                    String str5 = (String) element$iv2;
                    String strRemovePrefix = (str5 == null || (string = StringsKt.trim((CharSequence) str5).toString()) == null) ? str : StringsKt.removePrefix(string, (CharSequence) "at ");
                    if (strRemovePrefix != null) {
                        str4 = strRemovePrefix;
                    }
                    String frame = str4;
                    Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{head, frame});
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it7 = (String) element$iv$iv;
                        if (it7.length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    return CollectionsKt.joinToString$default((List) destination$iv$iv, "  |  ", null, null, 0, null, null, 62, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Exception e) {
                e = e;
                return "(unreadable: " + e.getMessage() + ")";
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00b2  */
    private final JSONObject handleCrashRead(JSONObject params) throws JSONException, RPCException {
        Object element$iv;
        File file;
        File it;
        String string;
        List<File> listCrashFiles = crashFiles();
        if (!listCrashFiles.isEmpty()) {
            String name = params.optString(HintConstants.AUTOFILL_HINT_NAME);
            Intrinsics.checkNotNull(name);
            if (!(name.length() > 0)) {
                name = null;
            }
            if (name != null && (StringsKt.contains$default((CharSequence) name, (CharSequence) "/", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) name, (CharSequence) "..", false, 2, (Object) null))) {
                throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'name' must be a filename");
            }
            if (name == null) {
                file = (File) CollectionsKt.first((List) listCrashFiles);
            } else {
                List<File> $this$firstOrNull$iv = listCrashFiles;
                Iterator it2 = $this$firstOrNull$iv.iterator();
                do {
                    if (!it2.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it2.next();
                    it = (File) element$iv;
                } while (!Intrinsics.areEqual(it.getName(), name));
                File file2 = (File) element$iv;
                if (file2 == null) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Crash report not found: " + name);
                }
                file = file2;
            }
            String full = FilesKt.readText$default(file, null, 1, null);
            boolean stackOnly = params.optBoolean("stackOnly", true);
            if (!stackOnly) {
                string = full;
            } else {
                int start = StringsKt.indexOf$default((CharSequence) full, "--- Stack Trace ---", 0, false, 6, (Object) null);
                int end = StringsKt.indexOf$default((CharSequence) full, "--- Logcat", 0, false, 6, (Object) null);
                if (start < 0) {
                    string = full;
                } else if (end > start) {
                    String strSubstring = full.substring(0, end);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    string = StringsKt.trimEnd((CharSequence) strSubstring).toString();
                } else {
                    String strSubstring2 = full.substring(0, Math.min(full.length(), start + 4000));
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    string = strSubstring2;
                }
            }
            String content = string;
            int limit = params.optInt("limit", 262144);
            String sliced = StringsKt.take(content, limit);
            JSONObject $this$handleCrashRead_u24lambda_u2425 = new JSONObject();
            $this$handleCrashRead_u24lambda_u2425.put(HintConstants.AUTOFILL_HINT_NAME, file.getName());
            $this$handleCrashRead_u24lambda_u2425.put("modified", file.lastModified());
            String name2 = file.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            $this$handleCrashRead_u24lambda_u2425.put("native", StringsKt.startsWith$default(name2, "native-crash-", false, 2, (Object) null));
            $this$handleCrashRead_u24lambda_u2425.put("fileSize", file.length());
            $this$handleCrashRead_u24lambda_u2425.put("stackOnly", stackOnly);
            $this$handleCrashRead_u24lambda_u2425.put("content", sliced);
            if (sliced.length() < content.length()) {
                $this$handleCrashRead_u24lambda_u2425.put("truncated", true);
            }
            return $this$handleCrashRead_u24lambda_u2425;
        }
        throw new RPCException(-32000, "No crash reports on device");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handleTap(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15791 c15791;
        float y;
        Activity activity;
        float x;
        if (continuation instanceof C15791) {
            c15791 = (C15791) continuation;
            if ((c15791.label & Integer.MIN_VALUE) != 0) {
                c15791.label -= Integer.MIN_VALUE;
            } else {
                c15791 = new C15791(continuation);
            }
        } else {
            c15791 = new C15791(continuation);
        }
        Object $result = c15791.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15791.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                float x2 = (float) params.optDouble("x", -1.0d);
                y = (float) params.optDouble("y", -1.0d);
                if (x2 < 0.0f || y < 0.0f) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'x' and 'y' are required");
                }
                WeakReference<Activity> weakReference = currentActivity;
                if (weakReference == null || (activity = weakReference.get()) == null) {
                    throw new RPCException(-32000, "No active Activity");
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C15802 c15802 = new C15802(x2, y, activity, null);
                c15791.F$0 = x2;
                c15791.F$1 = y;
                c15791.label = 1;
                if (BuildersKt.withContext(main, c15802, c15791) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                x = x2;
                break;
                break;
            case 1:
                y = c15791.F$1;
                x = c15791.F$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject $this$handleTap_u24lambda_u2426 = new JSONObject();
        $this$handleTap_u24lambda_u2426.put("ok", true);
        $this$handleTap_u24lambda_u2426.put("point", new JSONObject().put("x", Boxing.boxFloat(x)).put("y", Boxing.boxFloat(y)));
        return $this$handleTap_u24lambda_u2426;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleTap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler$handleTap$2", f = "DebugRPCHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15802 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15802(float f, float f2, Activity activity, Continuation<? super C15802> continuation) {
            super(2, continuation);
            this.$x = f;
            this.$y = f2;
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15802(this.$x, this.$y, this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15802) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    long downTime = SystemClock.uptimeMillis();
                    MotionEvent down = MotionEvent.obtain(downTime, downTime, 0, this.$x, this.$y, 0);
                    down.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                    this.$activity.dispatchTouchEvent(down);
                    down.recycle();
                    MotionEvent up = MotionEvent.obtain(downTime, downTime + ((long) 50), 1, this.$x, this.$y, 0);
                    up.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                    this.$activity.dispatchTouchEvent(up);
                    up.recycle();
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object handleScroll(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15741 c15741;
        float y;
        Activity activity;
        float deltaY;
        float deltaY2;
        float deltaX;
        if (continuation instanceof C15741) {
            c15741 = (C15741) continuation;
            if ((c15741.label & Integer.MIN_VALUE) != 0) {
                c15741.label -= Integer.MIN_VALUE;
            } else {
                c15741 = new C15741(continuation);
            }
        } else {
            c15741 = new C15741(continuation);
        }
        Object $result = c15741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15741.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                float x = (float) params.optDouble("x", -1.0d);
                y = (float) params.optDouble("y", -1.0d);
                float deltaX2 = (float) params.optDouble("deltaX", 0.0d);
                float deltaY3 = (float) params.optDouble("deltaY", 0.0d);
                if (x < 0.0f || y < 0.0f) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'x' and 'y' are required");
                }
                if (deltaX2 == 0.0f) {
                    if (deltaY3 == 0.0f) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "At least one of deltaX/deltaY must be non-zero");
                    }
                }
                WeakReference<Activity> weakReference = currentActivity;
                if (weakReference == null || (activity = weakReference.get()) == null) {
                    throw new RPCException(-32000, "No active Activity");
                }
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C15752 c15752 = new C15752(x, y, activity, deltaX2, deltaY3, null);
                c15741.F$0 = x;
                c15741.F$1 = y;
                c15741.F$2 = deltaX2;
                c15741.F$3 = deltaY3;
                c15741.label = 1;
                if (BuildersKt.withContext(main, c15752, c15741) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                deltaY = deltaY3;
                deltaY2 = deltaX2;
                deltaX = x;
                break;
                break;
            case 1:
                deltaY = c15741.F$3;
                deltaY2 = c15741.F$2;
                y = c15741.F$1;
                deltaX = c15741.F$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject $this$handleScroll_u24lambda_u2427 = new JSONObject();
        $this$handleScroll_u24lambda_u2427.put("ok", true);
        $this$handleScroll_u24lambda_u2427.put(RootControl.KEY_START, new JSONObject().put("x", Boxing.boxFloat(deltaX)).put("y", Boxing.boxFloat(y)));
        $this$handleScroll_u24lambda_u2427.put("delta", new JSONObject().put("x", Boxing.boxFloat(deltaY2)).put("y", Boxing.boxFloat(deltaY)));
        return $this$handleScroll_u24lambda_u2427;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleScroll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler$handleScroll$2", f = "DebugRPCHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ float $deltaX;
        final /* synthetic */ float $deltaY;
        final /* synthetic */ float $x;
        final /* synthetic */ float $y;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15752(float f, float f2, Activity activity, float f3, float f4, Continuation<? super C15752> continuation) {
            super(2, continuation);
            this.$x = f;
            this.$y = f2;
            this.$activity = activity;
            this.$deltaX = f3;
            this.$deltaY = f4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15752(this.$x, this.$y, this.$activity, this.$deltaX, this.$deltaY, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    long downTime = SystemClock.uptimeMillis();
                    MotionEvent down = MotionEvent.obtain(downTime, downTime, 0, this.$x, this.$y, 0);
                    down.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                    this.$activity.dispatchTouchEvent(down);
                    down.recycle();
                    int i = 1;
                    while (true) {
                        float frac = i / 10;
                        float moveX = this.$x + (this.$deltaX * frac);
                        float moveY = this.$y + (this.$deltaY * frac);
                        int i2 = i;
                        MotionEvent move = MotionEvent.obtain(downTime, downTime + (((long) i) * 16), 2, moveX, moveY, 0);
                        move.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                        this.$activity.dispatchTouchEvent(move);
                        move.recycle();
                        if (i2 == 10) {
                            MotionEvent up = MotionEvent.obtain(downTime, downTime + (((long) (10 + 1)) * 16), 1, this.$x + this.$deltaX, this.$y + this.$deltaY, 0);
                            up.setSource(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                            this.$activity.dispatchTouchEvent(up);
                            up.recycle();
                            return Unit.INSTANCE;
                        }
                        i = i2 + 1;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handleInputText(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15681 c15681;
        String text;
        if (continuation instanceof C15681) {
            c15681 = (C15681) continuation;
            if ((c15681.label & Integer.MIN_VALUE) != 0) {
                c15681.label -= Integer.MIN_VALUE;
            } else {
                c15681 = new C15681(continuation);
            }
        } else {
            c15681 = new C15681(continuation);
        }
        Object $result = c15681.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15681.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                text = params.optString("text");
                Intrinsics.checkNotNull(text);
                if (text.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'text' is required");
                }
                WeakReference<Activity> weakReference = currentActivity;
                if (weakReference == null || weakReference.get() == null) {
                    throw new RPCException(-32000, "No active Activity");
                }
                CoroutineDispatcher io2 = Dispatchers.getIO();
                C15692 c15692 = new C15692(text, null);
                c15681.L$0 = text;
                c15681.label = 1;
                if (BuildersKt.withContext(io2, c15692, c15681) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                text = (String) c15681.L$0;
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JSONObject $this$handleInputText_u24lambda_u2428 = new JSONObject();
        $this$handleInputText_u24lambda_u2428.put("ok", true);
        $this$handleInputText_u24lambda_u2428.put("length", text.length());
        return $this$handleInputText_u24lambda_u2428;
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleInputText$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler$handleInputText$2", f = "DebugRPCHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15692 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15692(String str, Continuation<? super C15692> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15692(this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15692) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Instrumentation instrumentation = new Instrumentation();
                    instrumentation.sendStringSync(this.$text);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final JSONObject handleVoiceInjectFailedAudio(JSONObject params) throws JSONException, RPCException {
        String strOptString = params.optString("wavBase64", "");
        if (strOptString.length() == 0) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'wavBase64' param");
        }
        String b64 = strOptString;
        byte[] wav = Base64.decode(b64, 0);
        double seconds = ((double) RangesKt.coerceAtLeast(wav.length - 44, 0)) / 32000.0d;
        VoiceSendGate voiceSendGate = VoiceSendGate.INSTANCE;
        Intrinsics.checkNotNull(wav);
        RecognitionError recognitionError = RecognitionError.NETWORK;
        String strOptString2 = params.optString("engineId", "provider");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        voiceSendGate.recordFailure(new SpeechRecognitionManager.FailedAudio(wav, seconds, recognitionError, "injected by debug.voice.injectFailedAudio", strOptString2), VoiceSendGate.INSTANCE.getGeneration());
        JSONObject jSONObjectPut = new JSONObject().put("ok", true).put("bytes", wav.length).put("seconds", seconds);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handleSetClipboard(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15761 c15761;
        DebugRPCHandler debugRPCHandler;
        String text;
        Object objWithContext;
        if (continuation instanceof C15761) {
            c15761 = (C15761) continuation;
            if ((c15761.label & Integer.MIN_VALUE) != 0) {
                c15761.label -= Integer.MIN_VALUE;
            } else {
                c15761 = new C15761(continuation);
            }
        } else {
            c15761 = new C15761(continuation);
        }
        Object $result = c15761.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15761.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                debugRPCHandler = this;
                String text2 = params.optString("text");
                Intrinsics.checkNotNull(text2);
                if (text2.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'text' is required");
                }
                String label = params.optString("label", "minis-debug");
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C15772 c15772 = debugRPCHandler.new C15772(label, text2, null);
                c15761.L$0 = debugRPCHandler;
                c15761.L$1 = text2;
                c15761.label = 1;
                if (BuildersKt.withContext(main, c15772, c15761) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                text = text2;
                MainCoroutineDispatcher main2 = Dispatchers.getMain();
                DebugRPCHandler$handleSetClipboard$readBack$1 debugRPCHandler$handleSetClipboard$readBack$1 = new DebugRPCHandler$handleSetClipboard$readBack$1(debugRPCHandler, null);
                c15761.L$0 = text;
                c15761.L$1 = null;
                c15761.label = 2;
                objWithContext = BuildersKt.withContext(main2, debugRPCHandler$handleSetClipboard$readBack$1, c15761);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                int readBack = ((Number) objWithContext).intValue();
                JSONObject $this$handleSetClipboard_u24lambda_u2430 = new JSONObject();
                $this$handleSetClipboard_u24lambda_u2430.put("ok", readBack == text.length());
                $this$handleSetClipboard_u24lambda_u2430.put("length", text.length());
                $this$handleSetClipboard_u24lambda_u2430.put("clipboardLength", readBack);
                return $this$handleSetClipboard_u24lambda_u2430;
            case 1:
                text = (String) c15761.L$1;
                debugRPCHandler = (DebugRPCHandler) c15761.L$0;
                ResultKt.throwOnFailure($result);
                MainCoroutineDispatcher main3 = Dispatchers.getMain();
                DebugRPCHandler$handleSetClipboard$readBack$1 debugRPCHandler$handleSetClipboard$readBack$2 = new DebugRPCHandler$handleSetClipboard$readBack$1(debugRPCHandler, null);
                c15761.L$0 = text;
                c15761.L$1 = null;
                c15761.label = 2;
                objWithContext = BuildersKt.withContext(main3, debugRPCHandler$handleSetClipboard$readBack$2, c15761);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                int readBack2 = ((Number) objWithContext).intValue();
                JSONObject $this$handleSetClipboard_u24lambda_u2431 = new JSONObject();
                $this$handleSetClipboard_u24lambda_u2431.put("ok", readBack2 == text.length());
                $this$handleSetClipboard_u24lambda_u2431.put("length", text.length());
                $this$handleSetClipboard_u24lambda_u2431.put("clipboardLength", readBack2);
                return $this$handleSetClipboard_u24lambda_u2431;
            case 2:
                text = (String) c15761.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                int readBack3 = ((Number) objWithContext).intValue();
                JSONObject $this$handleSetClipboard_u24lambda_u2432 = new JSONObject();
                $this$handleSetClipboard_u24lambda_u2432.put("ok", readBack3 == text.length());
                $this$handleSetClipboard_u24lambda_u2432.put("length", text.length());
                $this$handleSetClipboard_u24lambda_u2432.put("clipboardLength", readBack3);
                return $this$handleSetClipboard_u24lambda_u2432;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleSetClipboard$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DebugRPCHandler.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler$handleSetClipboard$2", f = "DebugRPCHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C15772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $label;
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15772(String str, String str2, Continuation<? super C15772> continuation) {
            super(2, continuation);
            this.$label = str;
            this.$text = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DebugRPCHandler.this.new C15772(this.$label, this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C15772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object systemService = DebugRPCHandler.this.context.getSystemService("clipboard");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ClipboardManager cm = (ClipboardManager) systemService;
                    cm.setPrimaryClip(ClipData.newPlainText(this.$label, this.$text));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final JSONObject handleLLMRequests(JSONObject params) throws JSONException {
        if (params.optBoolean("fullLast", false)) {
            JSONObject jSONObjectLastFullJSON = LLMRequestLog.INSTANCE.lastFullJSON();
            if (jSONObjectLastFullJSON != null) {
                return jSONObjectLastFullJSON;
            }
            JSONObject jSONObjectPut = new JSONObject().put("error", "no request captured yet");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        Integer num = null;
        if (params.has("last") && !params.isNull("last")) {
            Integer numValueOf = Integer.valueOf(params.optInt("last", -1));
            int it = numValueOf.intValue();
            if (it > 0) {
                num = numValueOf;
            }
        }
        Integer last = num;
        JSONObject raw = LLMRequestLog.INSTANCE.toJSON(last);
        if (!params.optBoolean("formatted", false)) {
            return raw;
        }
        JSONObject $this$handleLLMRequests_u24lambda_u2432 = new JSONObject();
        $this$handleLLMRequests_u24lambda_u2432.put("count", raw.optInt("count", 0));
        $this$handleLLMRequests_u24lambda_u2432.put("text", formatLLMRequestsText(raw));
        return $this$handleLLMRequests_u24lambda_u2432;
    }

    private final String formatLLMRequestsText(JSONObject raw) {
        String usageStr;
        JSONArray arr = raw.optJSONArray("requests");
        if (arr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        SimpleDateFormat ts = new SimpleDateFormat("HH:mm:ss", Locale.US);
        int i = 0;
        int length = arr.length();
        while (i < length) {
            JSONObject e = arr.optJSONObject(i);
            if (e == null) {
                arr = arr;
                length = length;
            } else {
                String provider = e.optString("provider");
                long timestamp = e.optLong("timestamp", 0L);
                long durMs = e.optLong("durationMs", 0L);
                int status = e.optInt("responseStatusCode", 0);
                JSONObject usage = e.optJSONObject("usage");
                if (usage != null) {
                    StringBuilder $this$formatLLMRequestsText_u24lambda_u2433 = new StringBuilder();
                    $this$formatLLMRequestsText_u24lambda_u2433.append("in:").append(usage.optInt("inputTokens", usage.optInt("input_tokens", 0)));
                    $this$formatLLMRequestsText_u24lambda_u2433.append(" out:").append(usage.optInt("outputTokens", usage.optInt("output_tokens", 0)));
                    int cr = usage.optInt("cacheReadTokens", usage.optInt("cache_read_tokens", 0));
                    if (cr > 0) {
                        $this$formatLLMRequestsText_u24lambda_u2433.append(" cache_read:").append(cr);
                    }
                    usageStr = $this$formatLLMRequestsText_u24lambda_u2433.toString();
                } else {
                    usageStr = "";
                }
                sb.append("// --- #").append(i + 1).append(' ').append(provider).append(' ').append(timestamp > 0 ? ts.format(new Date(timestamp)) : "").append(' ').append(durMs).append("ms").append(" HTTP ").append(status).append(usageStr.length() > 0 ? " | " + usageStr : "").append(" ---\n");
                char c = '\n';
                sb.append("// ").append(e.optString("requestMethod")).append(' ').append(e.optString("requestURL")).append('\n');
                Object body = e.opt("requestBody");
                if (body != null) {
                    sb.append(body.toString()).append('\n');
                }
                String resp = e.optString("responseBody", "");
                Intrinsics.checkNotNull(resp);
                if (resp.length() > 0) {
                    sb.append("// --- Response (").append(resp.length()).append(" chars) ---\n");
                    c = '\n';
                    sb.append(resp).append('\n');
                }
                sb.append(c);
            }
            i++;
            length = length;
            arr = arr;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final JSONObject handleAgentTrace(JSONObject params) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        boolean onlyLast = params.optBoolean("last", false);
        if (onlyLast) {
            if (LLMRequestLog.INSTANCE.getLast(1).isEmpty()) {
                JSONObject jSONObjectPut = new JSONObject().put("traces", new JSONArray());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            }
            JSONObject full = LLMRequestLog.INSTANCE.toJSON(1);
            JSONArray arr = full.optJSONArray("requests");
            if (arr != null && (jSONObjectOptJSONObject = arr.optJSONObject(0)) != null) {
                return jSONObjectOptJSONObject;
            }
            JSONObject jSONObjectPut2 = new JSONObject().put("traces", new JSONArray());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
            return jSONObjectPut2;
        }
        JSONObject full2 = LLMRequestLog.INSTANCE.toJSON(null);
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArrayOptJSONArray = full2.optJSONArray("requests");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONObject jSONObjectPut3 = jSONObject.put("traces", jSONArrayOptJSONArray);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    private final JSONObject handleLogsSetEnabled(JSONObject params) throws JSONException, RPCException {
        if (params.has("enabled")) {
            boolean enabled = params.optBoolean("enabled", false);
            AppLogger.INSTANCE.setEnabled(this.context, enabled);
            JSONObject jSONObjectPut = new JSONObject().put("enabled", AppLogger.INSTANCE.isEnabled(this.context));
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'enabled' param");
    }

    private final JSONObject metaObject() throws JSONException {
        JSONObject $this$metaObject_u24lambda_u2434 = new JSONObject();
        $this$metaObject_u24lambda_u2434.put(KnowledgeIndex.APP, "MinisApp");
        $this$metaObject_u24lambda_u2434.put("version", BuildConfig.VERSION_NAME);
        $this$metaObject_u24lambda_u2434.put("build", 11);
        $this$metaObject_u24lambda_u2434.put("buildDate", AppBuildInfo.INSTANCE.buildDate(this.context));
        $this$metaObject_u24lambda_u2434.put("device", Build.MANUFACTURER + StringUtils.SPACE + Build.MODEL);
        $this$metaObject_u24lambda_u2434.put("platform", SystemPickers.SYSTEM_PACKAGE);
        return $this$metaObject_u24lambda_u2434;
    }

    private final String successResponse(Object result, Object id) throws JSONException {
        JSONObject $this$successResponse_u24lambda_u2435 = new JSONObject();
        $this$successResponse_u24lambda_u2435.put("jsonrpc", "2.0");
        $this$successResponse_u24lambda_u2435.put("id", id == null ? JSONObject.NULL : id);
        $this$successResponse_u24lambda_u2435.put("result", result);
        $this$successResponse_u24lambda_u2435.put("_meta", metaObject());
        String string = $this$successResponse_u24lambda_u2435.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String errorJSON(int code, String message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        JSONObject $this$errorJSON_u24lambda_u2437 = new JSONObject();
        $this$errorJSON_u24lambda_u2437.put("jsonrpc", "2.0");
        $this$errorJSON_u24lambda_u2437.put("id", JSONObject.NULL);
        JSONObject $this$errorJSON_u24lambda_u2437_u24lambda_u2436 = new JSONObject();
        $this$errorJSON_u24lambda_u2437_u24lambda_u2436.put("code", code);
        $this$errorJSON_u24lambda_u2437_u24lambda_u2436.put("message", message);
        Unit unit = Unit.INSTANCE;
        $this$errorJSON_u24lambda_u2437.put("error", $this$errorJSON_u24lambda_u2437_u24lambda_u2436);
        $this$errorJSON_u24lambda_u2437.put("_meta", metaObject());
        String string = $this$errorJSON_u24lambda_u2437.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String errorResponse(int code, String message, Object id) throws JSONException {
        JSONObject $this$errorResponse_u24lambda_u2439 = new JSONObject();
        $this$errorResponse_u24lambda_u2439.put("jsonrpc", "2.0");
        $this$errorResponse_u24lambda_u2439.put("id", id == null ? JSONObject.NULL : id);
        JSONObject $this$errorResponse_u24lambda_u2439_u24lambda_u2438 = new JSONObject();
        $this$errorResponse_u24lambda_u2439_u24lambda_u2438.put("code", code);
        $this$errorResponse_u24lambda_u2439_u24lambda_u2438.put("message", message);
        Unit unit = Unit.INSTANCE;
        $this$errorResponse_u24lambda_u2439.put("error", $this$errorResponse_u24lambda_u2439_u24lambda_u2438);
        $this$errorResponse_u24lambda_u2439.put("_meta", metaObject());
        String string = $this$errorResponse_u24lambda_u2439.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final JSONObject handleFetch(JSONObject params) throws JSONException, RPCException {
        String strOptString = params.optString(ImagesContract.URL);
        if (strOptString.length() == 0) {
            throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'url' param");
        }
        String url = strOptString;
        JSONObject result = new JSONObject();
        try {
            String host = new URI(url).getHost();
            InetAddress[] addrs = InetAddress.getAllByName(host);
            Intrinsics.checkNotNull(addrs);
            result.put("dns", ArraysKt.joinToString$default(addrs, ReadableCore.listSeparatorKey, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.debug.DebugRPCHandler$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DebugRPCHandler.handleFetch$lambda$41((InetAddress) obj);
                }
            }, 30, (Object) null));
        } catch (Exception e) {
            result.put("dns_error", e.getClass().getSimpleName() + ": " + e.getMessage());
        }
        try {
            URLConnection uRLConnectionOpenConnection = new URL(url).openConnection();
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
            conn.setConnectTimeout(10000);
            conn.setReadTimeout(10000);
            conn.setRequestMethod(ShareTarget.METHOD_GET);
            result.put("httpurlconn_status", conn.getResponseCode());
            conn.disconnect();
        } catch (Exception e2) {
            result.put("httpurlconn_error", e2.getClass().getSimpleName() + ": " + e2.getMessage());
        }
        try {
            OkHttpClient client = new OkHttpClient.Builder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(10L, TimeUnit.SECONDS).build();
            Request.Builder builder = new Request.Builder();
            Intrinsics.checkNotNull(url);
            Request req = builder.url(url).get().build();
            Response resp = client.newCall(req).execute();
            result.put("okhttp_status", resp.code());
            resp.close();
        } catch (Exception e3) {
            result.put("okhttp_error", e3.getClass().getSimpleName() + ": " + e3.getMessage());
        }
        try {
            ProxySelector selector = ProxySelector.getDefault();
            List<Proxy> listSelect = selector.select(new URI(url));
            Intrinsics.checkNotNull(listSelect);
            result.put("proxies", CollectionsKt.joinToString$default(listSelect, ReadableCore.listSeparatorKey, null, null, 0, null, new Function1() { // from class: com.openminis.app.debug.DebugRPCHandler$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DebugRPCHandler.handleFetch$lambda$42((Proxy) obj);
                }
            }, 30, null));
        } catch (Exception e4) {
            result.put("proxy_error", e4.getMessage());
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence handleFetch$lambda$41(InetAddress it) {
        String hostAddress = it.getHostAddress();
        Intrinsics.checkNotNullExpressionValue(hostAddress, "getHostAddress(...)");
        return hostAddress;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence handleFetch$lambda$42(Proxy it) {
        String string = it.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x0149 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0163 A[LOOP:0: B:52:0x015d->B:54:0x0163, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x019b  */
    /* JADX WARN: Code duplicated, block: B:59:0x019f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f4, code lost:
    
        if (r3.equals("") != false) goto L43;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleShellExecute(JSONObject params, Continuation<? super JSONObject> continuation) throws Exception {
        C15781 c15781;
        ShellExecutionStrategy previousStrategy;
        final List capturedUrls;
        String requested;
        String str;
        Object objExecute;
        ShellExecutionStrategy previousStrategy2;
        String session;
        List capturedUrls2;
        String str2;
        Object queueNote;
        if (continuation instanceof C15781) {
            c15781 = (C15781) continuation;
            if ((c15781.label & Integer.MIN_VALUE) != 0) {
                c15781.label -= Integer.MIN_VALUE;
            } else {
                c15781 = new C15781(continuation);
            }
        } else {
            c15781 = new C15781(continuation);
        }
        C15781 c15782 = c15781;
        Object $result = c15782.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15782.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString(DshToolRegistry.COMMAND_TOOL);
                if (strOptString.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'command' param");
                }
                String command = strOptString;
                String str3 = "debug-rpc";
                String strOptString2 = params.optString("session", "debug-rpc");
                if (!(strOptString2.length() == 0)) {
                    str3 = strOptString2;
                }
                String session2 = str3;
                int timeoutSec = RangesKt.coerceIn(params.optInt("timeout", 60), 1, 900);
                String strOptString3 = params.optString("strategy", "");
                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                String requested2 = strOptString3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(requested2, "toLowerCase(...)");
                previousStrategy = ExecutionCoordinator.INSTANCE.getExecutionStrategy$app_githubDebug();
                switch (requested2.hashCode()) {
                    case 0:
                        break;
                    case 3641989:
                        if (requested2.equals("warm")) {
                            ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(ShellExecutionStrategy.WARM_SHELL);
                            capturedUrls = new ArrayList();
                            try {
                                ExecutionCoordinator executionCoordinator = ExecutionCoordinator.INSTANCE;
                                Intrinsics.checkNotNull(session2);
                                Intrinsics.checkNotNull(command);
                                long j = ((long) timeoutSec) * 1000;
                                Function1 function1 = new Function1() { // from class: com.openminis.app.debug.DebugRPCHandler$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return DebugRPCHandler.handleShellExecute$lambda$45(capturedUrls, (String) obj);
                                    }
                                };
                                c15782.L$0 = session2;
                                c15782.L$1 = requested2;
                                c15782.L$2 = previousStrategy;
                                c15782.L$3 = capturedUrls;
                                c15782.label = 1;
                                requested = requested2;
                                str = "session";
                                try {
                                    objExecute = executionCoordinator.execute(session2, command, (8 & 4) != 0 ? 600000L : j, (8 & 8) != 0 ? null : function1, (8 & 16) != 0 ? null : null, (8 & 32) != 0 ? null : null, c15782);
                                    if (objExecute == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    previousStrategy2 = previousStrategy;
                                    session = session2;
                                    capturedUrls2 = capturedUrls;
                                    try {
                                        ExecutionCoordinator.CommandResult result = (ExecutionCoordinator.CommandResult) objExecute;
                                        ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(previousStrategy2);
                                        for (Object obj : capturedUrls2) {
                                            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                            String raw = (String) obj;
                                            MinisOpenUrlBroker.INSTANCE.offer(raw);
                                        }
                                        JSONObject jSONObjectPut = new JSONObject().put("output", result.getOutput()).put("exit_code", result.getExitCode()).put(str, session);
                                        str2 = requested;
                                        if (str2.length() == 0) {
                                            String lowerCase = previousStrategy2.name().toLowerCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                                            str2 = lowerCase;
                                        }
                                        JSONObject jSONObjectPut2 = jSONObjectPut.put("strategy", str2).put("duration_ms", result.getDurationMs());
                                        queueNote = result.getQueueNote();
                                        if (queueNote == null) {
                                            queueNote = JSONObject.NULL;
                                        }
                                        JSONObject jSONObjectPut3 = jSONObjectPut2.put("queue_note", queueNote);
                                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
                                        return jSONObjectPut3;
                                    } catch (Exception e) {
                                        e = e;
                                        previousStrategy = previousStrategy2;
                                        throw new RPCException(-32000, "Shell execute failed: " + e.getMessage());
                                    } catch (Throwable th) {
                                        e = th;
                                        previousStrategy = previousStrategy2;
                                        ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(previousStrategy);
                                        throw e;
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    previousStrategy = previousStrategy;
                                    throw new RPCException(-32000, "Shell execute failed: " + e.getMessage());
                                } catch (Throwable th2) {
                                    e = th2;
                                    previousStrategy = previousStrategy;
                                    ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(previousStrategy);
                                    throw e;
                                }
                            } catch (Exception e3) {
                                e = e3;
                            } catch (Throwable th3) {
                                e = th3;
                            }
                        }
                        throw new RPCException(McpRpc.INVALID_PARAMS, "strategy must be 'warm' or 'fresh'");
                    case 97696046:
                        if (requested2.equals("fresh")) {
                            ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(ShellExecutionStrategy.FRESH_PROCESS);
                            capturedUrls = new ArrayList();
                            ExecutionCoordinator executionCoordinator2 = ExecutionCoordinator.INSTANCE;
                            Intrinsics.checkNotNull(session2);
                            Intrinsics.checkNotNull(command);
                            long j2 = ((long) timeoutSec) * 1000;
                            Function1 function2 = new Function1() { // from class: com.openminis.app.debug.DebugRPCHandler$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return DebugRPCHandler.handleShellExecute$lambda$45(capturedUrls, (String) obj2);
                                }
                            };
                            c15782.L$0 = session2;
                            c15782.L$1 = requested2;
                            c15782.L$2 = previousStrategy;
                            c15782.L$3 = capturedUrls;
                            c15782.label = 1;
                            requested = requested2;
                            str = "session";
                            objExecute = executionCoordinator2.execute(session2, command, (8 & 4) != 0 ? 600000L : j2, (8 & 8) != 0 ? null : function2, (8 & 16) != 0 ? null : null, (8 & 32) != 0 ? null : null, c15782);
                            if (objExecute == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            previousStrategy2 = previousStrategy;
                            session = session2;
                            capturedUrls2 = capturedUrls;
                            ExecutionCoordinator.CommandResult result2 = (ExecutionCoordinator.CommandResult) objExecute;
                            ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(previousStrategy2);
                            while (r6.hasNext()) {
                                Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                                String raw2 = (String) obj;
                                MinisOpenUrlBroker.INSTANCE.offer(raw2);
                            }
                            JSONObject jSONObjectPut4 = new JSONObject().put("output", result2.getOutput()).put("exit_code", result2.getExitCode()).put(str, session);
                            str2 = requested;
                            if (str2.length() == 0) {
                                String lowerCase2 = previousStrategy2.name().toLowerCase(Locale.ROOT);
                                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                                str2 = lowerCase2;
                            }
                            JSONObject jSONObjectPut5 = jSONObjectPut4.put("strategy", str2).put("duration_ms", result2.getDurationMs());
                            queueNote = result2.getQueueNote();
                            if (queueNote == null) {
                                queueNote = JSONObject.NULL;
                            }
                            JSONObject jSONObjectPut6 = jSONObjectPut5.put("queue_note", queueNote);
                            Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
                            return jSONObjectPut6;
                        }
                        throw new RPCException(McpRpc.INVALID_PARAMS, "strategy must be 'warm' or 'fresh'");
                    default:
                        throw new RPCException(McpRpc.INVALID_PARAMS, "strategy must be 'warm' or 'fresh'");
                }
                break;
            case 1:
                capturedUrls2 = (List) c15782.L$3;
                previousStrategy = (ShellExecutionStrategy) c15782.L$2;
                String requested3 = (String) c15782.L$1;
                session = (String) c15782.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure($result);
                        requested = requested3;
                        str = "session";
                        previousStrategy2 = previousStrategy;
                        objExecute = $result;
                        ExecutionCoordinator.CommandResult result3 = (ExecutionCoordinator.CommandResult) objExecute;
                        ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(previousStrategy2);
                        while (r6.hasNext()) {
                            Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                            String raw3 = (String) obj;
                            MinisOpenUrlBroker.INSTANCE.offer(raw3);
                        }
                        JSONObject jSONObjectPut7 = new JSONObject().put("output", result3.getOutput()).put("exit_code", result3.getExitCode()).put(str, session);
                        str2 = requested;
                        if (str2.length() == 0) {
                            String lowerCase3 = previousStrategy2.name().toLowerCase(Locale.ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                            str2 = lowerCase3;
                        }
                        JSONObject jSONObjectPut8 = jSONObjectPut7.put("strategy", str2).put("duration_ms", result3.getDurationMs());
                        queueNote = result3.getQueueNote();
                        if (queueNote == null) {
                            queueNote = JSONObject.NULL;
                        }
                        JSONObject jSONObjectPut9 = jSONObjectPut8.put("queue_note", queueNote);
                        Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
                        return jSONObjectPut9;
                    } catch (Exception e4) {
                        e = e4;
                        throw new RPCException(-32000, "Shell execute failed: " + e.getMessage());
                    }
                } catch (Throwable th4) {
                    e = th4;
                    ExecutionCoordinator.INSTANCE.setExecutionStrategy$app_githubDebug(previousStrategy);
                    throw e;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleShellExecute$lambda$45(List $capturedUrls, String rawLine) {
        Intrinsics.checkNotNullParameter(rawLine, "rawLine");
        $capturedUrls.addAll(MinisUrlMarker.INSTANCE.extract(rawLine).component2());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object handleUpdateCheck(Continuation<? super JSONObject> continuation) throws JSONException {
        C15811 c15811;
        Object objCheck;
        if (continuation instanceof C15811) {
            c15811 = (C15811) continuation;
            if ((c15811.label & Integer.MIN_VALUE) != 0) {
                c15811.label -= Integer.MIN_VALUE;
            } else {
                c15811 = new C15811(continuation);
            }
        } else {
            c15811 = new C15811(continuation);
        }
        Object $result = c15811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15811.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                UpdateChecker updateChecker = UpdateChecker.INSTANCE;
                Context context = this.context;
                c15811.label = 1;
                objCheck = updateChecker.check(context, "rpc", c15811);
                if (objCheck == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                objCheck = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        UpdateChecker.CheckResult r = (UpdateChecker.CheckResult) objCheck;
        if (r instanceof UpdateChecker.CheckResult.UpdateAvailable) {
            JSONObject jSONObjectPut = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "update_available").put("tag_name", ((UpdateChecker.CheckResult.UpdateAvailable) r).getTagName()).put("version_name", ((UpdateChecker.CheckResult.UpdateAvailable) r).getVersionName());
            Object versionCode = ((UpdateChecker.CheckResult.UpdateAvailable) r).getVersionCode();
            if (versionCode == null) {
                versionCode = JSONObject.NULL;
            }
            JSONObject jSONObjectPut2 = jSONObjectPut.put("version_code", versionCode);
            Object sha256 = ((UpdateChecker.CheckResult.UpdateAvailable) r).getSha256();
            if (sha256 == null) {
                sha256 = JSONObject.NULL;
            }
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("sha256", sha256).put("release_name", ((UpdateChecker.CheckResult.UpdateAvailable) r).getReleaseName()).put("apk_url", ((UpdateChecker.CheckResult.UpdateAvailable) r).getApkUrl()).put("apk_size", ((UpdateChecker.CheckResult.UpdateAvailable) r).getApkSizeBytes()).put("changelog", ((UpdateChecker.CheckResult.UpdateAvailable) r).getChangelog());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
            return jSONObjectPut3;
        }
        if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.UpToDate.INSTANCE)) {
            JSONObject jSONObjectPut4 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "up_to_date");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
            return jSONObjectPut4;
        }
        if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.NoReleaseAvailable.INSTANCE)) {
            JSONObject jSONObjectPut5 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "no_release");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut5, "put(...)");
            return jSONObjectPut5;
        }
        if (r instanceof UpdateChecker.CheckResult.NoApkAsset) {
            JSONObject jSONObjectPut6 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "no_apk_asset").put("tag_name", ((UpdateChecker.CheckResult.NoApkAsset) r).getTagName());
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
            return jSONObjectPut6;
        }
        if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.Forbidden.INSTANCE)) {
            JSONObject jSONObjectPut7 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "forbidden");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut7, "put(...)");
            return jSONObjectPut7;
        }
        if (Intrinsics.areEqual(r, UpdateChecker.CheckResult.NetworkUnreachable.INSTANCE)) {
            JSONObject jSONObjectPut8 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "network_unreachable");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut8, "put(...)");
            return jSONObjectPut8;
        }
        if (!(r instanceof UpdateChecker.CheckResult.Error)) {
            throw new NoWhenBranchMatchedException();
        }
        JSONObject jSONObjectPut9 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "error").put("message", ((UpdateChecker.CheckResult.Error) r).getMessage());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut9, "put(...)");
        return jSONObjectPut9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object handleUpdateDownload(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
        C15821 c15821;
        Object objDownload;
        if (continuation instanceof C15821) {
            c15821 = (C15821) continuation;
            if ((c15821.label & Integer.MIN_VALUE) != 0) {
                c15821.label -= Integer.MIN_VALUE;
            } else {
                c15821 = new C15821(continuation);
            }
        } else {
            c15821 = new C15821(continuation);
        }
        Object $result = c15821.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c15821.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String strOptString = params.optString(ImagesContract.URL);
                if (strOptString.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'url' parameter");
                }
                String url = strOptString;
                UpdateChecker updateChecker = UpdateChecker.INSTANCE;
                Context context = this.context;
                Intrinsics.checkNotNull(url);
                c15821.label = 1;
                objDownload = updateChecker.download(context, url, (60 & 4) != 0 ? null : null, (60 & 8) != 0 ? null : null, (60 & 16) != 0 ? null : null, (60 & 32) != 0 ? 
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0069: INVOKE (r3v7 'objDownload' java.lang.Object) = 
                      (r3v6 'updateChecker' com.openminis.app.data.UpdateChecker)
                      (r4v4 'context' android.content.Context)
                      (r16v1 'url' java.lang.String A[D('url' java.lang.String)])
                      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x0000: ARITH (60 int) & (4 int) A[WRAPPED] (LINE:301)) != (0 int)) ? (null java.lang.String) : (null java.lang.String))
                      (wrap java.lang.Integer:?: TERNARY null = ((wrap int:0x0008: ARITH (60 int) & (8 int) A[WRAPPED]) != (0 int)) ? (null java.lang.Integer) : (null java.lang.Integer))
                      (wrap java.lang.String:?: TERNARY null = ((wrap int:0x000f: ARITH (60 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (null java.lang.String))
                      (wrap kotlin.jvm.functions.Function1:?: TERNARY null = ((wrap int:0x0016: ARITH (60 int) & (32 int) A[WRAPPED]) != (0 int)) ? (wrap ??:0x001f: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:308) call: com.openminis.app.data.UpdateChecker$$ExternalSyntheticLambda0.<init>():void type: CONSTRUCTOR) : (null kotlin.jvm.functions.Function1))
                      (r1v2 'c15821' com.openminis.app.debug.DebugRPCHandler$handleUpdateDownload$1 A[D('$continuation' kotlin.coroutines.Continuation)])
                     VIRTUAL call: com.openminis.app.data.UpdateChecker.download(android.content.Context, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object A[MD:(android.content.Context, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit>, kotlin.coroutines.Continuation<? super com.openminis.app.data.UpdateChecker$DownloadResult>):java.lang.Object (m)] (LINE:308) in method: com.openminis.app.debug.DebugRPCHandler.handleUpdateDownload(org.json.JSONObject, kotlin.coroutines.Continuation<? super org.json.JSONObject>):java.lang.Object, file: classes27.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.openminis.app.data.UpdateChecker$$ExternalSyntheticLambda0, state: NOT_LOADED
                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                    	at jadx.core.codegen.InsnGen.makeTernary(InsnGen.java:1187)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:536)
                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                    	... 25 more
                    */
                /*
                    Method dump skipped, instruction units count: 228
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.debug.DebugRPCHandler.handleUpdateDownload(org.json.JSONObject, kotlin.coroutines.Continuation):java.lang.Object");
            }

            private final JSONObject handleUpdateInstall(JSONObject params) throws JSONException, RPCException {
                String strOptString = params.optString("path");
                if (strOptString.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'path' parameter");
                }
                String path = strOptString;
                File file = new File(path);
                if (!file.exists()) {
                    throw new RPCException(-32000, "APK not found: " + path);
                }
                boolean canInstall = UpdateChecker.INSTANCE.canInstall(this.context);
                try {
                    UpdateChecker.INSTANCE.installApk(this.context, file);
                    JSONObject jSONObjectPut = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "launched").put("can_install", canInstall);
                    Intrinsics.checkNotNull(jSONObjectPut);
                    return jSONObjectPut;
                } catch (Exception e) {
                    JSONObject jSONObjectPut2 = new JSONObject().put(NotificationCompat.CATEGORY_STATUS, "error").put("can_install", canInstall);
                    String message = e.getMessage();
                    if (message == null) {
                        message = e.getClass().getSimpleName();
                    }
                    JSONObject jSONObjectPut3 = jSONObjectPut2.put("message", message);
                    Intrinsics.checkNotNull(jSONObjectPut3);
                    return jSONObjectPut3;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object handleViewTree(JSONObject jSONObject, Continuation<Object> continuation) throws JSONException, RPCException {
                C15831 c15831;
                Activity activity;
                Object objViewTree;
                if (continuation instanceof C15831) {
                    c15831 = (C15831) continuation;
                    if ((c15831.label & Integer.MIN_VALUE) != 0) {
                        c15831.label -= Integer.MIN_VALUE;
                    } else {
                        c15831 = new C15831(continuation);
                    }
                } else {
                    c15831 = new C15831(continuation);
                }
                Object obj = c15831.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (c15831.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        int iCoerceIn = RangesKt.coerceIn(jSONObject.optInt("maxDepth", 50), 1, 200);
                        WeakReference<Activity> weakReference = currentActivity;
                        if (weakReference == null || (activity = weakReference.get()) == null) {
                            throw new RPCException(-32000, "No active Activity");
                        }
                        DebugInspectorMethods debugInspectorMethods = DebugInspectorMethods.INSTANCE;
                        c15831.label = 1;
                        objViewTree = debugInspectorMethods.viewTree(activity, iCoerceIn, c15831);
                        if (objViewTree == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure(obj);
                        objViewTree = obj;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                JSONArray jSONArray = (JSONArray) objViewTree;
                int length = jSONArray.length();
                JSONArray jSONArray2 = jSONArray;
                if (length == 1) {
                    jSONArray2 = jSONArray.get(0);
                }
                Intrinsics.checkNotNull(jSONArray2);
                return jSONArray2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public final Object handleSearch(JSONObject params, Continuation<? super JSONArray> continuation) throws RPCException {
                Activity activity;
                String strOptString = params.optString("keyword");
                if (strOptString.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'keyword' is required");
                }
                String keyword = strOptString;
                String str = "all";
                String strOptString2 = params.optString("scope", "all");
                if (!(strOptString2.length() == 0)) {
                    str = strOptString2;
                }
                String scope = str;
                WeakReference<Activity> weakReference = currentActivity;
                if (weakReference == null || (activity = weakReference.get()) == null) {
                    throw new RPCException(-32000, "No active Activity");
                }
                DebugInspectorMethods debugInspectorMethods = DebugInspectorMethods.INSTANCE;
                Intrinsics.checkNotNull(keyword);
                Intrinsics.checkNotNull(scope);
                return debugInspectorMethods.search(activity, keyword, scope, continuation);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object handleInspect(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
                C15701 c15701;
                String address;
                Activity activity;
                Object objInspect;
                if (continuation instanceof C15701) {
                    c15701 = (C15701) continuation;
                    if ((c15701.label & Integer.MIN_VALUE) != 0) {
                        c15701.label -= Integer.MIN_VALUE;
                    } else {
                        c15701 = new C15701(continuation);
                    }
                } else {
                    c15701 = new C15701(continuation);
                }
                Object $result = c15701.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (c15701.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        String strOptString = params.optString("address");
                        if (strOptString.length() == 0) {
                            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'address' is required");
                        }
                        address = strOptString;
                        WeakReference<Activity> weakReference = currentActivity;
                        if (weakReference == null || (activity = weakReference.get()) == null) {
                            throw new RPCException(-32000, "No active Activity");
                        }
                        DebugInspectorMethods debugInspectorMethods = DebugInspectorMethods.INSTANCE;
                        Intrinsics.checkNotNull(address);
                        c15701.L$0 = address;
                        c15701.label = 1;
                        objInspect = debugInspectorMethods.inspect(activity, address, c15701);
                        if (objInspect == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        address = (String) c15701.L$0;
                        ResultKt.throwOnFailure($result);
                        objInspect = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                JSONObject jSONObject = (JSONObject) objInspect;
                if (jSONObject != null) {
                    return jSONObject;
                }
                JSONObject jSONObjectPut = new JSONObject().put("error", "Node not found at address " + address + " (call viewTree/search first)");
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:7:0x0018  */
            public final Object handleHighlight(JSONObject params, Continuation<? super JSONObject> continuation) throws JSONException, RPCException {
                C15671 c15671;
                Activity activity;
                Object objHighlight;
                if (continuation instanceof C15671) {
                    c15671 = (C15671) continuation;
                    if ((c15671.label & Integer.MIN_VALUE) != 0) {
                        c15671.label -= Integer.MIN_VALUE;
                    } else {
                        c15671 = new C15671(continuation);
                    }
                } else {
                    c15671 = new C15671(continuation);
                }
                Object $result = c15671.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (c15671.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        String strOptString = params.optString("address");
                        if (strOptString.length() == 0) {
                            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'address' is required");
                        }
                        String address = strOptString;
                        String str = "red";
                        String strOptString2 = params.optString("color", "red");
                        if (!(strOptString2.length() == 0)) {
                            str = strOptString2;
                        }
                        String color = str;
                        double duration = params.optDouble(ToolDurationWire.KEY, 2.0d);
                        WeakReference<Activity> weakReference = currentActivity;
                        if (weakReference == null || (activity = weakReference.get()) == null) {
                            throw new RPCException(-32000, "No active Activity");
                        }
                        DebugInspectorMethods debugInspectorMethods = DebugInspectorMethods.INSTANCE;
                        Intrinsics.checkNotNull(address);
                        Intrinsics.checkNotNull(color);
                        c15671.label = 1;
                        objHighlight = debugInspectorMethods.highlight(activity, address, color, duration, c15671);
                        if (objHighlight == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objHighlight = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean ok = ((Boolean) objHighlight).booleanValue();
                JSONObject jSONObjectPut = new JSONObject().put("ok", ok);
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            }

            private final JSONObject handleCloudSync() throws JSONException {
                JSONObject $this$handleCloudSync_u24lambda_u2454 = new JSONObject();
                $this$handleCloudSync_u24lambda_u2454.put("enabled", false);
                $this$handleCloudSync_u24lambda_u2454.put(NotificationCompat.CATEGORY_STATUS, "unsupported");
                $this$handleCloudSync_u24lambda_u2454.put(HelperHandoff.KEY_REASON, "Android build does not include iCloud sync");
                $this$handleCloudSync_u24lambda_u2454.put("devices", new JSONArray());
                $this$handleCloudSync_u24lambda_u2454.put("deviceCount", 0);
                return $this$handleCloudSync_u24lambda_u2454;
            }

            private final JSONObject handleWriteFile(JSONObject params) throws JSONException, RPCException {
                byte[] bArrDecode;
                String strOptString = params.optString("path");
                if (strOptString.length() == 0) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'path' is required");
                }
                String path = strOptString;
                Intrinsics.checkNotNull(path);
                if (!StringsKt.contains$default((CharSequence) path, (CharSequence) "..", false, 2, (Object) null)) {
                    if (!params.has("content")) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid params: 'content' is required");
                    }
                    String content = params.optString("content");
                    String strOptString2 = params.optString("encoding", "utf8");
                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                    String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String str = lowerCase;
                    if (str.length() == 0) {
                        str = "utf8";
                    }
                    String encoding = str;
                    boolean overwrite = params.optBoolean("overwrite", true);
                    String modeStr = params.optString("mode", "0644");
                    File fileResolveHostPath = PRootKernel.INSTANCE.resolveHostPath(path);
                    if (fileResolveHostPath == null) {
                        DebugRPCHandler $this$handleWriteFile_u24lambda_u2457 = this;
                        File rootfsDir = RootfsManager.INSTANCE.getInstance($this$handleWriteFile_u24lambda_u2457.context).getRootfsDir();
                        fileResolveHostPath = new File(rootfsDir, StringsKt.removePrefix(path, (CharSequence) "/"));
                    }
                    File hostFile = fileResolveHostPath;
                    if (hostFile.exists() && !overwrite) {
                        throw new RPCException(-32000, "File exists and overwrite=false: " + path);
                    }
                    if (Intrinsics.areEqual(encoding, "utf8")) {
                        Intrinsics.checkNotNull(content);
                        bArrDecode = content.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bArrDecode, "getBytes(...)");
                    } else if (Intrinsics.areEqual(encoding, "base64")) {
                        try {
                            bArrDecode = Base64.decode(content, 0);
                        } catch (IllegalArgumentException e) {
                            throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid base64 content: " + e.getMessage());
                        }
                    } else {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid encoding: '" + encoding + "' (must be utf8 or base64)");
                    }
                    byte[] bytes = bArrDecode;
                    File parentFile = hostFile.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    Intrinsics.checkNotNull(bytes);
                    FilesKt.writeBytes(hostFile, bytes);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        DebugRPCHandler debugRPCHandler = this;
                        Intrinsics.checkNotNull(modeStr);
                        int modeOct = Integer.parseInt(modeStr, StringsKt.startsWith$default(modeStr, "0", false, 2, (Object) null) ? CharsKt.checkRadix(8) : CharsKt.checkRadix(10));
                        boolean ownerExec = (modeOct & 64) != 0;
                        boolean ownerWrite = (modeOct & 128) != 0;
                        boolean ownerRead = (modeOct & 256) != 0;
                        hostFile.setReadable(ownerRead, true);
                        hostFile.setWritable(ownerWrite, true);
                        Result.m13175constructorimpl(Boolean.valueOf(hostFile.setExecutable(ownerExec, true)));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    JSONObject $this$handleWriteFile_u24lambda_u2459 = new JSONObject();
                    $this$handleWriteFile_u24lambda_u2459.put("ok", true);
                    $this$handleWriteFile_u24lambda_u2459.put("path", path);
                    $this$handleWriteFile_u24lambda_u2459.put("hostPath", hostFile.getAbsolutePath());
                    $this$handleWriteFile_u24lambda_u2459.put("size", bytes.length);
                    return $this$handleWriteFile_u24lambda_u2459;
                }
                throw new RPCException(McpRpc.INVALID_PARAMS, "Invalid path: '..' not allowed");
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            public final Object handleScreenshotCapture(JSONObject params, Continuation<? super JSONObject> continuation) throws RPCException {
                C15731 c15731;
                Activity activity;
                Object objCapture;
                if (continuation instanceof C15731) {
                    c15731 = (C15731) continuation;
                    if ((c15731.label & Integer.MIN_VALUE) != 0) {
                        c15731.label -= Integer.MIN_VALUE;
                    } else {
                        c15731 = new C15731(continuation);
                    }
                } else {
                    c15731 = new C15731(continuation);
                }
                Object $result = c15731.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (c15731.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        String label = params.optString("label", "");
                        float scale = RangesKt.coerceIn((float) params.optDouble("scale", 0.5d), 0.05f, 1.0f);
                        WeakReference<Activity> weakReference = currentActivity;
                        if (weakReference == null || (activity = weakReference.get()) == null) {
                            throw new RPCException(-32000, "No active Activity");
                        }
                        DebugScreenshotRing debugScreenshotRing = DebugScreenshotRing.INSTANCE;
                        Intrinsics.checkNotNull(label);
                        c15731.label = 1;
                        objCapture = debugScreenshotRing.capture(activity, label, scale, c15731);
                        if (objCapture == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        objCapture = $result;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                DebugScreenshotRing.Entry entry = (DebugScreenshotRing.Entry) objCapture;
                return DebugScreenshotRing.INSTANCE.summary(entry);
            }

            private final JSONObject handleScreenshotGet(JSONObject params) throws JSONException, RPCException {
                Integer id = (!params.has("id") || params.isNull("id")) ? null : Integer.valueOf(params.optInt("id"));
                DebugScreenshotRing.Entry entry = DebugScreenshotRing.INSTANCE.get(id);
                if (entry == null) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Screenshot not found" + (id != null ? " for id=" + id : " (buffer empty)"));
                }
                JSONObject $this$handleScreenshotGet_u24lambda_u2460 = new JSONObject();
                $this$handleScreenshotGet_u24lambda_u2460.put("id", entry.getId());
                $this$handleScreenshotGet_u24lambda_u2460.put("label", entry.getLabel());
                $this$handleScreenshotGet_u24lambda_u2460.put("timestamp", entry.getTimestamp());
                $this$handleScreenshotGet_u24lambda_u2460.put("base64", Base64.encodeToString(entry.getPngBytes(), 2));
                $this$handleScreenshotGet_u24lambda_u2460.put("size", entry.getPngBytes().length);
                $this$handleScreenshotGet_u24lambda_u2460.put("encoding", "png");
                return $this$handleScreenshotGet_u24lambda_u2460;
            }

            private final JSONObject handlePermissionsList() throws JSONException {
                JSONArray arr = new JSONArray();
                for (OffloadPermissionManager.ToolPermissionInfo tool : OffloadPermissionManager.INSTANCE.getToolRegistry()) {
                    arr.put(new JSONObject().put("toolName", tool.getToolName()).put("displayName", tool.getDisplayName()).put("category", tool.getCategory().name()).put("defaultLevel", tool.getDefaultLevel().name()).put("currentLevel", OffloadPermissionManager.INSTANCE.getLevel(tool.getToolName()).name()).put("showInSettings", tool.getShowInSettings()));
                }
                JSONObject jSONObjectPut = new JSONObject().put("tools", arr).put("count", arr.length());
                Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                return jSONObjectPut;
            }

            private final JSONObject handleShizukuExec(JSONObject params) throws JSONException, RPCException {
                ArrayList destination$iv$iv;
                if (params.has("args")) {
                    JSONArray arr = params.optJSONArray("args");
                    if (arr == null) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "args must be an array of strings");
                    }
                    int length = arr.length();
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        int it = i;
                        arrayList.add(arr.optString(it));
                    }
                    destination$iv$iv = arrayList;
                } else if (params.has(DshToolRegistry.COMMAND_TOOL)) {
                    String strOptString = params.optString(DshToolRegistry.COMMAND_TOOL);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Iterable $this$filter$iv = new Regex("\\s+").split(StringsKt.trim((CharSequence) strOptString).toString(), 0);
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    destination$iv$iv = (List) destination$iv$iv2;
                } else {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'args' (array) or 'command' (string)");
                }
                Iterable $this$filter$iv2 = destination$iv$iv;
                AppLogger.INSTANCE.info("DebugRPC", "debug.shizuku.exec argv=" + CollectionsKt.joinToString$default($this$filter$iv2, StringUtils.SPACE, null, null, 0, null, null, 62, null));
                ShizukuOffloadHandler handler = new ShizukuOffloadHandler(this.context);
                NativeOffloadRequest request = new NativeOffloadRequest(-1, CollectionsKt.plus((Collection) CollectionsKt.listOf("android-shizuku-cli"), $this$filter$iv2), MapsKt.emptyMap(), "/", null);
                NativeOffloadResult result = handler.handle(request);
                JSONObject $this$handleShizukuExec_u24lambda_u2463 = new JSONObject();
                $this$handleShizukuExec_u24lambda_u2463.put("exitCode", result.getExitCode());
                $this$handleShizukuExec_u24lambda_u2463.put("output", result.getOutput());
                $this$handleShizukuExec_u24lambda_u2463.put("argv", new JSONArray((Collection) $this$filter$iv2));
                return $this$handleShizukuExec_u24lambda_u2463;
            }

            private final JSONObject handleModelUseExec(JSONObject params) throws JSONException, RPCException {
                ArrayList destination$iv$iv;
                List finalArgv;
                if (params.has("args")) {
                    JSONArray arr = params.optJSONArray("args");
                    if (arr == null) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "args must be an array of strings");
                    }
                    int length = arr.length();
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        int it = i;
                        arrayList.add(arr.optString(it));
                    }
                    destination$iv$iv = arrayList;
                } else if (params.has(DshToolRegistry.COMMAND_TOOL)) {
                    String strOptString = params.optString(DshToolRegistry.COMMAND_TOOL);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Iterable $this$filter$iv = new Regex("\\s+").split(StringsKt.trim((CharSequence) strOptString).toString(), 0);
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    destination$iv$iv = (List) destination$iv$iv2;
                } else {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'args' (array) or 'command' (string)");
                }
                List $this$filter$iv2 = destination$iv$iv;
                if (params.has("input")) {
                    String inputBlob = params.optString("input", "");
                    String linuxPath = "/tmp/.debug-modeluse-input-" + System.currentTimeMillis() + ".json";
                    File hostFile = PRootKernel.INSTANCE.resolveHostPath(linuxPath);
                    if (hostFile == null) {
                        throw new RPCException(-32603, "cannot resolve " + linuxPath + " under rootfs");
                    }
                    File parentFile = hostFile.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    Intrinsics.checkNotNull(inputBlob);
                    FilesKt.writeText$default(hostFile, inputBlob, null, 2, null);
                    finalArgv = CollectionsKt.plus((Collection) $this$filter$iv2, (Iterable) CollectionsKt.listOf((Object[]) new String[]{"--input", linuxPath}));
                } else {
                    finalArgv = $this$filter$iv2;
                }
                AppLogger.INSTANCE.info("DebugRPC", "debug.modelUse.exec argv=" + CollectionsKt.joinToString$default(finalArgv, StringUtils.SPACE, null, null, 0, null, null, 62, null));
                Context applicationContext = this.context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                MinisApp app = (MinisApp) applicationContext;
                ModelUseOffloadHandler handler = new ModelUseOffloadHandler(this.context, app.getProviderRepository());
                NativeOffloadRequest request = new NativeOffloadRequest(-1, CollectionsKt.plus((Collection) CollectionsKt.listOf("minis-model-use"), (Iterable) finalArgv), MapsKt.emptyMap(), "/", null);
                NativeOffloadResult result = handler.handle(request);
                JSONObject $this$handleModelUseExec_u24lambda_u2466 = new JSONObject();
                $this$handleModelUseExec_u24lambda_u2466.put("exitCode", result.getExitCode());
                $this$handleModelUseExec_u24lambda_u2466.put("output", result.getOutput());
                $this$handleModelUseExec_u24lambda_u2466.put("argv", new JSONArray((Collection) finalArgv));
                return $this$handleModelUseExec_u24lambda_u2466;
            }

            private final JSONObject handleCalendarExec(JSONObject params) throws JSONException, RPCException {
                ArrayList arrayList;
                if (params.has("args")) {
                    JSONArray arr = params.optJSONArray("args");
                    if (arr == null) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "args must be an array of strings");
                    }
                    int length = arr.length();
                    ArrayList arrayList2 = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        int it = i;
                        arrayList2.add(arr.optString(it));
                    }
                    arrayList = arrayList2;
                } else if (params.has(DshToolRegistry.COMMAND_TOOL)) {
                    String strOptString = params.optString(DshToolRegistry.COMMAND_TOOL);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Iterable $this$filter$iv = new Regex("\\s+").split(StringsKt.trim((CharSequence) strOptString).toString(), 0);
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    arrayList = (List) destination$iv$iv;
                } else {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'args' (array) or 'command' (string)");
                }
                List argvTail = arrayList;
                AppLogger.INSTANCE.info("DebugRPC", "debug.calendar.exec argv=" + CollectionsKt.joinToString$default(argvTail, StringUtils.SPACE, null, null, 0, null, null, 62, null));
                if (Intrinsics.areEqual(CollectionsKt.firstOrNull(argvTail), "debug-local")) {
                    return calendarDebugLocal(CollectionsKt.drop(argvTail, 1));
                }
                Context applicationContext = this.context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                CalendarOffloadHandler handler = new CalendarOffloadHandler(applicationContext);
                NativeOffloadRequest request = new NativeOffloadRequest(-1, CollectionsKt.plus((Collection) CollectionsKt.listOf("android-calendar"), (Iterable) argvTail), MapsKt.emptyMap(), "/", null);
                NativeOffloadResult result = handler.handle(request);
                JSONObject $this$handleCalendarExec_u24lambda_u2469 = new JSONObject();
                $this$handleCalendarExec_u24lambda_u2469.put("exitCode", result.getExitCode());
                $this$handleCalendarExec_u24lambda_u2469.put("output", result.getOutput());
                $this$handleCalendarExec_u24lambda_u2469.put("argv", new JSONArray((Collection) argvTail));
                return $this$handleCalendarExec_u24lambda_u2469;
            }

            private final JSONObject calendarDebugLocal(List<String> argv) throws JSONException, RPCException {
                int i;
                Long longOrNull;
                Object lastPathSegment;
                Object lastPathSegment2;
                Long longOrNull2;
                ContentResolver cr = this.context.getContentResolver();
                Uri syncUri = CalendarContract.Calendars.CONTENT_URI.buildUpon().appendQueryParameter("caller_is_syncadapter", "true").appendQueryParameter("account_name", "minis-debug").appendQueryParameter("account_type", "LOCAL").build();
                JSONObject out = new JSONObject().put("argv", new JSONArray((Collection) argv));
                String str = (String) CollectionsKt.firstOrNull((List) argv);
                if (str != null) {
                    switch (str) {
                        case "legacy-allday":
                            String str2 = (String) CollectionsKt.getOrNull(argv, 1);
                            if (str2 == null || (longOrNull = StringsKt.toLongOrNull(str2)) == null) {
                                throw new RPCException(McpRpc.INVALID_PARAMS, "legacy-allday <calendar_id> <YYYY-MM-DD>");
                            }
                            long calId = longOrNull.longValue();
                            CalendarOffloadHandler.Companion companion = CalendarOffloadHandler.INSTANCE;
                            String str3 = (String) CollectionsKt.getOrNull(argv, 2);
                            if (str3 == null) {
                                str3 = "";
                            }
                            Long date$app_githubDebug = companion.parseDate$app_githubDebug(str3);
                            if (date$app_githubDebug == null) {
                                throw new RPCException(McpRpc.INVALID_PARAMS, "legacy-allday <calendar_id> <YYYY-MM-DD>");
                            }
                            long day = date$app_githubDebug.longValue();
                            Pair<Long, Long> pairAllDayBounds$app_githubDebug = CalendarOffloadHandler.INSTANCE.allDayBounds$app_githubDebug(day, Long.valueOf(day));
                            long s0 = pairAllDayBounds$app_githubDebug.component1().longValue();
                            long e0 = pairAllDayBounds$app_githubDebug.component2().longValue();
                            ContentValues v = new ContentValues();
                            v.put("calendar_id", Long.valueOf(calId));
                            v.put(ChatSearchUnits.TITLE, "Omega legacy all-day probe");
                            v.put("dtstart", Long.valueOf(s0));
                            v.put("dtend", Long.valueOf(e0));
                            v.put("allDay", (Integer) 1);
                            v.put("eventTimezone", "UTC");
                            Uri uri = cr.insert(CalendarContract.Events.CONTENT_URI, v);
                            JSONObject jSONObjectPut = out.put("exitCode", uri != null ? 0 : 1);
                            if (uri == null || (lastPathSegment = uri.getLastPathSegment()) == null) {
                                lastPathSegment = JSONObject.NULL;
                            }
                            jSONObjectPut.put("event_id", lastPathSegment);
                            Intrinsics.checkNotNull(out);
                            return out;
                        case "create":
                            ContentValues v2 = new ContentValues();
                            v2.put("account_name", "minis-debug");
                            v2.put("account_type", "LOCAL");
                            v2.put(HintConstants.AUTOFILL_HINT_NAME, "minis_debug_local");
                            v2.put("calendar_displayName", "Omega Debug (local)");
                            v2.put("calendar_color", (Integer) (-7829368));
                            v2.put("calendar_access_level", Integer.valueOf(ModelSearch.SUBSTRING));
                            v2.put("ownerAccount", "minis-debug");
                            v2.put("visible", (Integer) 1);
                            v2.put("sync_events", (Integer) 1);
                            v2.put("calendar_timezone", TimeZone.getDefault().getID());
                            Uri uri2 = cr.insert(syncUri, v2);
                            JSONObject jSONObjectPut2 = out.put("exitCode", uri2 != null ? 0 : 1);
                            if (uri2 == null || (lastPathSegment2 = uri2.getLastPathSegment()) == null) {
                                lastPathSegment2 = JSONObject.NULL;
                            }
                            jSONObjectPut2.put("calendar_id", lastPathSegment2);
                            Intrinsics.checkNotNull(out);
                            return out;
                        case "delete":
                            int n = cr.delete(syncUri, "account_name=? AND account_type=?", new String[]{"minis-debug", "LOCAL"});
                            out.put("exitCode", 0).put("deleted_calendars", n);
                            Intrinsics.checkNotNull(out);
                            return out;
                        case "raw":
                            String str4 = (String) CollectionsKt.getOrNull(argv, 1);
                            if (str4 == null || (longOrNull2 = StringsKt.toLongOrNull(str4)) == null) {
                                throw new RPCException(McpRpc.INVALID_PARAMS, "raw <event_id>");
                            }
                            long id = longOrNull2.longValue();
                            Cursor cursorQuery = cr.query(CalendarContract.Events.CONTENT_URI.buildUpon().appendPath(String.valueOf(id)).build(), new String[]{"dtstart", "dtend", "allDay", "eventTimezone", "rrule", ChatSearchUnits.TITLE, "calendar_id"}, null, null, null);
                            if (cursorQuery != null) {
                                Cursor cursor = cursorQuery;
                                try {
                                    Cursor c = cursor;
                                    if (c.moveToFirst()) {
                                        SimpleDateFormat utc = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
                                        utc.setTimeZone(TimeZone.getTimeZone("UTC"));
                                        JSONObject jSONObjectPut3 = out.put("exitCode", 0).put("dtstart", c.getLong(0)).put("dtstart_utc", utc.format(new Date(c.getLong(0)))).put("dtend", c.isNull(1) ? JSONObject.NULL : Long.valueOf(c.getLong(1))).put("dtend_utc", c.isNull(1) ? JSONObject.NULL : utc.format(new Date(c.getLong(1)))).put("all_day", c.getInt(2));
                                        Object string = c.getString(3);
                                        if (string == null) {
                                            string = JSONObject.NULL;
                                        }
                                        JSONObject jSONObjectPut4 = jSONObjectPut3.put("event_timezone", string);
                                        Object string2 = c.getString(4);
                                        if (string2 == null) {
                                            string2 = JSONObject.NULL;
                                        }
                                        JSONObject jSONObjectPut5 = jSONObjectPut4.put("rrule", string2);
                                        String string3 = c.getString(5);
                                        jSONObjectPut5.put(ChatSearchUnits.TITLE, string3 == null ? "" : string3).put("calendar_id", c.getLong(6));
                                    } else {
                                        out.put("exitCode", 1).put("error", "not found");
                                    }
                                    CloseableKt.closeFinally(cursor, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        CloseableKt.closeFinally(cursor, th);
                                        throw th2;
                                    }
                                }
                            }
                            Intrinsics.checkNotNull(out);
                            return out;
                        default:
                            i = McpRpc.INVALID_PARAMS;
                            break;
                    }
                } else {
                    i = McpRpc.INVALID_PARAMS;
                }
                throw new RPCException(i, "debug-local create | delete | raw <id> | legacy-allday <cal> <date>");
            }

            private final JSONObject handleSessionsExec(JSONObject params) throws JSONException, RPCException {
                ArrayList destination$iv$iv;
                if (params.has("args")) {
                    JSONArray arr = params.optJSONArray("args");
                    if (arr == null) {
                        throw new RPCException(McpRpc.INVALID_PARAMS, "args must be an array of strings");
                    }
                    int length = arr.length();
                    ArrayList arrayList = new ArrayList(length);
                    for (int i = 0; i < length; i++) {
                        int it = i;
                        arrayList.add(arr.optString(it));
                    }
                    destination$iv$iv = arrayList;
                } else if (params.has(DshToolRegistry.COMMAND_TOOL)) {
                    String strOptString = params.optString(DshToolRegistry.COMMAND_TOOL);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    Iterable $this$filter$iv = new Regex("\\s+").split(StringsKt.trim((CharSequence) strOptString).toString(), 0);
                    Collection destination$iv$iv2 = new ArrayList();
                    for (Object element$iv$iv : $this$filter$iv) {
                        String it2 = (String) element$iv$iv;
                        if (it2.length() > 0) {
                            destination$iv$iv2.add(element$iv$iv);
                        }
                    }
                    destination$iv$iv = (List) destination$iv$iv2;
                } else {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'args' (array) or 'command' (string)");
                }
                Iterable $this$filter$iv2 = destination$iv$iv;
                AppLogger.INSTANCE.info("DebugRPC", "debug.sessions.exec argv=" + CollectionsKt.joinToString$default($this$filter$iv2, StringUtils.SPACE, null, null, 0, null, null, 62, null));
                Context applicationContext = this.context.getApplicationContext();
                Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.openminis.app.MinisApp");
                MinisApp app = (MinisApp) applicationContext;
                SessionsOffloadHandler handler = new SessionsOffloadHandler(app.getChatRepository(), null, null, null, 14, null);
                NativeOffloadRequest request = new NativeOffloadRequest(-1, CollectionsKt.plus((Collection) CollectionsKt.listOf("minis-sessions-cli"), $this$filter$iv2), MapsKt.emptyMap(), "/", null);
                NativeOffloadResult result = handler.handle(request);
                JSONObject $this$handleSessionsExec_u24lambda_u2476 = new JSONObject();
                $this$handleSessionsExec_u24lambda_u2476.put("exitCode", result.getExitCode());
                $this$handleSessionsExec_u24lambda_u2476.put("output", result.getOutput());
                $this$handleSessionsExec_u24lambda_u2476.put("argv", new JSONArray((Collection) $this$filter$iv2));
                return $this$handleSessionsExec_u24lambda_u2476;
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            private final JSONObject handleMinisConfigExec(JSONObject params) throws JSONException, RPCException {
                boolean z;
                String sub = params.optString("subcommand", "");
                Intrinsics.checkNotNull(sub);
                boolean z2 = true;
                if (!(sub.length() > 0)) {
                    sub = null;
                }
                if (sub == null) {
                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'subcommand' — one of: set, get, topics, topic-help, audit-list");
                }
                switch (sub.hashCode()) {
                    case -880801505:
                        if (sub.equals("topic-help")) {
                            String topic = params.optString("topic", "");
                            Intrinsics.checkNotNull(topic);
                            if (!(topic.length() > 0)) {
                                topic = null;
                            }
                            if (topic == null) {
                                throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'topic' for subcommand=topic-help");
                            }
                            JSONArray arr = ConfigBridge.INSTANCE.allTopics();
                            Iterable $this$any$iv = RangesKt.until(0, arr.length());
                            if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                                z = false;
                            } else {
                                Iterator it = $this$any$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        int element$iv = ((IntIterator) it).nextInt();
                                        if (Intrinsics.areEqual(arr.optString(element$iv), topic)) {
                                            z = true;
                                        }
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            boolean known = z;
                            if (!known) {
                                throw new RPCException(McpRpc.INVALID_PARAMS, "Unknown topic '" + topic + "' — call subcommand=topics");
                            }
                            JSONArray fields = ConfigBridge.INSTANCE.fieldsForTopic(topic);
                            JSONObject $this$handleMinisConfigExec_u24lambda_u2489 = new JSONObject();
                            $this$handleMinisConfigExec_u24lambda_u2489.put("ok", true);
                            $this$handleMinisConfigExec_u24lambda_u2489.put("topic", topic);
                            $this$handleMinisConfigExec_u24lambda_u2489.put("empty", fields.length() == 0);
                            $this$handleMinisConfigExec_u24lambda_u2489.put("fields", fields);
                            return $this$handleMinisConfigExec_u24lambda_u2489;
                        }
                        break;
                    case -868034268:
                        if (sub.equals("topics")) {
                            JSONObject $this$handleMinisConfigExec_u24lambda_u2485 = new JSONObject();
                            $this$handleMinisConfigExec_u24lambda_u2485.put("ok", true);
                            $this$handleMinisConfigExec_u24lambda_u2485.put("topics", ConfigBridge.INSTANCE.allTopics());
                            return $this$handleMinisConfigExec_u24lambda_u2485;
                        }
                        break;
                    case 102230:
                        if (sub.equals("get")) {
                            String path = params.optString("path", "");
                            Intrinsics.checkNotNull(path);
                            if (!(path.length() > 0)) {
                                path = null;
                            }
                            if (path == null) {
                                throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'path' for subcommand=get");
                            }
                            String filter = params.optString("filter", "");
                            Intrinsics.checkNotNull(filter);
                            if (!(filter.length() > 0)) {
                                filter = null;
                            }
                            int page = params.optInt("page", 0);
                            int pageSize = params.optInt("pageSize", 0);
                            AppLogger.INSTANCE.info("DebugRPC", "debug.minisConfig.exec get path=" + path);
                            return ConfigBridge.INSTANCE.readField(path, filter, page, pageSize);
                        }
                        break;
                    case 113762:
                        if (sub.equals("set")) {
                            JSONArray arr2 = params.optJSONArray("items");
                            if (arr2 == null) {
                                String path2 = params.optString("path", "");
                                Intrinsics.checkNotNull(path2);
                                if (!(path2.length() > 0)) {
                                    path2 = null;
                                }
                                if (path2 == null) {
                                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'path' (or 'items') for subcommand=set");
                                }
                                String valueJson = params.optString("value_json", "");
                                Intrinsics.checkNotNull(valueJson);
                                if (!(valueJson.length() > 0)) {
                                    valueJson = null;
                                }
                                if (valueJson == null) {
                                    throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'value_json' for subcommand=set");
                                }
                                JSONArray jSONArray = new JSONArray();
                                JSONObject $this$handleMinisConfigExec_u24lambda_u2482_u24lambda_u2481 = new JSONObject();
                                $this$handleMinisConfigExec_u24lambda_u2482_u24lambda_u2481.put("path", path2);
                                $this$handleMinisConfigExec_u24lambda_u2482_u24lambda_u2481.put("value_json", valueJson);
                                arr2 = jSONArray.put($this$handleMinisConfigExec_u24lambda_u2482_u24lambda_u2481);
                            } else {
                                if (arr2.length() == 0) {
                                    throw new RPCException(McpRpc.INVALID_PARAMS, "'items' must not be empty for subcommand=set");
                                }
                                int i = 0;
                                int length = arr2.length();
                                while (i < length) {
                                    JSONObject it2 = arr2.optJSONObject(i);
                                    if (it2 == null) {
                                        throw new RPCException(McpRpc.INVALID_PARAMS, "items[" + i + "] must be an object");
                                    }
                                    String strOptString = it2.optString("path", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    if (strOptString.length() == 0 ? z2 : false) {
                                        throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'path' in items[" + i + "]");
                                    }
                                    String strOptString2 = it2.optString("value_json", "");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    if (strOptString2.length() == 0) {
                                        throw new RPCException(McpRpc.INVALID_PARAMS, "Missing 'value_json' in items[" + i + "]");
                                    }
                                    i++;
                                    z2 = true;
                                }
                            }
                            JSONArray items = arr2;
                            boolean skip = params.optBoolean("skipConfirmation", true);
                            AppLogger.INSTANCE.info("DebugRPC", "debug.minisConfig.exec set items=" + items.length() + " skipConfirmation=" + skip);
                            return (JSONObject) BuildersKt__BuildersKt.runBlocking$default(null, new C15711(items, skip, null), 1, null);
                        }
                        break;
                    case 1646094160:
                        if (sub.equals("audit-list")) {
                            int limit = RangesKt.coerceIn(params.optInt("limit", 100), 1, 1000);
                            String it3 = params.optString("scope", "");
                            Intrinsics.checkNotNull(it3);
                            String scope = it3.length() > 0 ? it3 : null;
                            return ConfigBridge.INSTANCE.auditList(limit, scope);
                        }
                        break;
                }
                throw new RPCException(McpRpc.INVALID_PARAMS, "Unknown subcommand '" + sub + "' — one of: set, get, topics, topic-help, audit-list");
            }

            /* JADX INFO: renamed from: com.openminis.app.debug.DebugRPCHandler$handleMinisConfigExec$1, reason: invalid class name and case insensitive filesystem */
            /* JADX INFO: compiled from: DebugRPCHandler.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "com.openminis.app.debug.DebugRPCHandler$handleMinisConfigExec$1", f = "DebugRPCHandler.kt", i = {}, l = {1593}, m = "invokeSuspend", n = {}, s = {})
            static final class C15711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super JSONObject>, Object> {
                final /* synthetic */ JSONArray $items;
                final /* synthetic */ boolean $skip;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C15711(JSONArray jSONArray, boolean z, Continuation<? super C15711> continuation) {
                    super(2, continuation);
                    this.$items = jSONArray;
                    this.$skip = z;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C15711(this.$items, this.$skip, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super JSONObject> continuation) {
                    return ((C15711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object $result) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            ConfigBridge configBridge = ConfigBridge.INSTANCE;
                            JSONArray jSONArray = this.$items;
                            Intrinsics.checkNotNull(jSONArray);
                            this.label = 1;
                            Object objPerformWriteBatch = configBridge.performWriteBatch(jSONArray, "debug.minisConfig.exec", "debug-rpc", null, this.$skip, this);
                            if (objPerformWriteBatch == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return objPerformWriteBatch;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            return $result;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
            }
        }
