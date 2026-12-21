package com.mibot.cap.sandbox;

import android.content.Context;
import androidx.autofill.HintConstants;
import androidx.core.view.MotionEventCompat;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.SandboxTree;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: SandboxDirs.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B1\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\n\u0010\u000eJ\u000e\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\u00032\u0006\u0010#\u001a\u00020!J2\u0010$\u001a\u0002H%\"\u0004\b\u0000\u0010%2\u001c\u0010&\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H%0(\u0012\u0006\u0012\u0004\u0018\u00010\u00010'H\u0086@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020+2\u0006\u0010 \u001a\u00020!H\u0086@¢\u0006\u0002\u0010,J\u0016\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020!H\u0086@¢\u0006\u0002\u0010,J\u000e\u0010/\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u0003J\u0010\u0010.\u001a\u00020!2\u0006\u00100\u001a\u00020!H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010¨\u00062"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxDirs;", "", "root", "Ljava/io/File;", "tmp", "nativeDir", "gate", "Lcom/mibot/core/workspace/WorkspaceFileGate;", "tree", "Lcom/mibot/core/workspace/SandboxTree;", "<init>", "(Ljava/io/File;Ljava/io/File;Ljava/io/File;Lcom/mibot/core/workspace/WorkspaceFileGate;Lcom/mibot/core/workspace/SandboxTree;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getRoot", "()Ljava/io/File;", "getTmp", "getNativeDir", "getGate", "()Lcom/mibot/core/workspace/WorkspaceFileGate;", "getTree", "()Lcom/mibot/core/workspace/SandboxTree;", "rootfs", "getRootfs", "work", "getWork", Routes.SKILLS, "getSkills", "procStandIns", "getProcStandIns", "workspace", "conversationId", "", "lib", HintConstants.AUTOFILL_HINT_NAME, "exclusiveWrite", ExifInterface.GPS_DIRECTION_TRUE, "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWorkspace", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWorkDir", "dirName", "ensureBindSources", "id", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxDirs {
    private final WorkspaceFileGate gate;
    private final File nativeDir;
    private final File root;
    private final File tmp;
    private final SandboxTree tree;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Regex SAFE_ID = new Regex("^[A-Za-z0-9_-]{1,100}$");

    public SandboxDirs(File root, File tmp, File nativeDir, WorkspaceFileGate gate, SandboxTree tree) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(tmp, "tmp");
        Intrinsics.checkNotNullParameter(nativeDir, "nativeDir");
        Intrinsics.checkNotNullParameter(gate, "gate");
        Intrinsics.checkNotNullParameter(tree, "tree");
        this.root = root;
        this.tmp = tmp;
        this.nativeDir = nativeDir;
        this.gate = gate;
        this.tree = tree;
    }

    public final File getNativeDir() {
        return this.nativeDir;
    }

    public final File getRoot() {
        return this.root;
    }

    public final File getTmp() {
        return this.tmp;
    }

    public final WorkspaceFileGate getGate() {
        return this.gate;
    }

    public final SandboxTree getTree() {
        return this.tree;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SandboxDirs(Context context) {
        this(new File(context.getFilesDir(), "sandbox"), new File(context.getCacheDir(), "proot-tmp"), new File(context.getApplicationInfo().nativeLibraryDir), AndroidFdSys.INSTANCE.getGate(), SandboxOwner.INSTANCE.of(context).getSandboxTree());
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final File getRootfs() {
        return new File(this.root, "rootfs");
    }

    public final File getWork() {
        return new File(this.root, "work");
    }

    public final File getSkills() {
        return new File(this.root, Routes.SKILLS);
    }

    public final File getProcStandIns() {
        return new File(this.root, "proc");
    }

    public final File workspace(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new File(getWork(), dirName(conversationId));
    }

    public final File lib(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new File(this.nativeDir, name);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.mibot.cap.sandbox.SandboxDirs$exclusiveWrite$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.SandboxDirs$exclusiveWrite$2", f = "SandboxDirs.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
    static final class C09532<T> extends SuspendLambda implements Function1<Continuation<? super T>, Object> {
        final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09532(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super C09532> continuation) {
            super(1, continuation);
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C09532(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super T> continuation) {
            return ((C09532) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.sandbox.SandboxDirs$exclusiveWrite$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: SandboxDirs.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.sandbox.SandboxDirs$exclusiveWrite$2$1", f = "SandboxDirs.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_12}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super T>, Object> {
            final /* synthetic */ Function1<Continuation<? super T>, Object> $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$block = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$block, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super T> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Function1<Continuation<? super T>, Object> function1 = this.$block;
                        this.label = 1;
                        Object objInvoke = function1.invoke(this);
                        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                    case 1:
                        ResultKt.throwOnFailure($result);
                        return $result;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(this.$block, null), this);
                    return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final <T> Object exclusiveWrite(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        return this.tree.exclusive(new C09532(function1, null), continuation);
    }

    public final Object deleteWorkspace(String conversationId, Continuation<? super Unit> continuation) {
        String name = workspace(conversationId).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Object objDeleteWorkDir = deleteWorkDir(name, continuation);
        return objDeleteWorkDir == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteWorkDir : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.SandboxDirs$deleteWorkDir$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.SandboxDirs$deleteWorkDir$2", f = "SandboxDirs.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ String $dirName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$dirName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SandboxDirs.this.new AnonymousClass2(this.$dirName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws SandboxError {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SandboxDirs.this.getGate().deleteTree(SandboxDirs.this.getWork(), this.$dirName);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object deleteWorkDir(String dirName, Continuation<? super Unit> continuation) {
        Object objExclusiveWrite = exclusiveWrite(new AnonymousClass2(dirName, null), continuation);
        return objExclusiveWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExclusiveWrite : Unit.INSTANCE;
    }

    public final void ensureBindSources(File workspace) {
        Intrinsics.checkNotNullParameter(workspace, "workspace");
        for (File d : CollectionsKt.listOf((Object[]) new File[]{workspace, getSkills(), this.tmp})) {
            d.mkdirs();
        }
    }

    private final String dirName(String id) throws NoSuchAlgorithmException {
        if (SAFE_ID.matches(id)) {
            return "c-" + id;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        byte[] bytes = id.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return "h-" + StringsKt.take(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.cap.sandbox.SandboxDirs$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SandboxDirs.dirName$lambda$0(((Byte) obj).byteValue());
            }
        }, 30, (Object) null), 32);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence dirName$lambda$0(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: SandboxDirs.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxDirs$Companion;", "", "<init>", "()V", "SAFE_ID", "Lkotlin/text/Regex;", "getSAFE_ID", "()Lkotlin/text/Regex;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Regex getSAFE_ID() {
            return SandboxDirs.SAFE_ID;
        }
    }
}
