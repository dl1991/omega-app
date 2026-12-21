package com.mibot.cap.sandbox;

import com.mibot.core.knowledge.GuideCatalog;
import com.mibot.core.workspace.GatedFile;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.WorkspaceFileGate;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* JADX INFO: compiled from: SkillsSync.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0086@¢\u0006\u0002\u0010\u001dJ%\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010 \u001a\u00020\tH\u0000¢\u0006\u0002\b!J\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J!\u0010%\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0000¢\u0006\u0002\b&R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR0\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u000e\u0010#\u001a\u00020$X\u0082T¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/mibot/cap/sandbox/SkillsSync;", "", "<init>", "()V", "lock", "Lkotlinx/coroutines/sync/Mutex;", "packaged", "", "", "", "getPackaged", "()Ljava/util/Map;", "packaged$delegate", "Lkotlin/Lazy;", "extraForTests", "getExtraForTests$annotations", "getExtraForTests", "setExtraForTests", "(Ljava/util/Map;)V", "bundled", "getBundled", "sync", "", "dirs", "Lcom/mibot/cap/sandbox/SandboxDirs;", "files", "proceed", "Lkotlin/Function0;", "", "(Lcom/mibot/cap/sandbox/SandboxDirs;Ljava/util/Map;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matches", "rel", "expected", "matches$app_githubDebug", "onDisk", "MAX_ON_DISK", "", "hashOf", "hashOf$app_githubDebug", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SkillsSync {
    private static final long MAX_ON_DISK = 67108864;
    public static final SkillsSync INSTANCE = new SkillsSync();
    private static final Mutex lock = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: packaged$delegate, reason: from kotlin metadata */
    private static final Lazy packaged = LazyKt.lazy(new Function0() { // from class: com.mibot.cap.sandbox.SkillsSync$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SkillsSync.packaged_delegate$lambda$0();
        }
    });
    private static volatile Map<String, byte[]> extraForTests = MapsKt.emptyMap();
    public static final int $stable = 8;

    public static /* synthetic */ void getExtraForTests$annotations() {
    }

    private SkillsSync() {
    }

    private final Map<String, byte[]> getPackaged() {
        return (Map) packaged.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map packaged_delegate$lambda$0() {
        return GuideCatalog.Companion.loadBundled$default(GuideCatalog.INSTANCE, null, 1, null).scriptFiles();
    }

    public final Map<String, byte[]> getExtraForTests() {
        return extraForTests;
    }

    public final void setExtraForTests(Map<String, byte[]> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        extraForTests = map;
    }

    public final Map<String, byte[]> getBundled() {
        return extraForTests.isEmpty() ? getPackaged() : MapsKt.plus(getPackaged(), extraForTests);
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.SkillsSync$sync$3, reason: invalid class name */
    /* JADX INFO: compiled from: SkillsSync.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.SkillsSync$sync$3", f = "SkillsSync.kt", i = {0, 1}, l = {118, 41}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$0"})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ SandboxDirs $dirs;
        final /* synthetic */ Map<String, byte[]> $files;
        final /* synthetic */ Function0<Boolean> $proceed;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(Function0<Boolean> function0, SandboxDirs sandboxDirs, Map<String, byte[]> map, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$proceed = function0;
            this.$dirs = sandboxDirs;
            this.$files = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$proceed, this.$dirs, this.$files, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x007e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x007f  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) throws Throwable {
            Function0<Boolean> function0;
            SandboxDirs sandboxDirs;
            Map<String, byte[]> map;
            Object owner$iv;
            Mutex $this$withLock_u24default$iv;
            Mutex $this$withLock_u24default$iv2;
            Object owner$iv2;
            Mutex $this$withLock_u24default$iv3;
            Throwable th;
            CoroutineDispatcher io2;
            SkillsSync$sync$3$1$1 skillsSync$sync$3$1$1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Mutex $this$withLock_u24default$iv4 = SkillsSync.lock;
                    function0 = this.$proceed;
                    sandboxDirs = this.$dirs;
                    map = this.$files;
                    owner$iv = null;
                    this.L$0 = $this$withLock_u24default$iv4;
                    this.L$1 = function0;
                    this.L$2 = sandboxDirs;
                    this.L$3 = map;
                    this.label = 1;
                    if ($this$withLock_u24default$iv4.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                    $this$withLock_u24default$iv2 = null;
                    try {
                        io2 = Dispatchers.getIO();
                        skillsSync$sync$3$1$1 = new SkillsSync$sync$3$1$1(function0, sandboxDirs, map, null);
                        this.L$0 = $this$withLock_u24default$iv;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        if (BuildersKt.withContext(io2, skillsSync$sync$3$1$1, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        owner$iv2 = owner$iv;
                        $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                        th = th2;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        throw th;
                    }
                case 1:
                    $this$withLock_u24default$iv2 = null;
                    map = (Map) this.L$3;
                    sandboxDirs = (SandboxDirs) this.L$2;
                    function0 = (Function0) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    io2 = Dispatchers.getIO();
                    skillsSync$sync$3$1$1 = new SkillsSync$sync$3$1$1(function0, sandboxDirs, map, null);
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 2;
                    if (BuildersKt.withContext(io2, skillsSync$sync$3$1$1, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    Unit unit2 = Unit.INSTANCE;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    return Unit.INSTANCE;
                case 2:
                    owner$iv2 = null;
                    $this$withLock_u24default$iv3 = (Mutex) this.L$0;
                    try {
                        ResultKt.throwOnFailure($result);
                        Unit unit3 = Unit.INSTANCE;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        throw th;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object sync$default(SkillsSync skillsSync, SandboxDirs sandboxDirs, Map map, Function0 function0, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            map = skillsSync.getBundled();
        }
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.mibot.cap.sandbox.SkillsSync$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(SkillsSync.sync$lambda$1());
                }
            };
        }
        return skillsSync.sync(sandboxDirs, map, function0, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean sync$lambda$1() {
        return true;
    }

    public final Object sync(SandboxDirs dirs, Map<String, byte[]> map, Function0<Boolean> function0, Continuation<? super Unit> continuation) {
        Object objShared = dirs.getTree().shared(new AnonymousClass3(function0, dirs, map, null), continuation);
        return objShared == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objShared : Unit.INSTANCE;
    }

    public final boolean matches$app_githubDebug(SandboxDirs dirs, String rel, byte[] expected) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(rel, "rel");
        Intrinsics.checkNotNullParameter(expected, "expected");
        try {
            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(dirs.getGate(), dirs.getSkills(), rel, null, 4, null);
            try {
                GatedFile g = gatedFileOpenRead$default;
                boolean z = g.getSize() == ((long) expected.length) && Arrays.equals(g.read(0L, expected.length), expected);
                CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(gatedFileOpenRead$default, th);
                    throw th2;
                }
            }
        } catch (SandboxError e) {
            return false;
        } catch (IOException e2) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, byte[]> onDisk(SandboxDirs dirs) throws Exception {
        Throwable th;
        Throwable th2;
        Path base = dirs.getSkills().toPath();
        int i = 1;
        char c = 0;
        if (!Files.isDirectory(base, LinkOption.NOFOLLOW_LINKS)) {
            return null;
        }
        HashMap out = new HashMap();
        long total = 0;
        try {
            Stream<Path> streamWalk = Files.walk(base, new FileVisitOption[0]);
            try {
                for (Path p : streamWalk) {
                    if (!Intrinsics.areEqual(p, base)) {
                        LinkOption[] linkOptionArr = new LinkOption[i];
                        linkOptionArr[c] = LinkOption.NOFOLLOW_LINKS;
                        if (!Files.isDirectory(p, linkOptionArr)) {
                            LinkOption[] linkOptionArr2 = new LinkOption[i];
                            linkOptionArr2[c] = LinkOption.NOFOLLOW_LINKS;
                            if (!Files.isRegularFile(p, linkOptionArr2)) {
                                AutoCloseableKt.closeFinally(streamWalk, null);
                                return null;
                            }
                            Path pathRelativize = base.relativize(p);
                            Intrinsics.checkNotNullExpressionValue(pathRelativize, "relativize(...)");
                            String rel = CollectionsKt.joinToString$default(pathRelativize, "/", null, null, 0, null, null, 62, null);
                            HashMap map = out;
                            GatedFile gatedFileOpenRead$default = WorkspaceFileGate.openRead$default(dirs.getGate(), dirs.getSkills(), rel, null, 4, null);
                            try {
                                GatedFile g = gatedFileOpenRead$default;
                                long total2 = total + g.getSize();
                                if (total2 > 67108864) {
                                    CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                                    AutoCloseableKt.closeFinally(streamWalk, null);
                                    return null;
                                }
                                try {
                                    byte[] bArr = g.read(0L, (int) g.getSize());
                                    try {
                                        CloseableKt.closeFinally(gatedFileOpenRead$default, null);
                                        map.put(rel, bArr);
                                        total = total2;
                                        i = 1;
                                        c = 0;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        try {
                                            throw th;
                                        } catch (Throwable th4) {
                                            AutoCloseableKt.closeFinally(streamWalk, th);
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    th2 = th5;
                                    try {
                                        throw th2;
                                    } catch (Throwable th6) {
                                        CloseableKt.closeFinally(gatedFileOpenRead$default, th2);
                                        throw th6;
                                    }
                                }
                            } catch (Throwable th7) {
                                th2 = th7;
                            }
                        }
                    }
                    i = 1;
                    c = 0;
                }
                Unit unit = Unit.INSTANCE;
                AutoCloseableKt.closeFinally(streamWalk, null);
                return out;
            } catch (Throwable th8) {
                th = th8;
                throw th;
            }
        } catch (SandboxError e) {
            return null;
        } catch (IOException e2) {
            return null;
        } catch (UncheckedIOException e3) {
            return null;
        }
    }

    public final String hashOf$app_githubDebug(Map<String, byte[]> files) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(files, "files");
        MessageDigest md = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        for (Map.Entry entry : MapsKt.toSortedMap(files).entrySet()) {
            String rel = (String) entry.getKey();
            byte[] bytes = (byte[]) entry.getValue();
            Intrinsics.checkNotNull(rel);
            byte[] bytes2 = rel.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            md.update(bytes2);
            md.update((byte) 0);
            byte[] bytes3 = String.valueOf(bytes.length).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
            md.update(bytes3);
            md.update((byte) 0);
            md.update(bytes);
        }
        byte[] bArrDigest = md.digest();
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.cap.sandbox.SkillsSync$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SkillsSync.hashOf$lambda$5(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hashOf$lambda$5(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
