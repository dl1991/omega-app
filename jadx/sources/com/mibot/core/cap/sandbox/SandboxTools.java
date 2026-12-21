package com.mibot.core.cap.sandbox;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.sandbox.Attachments;
import com.mibot.cap.web.UploadStaging;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.mibot.core.knowledge.ScriptEntry;
import com.mibot.core.knowledge.ScriptManifest;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.tool.ArgError;
import com.mibot.core.tool.Args;
import com.mibot.core.tool.OutputClip;
import com.mibot.core.tool.SubActions;
import com.mibot.core.tool.ToolExecution;
import com.mibot.core.tool.ToolIndex;
import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxPaths;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.provider.ImageBudget;
import com.openminis.app.tools.FileToolIO;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.io.CloseableKt;
import kotlin.io.path.PathsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.time.DurationKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;
import kotlinx.serialization.json.JsonPrimitive;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SandboxTools.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001uB\u008d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0006\u0010\u0015\u001a\u00020\bJa\u0010\u001a\u001a\u00020\u001b2Q\u0010\u001c\u001aM\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0013\u0012\u00110!¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0#\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001d¢\u0006\u0002\b$H\u0086@¢\u0006\u0002\u0010%J\u0010\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*H\u0002JB\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010 \u001a\u00020\u00062\b\b\u0002\u0010.\u001a\u00020\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0080@¢\u0006\u0004\b3\u00104JJ\u00105\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010 \u001a\u00020\u00062\u0006\u00106\u001a\u00020\b2\b\b\u0002\u0010.\u001a\u00020\u00062\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u00101\u001a\u0004\u0018\u000102H\u0080@¢\u0006\u0004\b7\u00108J&\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010.\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0002J\u0018\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00060<2\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\n\u0010?\u001a\u0004\u0018\u00010\u001bH\u0002J\u001e\u0010@\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020B2\u0006\u0010 \u001a\u00020\u0006H\u0082@¢\u0006\u0002\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u00062\u0006\u0010 \u001a\u00020\u0006H\u0002J\"\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\bH\u0002J\u0018\u0010I\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010K\u001a\u00020LH\u0002J\u001d\u0010M\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0002\bNJ(\u0010O\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020SH\u0002J.\u0010U\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020S\u0018\u00010V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020S2\u0006\u0010Z\u001a\u00020\bH\u0002J\u001d\u0010[\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0002\b\\J \u0010]\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010 \u001a\u00020\u0006H\u0080@¢\u0006\u0004\b^\u0010_J \u0010`\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u00062\u0006\u0010b\u001a\u00020c2\u0006\u0010d\u001a\u00020cH\u0002J \u0010e\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010 \u001a\u00020\u0006H\u0080@¢\u0006\u0004\bf\u0010_J(\u0010g\u001a\u00020\u001b2\u0006\u0010J\u001a\u00020\u00062\u0006\u0010h\u001a\u00020\u00122\u0006\u0010i\u001a\u00020\u00062\u0006\u0010j\u001a\u00020\u0006H\u0002J\u0010\u0010k\u001a\u00020\u001b2\u0006\u0010j\u001a\u00020\u0006H\u0002J\b\u0010l\u001a\u00020\u001bH\u0002J!\u0010m\u001a\u00020n2\u0017\u0010o\u001a\u0013\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0002\b$H\u0002J\"\u0010q\u001a\u00020\u001b2\u0006\u0010r\u001a\u00020\u00062\u0006\u0010s\u001a\u00020\u00062\b\b\u0002\u0010t\u001a\u00020\bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0012\u0010&\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010'¨\u0006v"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxTools;", "", "sandbox", "Lcom/mibot/core/cap/sandbox/SandboxPort;", "workspace", "Lkotlin/Function0;", "", "visionEnabled", "", "search", "Lcom/mibot/core/cap/sandbox/SearchLimits;", "onCommand", "Lkotlin/Function1;", "", "onProgress", "onPreparing", "onScript", "prepareWaitMs", "", "<init>", "(Lcom/mibot/core/cap/sandbox/SandboxPort;Lkotlin/jvm/functions/Function0;ZLcom/mibot/core/cap/sandbox/SearchLimits;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;J)V", "available", "tree", "Lcom/mibot/core/workspace/SandboxTree;", "getTree", "()Lcom/mibot/core/workspace/SandboxTree;", "run", "Lcom/mibot/core/tool/ToolExecution;", "op", "Lkotlin/Function4;", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "ws", "Lcom/mibot/core/cap/sandbox/SandboxStatus$Ready;", "ready", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function4;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastNetwork", "Ljava/lang/Boolean;", "describe", "s", "Lcom/mibot/core/cap/sandbox/SandboxStatus;", "runCommand", "a", "Lcom/mibot/core/tool/Args;", "callId", "sub", "Lcom/mibot/core/tool/SubActions;", "tools", "Lcom/mibot/core/tool/ToolIndex;", "runCommand$core", "(Lcom/mibot/core/tool/Args;Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/tool/SubActions;Lcom/mibot/core/tool/ToolIndex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runScript", Routes.NETWORK, "runScript$core", "(Lcom/mibot/core/tool/Args;Ljava/lang/String;ZLjava/lang/String;Lcom/mibot/core/tool/SubActions;Lcom/mibot/core/tool/ToolIndex;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "phoneHandler", "Lcom/mibot/core/cap/sandbox/PhoneCommandHandler;", "scriptArgs", "", "v", "Lkotlinx/serialization/json/JsonElement;", "storageLow", "commandResult", "r", "Lcom/mibot/core/cap/sandbox/CommandResult;", "(Lcom/mibot/core/cap/sandbox/CommandResult;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "workspaceHint", "resolve", "Lcom/mibot/core/cap/sandbox/SandboxTools$Target;", "raw", "write", "refused", "path", "e", "Lcom/mibot/core/workspace/SandboxError;", "readFile", "readFile$core", "readOpened", "g", "Lcom/mibot/core/workspace/GatedFile;", "offset", "", "limit", "decodeUtf8", "Lkotlin/Pair;", "bytes", "", MainScreenWatch.KEY_FROM, "eof", "writeFile", "writeFile$core", "searchFiles", "searchFiles$core", "(Lcom/mibot/core/tool/Args;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sandboxPathOf", "base", "root", "Ljava/nio/file/Path;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "shareFile", "shareFile$core", "notText", "size", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "why", "unavailable", "outside", "okObj", "Lkotlinx/serialization/json/JsonObject;", "b", "Lkotlinx/serialization/json/JsonObjectBuilder;", "fail", "error", "message", "recoverable", "Target", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxTools {
    private Boolean lastNetwork;
    private final Function1<String, Unit> onCommand;
    private final Function0<Unit> onPreparing;
    private final Function1<String, Unit> onProgress;
    private final Function1<String, Unit> onScript;
    private final long prepareWaitMs;
    private final SandboxPort sandbox;
    private final SearchLimits search;
    private final boolean visionEnabled;
    private final Function0<String> workspace;

    /* JADX INFO: renamed from: com.mibot.core.cap.sandbox.SandboxTools$commandResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0, 0, 0, 0, 0}, l = {221}, m = "commandResult", n = {"this", "r", "ws", "shown", "truncated"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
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
            return SandboxTools.this.commandResult(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mibot.core.cap.sandbox.SandboxTools$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.cap.sandbox.SandboxTools", f = "SandboxTools.kt", i = {0, 0, 1, 1}, l = {114, 121}, m = "run", n = {"this", "op", "this", "ready"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C11741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C11741(Continuation<? super C11741> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SandboxTools.this.run(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxTools(SandboxPort sandbox, Function0<String> workspace, boolean visionEnabled, SearchLimits search, Function1<? super String, Unit> onCommand, Function1<? super String, Unit> onProgress, Function0<Unit> onPreparing, Function1<? super String, Unit> function1, long prepareWaitMs) {
        Intrinsics.checkNotNullParameter(sandbox, "sandbox");
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        Intrinsics.checkNotNullParameter(search, "search");
        Intrinsics.checkNotNullParameter(onCommand, "onCommand");
        Intrinsics.checkNotNullParameter(onProgress, "onProgress");
        Intrinsics.checkNotNullParameter(onPreparing, "onPreparing");
        this.sandbox = sandbox;
        this.workspace = workspace;
        this.visionEnabled = visionEnabled;
        this.search = search;
        this.onCommand = onCommand;
        this.onProgress = onProgress;
        this.onPreparing = onPreparing;
        this.onScript = function1;
        this.prepareWaitMs = prepareWaitMs;
    }

    public /* synthetic */ SandboxTools(SandboxPort sandboxPort, Function0 function0, boolean z, SearchLimits searchLimits, Function1 function1, Function1 function2, Function0 function3, Function1 function4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxPort, function0, z, (i & 8) != 0 ? new SearchLimits(0, 0L, 0L, 7, null) : searchLimits, (i & 16) != 0 ? new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools._init_$lambda$0((String) obj);
            }
        } : function1, (i & 32) != 0 ? new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools._init_$lambda$1((String) obj);
            }
        } : function2, (i & 64) != 0 ? new Function0() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Unit.INSTANCE;
            }
        } : function3, (i & 128) != 0 ? null : function4, (i & 256) != 0 ? 120000L : j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public final boolean available() {
        return !(this.sandbox.status() instanceof SandboxStatus.Unsupported);
    }

    public final SandboxTree getTree() {
        return this.sandbox.getTree();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:29:0x0089  */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    /* JADX WARN: Code duplicated, block: B:34:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:56:0x0101  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object run(Function4<? super SandboxTools, ? super String, ? super SandboxStatus.Ready, ? super Continuation<? super ToolExecution>, ? extends Object> function4, Continuation<? super ToolExecution> continuation) {
        C11741 c11741;
        SandboxTools sandboxTools;
        Function4<? super SandboxTools, ? super String, ? super SandboxStatus.Ready, ? super Continuation<? super ToolExecution>, ? extends Object> function5;
        SandboxStatus status;
        Object objAwaitReady;
        SandboxStatus.Ready ready;
        SandboxStatus.Ready ready2;
        SandboxStatus.Ready ready3;
        SandboxTools sandboxTools2;
        Object objInvoke;
        String str;
        String message;
        ToolExecution toolExecutionFail;
        ToolExecution result;
        Boolean before;
        if (continuation instanceof C11741) {
            c11741 = (C11741) continuation;
            if ((c11741.label & Integer.MIN_VALUE) != 0) {
                c11741.label -= Integer.MIN_VALUE;
            } else {
                c11741 = new C11741(continuation);
            }
        } else {
            c11741 = new C11741(continuation);
        }
        C11741 c11742 = c11741;
        Object $result = c11742.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c11742.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                sandboxTools = this;
                function5 = function4;
                status = sandboxTools.sandbox.status();
                if (!(status instanceof SandboxStatus.Ready) && !(status instanceof SandboxStatus.Unsupported)) {
                    sandboxTools.onPreparing.invoke();
                    SandboxPort sandboxPort = sandboxTools.sandbox;
                    long j = sandboxTools.prepareWaitMs;
                    c11742.L$0 = sandboxTools;
                    c11742.L$1 = function5;
                    c11742.label = 1;
                    objAwaitReady = sandboxPort.awaitReady(j, c11742);
                    if (objAwaitReady == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    status = (SandboxStatus) objAwaitReady;
                }
                if (status instanceof SandboxStatus.Ready) {
                    ready = (SandboxStatus.Ready) status;
                } else {
                    ready = null;
                }
                if (ready == null) {
                    if (status instanceof SandboxStatus.Unsupported) {
                        str = "These tools are not supported on this device. Do the task without them.";
                    } else {
                        str = "The Linux environment is not ready yet (" + sandboxTools.describe(status) + "). Try again in a minute, or do the task without these tools.";
                    }
                    return sandboxTools.fail("sandbox_unavailable", str, status instanceof SandboxStatus.Unsupported ? false : true);
                }
                ready2 = ready;
                String ws = sandboxTools.workspace.invoke();
                try {
                    c11742.L$0 = sandboxTools;
                    c11742.L$1 = ready2;
                    c11742.label = 2;
                    objInvoke = function5.invoke(sandboxTools, ws, ready2, c11742);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    ready3 = ready2;
                    sandboxTools2 = sandboxTools;
                    toolExecutionFail = (ToolExecution) objInvoke;
                    result = toolExecutionFail;
                    before = sandboxTools2.lastNetwork;
                    sandboxTools2.lastNetwork = Boxing.boxBoolean(ready3.getNetwork());
                    if (before != null || Intrinsics.areEqual(before, Boxing.boxBoolean(ready3.getNetwork()))) {
                        return result;
                    }
                    String note = ready3.getNetwork() ? "Network access for the sandbox was turned on since your last sandbox call." : "Network access for the sandbox was turned off since your last sandbox call; commands can no longer reach the internet.";
                    return new ToolExecution(new JsonObject(MapsKt.plus(result.getContent(), TuplesKt.to("networkNote", JsonElementKt.JsonPrimitive(note)))), null, result.getChanged(), result.getOutcome(), result.getFrame(), result.getImages(), result.getRecord(), result.getScreenElements(), null, null, null, 0L, 3842, null);
                } catch (SandboxError e) {
                    e = e;
                    ready3 = ready2;
                    sandboxTools2 = sandboxTools;
                    String code = e.getCode();
                    message = e.getMessage();
                    if (message == null) {
                        message = e.getCode();
                    }
                    toolExecutionFail = sandboxTools2.fail(code, message, e.getRecoverable());
                }
                break;
            case 1:
                function5 = (Function4) c11742.L$1;
                sandboxTools = (SandboxTools) c11742.L$0;
                ResultKt.throwOnFailure($result);
                objAwaitReady = $result;
                status = (SandboxStatus) objAwaitReady;
                if (status instanceof SandboxStatus.Ready) {
                    ready = (SandboxStatus.Ready) status;
                } else {
                    ready = null;
                }
                if (ready == null) {
                    if (status instanceof SandboxStatus.Unsupported) {
                        str = "These tools are not supported on this device. Do the task without them.";
                    } else {
                        str = "The Linux environment is not ready yet (" + sandboxTools.describe(status) + "). Try again in a minute, or do the task without these tools.";
                    }
                    return sandboxTools.fail("sandbox_unavailable", str, status instanceof SandboxStatus.Unsupported ? false : true);
                }
                ready2 = ready;
                String ws2 = sandboxTools.workspace.invoke();
                c11742.L$0 = sandboxTools;
                c11742.L$1 = ready2;
                c11742.label = 2;
                objInvoke = function5.invoke(sandboxTools, ws2, ready2, c11742);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ready3 = ready2;
                sandboxTools2 = sandboxTools;
                toolExecutionFail = (ToolExecution) objInvoke;
                result = toolExecutionFail;
                before = sandboxTools2.lastNetwork;
                sandboxTools2.lastNetwork = Boxing.boxBoolean(ready3.getNetwork());
                if (before != null) {
                    break;
                }
                return result;
            case 2:
                ready3 = (SandboxStatus.Ready) c11742.L$1;
                sandboxTools2 = (SandboxTools) c11742.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objInvoke = $result;
                    toolExecutionFail = (ToolExecution) objInvoke;
                    break;
                } catch (SandboxError e2) {
                    e = e2;
                    String code2 = e.getCode();
                    message = e.getMessage();
                    if (message == null) {
                        message = e.getCode();
                    }
                    toolExecutionFail = sandboxTools2.fail(code2, message, e.getRecoverable());
                }
                result = toolExecutionFail;
                before = sandboxTools2.lastNetwork;
                sandboxTools2.lastNetwork = Boxing.boxBoolean(ready3.getNetwork());
                if (before != null) {
                    break;
                }
                return result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String describe(SandboxStatus s) {
        if (s instanceof SandboxStatus.Unsupported) {
            return "not supported on this device: " + ((SandboxStatus.Unsupported) s).getReason();
        }
        if (Intrinsics.areEqual(s, SandboxStatus.NotInstalled.INSTANCE)) {
            return "not installed";
        }
        if (s instanceof SandboxStatus.Installing) {
            return "installing, " + ((SandboxStatus.Installing) s).getPercent() + "%";
        }
        if (s instanceof SandboxStatus.Broken) {
            return "broken: " + ((SandboxStatus.Broken) s).getReason();
        }
        if (s instanceof SandboxStatus.Ready) {
            return "ready";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ Object runCommand$core$default(SandboxTools sandboxTools, Args args, String str, String str2, SubActions subActions, ToolIndex toolIndex, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "sandbox";
        }
        return sandboxTools.runCommand$core(args, str, str2, (i & 8) != 0 ? null : subActions, (i & 16) != 0 ? null : toolIndex, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object runCommand$core(Args a, String ws, String callId, SubActions sub, ToolIndex tools, Continuation<? super ToolExecution> continuation) throws ArgError {
        SandboxTools$runCommand$1 sandboxTools$runCommand$1;
        char c;
        String cwd;
        String ws2;
        Object obj;
        SandboxTools sandboxTools;
        if (continuation instanceof SandboxTools$runCommand$1) {
            sandboxTools$runCommand$1 = (SandboxTools$runCommand$1) continuation;
            if ((sandboxTools$runCommand$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$runCommand$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$runCommand$1 = new SandboxTools$runCommand$1(this, continuation);
            }
        } else {
            sandboxTools$runCommand$1 = new SandboxTools$runCommand$1(this, continuation);
        }
        Object $result = sandboxTools$runCommand$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (sandboxTools$runCommand$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String command = Args.str$default(a, DshToolRegistry.COMMAND_TOOL, 0, 20000, 2, null);
                Intrinsics.checkNotNull(command);
                Integer numM8853int = a.m8853int("timeoutSec", 1, 600);
                int timeout = numM8853int != null ? numM8853int.intValue() : 60;
                String raw = Args.str$default(a, "cwd", 0, 1000, 2, null);
                if (raw != null) {
                    String p0 = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, raw, null, 2, null);
                    if (p0 != null) {
                        if (!SandboxPaths.INSTANCE.isWritable(p0)) {
                            p0 = null;
                        }
                        if (p0 != null) {
                            String n = p0;
                            c = 1;
                            String strTrimStart = StringsKt.trimStart(StringsKt.removePrefix(n, (CharSequence) SandboxPaths.WORKSPACE), IOUtils.DIR_SEPARATOR_UNIX);
                            if (strTrimStart.length() == 0) {
                                strTrimStart = null;
                            }
                            cwd = strTrimStart;
                        }
                    }
                    return outside();
                }
                c = 1;
                cwd = null;
                ToolExecution it = storageLow();
                if (it != null) {
                    return it;
                }
                this.onCommand.invoke(command);
                SandboxPort sandboxPort = this.sandbox;
                String[] strArr = new String[3];
                strArr[0] = "/bin/sh";
                strArr[c] = "-lc";
                strArr[2] = command;
                Function1<String, Unit> function1 = this.onProgress;
                PhoneCommandHandler phoneCommandHandlerPhoneHandler = phoneHandler(callId, sub, tools);
                sandboxTools$runCommand$1.L$0 = ws;
                sandboxTools$runCommand$1.L$1 = this;
                sandboxTools$runCommand$1.label = 1;
                ws2 = ws;
                Object objRunWithPhone = sandboxPort.runWithPhone(ws, CollectionsKt.listOf((Object[]) strArr), cwd, ((long) timeout) * 1000, function1, phoneCommandHandlerPhoneHandler, sandboxTools$runCommand$1);
                if (objRunWithPhone == coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj = objRunWithPhone;
                sandboxTools = this;
                break;
            case 1:
                sandboxTools = (SandboxTools) sandboxTools$runCommand$1.L$1;
                String ws3 = (String) sandboxTools$runCommand$1.L$0;
                ResultKt.throwOnFailure($result);
                ws2 = ws3;
                obj = $result;
                break;
            case 2:
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        sandboxTools$runCommand$1.L$0 = null;
        sandboxTools$runCommand$1.L$1 = null;
        sandboxTools$runCommand$1.label = 2;
        Object objCommandResult = sandboxTools.commandResult((CommandResult) obj, ws2, sandboxTools$runCommand$1);
        return objCommandResult == coroutine_suspended ? coroutine_suspended : objCommandResult;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:109:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x0249 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0200  */
    /* JADX WARN: Code duplicated, block: B:49:0x0216  */
    /* JADX WARN: Code duplicated, block: B:52:0x0238  */
    /* JADX WARN: Code duplicated, block: B:53:0x023a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0244 A[LOOP:0: B:45:0x01fa->B:57:0x0244, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0252  */
    /* JADX WARN: Code duplicated, block: B:63:0x0274  */
    /* JADX WARN: Code duplicated, block: B:65:0x0278  */
    /* JADX WARN: Code duplicated, block: B:66:0x027a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0291  */
    /* JADX WARN: Code duplicated, block: B:71:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:78:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:86:0x030b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:87:0x030c  */
    /* JADX WARN: Code duplicated, block: B:90:0x0315  */
    /* JADX WARN: Code duplicated, block: B:92:0x032d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0331  */
    /* JADX WARN: Code duplicated, block: B:97:0x03bd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:98:0x03be  */
    public final Object runScript$core(Args a, String str, boolean network, String callId, SubActions sub, ToolIndex tools, Continuation<? super ToolExecution> continuation) throws ArgError {
        SandboxTools$runScript$1 sandboxTools$runScript$1;
        SandboxTools sandboxTools;
        String ws;
        String skillDir;
        int timeout;
        Object obj;
        String path;
        String path2;
        ToolIndex tools2;
        boolean network2;
        SubActions sub2;
        String interpreter;
        String skillRel;
        String rel;
        List<String> list;
        Iterator it;
        String str2;
        Object obj2;
        Object obj3;
        ScriptEntry entry;
        boolean network3;
        boolean runnable;
        String why;
        File fileHostPath;
        boolean z;
        ToolExecution it2;
        Object objVerifyScript;
        Object $result;
        String callId2;
        Object element$iv;
        ScriptEntry it3;
        boolean z2;
        Function1<String, Unit> function1;
        Object objRunWithPhone;
        SandboxTools sandboxTools2;
        String ws2;
        Object objCommandResult;
        if (continuation instanceof SandboxTools$runScript$1) {
            sandboxTools$runScript$1 = (SandboxTools$runScript$1) continuation;
            if ((sandboxTools$runScript$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$runScript$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$runScript$1 = new SandboxTools$runScript$1(this, continuation);
            }
        } else {
            sandboxTools$runScript$1 = new SandboxTools$runScript$1(this, continuation);
        }
        Object $result2 = sandboxTools$runScript$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String str3 = "/";
        switch (sandboxTools$runScript$1.label) {
            case 0:
                ResultKt.throwOnFailure($result2);
                sandboxTools = this;
                ws = str;
                String source = Args.str$default(a, "source", 0, 300, 2, null);
                Intrinsics.checkNotNull(source);
                String script = Args.str$default(a, "script", 0, 500, 2, null);
                Intrinsics.checkNotNull(script);
                List<String> listScriptArgs = sandboxTools.scriptArgs((JsonElement) a.getO().get("args"));
                Integer numM8853int = a.m8853int("timeoutSec", 1, 600);
                int timeout2 = numM8853int != null ? numM8853int.intValue() : 60;
                String it4 = SandboxPaths.INSTANCE.normalize(source, SandboxPaths.SKILLS);
                if (it4 != null) {
                    if (!StringsKt.startsWith$default(it4, "/opt/mika/skills/", false, 2, (Object) null)) {
                        skillDir = null;
                    }
                    if (skillDir != null) {
                        String it5 = SandboxPaths.INSTANCE.normalize(script, skillDir);
                        if (it5 != null) {
                            int timeout3 = timeout2;
                            String path3 = StringsKt.startsWith$default(it5, new StringBuilder().append(skillDir).append("/").toString(), false, 2, (Object) null) ? it5 : null;
                            if (path3 != null) {
                                skillDir = it4;
                                String skillRel2 = StringsKt.removePrefix(skillDir, (CharSequence) "/opt/mika/skills/");
                                String skillDir2 = StringsKt.removePrefix(path3, (CharSequence) (skillDir + "/"));
                                String interpreter2 = ScriptManifest.INSTANCE.interpreterFor(skillDir2);
                                if (interpreter2 == null) {
                                    skillDir = it4;
                                    return sandboxTools.unavailable("only .py, .mjs, .js and .sh scripts can be run.");
                                }
                                SandboxPort sandboxPort = sandboxTools.sandbox;
                                sandboxTools$runScript$1.L$0 = sandboxTools;
                                sandboxTools$runScript$1.L$1 = ws;
                                sandboxTools$runScript$1.L$2 = callId;
                                sandboxTools$runScript$1.L$3 = sub;
                                sandboxTools$runScript$1.L$4 = tools;
                                sandboxTools$runScript$1.L$5 = listScriptArgs;
                                sandboxTools$runScript$1.L$6 = path3;
                                sandboxTools$runScript$1.L$7 = skillRel2;
                                sandboxTools$runScript$1.L$8 = skillDir2;
                                sandboxTools$runScript$1.L$9 = interpreter2;
                                sandboxTools$runScript$1.Z$0 = network;
                                timeout = timeout3;
                                sandboxTools$runScript$1.I$0 = timeout;
                                sandboxTools$runScript$1.label = 1;
                                obj = coroutine_suspended;
                                if (sandboxPort.prepare(sandboxTools$runScript$1) == obj) {
                                    skillDir = it4;
                                    return obj;
                                }
                                skillDir = it4;
                                path = path3;
                                path2 = callId;
                                tools2 = tools;
                                network2 = network;
                                sub2 = sub;
                                interpreter = interpreter2;
                                skillRel = skillRel2;
                                rel = skillDir2;
                                list = listScriptArgs;
                                Iterable $this$firstOrNull$iv = sandboxTools.sandbox.scriptManifest(skillRel);
                                it = $this$firstOrNull$iv.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        element$iv = it.next();
                                        it3 = (ScriptEntry) element$iv;
                                        if (Intrinsics.areEqual(it3.getFile(), rel)) {
                                            str2 = str3;
                                            obj2 = obj;
                                        } else {
                                            str2 = str3;
                                            obj2 = obj;
                                            if (Intrinsics.areEqual("scripts/" + it3.getFile(), rel)) {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                obj3 = element$iv;
                                            } else {
                                                obj = obj2;
                                                str3 = str2;
                                            }
                                        }
                                        z2 = true;
                                        if (z2) {
                                            obj3 = element$iv;
                                        } else {
                                            obj = obj2;
                                            str3 = str2;
                                        }
                                    } else {
                                        str2 = str3;
                                        obj2 = obj;
                                        obj3 = null;
                                    }
                                }
                                entry = (ScriptEntry) obj3;
                                if (entry == null) {
                                    return sandboxTools.unavailable(rel + " is not listed as a runnable script of " + skillRel + " (knowledge_read or skill_read lists its scripts).");
                                }
                                ScriptManifest scriptManifest = ScriptManifest.INSTANCE;
                                if (network2) {
                                    network3 = true;
                                } else {
                                    network3 = false;
                                }
                                Pair<Boolean, String> pairEffectiveRunnable = scriptManifest.effectiveRunnable(entry, network3);
                                runnable = pairEffectiveRunnable.component1().booleanValue();
                                why = pairEffectiveRunnable.component2();
                                if (!runnable) {
                                    return sandboxTools.unavailable(rel + " is not runnable now: " + why + ".");
                                }
                                fileHostPath = sandboxTools.sandbox.hostPath(ws, path, false);
                                if (fileHostPath == null && fileHostPath.isFile()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (!z) {
                                    return sandboxTools.unavailable(rel + " is missing from the source directory.");
                                }
                                it2 = sandboxTools.storageLow();
                                if (it2 != null) {
                                    return it2;
                                }
                                SandboxPort sandboxPort2 = sandboxTools.sandbox;
                                sandboxTools$runScript$1.L$0 = sandboxTools;
                                sandboxTools$runScript$1.L$1 = ws;
                                sandboxTools$runScript$1.L$2 = path2;
                                sandboxTools$runScript$1.L$3 = sub2;
                                sandboxTools$runScript$1.L$4 = tools2;
                                sandboxTools$runScript$1.L$5 = list;
                                sandboxTools$runScript$1.L$6 = path;
                                sandboxTools$runScript$1.L$7 = skillRel;
                                sandboxTools$runScript$1.L$8 = rel;
                                sandboxTools$runScript$1.L$9 = interpreter;
                                sandboxTools$runScript$1.I$0 = timeout;
                                sandboxTools$runScript$1.label = 2;
                                objVerifyScript = sandboxPort2.verifyScript(skillRel, rel, sandboxTools$runScript$1);
                                $result = obj2;
                                if (objVerifyScript == $result) {
                                    return $result;
                                }
                                callId2 = path2;
                                if (!((Boolean) objVerifyScript).booleanValue()) {
                                    return sandboxTools.unavailable(rel + " differs from the copy that comes with Omega and could not be restored, so it was not run.");
                                }
                                function1 = sandboxTools.onScript;
                                if (function1 == null) {
                                    function1 = sandboxTools.onCommand;
                                }
                                function1.invoke(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(skillRel + str2 + rel), (Iterable) list), StringUtils.SPACE, null, null, 0, null, null, 62, null));
                                SandboxPort sandboxPort3 = sandboxTools.sandbox;
                                String[] strArr = {interpreter, path};
                                Function1<String, Unit> function2 = sandboxTools.onProgress;
                                PhoneCommandHandler phoneCommandHandlerPhoneHandler = sandboxTools.phoneHandler(callId2, sub2, tools2);
                                sandboxTools$runScript$1.L$0 = ws;
                                sandboxTools$runScript$1.L$1 = sandboxTools;
                                sandboxTools$runScript$1.L$2 = null;
                                sandboxTools$runScript$1.L$3 = null;
                                sandboxTools$runScript$1.L$4 = null;
                                sandboxTools$runScript$1.L$5 = null;
                                sandboxTools$runScript$1.L$6 = null;
                                sandboxTools$runScript$1.L$7 = null;
                                sandboxTools$runScript$1.L$8 = null;
                                sandboxTools$runScript$1.L$9 = null;
                                sandboxTools$runScript$1.label = 3;
                                objRunWithPhone = sandboxPort3.runWithPhone(ws, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) strArr), (Iterable) list), null, ((long) timeout) * 1000, function2, phoneCommandHandlerPhoneHandler, sandboxTools$runScript$1);
                                if (objRunWithPhone == $result) {
                                    return $result;
                                }
                                sandboxTools2 = sandboxTools;
                                ws2 = ws;
                                sandboxTools$runScript$1.L$0 = null;
                                sandboxTools$runScript$1.L$1 = null;
                                sandboxTools$runScript$1.label = 4;
                                objCommandResult = sandboxTools2.commandResult((CommandResult) objRunWithPhone, ws2, sandboxTools$runScript$1);
                                if (objCommandResult == $result) {
                                    return $result;
                                }
                                return objCommandResult;
                            }
                        } else {
                            skillDir = it4;
                        }
                        skillDir = it4;
                        skillDir = it4;
                        return sandboxTools.unavailable("script must be a path inside the source directory, e.g. scripts/tool.py.");
                    }
                }
                skillDir = it4;
                return sandboxTools.unavailable("source must be a directory under /opt/mika/skills, e.g. skills/documents.");
            case 1:
                int timeout4 = sandboxTools$runScript$1.I$0;
                network2 = sandboxTools$runScript$1.Z$0;
                String interpreter3 = (String) sandboxTools$runScript$1.L$9;
                String rel2 = (String) sandboxTools$runScript$1.L$8;
                String skillRel3 = (String) sandboxTools$runScript$1.L$7;
                String path4 = (String) sandboxTools$runScript$1.L$6;
                List<String> list2 = (List) sandboxTools$runScript$1.L$5;
                ToolIndex tools3 = (ToolIndex) sandboxTools$runScript$1.L$4;
                SubActions sub3 = (SubActions) sandboxTools$runScript$1.L$3;
                String callId3 = (String) sandboxTools$runScript$1.L$2;
                ws = (String) sandboxTools$runScript$1.L$1;
                sandboxTools = (SandboxTools) sandboxTools$runScript$1.L$0;
                ResultKt.throwOnFailure($result2);
                path2 = callId3;
                obj = coroutine_suspended;
                timeout = timeout4;
                interpreter = interpreter3;
                tools2 = tools3;
                skillRel = skillRel3;
                sub2 = sub3;
                path = path4;
                rel = rel2;
                list = list2;
                Iterable $this$firstOrNull$iv2 = sandboxTools.sandbox.scriptManifest(skillRel);
                it = $this$firstOrNull$iv2.iterator();
                while (true) {
                    if (it.hasNext()) {
                        element$iv = it.next();
                        it3 = (ScriptEntry) element$iv;
                        if (Intrinsics.areEqual(it3.getFile(), rel)) {
                            str2 = str3;
                            obj2 = obj;
                            if (Intrinsics.areEqual("scripts/" + it3.getFile(), rel)) {
                                z2 = false;
                            }
                            if (z2) {
                                obj3 = element$iv;
                            } else {
                                obj = obj2;
                                str3 = str2;
                            }
                        } else {
                            str2 = str3;
                            obj2 = obj;
                        }
                        z2 = true;
                        if (z2) {
                            obj3 = element$iv;
                        } else {
                            obj = obj2;
                            str3 = str2;
                        }
                    } else {
                        str2 = str3;
                        obj2 = obj;
                        obj3 = null;
                    }
                }
                entry = (ScriptEntry) obj3;
                if (entry == null) {
                    return sandboxTools.unavailable(rel + " is not listed as a runnable script of " + skillRel + " (knowledge_read or skill_read lists its scripts).");
                }
                ScriptManifest scriptManifest2 = ScriptManifest.INSTANCE;
                if (network2) {
                    network3 = true;
                } else {
                    network3 = false;
                }
                Pair<Boolean, String> pairEffectiveRunnable2 = scriptManifest2.effectiveRunnable(entry, network3);
                runnable = pairEffectiveRunnable2.component1().booleanValue();
                why = pairEffectiveRunnable2.component2();
                if (!runnable) {
                    return sandboxTools.unavailable(rel + " is not runnable now: " + why + ".");
                }
                fileHostPath = sandboxTools.sandbox.hostPath(ws, path, false);
                if (fileHostPath == null) {
                    z = false;
                } else {
                    z = false;
                }
                if (!z) {
                    return sandboxTools.unavailable(rel + " is missing from the source directory.");
                }
                it2 = sandboxTools.storageLow();
                if (it2 != null) {
                    return it2;
                }
                SandboxPort sandboxPort4 = sandboxTools.sandbox;
                sandboxTools$runScript$1.L$0 = sandboxTools;
                sandboxTools$runScript$1.L$1 = ws;
                sandboxTools$runScript$1.L$2 = path2;
                sandboxTools$runScript$1.L$3 = sub2;
                sandboxTools$runScript$1.L$4 = tools2;
                sandboxTools$runScript$1.L$5 = list;
                sandboxTools$runScript$1.L$6 = path;
                sandboxTools$runScript$1.L$7 = skillRel;
                sandboxTools$runScript$1.L$8 = rel;
                sandboxTools$runScript$1.L$9 = interpreter;
                sandboxTools$runScript$1.I$0 = timeout;
                sandboxTools$runScript$1.label = 2;
                objVerifyScript = sandboxPort4.verifyScript(skillRel, rel, sandboxTools$runScript$1);
                $result = obj2;
                if (objVerifyScript == $result) {
                    return $result;
                }
                callId2 = path2;
                if (!((Boolean) objVerifyScript).booleanValue()) {
                    return sandboxTools.unavailable(rel + " differs from the copy that comes with Omega and could not be restored, so it was not run.");
                }
                function1 = sandboxTools.onScript;
                if (function1 == null) {
                    function1 = sandboxTools.onCommand;
                }
                function1.invoke(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(skillRel + str2 + rel), (Iterable) list), StringUtils.SPACE, null, null, 0, null, null, 62, null));
                SandboxPort sandboxPort5 = sandboxTools.sandbox;
                String[] strArr2 = {interpreter, path};
                Function1<String, Unit> function3 = sandboxTools.onProgress;
                PhoneCommandHandler phoneCommandHandlerPhoneHandler2 = sandboxTools.phoneHandler(callId2, sub2, tools2);
                sandboxTools$runScript$1.L$0 = ws;
                sandboxTools$runScript$1.L$1 = sandboxTools;
                sandboxTools$runScript$1.L$2 = null;
                sandboxTools$runScript$1.L$3 = null;
                sandboxTools$runScript$1.L$4 = null;
                sandboxTools$runScript$1.L$5 = null;
                sandboxTools$runScript$1.L$6 = null;
                sandboxTools$runScript$1.L$7 = null;
                sandboxTools$runScript$1.L$8 = null;
                sandboxTools$runScript$1.L$9 = null;
                sandboxTools$runScript$1.label = 3;
                objRunWithPhone = sandboxPort5.runWithPhone(ws, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) strArr2), (Iterable) list), null, ((long) timeout) * 1000, function3, phoneCommandHandlerPhoneHandler2, sandboxTools$runScript$1);
                if (objRunWithPhone == $result) {
                    return $result;
                }
                sandboxTools2 = sandboxTools;
                ws2 = ws;
                sandboxTools$runScript$1.L$0 = null;
                sandboxTools$runScript$1.L$1 = null;
                sandboxTools$runScript$1.label = 4;
                objCommandResult = sandboxTools2.commandResult((CommandResult) objRunWithPhone, ws2, sandboxTools$runScript$1);
                if (objCommandResult == $result) {
                    return $result;
                }
                return objCommandResult;
            case 2:
                int timeout5 = sandboxTools$runScript$1.I$0;
                interpreter = (String) sandboxTools$runScript$1.L$9;
                rel = (String) sandboxTools$runScript$1.L$8;
                skillRel = (String) sandboxTools$runScript$1.L$7;
                path = (String) sandboxTools$runScript$1.L$6;
                List<String> list3 = (List) sandboxTools$runScript$1.L$5;
                tools2 = (ToolIndex) sandboxTools$runScript$1.L$4;
                sub2 = (SubActions) sandboxTools$runScript$1.L$3;
                callId2 = (String) sandboxTools$runScript$1.L$2;
                String ws3 = (String) sandboxTools$runScript$1.L$1;
                sandboxTools = (SandboxTools) sandboxTools$runScript$1.L$0;
                ResultKt.throwOnFailure($result2);
                str2 = "/";
                $result = coroutine_suspended;
                timeout = timeout5;
                objVerifyScript = $result2;
                ws = ws3;
                list = list3;
                if (!((Boolean) objVerifyScript).booleanValue()) {
                    return sandboxTools.unavailable(rel + " differs from the copy that comes with Omega and could not be restored, so it was not run.");
                }
                function1 = sandboxTools.onScript;
                if (function1 == null) {
                    function1 = sandboxTools.onCommand;
                }
                function1.invoke(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection) CollectionsKt.listOf(skillRel + str2 + rel), (Iterable) list), StringUtils.SPACE, null, null, 0, null, null, 62, null));
                SandboxPort sandboxPort6 = sandboxTools.sandbox;
                String[] strArr3 = {interpreter, path};
                Function1<String, Unit> function4 = sandboxTools.onProgress;
                PhoneCommandHandler phoneCommandHandlerPhoneHandler3 = sandboxTools.phoneHandler(callId2, sub2, tools2);
                sandboxTools$runScript$1.L$0 = ws;
                sandboxTools$runScript$1.L$1 = sandboxTools;
                sandboxTools$runScript$1.L$2 = null;
                sandboxTools$runScript$1.L$3 = null;
                sandboxTools$runScript$1.L$4 = null;
                sandboxTools$runScript$1.L$5 = null;
                sandboxTools$runScript$1.L$6 = null;
                sandboxTools$runScript$1.L$7 = null;
                sandboxTools$runScript$1.L$8 = null;
                sandboxTools$runScript$1.L$9 = null;
                sandboxTools$runScript$1.label = 3;
                objRunWithPhone = sandboxPort6.runWithPhone(ws, CollectionsKt.plus((Collection) CollectionsKt.listOf((Object[]) strArr3), (Iterable) list), null, ((long) timeout) * 1000, function4, phoneCommandHandlerPhoneHandler3, sandboxTools$runScript$1);
                if (objRunWithPhone == $result) {
                    return $result;
                }
                sandboxTools2 = sandboxTools;
                ws2 = ws;
                sandboxTools$runScript$1.L$0 = null;
                sandboxTools$runScript$1.L$1 = null;
                sandboxTools$runScript$1.label = 4;
                objCommandResult = sandboxTools2.commandResult((CommandResult) objRunWithPhone, ws2, sandboxTools$runScript$1);
                if (objCommandResult == $result) {
                    return $result;
                }
                return objCommandResult;
            case 3:
                sandboxTools2 = (SandboxTools) sandboxTools$runScript$1.L$1;
                ws2 = (String) sandboxTools$runScript$1.L$0;
                ResultKt.throwOnFailure($result2);
                objRunWithPhone = $result2;
                $result = coroutine_suspended;
                sandboxTools$runScript$1.L$0 = null;
                sandboxTools$runScript$1.L$1 = null;
                sandboxTools$runScript$1.label = 4;
                objCommandResult = sandboxTools2.commandResult((CommandResult) objRunWithPhone, ws2, sandboxTools$runScript$1);
                if (objCommandResult == $result) {
                    return $result;
                }
                return objCommandResult;
            case 4:
                ResultKt.throwOnFailure($result2);
                return $result2;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final PhoneCommandHandler phoneHandler(String callId, SubActions sub, ToolIndex tools) {
        if (sub == null) {
            return null;
        }
        AtomicInteger sequence = new AtomicInteger();
        return new SandboxTools$phoneHandler$1$1(tools, sub, callId, sequence);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<String> scriptArgs(JsonElement v) throws ArgError {
        if (v == 0 || (v instanceof JsonNull)) {
            return CollectionsKt.emptyList();
        }
        if (!(v instanceof JsonArray)) {
            throw new ArgError("args", "must be an array of strings");
        }
        if (((JsonArray) v).size() > 50) {
            throw new ArgError("args", "must have at most 50 items");
        }
        Iterable $this$map$iv = (Iterable) v;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            JsonElement e = (JsonElement) item$iv$iv;
            JsonPrimitive p = e instanceof JsonPrimitive ? (JsonPrimitive) e : null;
            if (p == null || !p.getIsString() || p.getContent().length() > 10000) {
                throw new ArgError("args", "items must be strings up to 10000 characters");
            }
            destination$iv$iv.add(p.getContent());
        }
        return (List) destination$iv$iv;
    }

    private final ToolExecution storageLow() {
        if (this.sandbox.freeBytes() < 524288000) {
            return fail("storage_low", "The phone has less than 500 MB free, so sandbox commands are refused. Tell the user to free up space.", false);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0102  */
    /* JADX WARN: Code duplicated, block: B:56:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:59:0x0118  */
    /* JADX WARN: Code duplicated, block: B:65:0x0140  */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:69:0x018b  */
    /* JADX WARN: Code duplicated, block: B:72:0x0197  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d0  */
    public final Object commandResult(CommandResult commandResult, String str, Continuation<? super ToolExecution> continuation) {
        AnonymousClass1 anonymousClass1;
        SandboxTools sandboxTools;
        String ws;
        CommandResult r;
        String shown;
        int i;
        int i2;
        Object objShared;
        String full;
        Object objM13175constructorimpl;
        String str2;
        String str3;
        int i3;
        String str4;
        int i4;
        List hints;
        JsonObjectBuilder builder$iv;
        boolean z;
        boolean z2;
        String str5;
        boolean truncated;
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
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                sandboxTools = this;
                ws = str;
                r = commandResult;
                Pair pairClip$default = OutputClip.clip$default(OutputClip.INSTANCE, r.getOutput(), 0, 0, 6, null);
                shown = (String) pairClip$default.component1();
                boolean clipped = ((Boolean) pairClip$default.component2()).booleanValue();
                i = (clipped || r.getDroppedBytes() > 0) ? 1 : 0;
                if (clipped) {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        SandboxTools $this$commandResult_u24lambda_u2412 = sandboxTools;
                        SandboxTree tree = $this$commandResult_u24lambda_u2412.sandbox.getTree();
                        SandboxTools$commandResult$full$1$1 sandboxTools$commandResult$full$1$1 = new SandboxTools$commandResult$full$1$1($this$commandResult_u24lambda_u2412, ws, r, null);
                        anonymousClass2.L$0 = sandboxTools;
                        anonymousClass2.L$1 = r;
                        anonymousClass2.L$2 = ws;
                        anonymousClass2.L$3 = shown;
                        anonymousClass2.I$0 = i;
                        anonymousClass2.label = 1;
                        objShared = tree.shared(sandboxTools$commandResult$full$1$1, anonymousClass2);
                        if (objShared == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = i;
                        objM13175constructorimpl = Result.m13175constructorimpl((String) objShared);
                        i = i2;
                        truncated = Result.m13181isFailureimpl(objM13175constructorimpl);
                        if (truncated) {
                            objM13175constructorimpl = null;
                        }
                        full = (String) objM13175constructorimpl;
                    } catch (Throwable th) {
                        th = th;
                        i2 = i;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    full = null;
                }
                String[] strArr = new String[5];
                if (r.getTimedOut()) {
                    str2 = "The command hit its time limit and was stopped. Use a larger timeoutSec (up to 600) or do less per command.";
                } else {
                    str2 = null;
                }
                strArr[0] = str2;
                if (r.getKilledBySystem()) {
                    str3 = "Killed by the system (out of memory): the system killed the command, most likely for lack of memory. Use a lighter approach (smaller inputs, process in parts).";
                } else {
                    str3 = null;
                }
                strArr[1] = str3;
                if (full != null) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 != 0) {
                    str4 = "The output was clipped to its head and tail. The full output is in fullOutputPath; read it with read_file (offset/limit).";
                } else {
                    str4 = null;
                }
                strArr[2] = str4;
                if (r.getDroppedBytes() > 0) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                strArr[3] = i4 != 0 ? "Only the first 1 MB of output was kept. Write large output to a file instead of printing it." : null;
                strArr[4] = sandboxTools.workspaceHint(ws);
                hints = CollectionsKt.listOfNotNull((Object[]) strArr);
                builder$iv = new JsonObjectBuilder();
                if (r.getExitCode() == 0 || r.getTimedOut()) {
                    z = false;
                } else {
                    z = true;
                }
                JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z));
                JsonElementBuildersKt.put(builder$iv, "exitCode", Boxing.boxInt(r.getExitCode()));
                JsonElementBuildersKt.put(builder$iv, "timedOut", Boxing.boxBoolean(r.getTimedOut()));
                JsonElementBuildersKt.put(builder$iv, "killedBySystem", Boxing.boxBoolean(r.getKilledBySystem()));
                JsonElementBuildersKt.put(builder$iv, "durationMs", Boxing.boxLong(r.getDurationMs()));
                JsonElementBuildersKt.put(builder$iv, "output", shown);
                if (i != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(builder$iv, "outputTruncated", Boxing.boxBoolean(z2));
                if (full != null) {
                    JsonElementBuildersKt.put(builder$iv, "fullOutputPath", full);
                }
                if (r.getDroppedBytes() > 0) {
                    JsonElementBuildersKt.put(builder$iv, "droppedBytes", Boxing.boxLong(r.getDroppedBytes()));
                }
                if (r.getNetwork()) {
                    str5 = "on";
                } else {
                    str5 = "off";
                }
                JsonElementBuildersKt.put(builder$iv, Routes.NETWORK, str5);
                if (!hints.isEmpty()) {
                    JsonElementBuildersKt.put(builder$iv, "hint", CollectionsKt.joinToString$default(hints, StringUtils.SPACE, null, null, 0, null, null, 62, null));
                }
                return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
            case 1:
                i2 = anonymousClass2.I$0;
                shown = (String) anonymousClass2.L$3;
                ws = (String) anonymousClass2.L$2;
                r = (CommandResult) anonymousClass2.L$1;
                sandboxTools = (SandboxTools) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    objShared = $result;
                    objM13175constructorimpl = Result.m13175constructorimpl((String) objShared);
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    Result.Companion companion3 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                i = i2;
                truncated = Result.m13181isFailureimpl(objM13175constructorimpl);
                if (truncated) {
                    objM13175constructorimpl = null;
                }
                full = (String) objM13175constructorimpl;
                String[] strArr2 = new String[5];
                if (r.getTimedOut()) {
                    str2 = "The command hit its time limit and was stopped. Use a larger timeoutSec (up to 600) or do less per command.";
                } else {
                    str2 = null;
                }
                strArr2[0] = str2;
                if (r.getKilledBySystem()) {
                    str3 = "Killed by the system (out of memory): the system killed the command, most likely for lack of memory. Use a lighter approach (smaller inputs, process in parts).";
                } else {
                    str3 = null;
                }
                strArr2[1] = str3;
                if (full != null) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (i3 != 0) {
                    str4 = "The output was clipped to its head and tail. The full output is in fullOutputPath; read it with read_file (offset/limit).";
                } else {
                    str4 = null;
                }
                strArr2[2] = str4;
                if (r.getDroppedBytes() > 0) {
                    i4 = 1;
                } else {
                    i4 = 0;
                }
                strArr2[3] = i4 != 0 ? "Only the first 1 MB of output was kept. Write large output to a file instead of printing it." : null;
                strArr2[4] = sandboxTools.workspaceHint(ws);
                hints = CollectionsKt.listOfNotNull((Object[]) strArr2);
                builder$iv = new JsonObjectBuilder();
                if (r.getExitCode() == 0) {
                    z = false;
                } else {
                    z = false;
                }
                JsonElementBuildersKt.put(builder$iv, "ok", Boxing.boxBoolean(z));
                JsonElementBuildersKt.put(builder$iv, "exitCode", Boxing.boxInt(r.getExitCode()));
                JsonElementBuildersKt.put(builder$iv, "timedOut", Boxing.boxBoolean(r.getTimedOut()));
                JsonElementBuildersKt.put(builder$iv, "killedBySystem", Boxing.boxBoolean(r.getKilledBySystem()));
                JsonElementBuildersKt.put(builder$iv, "durationMs", Boxing.boxLong(r.getDurationMs()));
                JsonElementBuildersKt.put(builder$iv, "output", shown);
                if (i != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                JsonElementBuildersKt.put(builder$iv, "outputTruncated", Boxing.boxBoolean(z2));
                if (full != null) {
                    JsonElementBuildersKt.put(builder$iv, "fullOutputPath", full);
                }
                if (r.getDroppedBytes() > 0) {
                    JsonElementBuildersKt.put(builder$iv, "droppedBytes", Boxing.boxLong(r.getDroppedBytes()));
                }
                if (r.getNetwork()) {
                    str5 = "on";
                } else {
                    str5 = "off";
                }
                JsonElementBuildersKt.put(builder$iv, Routes.NETWORK, str5);
                if (!hints.isEmpty()) {
                    JsonElementBuildersKt.put(builder$iv, "hint", CollectionsKt.joinToString$default(hints, StringUtils.SPACE, null, null, 0, null, null, 62, null));
                }
                return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final String workspaceHint(String ws) {
        if (this.sandbox.workspaceBytes(ws) > 2147483648L) {
            return "The workspace uses more than 2 GB; delete files you no longer need (over 4 GB, writing is refused).";
        }
        return null;
    }

    /* JADX INFO: compiled from: SandboxTools.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/mibot/core/cap/sandbox/SandboxTools$Target;", "", "path", "", "root", "Ljava/io/File;", "rel", "<init>", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getRoot", "()Ljava/io/File;", "getRel", "host", "getHost", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Target {
        private final String path;
        private final String rel;
        private final File root;

        public Target(String path, File root, String rel) {
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(root, "root");
            Intrinsics.checkNotNullParameter(rel, "rel");
            this.path = path;
            this.root = root;
            this.rel = rel;
        }

        public final String getPath() {
            return this.path;
        }

        public final String getRel() {
            return this.rel;
        }

        public final File getRoot() {
            return this.root;
        }

        public final File getHost() {
            return this.rel.length() == 0 ? this.root : new File(this.root, this.rel);
        }
    }

    private final Target resolve(String ws, String raw, boolean write) {
        Pair<File, String> pairHostRoot;
        String n = SandboxPaths.normalize$default(SandboxPaths.INSTANCE, raw, null, 2, null);
        if (n == null) {
            return null;
        }
        if ((write && !SandboxPaths.INSTANCE.isWritable(n)) || this.sandbox.hostPath(ws, n, write) == null || (pairHostRoot = this.sandbox.hostRoot(ws, n, write)) == null) {
            return null;
        }
        File root = pairHostRoot.component1();
        String rel = pairHostRoot.component2();
        return new Target(n, root, rel);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final ToolExecution refused(String path, SandboxError e) {
        String code = e.getCode();
        switch (code.hashCode()) {
            case -1616653946:
                if (code.equals(WorkspaceFileGate.NOT_A_FILE)) {
                    return fail$default(this, e.getCode(), path + " is not a regular file (a directory, link or special file); list directories with run_command (ls). " + e.getMessage(), false, 4, null);
                }
                break;
            case -784629535:
                if (code.equals(WorkspaceFileGate.OUTSIDE)) {
                    return outside();
                }
                break;
            case -690733037:
                if (code.equals(WorkspaceFileGate.FILE_NOT_FOUND)) {
                    return fail$default(this, e.getCode(), path + " does not exist.", false, 4, null);
                }
                break;
        }
        return fail(e.getCode(), path + ": " + e.getMessage(), e.getRecoverable());
    }

    public final ToolExecution readFile$core(Args a, String ws) throws ArgError {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(ws, "ws");
        String strStr$default = Args.str$default(a, "path", 0, 4096, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        Target t = resolve(ws, strStr$default, false);
        if (t == null) {
            return outside();
        }
        Integer numM8853int = a.m8853int("offset", 0, Integer.MAX_VALUE);
        int offset = numM8853int != null ? numM8853int.intValue() : 0;
        Integer numM8853int2 = a.m8853int("limit", 1, 262144);
        int limit = numM8853int2 != null ? numM8853int2.intValue() : 65536;
        try {
            GatedFile g = WorkspaceFileGate.openRead$default(this.sandbox.getFiles(), t.getRoot(), t.getRel(), null, 4, null);
            GatedFile gatedFile = g;
            try {
                ToolExecution opened = readOpened(t.getPath(), g, offset, limit);
                CloseableKt.closeFinally(gatedFile, null);
                return opened;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFile, th);
                    throw th2;
                }
            }
        } catch (SandboxError e) {
            return refused(t.getPath(), e);
        }
    }

    private final ToolExecution readOpened(final String path, GatedFile g, final int offset, int limit) {
        int skip;
        final long size = g.getSize();
        String ext = StringsKt.substringAfterLast(g.getName(), '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(ext, "toLowerCase(...)");
        final String type = (String) SandboxToolsKt.IMAGE_TYPES.get(ext);
        if (type != null) {
            if (!this.visionEnabled) {
                return notText(path, size, type, "This is an image, and the current model cannot view images.");
            }
            if (size > ImageBudget.MAX_PER_IMAGE_BYTES) {
                return fail$default(this, UploadStaging.FILE_TOO_LARGE, path + " is " + (size / 1048576) + " MB; images over 5 MB are not returned. Make a smaller copy first.", false, 4, null);
            }
            return new ToolExecution(okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SandboxTools.readOpened$lambda$22$lambda$21(path, size, type, (JsonObjectBuilder) obj);
                }
            }), g.read(0L, (int) size), null, null, null, null, null, null, null, null, null, 0L, 4092, null);
        }
        byte[] bytes = ((long) offset) >= size ? new byte[0] : g.read(offset, (int) Math.min(limit, size - ((long) offset)));
        int skip2 = 0;
        if (offset <= 0) {
            skip = 0;
        } else {
            while (skip2 < 3 && skip2 < bytes.length && (bytes[skip2] & 192) == 128) {
                skip2++;
            }
            skip = skip2;
        }
        int skip3 = bytes.length;
        boolean eof = ((long) (skip3 + offset)) >= size;
        Pair<String, Integer> pairDecodeUtf8 = decodeUtf8(bytes, skip, eof);
        if (pairDecodeUtf8 == null) {
            String str = (String) SandboxToolsKt.KNOWN_TYPES.get(ext);
            if (str == null) {
                str = "application/octet-stream";
            }
            return notText(path, size, str, "This file is not UTF-8 text.");
        }
        final String text = pairDecodeUtf8.component1();
        int used = pairDecodeUtf8.component2().intValue();
        final int next = offset + skip + used;
        return new ToolExecution(okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.readOpened$lambda$23(path, size, offset, text, next, (JsonObjectBuilder) obj);
            }
        }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readOpened$lambda$22$lambda$21(String $path, long $size, String $type, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", $path);
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf($size));
        JsonElementBuildersKt.put(okObj, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, $type);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readOpened$lambda$23(String $path, long $size, int $offset, String $text, int $next, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", $path);
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf($size));
        JsonElementBuildersKt.put(okObj, "offset", Integer.valueOf($offset));
        JsonElementBuildersKt.put(okObj, "content", $text);
        JsonElementBuildersKt.put(okObj, "eof", Boolean.valueOf(((long) $next) >= $size));
        if ($next < $size) {
            JsonElementBuildersKt.put(okObj, "nextOffset", Integer.valueOf($next));
        }
        return Unit.INSTANCE;
    }

    private final Pair<String, Integer> decodeUtf8(byte[] bytes, int from, boolean eof) {
        CharsetDecoder dec = Charsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT);
        ByteBuffer input = ByteBuffer.wrap(bytes, from, bytes.length - from);
        CharBuffer out = CharBuffer.allocate(bytes.length);
        if (dec.decode(input, out, eof).isError()) {
            return null;
        }
        if (eof && (dec.flush(out).isError() || input.hasRemaining())) {
            return null;
        }
        String s = out.toString();
        Intrinsics.checkNotNullExpressionValue(s, "toString(...)");
        if (StringsKt.contains$default((CharSequence) s, (char) 0, false, 2, (Object) null)) {
            return null;
        }
        return TuplesKt.to(s, Integer.valueOf(input.position() - from));
    }

    public final ToolExecution writeFile$core(Args a, String ws) throws Exception {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(ws, "ws");
        String strStr$default = Args.str$default(a, "path", 0, 4096, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        Target t = resolve(ws, strStr$default, true);
        if (t == null) {
            return outside();
        }
        final String path = t.getPath();
        String strStr$default2 = Args.str$default(a, "content", 0, 0, 4, null);
        Intrinsics.checkNotNull(strStr$default2);
        final byte[] content = strStr$default2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(content, "getBytes(...)");
        boolean append = a.bool("append", false);
        if (content.length > 1048576) {
            return fail$default(this, UploadStaging.FILE_TOO_LARGE, "content is " + content.length + " bytes; at most 1 MB per write. Write in parts with append.", false, 4, null);
        }
        if (this.sandbox.workspaceBytes(ws) > Attachments.WORKSPACE_MAX) {
            return fail("storage_low", "The workspace uses more than 4 GB, so writing is refused. Delete files you no longer need.", false);
        }
        try {
            GatedFile gatedFileOpenWrite = this.sandbox.getFiles().openWrite(t.getRoot(), t.getRel(), append);
            try {
                GatedFile g = gatedFileOpenWrite;
                g.write(content);
                final long size = g.currentSize();
                CloseableKt.closeFinally(gatedFileOpenWrite, null);
                final String hint = workspaceHint(ws);
                return new ToolExecution(okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.writeFile$lambda$26(path, content, size, hint, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenWrite, th);
                    throw th2;
                }
            }
        } catch (SandboxError e) {
            if (!Intrinsics.areEqual(e.getCode(), WorkspaceFileGate.NOT_A_FILE)) {
                return refused(path, e);
            }
            return fail$default(this, e.getCode(), path + " exists and is not a regular file (a directory, link or special file). " + e.getMessage(), false, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writeFile$lambda$26(String $path, byte[] $content, long $size, String $hint, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "path", $path);
        JsonElementBuildersKt.put(okObj, "bytesWritten", Integer.valueOf($content.length));
        JsonElementBuildersKt.put(okObj, "size", Long.valueOf($size));
        if ($hint != null) {
            JsonElementBuildersKt.put(okObj, "hint", $hint);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public final Object searchFiles$core(Args a, String ws, Continuation<? super ToolExecution> continuation) throws Exception {
        Stream<Path> stream;
        SandboxError sandboxError;
        Stream<Path> stream2;
        final Ref.ObjectRef stoppedBy;
        String str;
        String raw;
        Target t;
        String base;
        Path pathRelativeTo;
        Throwable th;
        byte[] bArr;
        String first;
        String str2 = "/";
        String strStr$default = Args.str$default(a, "pattern", 0, 1000, 2, null);
        Intrinsics.checkNotNull(strStr$default);
        String raw2 = strStr$default;
        try {
            Regex regex = new Regex(raw2);
            String strStr$default2 = Args.str$default(a, "path", 0, 4096, 2, null);
            if (strStr$default2 == null) {
                strStr$default2 = SandboxPaths.WORKSPACE;
            }
            Target targetResolve = resolve(ws, strStr$default2, false);
            if (targetResolve == null) {
                return outside();
            }
            Target t2 = targetResolve;
            String base2 = t2.getPath();
            String g = Args.str$default(a, "glob", 0, 300, 2, null);
            Pair glob = g != null ? TuplesKt.to(FileSystems.getDefault().getPathMatcher("glob:" + g), Boxing.boxBoolean(StringsKt.contains$default((CharSequence) g, IOUtils.DIR_SEPARATOR_UNIX, false, 2, (Object) null))) : null;
            Path rootPath = t2.getHost().toPath();
            int i = 1;
            if (!Files.exists(rootPath, LinkOption.NOFOLLOW_LINKS)) {
                return ((t2.getRel().length() == 0) && SandboxPaths.INSTANCE.isWritable(base2)) ? new ToolExecution(okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.searchFiles$lambda$28((JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null) : fail$default(this, WorkspaceFileGate.FILE_NOT_FOUND, base2 + " does not exist.", false, 4, null);
            }
            final List matches = new ArrayList();
            Ref.ObjectRef stoppedBy2 = new Ref.ObjectRef();
            int files = 0;
            long bytesRead = 0;
            long deadline = System.nanoTime() + (this.search.getTimeMs() * ((long) DurationKt.NANOS_IN_MILLIS));
            Stream<Path> streamWalk = Files.walk(rootPath, new FileVisitOption[0]);
            try {
                Iterator<Path> it = streamWalk.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        stream2 = streamWalk;
                        stoppedBy = stoppedBy2;
                        break;
                    }
                    try {
                        JobKt.ensureActive(continuation.getContext());
                        Path p = it.next();
                        LinkOption[] linkOptionArr = new LinkOption[i];
                        linkOptionArr[0] = LinkOption.NOFOLLOW_LINKS;
                        if (Files.isRegularFile(p, linkOptionArr)) {
                            if (glob != null) {
                                try {
                                    PathMatcher pathMatcher = (PathMatcher) glob.getFirst();
                                    if (((Boolean) glob.getSecond()).booleanValue()) {
                                        try {
                                            Intrinsics.checkNotNull(p);
                                            Intrinsics.checkNotNull(rootPath);
                                            pathRelativeTo = PathsKt.relativeTo(p, rootPath);
                                        } catch (Throwable th2) {
                                            sandboxError = th2;
                                            stream = streamWalk;
                                            try {
                                                throw sandboxError;
                                            } catch (Throwable th3) {
                                                AutoCloseableKt.closeFinally(stream, sandboxError);
                                                throw th3;
                                            }
                                        }
                                    } else {
                                        pathRelativeTo = p.getFileName();
                                    }
                                    raw = raw2;
                                    try {
                                        if (!pathMatcher.matches(pathRelativeTo)) {
                                            str = str2;
                                            stream2 = streamWalk;
                                            t = t2;
                                            base = base2;
                                            stoppedBy = stoppedBy2;
                                        }
                                    } catch (Throwable th4) {
                                        sandboxError = th4;
                                        stream = streamWalk;
                                        throw sandboxError;
                                    }
                                } catch (Throwable th5) {
                                    sandboxError = th5;
                                    stream = streamWalk;
                                }
                            } else {
                                raw = raw2;
                            }
                            try {
                                Path pathRelativize = rootPath.relativize(p);
                                Intrinsics.checkNotNullExpressionValue(pathRelativize, "relativize(...)");
                                Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{t2.getRel(), CollectionsKt.joinToString$default(pathRelativize, str2, null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda8
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return SandboxTools.searchFiles$lambda$34$lambda$29((Path) obj);
                                    }
                                }, 30, null)});
                                Collection destination$iv$iv = new ArrayList();
                                for (Object element$iv$iv : $this$filter$iv) {
                                    Iterable $this$filter$iv2 = $this$filter$iv;
                                    if (((String) element$iv$iv).length() > 0) {
                                        destination$iv$iv.add(element$iv$iv);
                                    }
                                    $this$filter$iv = $this$filter$iv2;
                                }
                                String rel = CollectionsKt.joinToString$default((List) destination$iv$iv, str2, null, null, 0, null, null, 62, null);
                                try {
                                    GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(this.sandbox.getFiles(), t2.getRoot(), rel, null, 4, null);
                                    try {
                                        GatedFile it2 = gatedFileOpenRead$default;
                                        long size = it2.getSize();
                                        str = str2;
                                        stream2 = streamWalk;
                                        if (size > FileToolIO.MAX_EDIT_BYTES) {
                                            t = t2;
                                            base2 = base2;
                                            stoppedBy = stoppedBy2;
                                            bArr = null;
                                        } else {
                                            files++;
                                            t = t2;
                                            try {
                                                if (files <= this.search.getMaxFiles()) {
                                                    try {
                                                        if (bytesRead + size <= this.search.getMaxBytes()) {
                                                            bytesRead += size;
                                                            base2 = base2;
                                                            files = files;
                                                            int files2 = (int) size;
                                                            try {
                                                                bArr = it2.read(0L, files2);
                                                                stoppedBy = stoppedBy2;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                try {
                                                                    throw th;
                                                                } catch (Throwable th7) {
                                                                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                                                                    throw th7;
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                    }
                                                }
                                                stoppedBy = stoppedBy2;
                                                try {
                                                    stoppedBy.element = "size";
                                                    bArr = null;
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    throw th;
                                                }
                                            } catch (Throwable th10) {
                                                th = th10;
                                            }
                                        }
                                        try {
                                            CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                                            byte[] bytes = bArr;
                                            if (stoppedBy.element != 0) {
                                                break;
                                            }
                                            if (bytes != null) {
                                                Pair<String, Integer> pairDecodeUtf8 = decodeUtf8(bytes, 0, true);
                                                if (pairDecodeUtf8 != null) {
                                                    try {
                                                        first = pairDecodeUtf8.getFirst();
                                                    } catch (Throwable th11) {
                                                        sandboxError = th11;
                                                        stream = stream2;
                                                        throw sandboxError;
                                                    }
                                                } else {
                                                    first = null;
                                                }
                                                if (first == null) {
                                                    base = base2;
                                                } else {
                                                    String text = first;
                                                    try {
                                                        Iterator<String> it3 = StringsKt.lineSequence(text).iterator();
                                                        int i2 = 0;
                                                        while (true) {
                                                            if (!it3.hasNext()) {
                                                                base = base2;
                                                                break;
                                                            }
                                                            int i3 = i2;
                                                            i2++;
                                                            String line = it3.next();
                                                            Iterator<String> it4 = it3;
                                                            if (regex.containsMatchIn(new Deadlined(line, deadline))) {
                                                                if (matches.size() >= 100) {
                                                                    try {
                                                                        stoppedBy.element = "matches";
                                                                        base = base2;
                                                                        break;
                                                                    } catch (SearchTimeout e) {
                                                                        base = base2;
                                                                        stoppedBy.element = "time";
                                                                    }
                                                                } else {
                                                                    List list = matches;
                                                                    JsonObjectBuilder builder$iv = new JsonObjectBuilder();
                                                                    try {
                                                                        Intrinsics.checkNotNull(rootPath);
                                                                        Intrinsics.checkNotNull(p);
                                                                        String text2 = base2;
                                                                        try {
                                                                            base = text2;
                                                                            try {
                                                                                JsonElementBuildersKt.put(builder$iv, "file", sandboxPathOf(text2, rootPath, p));
                                                                                JsonElementBuildersKt.put(builder$iv, "line", Boxing.boxInt(i3 + 1));
                                                                                JsonElementBuildersKt.put(builder$iv, "text", StringsKt.take(line, 300));
                                                                                list.add(builder$iv.build());
                                                                            } catch (SearchTimeout e2) {
                                                                            }
                                                                        } catch (SearchTimeout e3) {
                                                                            base = text2;
                                                                        } catch (Throwable th12) {
                                                                            sandboxError = th12;
                                                                            stream = stream2;
                                                                            throw sandboxError;
                                                                        }
                                                                    } catch (SearchTimeout e4) {
                                                                        base = base2;
                                                                    }
                                                                }
                                                                stoppedBy.element = "time";
                                                            } else {
                                                                base = base2;
                                                            }
                                                            it3 = it4;
                                                            bytes = bytes;
                                                            text = text;
                                                            base2 = base;
                                                        }
                                                    } catch (SearchTimeout e5) {
                                                        base = base2;
                                                    }
                                                    try {
                                                        if (stoppedBy.element != 0) {
                                                            break;
                                                        }
                                                        if (System.nanoTime() > deadline) {
                                                            stoppedBy.element = "time";
                                                            break;
                                                        }
                                                    } catch (Throwable th13) {
                                                        sandboxError = th13;
                                                        stream = stream2;
                                                        throw sandboxError;
                                                    }
                                                }
                                            } else {
                                                base = base2;
                                            }
                                        } catch (Throwable th14) {
                                            sandboxError = th14;
                                            stream = stream2;
                                        }
                                    } catch (Throwable th15) {
                                        stream2 = streamWalk;
                                        th = th15;
                                    }
                                } catch (SandboxError e6) {
                                    str = str2;
                                    stream2 = streamWalk;
                                    t = t2;
                                    base = base2;
                                    stoppedBy = stoppedBy2;
                                }
                            } catch (Throwable e7) {
                                sandboxError = e7;
                                stream = streamWalk;
                            }
                        } else {
                            str = str2;
                            stream2 = streamWalk;
                            raw = raw2;
                            t = t2;
                            base = base2;
                            stoppedBy = stoppedBy2;
                        }
                        stoppedBy2 = stoppedBy;
                        raw2 = raw;
                        t2 = t;
                        str2 = str;
                        streamWalk = stream2;
                        base2 = base;
                        i = 1;
                    } catch (Throwable th16) {
                        sandboxError = th16;
                        stream = streamWalk;
                    }
                }
                try {
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(stream2, null);
                    return new ToolExecution(okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SandboxTools.searchFiles$lambda$35(matches, stoppedBy, this, (JsonObjectBuilder) obj);
                        }
                    }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
                } catch (Throwable th17) {
                    stream = stream2;
                    sandboxError = th17;
                    throw sandboxError;
                }
            } catch (Throwable th18) {
                stream = streamWalk;
                sandboxError = th18;
            }
        } catch (PatternSyntaxException e8) {
            throw new ArgError("pattern", "not a valid regular expression: " + e8.getDescription());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit searchFiles$lambda$28(JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        okObj.put("matches", new JsonArray(CollectionsKt.emptyList()));
        JsonElementBuildersKt.put(okObj, "truncated", (Boolean) false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence searchFiles$lambda$34$lambda$29(Path it) {
        Intrinsics.checkNotNull(it);
        return PathsKt.getName(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit searchFiles$lambda$35(List $matches, Ref.ObjectRef $stoppedBy, SandboxTools this$0, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        okObj.put("matches", new JsonArray($matches));
        JsonElementBuildersKt.put(okObj, "truncated", Boolean.valueOf($stoppedBy.element != 0));
        String str = (String) $stoppedBy.element;
        if (Intrinsics.areEqual(str, "size")) {
            JsonElementBuildersKt.put(okObj, "hint", "Stopped after searching " + this$0.search.getMaxFiles() + " files or " + (this$0.search.getMaxBytes() / 1048576) + " MB. Narrow it with path or glob.");
        } else if (Intrinsics.areEqual(str, "time")) {
            JsonElementBuildersKt.put(okObj, "hint", "Stopped after " + (this$0.search.getTimeMs() / ((long) 1000)) + " seconds; the pattern may be too slow. Simplify it or narrow it with path or glob.");
        }
        return Unit.INSTANCE;
    }

    private final String sandboxPathOf(String base, Path root, Path p) {
        if (Intrinsics.areEqual(p, root)) {
            return base;
        }
        return base + "/" + CollectionsKt.joinToString$default(PathsKt.relativeTo(p, root), "/", null, null, 0, null, new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxTools.sandboxPathOf$lambda$36((Path) obj);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sandboxPathOf$lambda$36(Path it) {
        Intrinsics.checkNotNull(it);
        return PathsKt.getName(it);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object shareFile$core(Args a, String ws, Continuation<? super ToolExecution> continuation) {
        SandboxTools$shareFile$1 sandboxTools$shareFile$1;
        SandboxTools sandboxTools;
        Object objWithContext;
        Object objShare;
        SandboxTools sandboxTools2;
        if (continuation instanceof SandboxTools$shareFile$1) {
            sandboxTools$shareFile$1 = (SandboxTools$shareFile$1) continuation;
            if ((sandboxTools$shareFile$1.label & Integer.MIN_VALUE) != 0) {
                sandboxTools$shareFile$1.label -= Integer.MIN_VALUE;
            } else {
                sandboxTools$shareFile$1 = new SandboxTools$shareFile$1(this, continuation);
            }
        } else {
            sandboxTools$shareFile$1 = new SandboxTools$shareFile$1(this, continuation);
        }
        Object $result = sandboxTools$shareFile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (sandboxTools$shareFile$1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                sandboxTools = this;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                SandboxTools$shareFile$2 sandboxTools$shareFile$2 = new SandboxTools$shareFile$2(sandboxTools, ws, a, null);
                sandboxTools$shareFile$1.L$0 = sandboxTools;
                sandboxTools$shareFile$1.label = 1;
                objWithContext = BuildersKt.withContext(io2, sandboxTools$shareFile$2, sandboxTools$shareFile$1);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Pair pair = (Pair) objWithContext;
                File f = (File) pair.component1();
                String name = (String) pair.component2();
                SandboxPort sandboxPort = sandboxTools.sandbox;
                sandboxTools$shareFile$1.L$0 = sandboxTools;
                sandboxTools$shareFile$1.label = 2;
                objShare = sandboxPort.share(f, name, sandboxTools$shareFile$1);
                if (objShare == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sandboxTools2 = sandboxTools;
                final String saved = (String) objShare;
                return new ToolExecution(sandboxTools2.okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.shareFile$lambda$37(saved, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
            case 1:
                sandboxTools = (SandboxTools) sandboxTools$shareFile$1.L$0;
                ResultKt.throwOnFailure($result);
                objWithContext = $result;
                Pair pair2 = (Pair) objWithContext;
                File f2 = (File) pair2.component1();
                String name2 = (String) pair2.component2();
                SandboxPort sandboxPort2 = sandboxTools.sandbox;
                sandboxTools$shareFile$1.L$0 = sandboxTools;
                sandboxTools$shareFile$1.label = 2;
                objShare = sandboxPort2.share(f2, name2, sandboxTools$shareFile$1);
                if (objShare == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sandboxTools2 = sandboxTools;
                final String saved2 = (String) objShare;
                return new ToolExecution(sandboxTools2.okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.shareFile$lambda$37(saved2, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
            case 2:
                sandboxTools2 = (SandboxTools) sandboxTools$shareFile$1.L$0;
                ResultKt.throwOnFailure($result);
                objShare = $result;
                final String saved3 = (String) objShare;
                return new ToolExecution(sandboxTools2.okObj(new Function1() { // from class: com.mibot.core.cap.sandbox.SandboxTools$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SandboxTools.shareFile$lambda$37(saved3, (JsonObjectBuilder) obj);
                    }
                }), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit shareFile$lambda$37(String $saved, JsonObjectBuilder okObj) {
        Intrinsics.checkNotNullParameter(okObj, "$this$okObj");
        JsonElementBuildersKt.put(okObj, "savedAs", $saved);
        return Unit.INSTANCE;
    }

    private final ToolExecution notText(String path, long size, String type, String why) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", "not_text");
        JsonElementBuildersKt.put(builder$iv, "message", why + StringUtils.SPACE + path + " is " + size + " bytes (" + type + "); its content is not returned.");
        JsonElementBuildersKt.put(builder$iv, "recoverable", (Boolean) true);
        JsonElementBuildersKt.put(builder$iv, "size", Long.valueOf(size));
        JsonElementBuildersKt.put(builder$iv, ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, type);
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    private final ToolExecution unavailable(String why) {
        return fail("script_unavailable", why, false);
    }

    private final ToolExecution outside() {
        return fail$default(this, WorkspaceFileGate.OUTSIDE, "Paths must stay inside /workspace (or /opt/mika/skills for reading); links that lead outside are refused.", false, 4, null);
    }

    private final JsonObject okObj(Function1<? super JsonObjectBuilder, Unit> b) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) true);
        b.invoke(builder$iv);
        return builder$iv.build();
    }

    private final ToolExecution fail(String error, String message, boolean recoverable) {
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        JsonElementBuildersKt.put(builder$iv, "ok", (Boolean) false);
        JsonElementBuildersKt.put(builder$iv, "error", error);
        JsonElementBuildersKt.put(builder$iv, "message", message);
        JsonElementBuildersKt.put(builder$iv, "recoverable", Boolean.valueOf(recoverable));
        return new ToolExecution(builder$iv.build(), null, null, null, null, null, null, null, null, null, null, 0L, 4094, null);
    }

    static /* synthetic */ ToolExecution fail$default(SandboxTools sandboxTools, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        return sandboxTools.fail(str, str2, z);
    }
}
