package com.mibot.cap.sandbox;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.autofill.HintConstants;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.cap.sandbox.ShareRules;
import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: Attachments.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\nJ\\\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\u000e\b\u0002\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0086@¢\u0006\u0002\u0010!J$\u0010\"\u001a\u00020#2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0002Jz\u0010$\u001a\u0002H%\"\u0004\b\u0000\u0010%2\u0018\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00190'0\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u001f2$\u0010)\u001a \u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050'0\u0016\u0012\u0004\u0012\u0002H%0*H\u0086@¢\u0006\u0002\u0010+JB\u0010,\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u001f2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001fH\u0082@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050'*\u00020-H\u0002J\u001a\u00104\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u00105\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/mibot/cap/sandbox/Attachments;", "", "<init>", "()V", "MAX_BYTES", "", "MIN_FREE", "WORKSPACE_MAX", "CHECK_EVERY", "MAX_NAME", "", "safeName", "", "display", "numbered", HintConstants.AUTOFILL_HINT_NAME, "n", "importInto", "Lcom/mibot/cap/sandbox/ImportResult;", "context", "Landroid/content/Context;", "uris", "", "Landroid/net/Uri;", "workspace", "Ljava/io/File;", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "tree", "Lcom/mibot/core/workspace/SandboxTree;", "freeBytes", "Lkotlin/Function0;", "workspaceBytes", "(Landroid/content/Context;Ljava/util/List;Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;Lcom/mibot/core/workspace/SandboxTree;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "roomLeft", "", "withTaskFiles", ExifInterface.GPS_DIRECTION_TRUE, "sources", "Lkotlin/Pair;", "room", "launch", "Lkotlin/Function1;", "(Ljava/util/List;Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;Lcom/mibot/core/workspace/SandboxTree;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "copyOne", "Lcom/mibot/core/workspace/GatedFile;", "base", AbstractCircuitBreaker.PROPERTY_NAME, "Ljava/io/InputStream;", "(Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entry", "INBOX", "displayName", "uri", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Attachments {
    public static final int $stable = 0;
    private static final long CHECK_EVERY = 16777216;
    private static final String INBOX = "inbox";
    public static final Attachments INSTANCE = new Attachments();
    public static final long MAX_BYTES = 209715200;
    private static final int MAX_NAME = 120;
    public static final long MIN_FREE = 524288000;
    public static final long WORKSPACE_MAX = 4294967296L;

    private Attachments() {
    }

    public final String safeName(String display) {
        Intrinsics.checkNotNullParameter(display, "display");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < display.length()) {
            int cp = display.codePointAt(i);
            i += Character.charCount(cp);
            if (cp != 47 && cp != 92 && !ShareRules.INSTANCE.hiddenChar(cp)) {
                sb.appendCodePoint(cp);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String name = StringsKt.trimStart(StringsKt.trim((CharSequence) string).toString(), '.');
        ShareRules shareRules = ShareRules.INSTANCE;
        String str = name;
        if (str.length() == 0) {
            str = "attachment";
        }
        return ShareRules.fitName$default(shareRules, str, 0, 120, 2, null);
    }

    public final String numbered(String name, int n) {
        Intrinsics.checkNotNullParameter(name, "name");
        return WorkspaceFileGate.INSTANCE.numbered(name, n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object importInto$default(Attachments attachments, Context context, List list, final File file, WorkspaceFileGate workspaceFileGate, SandboxTree sandboxTree, Function0 function0, Function0 function1, Continuation continuation, int i, Object obj) {
        Function0 function2;
        Function0 function3 = (i & 32) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.Attachments$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(file.getUsableSpace());
            }
        } : function0;
        if ((i & 64) == 0) {
            function2 = function1;
        } else {
            function2 = new Function0() { // from class: com.mibot.cap.sandbox.Attachments$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Long.valueOf(Attachments.importInto$lambda$2());
                }
            };
        }
        return attachments.importInto(context, list, file, workspaceFileGate, sandboxTree, function3, function2, continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.Attachments$importInto$4, reason: invalid class name */
    /* JADX INFO: compiled from: Attachments.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/sandbox/ImportResult;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.Attachments$importInto$4", f = "Attachments.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function1<Continuation<? super ImportResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function0<Long> $freeBytes;
        final /* synthetic */ WorkspaceFileGate $gate;
        final /* synthetic */ List<Uri> $uris;
        final /* synthetic */ File $workspace;
        final /* synthetic */ Function0<Long> $workspaceBytes;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass4(List<? extends Uri> list, Context context, Function0<Long> function0, Function0<Long> function1, File file, WorkspaceFileGate workspaceFileGate, Continuation<? super AnonymousClass4> continuation) {
            super(1, continuation);
            this.$uris = list;
            this.$context = context;
            this.$freeBytes = function0;
            this.$workspaceBytes = function1;
            this.$workspace = file;
            this.$gate = workspaceFileGate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass4(this.$uris, this.$context, this.$freeBytes, this.$workspaceBytes, this.$workspace, this.$gate, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super ImportResult> continuation) {
            return ((AnonymousClass4) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.sandbox.Attachments$importInto$4$1, reason: invalid class name */
        /* JADX INFO: compiled from: Attachments.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mibot/cap/sandbox/ImportResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.sandbox.Attachments$importInto$4$1", f = "Attachments.kt", i = {0, 0, 0}, l = {66}, m = "invokeSuspend", n = {"added", "rejected", "base"}, s = {"L$0", "L$1", "L$3"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ImportResult>, Object> {
            final /* synthetic */ Context $context;
            final /* synthetic */ Function0<Long> $freeBytes;
            final /* synthetic */ WorkspaceFileGate $gate;
            final /* synthetic */ List<Uri> $uris;
            final /* synthetic */ File $workspace;
            final /* synthetic */ Function0<Long> $workspaceBytes;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(List<? extends Uri> list, Context context, Function0<Long> function0, Function0<Long> function1, File file, WorkspaceFileGate workspaceFileGate, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$uris = list;
                this.$context = context;
                this.$freeBytes = function0;
                this.$workspaceBytes = function1;
                this.$workspace = file;
                this.$gate = workspaceFileGate;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$uris, this.$context, this.$freeBytes, this.$workspaceBytes, this.$workspace, this.$gate, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ImportResult> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:16:0x0061  */
            /* JADX WARN: Code duplicated, block: B:18:0x0079  */
            /* JADX WARN: Code duplicated, block: B:23:0x0093 A[LOOP:0: B:14:0x005b->B:23:0x0093, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:27:0x00ca A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:28:0x00cb  */
            /* JADX WARN: Code duplicated, block: B:48:0x0102  */
            /* JADX WARN: Code duplicated, block: B:49:0x010a  */
            /* JADX WARN: Code duplicated, block: B:58:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00cb -> B:60:0x00d4). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00fe -> B:46:0x00ff). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r20) {
                /*
                    Method dump skipped, instruction units count: 290
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.sandbox.Attachments.AnonymousClass4.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean invokeSuspend$lambda$0(Function0 $freeBytes, Function0 $workspaceBytes) {
                return Attachments.INSTANCE.roomLeft($freeBytes, $workspaceBytes);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final InputStream invokeSuspend$lambda$1(Context $context, Uri $uri) throws IOException {
                InputStream inputStreamOpenInputStream = $context.getContentResolver().openInputStream($uri);
                if (inputStreamOpenInputStream != null) {
                    return inputStreamOpenInputStream;
                }
                throw new IOException("Cannot open attachment");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$uris, this.$context, this.$freeBytes, this.$workspaceBytes, this.$workspace, this.$gate, null), this);
                    return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long importInto$lambda$2() {
        return 0L;
    }

    public final Object importInto(Context context, List<? extends Uri> list, File workspace, WorkspaceFileGate gate, SandboxTree tree, Function0<Long> function0, Function0<Long> function1, Continuation<? super ImportResult> continuation) {
        return tree.shared(new AnonymousClass4(list, context, function0, function1, workspace, gate, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean roomLeft(Function0<Long> freeBytes, Function0<Long> workspaceBytes) {
        return freeBytes.invoke().longValue() >= 524288000 && workspaceBytes.invoke().longValue() <= WORKSPACE_MAX;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.cap.sandbox.Attachments$withTaskFiles$2, reason: invalid class name */
    /* JADX INFO: compiled from: Attachments.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.Attachments$withTaskFiles$2", f = "Attachments.kt", i = {0}, l = {87}, m = "invokeSuspend", n = {"created"}, s = {"L$0"})
    static final class AnonymousClass2<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
        final /* synthetic */ WorkspaceFileGate $gate;
        final /* synthetic */ Function1<List<Pair<String, Long>>, T> $launch;
        final /* synthetic */ Function0<Boolean> $room;
        final /* synthetic */ List<Pair<String, File>> $sources;
        final /* synthetic */ File $workspace;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(List<? extends Pair<String, ? extends File>> list, Function0<Boolean> function0, File file, WorkspaceFileGate workspaceFileGate, Function1<? super List<Pair<String, Long>>, ? extends T> function1, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$sources = list;
            this.$room = function0;
            this.$workspace = file;
            this.$gate = workspaceFileGate;
            this.$launch = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.$sources, this.$room, this.$workspace, this.$gate, this.$launch, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super T> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004a A[Catch: all -> 0x0108, TryCatch #1 {, blocks: (B:14:0x0044, B:16:0x004a, B:18:0x006a, B:26:0x00ab, B:27:0x00b2, B:28:0x00b3, B:29:0x00cb, B:31:0x00d1, B:32:0x00e3), top: B:58:0x0044 }] */
        /* JADX WARN: Code duplicated, block: B:18:0x006a A[Catch: all -> 0x0108, TRY_LEAVE, TryCatch #1 {, blocks: (B:14:0x0044, B:16:0x004a, B:18:0x006a, B:26:0x00ab, B:27:0x00b2, B:28:0x00b3, B:29:0x00cb, B:31:0x00d1, B:32:0x00e3), top: B:58:0x0044 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0092 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0093  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0093 -> B:56:0x009c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 336
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.sandbox.Attachments.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputStream invokeSuspend$lambda$0(File $source) {
            return new FileInputStream($source);
        }
    }

    public final <T> Object withTaskFiles(List<? extends Pair<String, ? extends File>> list, File workspace, WorkspaceFileGate gate, SandboxTree tree, Function0<Boolean> function0, Function1<? super List<Pair<String, Long>>, ? extends T> function1, Continuation<? super T> continuation) {
        return tree.shared(new AnonymousClass2(list, function0, workspace, gate, function1, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object copyOne(File workspace, WorkspaceFileGate gate, String base, Function0<Boolean> function0, Function0<? extends InputStream> function1, Continuation<? super GatedFile> continuation) {
        byte[] bArrCopyOf;
        workspace.mkdirs();
        GatedFile g = gate.createNumbered(workspace, INBOX, base, 1000).component2();
        long size = 0;
        try {
            InputStream inputStreamInvoke = function1.invoke();
            try {
                InputStream input = inputStreamInvoke;
                byte[] buf = new byte[65536];
                while (true) {
                    JobKt.ensureActive(continuation.get$context());
                    int r = input.read(buf);
                    if (r < 0) {
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(inputStreamInvoke, null);
                        return g;
                    }
                    size += (long) r;
                    if (size > 209715200 || (size % CHECK_EVERY < r && !function0.invoke().booleanValue())) {
                        throw new IOException("Attachment storage limit reached");
                    }
                    if (r == buf.length) {
                        bArrCopyOf = buf;
                    } else {
                        bArrCopyOf = Arrays.copyOf(buf, r);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                    }
                    g.write(bArrCopyOf);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(inputStreamInvoke, th);
                    throw th2;
                }
            }
        } catch (Throwable e) {
            try {
                g.delete();
                throw e;
            } finally {
                g.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<String, Long> entry(GatedFile $this$entry) {
        return TuplesKt.to("/workspace/inbox/" + $this$entry.getName(), Long.valueOf($this$entry.currentSize()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String displayName(Context context, Uri uri) {
        Object objM13175constructorimpl;
        String string;
        try {
            Result.Companion companion = Result.INSTANCE;
            Attachments attachments = this;
            Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                string = null;
            } else {
                Cursor cursor = cursorQuery;
                try {
                    Cursor c = cursor;
                    string = c.moveToFirst() ? c.getString(0) : null;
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
            objM13175constructorimpl = Result.m13175constructorimpl(string);
        } catch (Throwable th3) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
        }
        return (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
    }
}
