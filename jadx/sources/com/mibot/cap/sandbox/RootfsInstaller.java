package com.mibot.cap.sandbox;

import android.content.Context;
import android.os.Build;
import com.mibot.core.cap.sandbox.RootfsExtractor;
import com.mibot.core.workspace.SandboxError;
import com.mibot.core.workspace.WorkspaceFileGate;
import com.mibot.i18n.UiTextKt;
import com.openminis.app.R;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.StandardCopyOption;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.apache.commons.compress.archivers.zip.UnixStat;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.SystemProperties;
import org.tukaani.xz.XZInputStream;

/* JADX INFO: compiled from: RootfsInstaller.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:Bå\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012*\b\u0002\u0010\u000e\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u000f\u0012\u0014\b\u0002\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u000f\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\t\u0012\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u001dJ(\u0010$\u001a\u00020\u00172\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00170&H\u0086@¢\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010*J\u000e\u0010+\u001a\u00020\u0017H\u0086@¢\u0006\u0002\u0010*J\u0016\u0010,\u001a\u00020\u00172\u0006\u0010-\u001a\u00020'H\u0082@¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u0017H\u0002J\u000e\u00100\u001a\u00020\u0017H\u0082@¢\u0006\u0002\u0010*J\b\u00101\u001a\u00020\u0017H\u0002J\u0018\u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u000bH\u0002J \u00102\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u00192\u0006\u00106\u001a\u00020\u0014H\u0002J\u0010\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u0016H\u0002J\b\u00109\u001a\u00020\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\tX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u000e\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00140\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u001b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010!¨\u0006;"}, d2 = {"Lcom/mibot/cap/sandbox/RootfsInstaller;", "", "dirs", "Lcom/mibot/cap/sandbox/SandboxDirs;", "state", "Lcom/mibot/cap/sandbox/SandboxState;", "bundle", "Lcom/mibot/cap/sandbox/RuntimeBundle;", "abis", "Lkotlin/Function0;", "", "", "freeBytes", "", "selfTest", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Pair;", "", "procReadable", "", "prepareDev", "Ljava/io/File;", "", "clientScript", "", "dnsServers", "syncSkills", "<init>", "(Lcom/mibot/cap/sandbox/SandboxDirs;Lcom/mibot/cap/sandbox/SandboxState;Lcom/mibot/cap/sandbox/RuntimeBundle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "fresh", "getFresh", "()Ljava/io/File;", "old", "getOld", "install", "onProgress", "Lkotlin/Function2;", "Lcom/mibot/cap/sandbox/InstallStep;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearWorkspaces", "run", "s", "(Lcom/mibot/cap/sandbox/InstallStep;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractAndSwap", "check", "configure", "writeInRootfs", "rel", "text", "bytes", "executable", "deleteReachable", "dir", "writeProcStandIns", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RootfsInstaller {
    private final Function0<List<String>> abis;
    private final RuntimeBundle bundle;
    private final Function0<byte[]> clientScript;
    private final SandboxDirs dirs;
    private final Function0<List<String>> dnsServers;
    private final Function0<Long> freeBytes;
    private final Function1<File, Unit> prepareDev;
    private final Function1<String, Boolean> procReadable;
    private final Function1<Continuation<? super Pair<Integer, String>>, Object> selfTest;
    private final SandboxState state;
    private final Function1<Continuation<? super Unit>, Object> syncSkills;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<InstallStep> STEPS = CollectionsKt.toList(InstallStep.getEntries());
    private static final Map<InstallStep, Integer> PERCENT = MapsKt.mapOf(TuplesKt.to(InstallStep.Check, 0), TuplesKt.to(InstallStep.Extract, 5), TuplesKt.to(InstallStep.Configure, 90), TuplesKt.to(InstallStep.Skills, 95), TuplesKt.to(InstallStep.Done, 100));

    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InstallStep.values().length];
            try {
                iArr[InstallStep.Check.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[InstallStep.Extract.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[InstallStep.Configure.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[InstallStep.Skills.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[InstallStep.Done.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$check$1, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller", f = "RootfsInstaller.kt", i = {0}, l = {169}, m = "check", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RootfsInstaller.this.check(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RootfsInstaller(SandboxDirs dirs, SandboxState state, RuntimeBundle bundle, Function0<? extends List<String>> abis, Function0<Long> freeBytes, Function1<? super Continuation<? super Pair<Integer, String>>, ? extends Object> selfTest, Function1<? super String, Boolean> procReadable, Function1<? super File, Unit> prepareDev, Function0<byte[]> clientScript, Function0<? extends List<String>> dnsServers, Function1<? super Continuation<? super Unit>, ? extends Object> syncSkills) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(abis, "abis");
        Intrinsics.checkNotNullParameter(freeBytes, "freeBytes");
        Intrinsics.checkNotNullParameter(selfTest, "selfTest");
        Intrinsics.checkNotNullParameter(procReadable, "procReadable");
        Intrinsics.checkNotNullParameter(prepareDev, "prepareDev");
        Intrinsics.checkNotNullParameter(clientScript, "clientScript");
        Intrinsics.checkNotNullParameter(dnsServers, "dnsServers");
        Intrinsics.checkNotNullParameter(syncSkills, "syncSkills");
        this.dirs = dirs;
        this.state = state;
        this.bundle = bundle;
        this.abis = abis;
        this.freeBytes = freeBytes;
        this.selfTest = selfTest;
        this.procReadable = procReadable;
        this.prepareDev = prepareDev;
        this.clientScript = clientScript;
        this.dnsServers = dnsServers;
        this.syncSkills = syncSkills;
    }

    public /* synthetic */ RootfsInstaller(final SandboxDirs sandboxDirs, SandboxState sandboxState, RuntimeBundle runtimeBundle, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function1 function4, Function0 function5, Function0 function6, Function1 function7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(sandboxDirs, sandboxState, runtimeBundle, (i & 8) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.RootfsInstaller$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return RootfsInstaller._init_$lambda$0();
            }
        } : function0, (i & 16) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.RootfsInstaller$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(RootfsInstaller._init_$lambda$1(sandboxDirs));
            }
        } : function1, (i & 32) != 0 ? new AnonymousClass3(sandboxDirs, null) : function2, (i & 64) != 0 ? new AnonymousClass4(INSTANCE) : function3, (i & 128) != 0 ? new Function1() { // from class: com.mibot.cap.sandbox.RootfsInstaller$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RootfsInstaller._init_$lambda$2(sandboxDirs, (File) obj);
            }
        } : function4, (i & 256) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.RootfsInstaller.6
            @Override // kotlin.jvm.functions.Function0
            public final Void invoke() {
                return null;
            }
        } : function5, (i & 512) != 0 ? new Function0() { // from class: com.mibot.cap.sandbox.RootfsInstaller$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CollectionsKt.emptyList();
            }
        } : function6, (i & 1024) != 0 ? new AnonymousClass8(null) : function7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List _init_$lambda$0() {
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        return ArraysKt.toList(SUPPORTED_ABIS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long _init_$lambda$1(SandboxDirs $dirs) {
        File parentFile = $dirs.getRoot().getParentFile();
        if (parentFile != null) {
            return parentFile.getUsableSpace();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$3, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$3", f = "RootfsInstaller.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Pair<? extends Integer, ? extends String>>, Object> {
        final /* synthetic */ SandboxDirs $dirs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(SandboxDirs sandboxDirs, Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
            this.$dirs = sandboxDirs;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(this.$dirs, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Continuation<? super Pair<? extends Integer, ? extends String>> continuation) {
            return invoke2((Continuation<? super Pair<Integer, String>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Continuation<? super Pair<Integer, String>> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object objRunSelfTest = RootfsInstaller.INSTANCE.runSelfTest(this.$dirs, this);
                    return objRunSelfTest == coroutine_suspended ? coroutine_suspended : objRunSelfTest;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$4, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        AnonymousClass4(Object obj) {
            super(1, obj, Companion.class, "hostCanRead", "hostCanRead(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(((Companion) this.receiver).hostCanRead(p0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$2(SandboxDirs $dirs, File it) throws SandboxError {
        Intrinsics.checkNotNullParameter(it, "it");
        ProotDevices.INSTANCE.prepareRootfsDev(it, $dirs.getGate());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$8, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$8", f = "RootfsInstaller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass8 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass8(Continuation<? super AnonymousClass8> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass8(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    private final File getFresh() {
        return new File(this.dirs.getRoot(), "rootfs.new");
    }

    private final File getOld() {
        return new File(this.dirs.getRoot(), "rootfs.old");
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$install$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$install$2", f = "RootfsInstaller.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
    static final class C09512 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<InstallStep, Integer, Unit> $onProgress;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C09512(Function2<? super InstallStep, ? super Integer, Unit> function2, Continuation<? super C09512> continuation) {
            super(1, continuation);
            this.$onProgress = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RootfsInstaller.this.new C09512(this.$onProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C09512) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$install$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: RootfsInstaller.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$install$2$1", f = "RootfsInstaller.kt", i = {0}, l = {94}, m = "invokeSuspend", n = {"s"}, s = {"L$1"})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Function2<InstallStep, Integer, Unit> $onProgress;
            Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ RootfsInstaller this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            AnonymousClass1(RootfsInstaller rootfsInstaller, Function2<? super InstallStep, ? super Integer, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = rootfsInstaller;
                this.$onProgress = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.this$0, this.$onProgress, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Code duplicated, block: B:36:0x00d0 A[Catch: Exception -> 0x0124, CancellationException -> 0x0126, all -> 0x016c, TryCatch #5 {all -> 0x016c, blocks: (B:39:0x0110, B:34:0x00ca, B:36:0x00d0, B:51:0x013a, B:53:0x0146, B:54:0x014e, B:55:0x0155, B:58:0x0158, B:59:0x016b), top: B:63:0x0007 }] */
            /* JADX WARN: Code duplicated, block: B:38:0x010f A[RETURN] */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v21 */
            /* JADX WARN: Type inference failed for: r1v6 */
            /* JADX WARN: Type inference incomplete: some casts might be missing */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x010d -> B:66:0x0110). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                /*
                    Method dump skipped, instruction units count: 384
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.sandbox.RootfsInstaller.C09512.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass1(RootfsInstaller.this, this.$onProgress, null), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final Object install(Function2<? super InstallStep, ? super Integer, Unit> function2, Continuation<? super Unit> continuation) throws Throwable {
        Object objExclusive = this.dirs.getTree().exclusive(new C09512(function2, null), continuation);
        return objExclusive == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExclusive : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$reset$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$reset$2", f = "RootfsInstaller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C09522 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        C09522(Continuation<? super C09522> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RootfsInstaller.this.new C09522(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C09522) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    RootfsInstaller.this.state.resetting$app_githubDebug();
                    try {
                        RootfsInstaller.this.deleteReachable(RootfsInstaller.this.dirs.getRoot());
                        RootfsInstaller.this.deleteReachable(RootfsInstaller.this.dirs.getTmp());
                        return Unit.INSTANCE;
                    } finally {
                        RootfsInstaller.this.state.cleared$app_githubDebug();
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object reset(Continuation<? super Unit> continuation) {
        Object objExclusiveWrite = this.dirs.exclusiveWrite(new C09522(null), continuation);
        return objExclusiveWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExclusiveWrite : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.RootfsInstaller$clearWorkspaces$2, reason: invalid class name */
    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.RootfsInstaller$clearWorkspaces$2", f = "RootfsInstaller.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return RootfsInstaller.this.new AnonymousClass2(continuation);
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
                    RootfsInstaller.this.deleteReachable(RootfsInstaller.this.dirs.getWork());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object clearWorkspaces(Continuation<? super Unit> continuation) {
        Object objExclusiveWrite = this.dirs.exclusiveWrite(new AnonymousClass2(null), continuation);
        return objExclusiveWrite == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objExclusiveWrite : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object run(InstallStep s, Continuation<? super Unit> continuation) throws NoSuchAlgorithmException, SandboxError, IOException {
        switch (WhenMappings.$EnumSwitchMapping$0[s.ordinal()]) {
            case 1:
                Object objCheck = check(continuation);
                return objCheck == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCheck : Unit.INSTANCE;
            case 2:
                extractAndSwap();
                break;
            case 3:
                configure();
                break;
            case 4:
                Object objInvoke = this.syncSkills.invoke(continuation);
                return objInvoke == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objInvoke : Unit.INSTANCE;
            case 5:
                deleteReachable(getOld());
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private final void extractAndSwap() throws NoSuchAlgorithmException, SandboxError, IOException {
        RootfsExtractor.INSTANCE.deleteTree(getFresh());
        deleteReachable(getOld());
        MessageDigest digest = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        try {
            DigestInputStream digestInputStream = new DigestInputStream(new BufferedInputStream(this.bundle.getOpen().invoke(), 65536), digest);
            try {
                final DigestInputStream raw = digestInputStream;
                RootfsExtractor.INSTANCE.extractTar(new XZInputStream(new FilterInputStream(raw) { // from class: com.mibot.cap.sandbox.RootfsInstaller$extractAndSwap$1$keepOpen$1
                    {
                        super(raw);
                    }

                    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }
                }), getFresh(), this.bundle.getMaxBytes(), this.bundle.getMaxEntries());
                byte[] buf = new byte[65536];
                while (raw.read(buf) >= 0) {
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(digestInputStream, null);
                byte[] bArrDigest = digest.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                String actual = ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.mibot.cap.sandbox.RootfsInstaller$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RootfsInstaller.extractAndSwap$lambda$5(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
                if (!Intrinsics.areEqual(actual, this.bundle.getSha256())) {
                    throw new IOException(UiTextKt.tr(R.string.install_checksum, new Object[0]));
                }
                if (Files.exists(this.dirs.getRootfs().toPath(), LinkOption.NOFOLLOW_LINKS)) {
                    Files.move(this.dirs.getRootfs().toPath(), getOld().toPath(), StandardCopyOption.ATOMIC_MOVE);
                }
                Files.move(getFresh().toPath(), this.dirs.getRootfs().toPath(), StandardCopyOption.ATOMIC_MOVE);
                deleteReachable(getOld());
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(digestInputStream, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            RootfsExtractor.INSTANCE.deleteTree(getFresh());
            throw new IOException(UiTextKt.tr(R.string.install_unpack_failed, e.getMessage()), e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence extractAndSwap$lambda$5(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:56:0x014b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v15 java.lang.Object, still in use, count: 2, list:
          (r10v15 java.lang.Object) from 0x00ff: PHI (r10 I:??) = (r10v12 java.lang.Object), (r10v15 java.lang.Object) binds: [B:36:0x00fe, B:65:0x00ff] A[DONT_GENERATE, DONT_INLINE]
          (r10v15 java.lang.Object A[D('element$iv' java.lang.Object)]) from 0x00f2: CHECK_CAST (java.lang.String) (r10v15 java.lang.Object A[D('element$iv' java.lang.Object)])
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public final java.lang.Object check(kotlin.coroutines.Continuation<? super kotlin.Unit> r18) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.sandbox.RootfsInstaller.check(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void configure() throws IOException {
        writeInRootfs("etc/hosts", "127.0.0.1 localhost\n::1 localhost\n");
        List<String> listInvoke = this.dnsServers.invoke();
        if (listInvoke.isEmpty()) {
            listInvoke = AndroidSandboxKt.getFALLBACK_DNS();
        }
        writeInRootfs("etc/resolv.conf", CollectionsKt.joinToString$default(listInvoke, "", null, null, 0, null, new Function1() { // from class: com.mibot.cap.sandbox.RootfsInstaller$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RootfsInstaller.configure$lambda$10((String) obj);
            }
        }, 30, null));
        byte[] client = this.clientScript.invoke();
        if (client == null) {
            throw new IOException(UiTextKt.tr(R.string.install_no_client, new Object[0]));
        }
        writeInRootfs("usr/local/bin/mika", client, true);
        this.prepareDev.invoke(this.dirs.getRootfs());
        writeProcStandIns();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence configure$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "nameserver " + it + StringUtils.LF;
    }

    private final void writeInRootfs(String rel, String text) throws IOException {
        byte[] bytes = text.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        writeInRootfs(rel, bytes, false);
    }

    private final void writeInRootfs(String rel, byte[] bytes, boolean executable) throws IOException {
        try {
            this.dirs.getGate().replace(this.dirs.getRootfs(), rel, bytes, executable ? UnixStat.DEFAULT_DIR_PERM : UnixStat.DEFAULT_FILE_PERM);
        } catch (SandboxError e) {
            throw new IOException(rel + " cannot be written in the rootfs (" + e.getCode() + ")");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteReachable(File dir) throws SandboxError {
        File parent = dir.getParentFile();
        if (parent == null) {
            return;
        }
        WorkspaceFileGate gate = this.dirs.getGate();
        String name = dir.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        gate.deleteTree(parent, name);
    }

    private final void writeProcStandIns() throws IOException {
        RootfsExtractor.INSTANCE.deleteTree(this.dirs.getProcStandIns());
        this.dirs.getProcStandIns().mkdirs();
        for (Map.Entry entry : INSTANCE.procStandInContents().entrySet()) {
            String name = (String) entry.getKey();
            String content = (String) entry.getValue();
            if (!this.procReadable.invoke("/proc/" + name).booleanValue()) {
                FilesKt.writeText$default(new File(this.dirs.getProcStandIns(), name), content, null, 2, null);
            }
        }
    }

    /* JADX INFO: compiled from: RootfsInstaller.kt */
    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\bH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/sandbox/RootfsInstaller$Companion;", "", "<init>", "()V", "STEPS", "", "Lcom/mibot/cap/sandbox/InstallStep;", "PERCENT", "", "", "create", "Lcom/mibot/cap/sandbox/RootfsInstaller;", "context", "Landroid/content/Context;", "hostCanRead", "", "path", "", "runSelfTest", "Lkotlin/Pair;", "dirs", "Lcom/mibot/cap/sandbox/SandboxDirs;", "(Lcom/mibot/cap/sandbox/SandboxDirs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "procStandInContents", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RootfsInstaller create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            final Context app = context.getApplicationContext();
            Intrinsics.checkNotNull(app);
            SandboxDirs dirs = new SandboxDirs(app);
            return new RootfsInstaller(dirs, SandboxState.INSTANCE.get(app), RuntimeBundle.INSTANCE.bundled(app), null, null, null, null, null, new Function0() { // from class: com.mibot.cap.sandbox.RootfsInstaller$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootfsInstaller.Companion.create$lambda$2(app);
                }
            }, new Function0() { // from class: com.mibot.cap.sandbox.RootfsInstaller$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RootfsInstaller.Companion.create$lambda$3(app);
                }
            }, new RootfsInstaller$Companion$create$3(dirs, null), 248, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final byte[] create$lambda$2(Context $app) {
            Object objM13175constructorimpl;
            Companion companion = RootfsInstaller.INSTANCE;
            try {
                Result.Companion companion2 = Result.INSTANCE;
                InputStream inputStreamOpen = $app.getAssets().open("sandbox/mika");
                try {
                    InputStream it = inputStreamOpen;
                    Intrinsics.checkNotNull(it);
                    byte[] bytes = ByteStreamsKt.readBytes(it);
                    CloseableKt.closeFinally(inputStreamOpen, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(bytes);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(inputStreamOpen, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            return (byte[]) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List create$lambda$3(Context $app) {
            AndroidSandbox.Companion companion = AndroidSandbox.INSTANCE;
            Intrinsics.checkNotNull($app);
            return companion.dns$app_githubDebug($app);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean hostCanRead(String path) {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                FileInputStream fileInputStream = new FileInputStream(new File(path));
                try {
                    FileInputStream it = fileInputStream;
                    it.read();
                    CloseableKt.closeFinally(fileInputStream, null);
                    objM13175constructorimpl = Result.m13175constructorimpl(true);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(fileInputStream, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0014  */
        public final Object runSelfTest(SandboxDirs dirs, Continuation<? super Pair<Integer, String>> continuation) {
            RootfsInstaller$Companion$runSelfTest$1 rootfsInstaller$Companion$runSelfTest$1;
            Object objLaunch$app_githubDebug$default;
            if (continuation instanceof RootfsInstaller$Companion$runSelfTest$1) {
                rootfsInstaller$Companion$runSelfTest$1 = (RootfsInstaller$Companion$runSelfTest$1) continuation;
                if ((rootfsInstaller$Companion$runSelfTest$1.label & Integer.MIN_VALUE) != 0) {
                    rootfsInstaller$Companion$runSelfTest$1.label -= Integer.MIN_VALUE;
                } else {
                    rootfsInstaller$Companion$runSelfTest$1 = new RootfsInstaller$Companion$runSelfTest$1(this, continuation);
                }
            } else {
                rootfsInstaller$Companion$runSelfTest$1 = new RootfsInstaller$Companion$runSelfTest$1(this, continuation);
            }
            Object $result = rootfsInstaller$Companion$runSelfTest$1.result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (rootfsInstaller$Companion$runSelfTest$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    AndroidSandbox.Companion companion = AndroidSandbox.INSTANCE;
                    List listListOf = CollectionsKt.listOf((Object[]) new String[]{dirs.lib("libmikarun.so").getPath(), "--self-test"});
                    Map mapEmptyMap = MapsKt.emptyMap();
                    rootfsInstaller$Companion$runSelfTest$1.label = 1;
                    objLaunch$app_githubDebug$default = AndroidSandbox.Companion.launch$app_githubDebug$default(companion, listListOf, mapEmptyMap, 15000L, null, rootfsInstaller$Companion$runSelfTest$1, 8, null);
                    if (objLaunch$app_githubDebug$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    objLaunch$app_githubDebug$default = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ProcOutcome o = (ProcOutcome) objLaunch$app_githubDebug$default;
            return TuplesKt.to(Boxing.boxInt(o.getExitCode()), new String(o.getOutput(), Charsets.UTF_8));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map<String, String> procStandInContents() {
            int cpus = RangesKt.coerceAtLeast(Runtime.getRuntime().availableProcessors(), 1);
            long bootSec = System.currentTimeMillis() / ((long) 1000);
            Pair[] pairArr = new Pair[5];
            StringBuilder $this$procStandInContents_u24lambda_u246 = new StringBuilder();
            $this$procStandInContents_u24lambda_u246.append("cpu  0 0 0 0 0 0 0 0 0 0\n");
            for (int i = 0; i < cpus; i++) {
                $this$procStandInContents_u24lambda_u246.append("cpu" + i + " 0 0 0 0 0 0 0 0 0 0\n");
            }
            $this$procStandInContents_u24lambda_u246.append("intr 0\nctxt 0\nbtime " + bootSec + "\nprocesses 1\nprocs_running 1\nprocs_blocked 0\nsoftirq 0 0 0 0 0 0 0 0 0 0 0\n");
            Unit unit = Unit.INSTANCE;
            pairArr[0] = TuplesKt.to("stat", $this$procStandInContents_u24lambda_u246.toString());
            pairArr[1] = TuplesKt.to("loadavg", "0.00 0.00 0.00 1/1 1\n");
            pairArr[2] = TuplesKt.to("uptime", "1.00 1.00\n");
            String property = System.getProperty(SystemProperties.OS_VERSION);
            if (property == null) {
                property = "0";
            }
            pairArr[3] = TuplesKt.to("version", "Linux version " + property + " (mika@sandbox) #1 SMP PREEMPT\n");
            pairArr[4] = TuplesKt.to("vmstat", "nr_free_pages 0\nnr_inactive_anon 0\nnr_active_anon 0\nnr_inactive_file 0\nnr_active_file 0\npgpgin 0\npgpgout 0\npswpin 0\npswpout 0\n");
            return MapsKt.linkedMapOf(pairArr);
        }
    }
}
