package com.omegabot.core;

import android.content.Context;
import android.util.Log;
import com.openminis.app.backup.BackupRunController;
import com.openminis.app.mibot.plugins.DshHostManager;
import com.openminis.app.mibot.plugins.DshToolRegistry;
import com.openminis.app.mibot.plugins.HostResult;
import com.openminis.app.mibot.plugins.InstalledPlugin;
import com.openminis.app.mibot.plugins.PluginStore;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: OmegaPlugins.kt */
/* JADX INFO: loaded from: /tmp/omega108dex/classes23.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\u0016J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00192\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/omegabot/core/OmegaPlugins;", "", "<init>", "()V", "TAG", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "lock", "Lkotlinx/coroutines/sync/Mutex;", "started", "", "shouldRestore", "p", "Lcom/openminis/app/mibot/plugins/InstalledPlugin;", "restoreOnStart", "", "ctx", "Landroid/content/Context;", "restore", "", "force", "(Landroid/content/Context;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "promptSection", "importSkills", "", "dir", "Ljava/io/File;", "app_githubDebug"}, k = OmegaControl.AUTONOMY_SEMI, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
public final class OmegaPlugins {
    private static final String TAG = "OmegaPlugins";
    private static volatile boolean started;
    public static final OmegaPlugins INSTANCE = new OmegaPlugins();
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static final Mutex lock = MutexKt.Mutex$default(false, 1, (Object) null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPlugins$restore$1, reason: invalid class name */
    /* JADX INFO: compiled from: OmegaPlugins.kt */
    @Metadata(k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPlugins", f = "OmegaPlugins.kt", i = {0, 0, 0, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI, OmegaControl.AUTONOMY_SEMI}, l = {100, 56}, m = "restore", n = {"ctx", "$this$withLock_u24default$iv", "force", "ctx", "$this$withLock_u24default$iv", "n"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "I$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OmegaPlugins.this.restore(null, false, (Continuation) this);
        }
    }

    private OmegaPlugins() {
    }

    public final boolean shouldRestore(InstalledPlugin p) {
        Intrinsics.checkNotNullParameter(p, "p");
        HostResult host = p.getHost();
        if (!Intrinsics.areEqual(host != null ? host.getState() : null, "RUNNING")) {
            HostResult host2 = p.getHost();
            if (!Intrinsics.areEqual(host2 != null ? host2.getState() : null, "PARTIAL")) {
                return false;
            }
        }
        return true;
    }

    public final void restoreOnStart(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        if (started) {
            return;
        }
        started = true;
        Context app = ctx.getApplicationContext();
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new C00231(app, null), 3, (Object) null);
    }

    /* JADX INFO: renamed from: com.omegabot.core.OmegaPlugins$restoreOnStart$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OmegaPlugins.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {OmegaControl.AUTONOMY_FULL, OmegaControl.AUTONOMY_SEMI, 0}, xi = 48)
    @DebugMetadata(c = "com.omegabot.core.OmegaPlugins$restoreOnStart$1", f = "OmegaPlugins.kt", i = {0}, l = {42, 43}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C00231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $app;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00231(Context context, Continuation<? super C00231> continuation) {
            super(2, continuation);
            this.$app = context;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Continuation<Unit> c00231 = new C00231(this.$app, continuation);
            c00231.L$0 = obj;
            return c00231;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0051 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x0052  */
        /* JADX WARN: Code duplicated, block: B:27:0x007a  */
        public final Object invokeSuspend(Object $result) {
            Throwable it;
            Object objRestore;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                        this.L$0 = $this$launch;
                        this.label = 1;
                        if (DelayKt.delay(12000L, (Continuation) this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        Context context = this.$app;
                        Result.Companion companion = Result.Companion;
                        OmegaPlugins omegaPlugins = OmegaPlugins.INSTANCE;
                        Intrinsics.checkNotNull(context);
                        this.L$0 = null;
                        this.label = 2;
                        objRestore = omegaPlugins.restore(context, false, this);
                        if (objRestore == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objRestore;
                        try {
                            $result = Result.constructor-impl(Boxing.boxInt(((Number) $result).intValue()));
                            break;
                        } catch (Throwable th) {
                            th = th;
                            $result = $result;
                            Result.Companion companion2 = Result.Companion;
                            $result = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        it = Result.exceptionOrNull-impl($result);
                        if (it != null) {
                            Log.w(OmegaPlugins.TAG, "restore: " + it.getMessage());
                        }
                        return Unit.INSTANCE;
                    case OmegaControl.AUTONOMY_SEMI /* 1 */:
                        ResultKt.throwOnFailure($result);
                        Context context2 = this.$app;
                        Result.Companion companion3 = Result.Companion;
                        OmegaPlugins omegaPlugins2 = OmegaPlugins.INSTANCE;
                        Intrinsics.checkNotNull(context2);
                        this.L$0 = null;
                        this.label = 2;
                        objRestore = omegaPlugins2.restore(context2, false, this);
                        if (objRestore == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = objRestore;
                        $result = Result.constructor-impl(Boxing.boxInt(((Number) $result).intValue()));
                        it = Result.exceptionOrNull-impl($result);
                        if (it != null) {
                            Log.w(OmegaPlugins.TAG, "restore: " + it.getMessage());
                        }
                        return Unit.INSTANCE;
                    case OmegaControl.AUTONOMY_FULL /* 2 */:
                        ResultKt.throwOnFailure($result);
                        $result = Result.constructor-impl(Boxing.boxInt(((Number) $result).intValue()));
                        it = Result.exceptionOrNull-impl($result);
                        if (it != null) {
                            Log.w(OmegaPlugins.TAG, "restore: " + it.getMessage());
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0133 A[Catch: all -> 0x01ec, TRY_LEAVE, TryCatch #4 {all -> 0x01ec, blocks: (B:76:0x01be, B:79:0x01c5, B:81:0x01c9, B:83:0x01cf, B:86:0x01d9, B:88:0x01df, B:51:0x012d, B:53:0x0133, B:60:0x0166, B:63:0x0171, B:65:0x0179, B:75:0x01b4, B:59:0x015c, B:95:0x01f4, B:90:0x01e7, B:56:0x0149), top: B:108:0x01be, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0170  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c9 A[Catch: all -> 0x01ec, TryCatch #4 {all -> 0x01ec, blocks: (B:76:0x01be, B:79:0x01c5, B:81:0x01c9, B:83:0x01cf, B:86:0x01d9, B:88:0x01df, B:51:0x012d, B:53:0x0133, B:60:0x0166, B:63:0x0171, B:65:0x0179, B:75:0x01b4, B:59:0x015c, B:95:0x01f4, B:90:0x01e7, B:56:0x0149), top: B:108:0x01be, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d9 A[Catch: all -> 0x01ec, TryCatch #4 {all -> 0x01ec, blocks: (B:76:0x01be, B:79:0x01c5, B:81:0x01c9, B:83:0x01cf, B:86:0x01d9, B:88:0x01df, B:51:0x012d, B:53:0x0133, B:60:0x0166, B:63:0x0171, B:65:0x0179, B:75:0x01b4, B:59:0x015c, B:95:0x01f4, B:90:0x01e7, B:56:0x0149), top: B:108:0x01be, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01de  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e7 A[Catch: all -> 0x01ec, TryCatch #4 {all -> 0x01ec, blocks: (B:76:0x01be, B:79:0x01c5, B:81:0x01c9, B:83:0x01cf, B:86:0x01d9, B:88:0x01df, B:51:0x012d, B:53:0x0133, B:60:0x0166, B:63:0x0171, B:65:0x0179, B:75:0x01b4, B:59:0x015c, B:95:0x01f4, B:90:0x01e7, B:56:0x0149), top: B:108:0x01be, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01f1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:69:0x01a1 -> B:112:0x01a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01b4 -> B:108:0x01be). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:115:0x0179
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object restore(android.content.Context r21, boolean r22, kotlin.coroutines.Continuation<? super java.lang.Integer> r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.omegabot.core.OmegaPlugins.restore(android.content.Context, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final String promptSection(Context ctx) {
        Object obj;
        Object obj2;
        String state;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        try {
            Result.Companion companion = Result.Companion;
            OmegaPlugins omegaPlugins = this;
            obj = Result.constructor-impl(CollectionsKt.toList(((Map) PluginStore.INSTANCE.flow(ctx).getValue()).values()));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.isFailure-impl(obj)) {
            obj = listEmptyList;
        }
        List all = (List) obj;
        if (all.isEmpty()) {
            return "";
        }
        Iterable $this$map$iv = CollectionsKt.take(all, 20);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            InstalledPlugin p = (InstalledPlugin) item$iv$iv;
            boolean running = DshHostManager.INSTANCE.isRunning(p.getFullName());
            OmegaPlugins omegaPlugins2 = INSTANCE;
            try {
                Result.Companion companion3 = Result.Companion;
                obj2 = Result.constructor-impl(Integer.valueOf(DshToolRegistry.INSTANCE.toolsOf(p.getFullName()).size()));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.Companion;
                obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
            }
            if (Result.isFailure-impl(obj2)) {
                obj2 = 0;
            }
            int tools = ((Number) obj2).intValue();
            if (running) {
                HostResult host = p.getHost();
                state = "running" + (Intrinsics.areEqual(host != null ? host.getState() : null, "PARTIAL") ? " (partial: desktop UI panels not shown)" : "");
            } else {
                HostResult host2 = p.getHost();
                if (Intrinsics.areEqual(host2 != null ? host2.getState() : null, "SKILLS")) {
                    state = "imported as skills";
                } else {
                    HostResult host3 = p.getHost();
                    if (Intrinsics.areEqual(host3 != null ? host3.getState() : null, "PENDING")) {
                        HostResult host4 = p.getHost();
                        Object missing = host4 != null ? host4.getMissing() : null;
                        if (missing == null) {
                            missing = CollectionsKt.emptyList();
                        }
                        state = "waiting for host services: " + CollectionsKt.joinToString$default(CollectionsKt.take((Iterable) missing, 4), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null);
                    } else {
                        state = BackupRunController.STOPPED_MARKER;
                    }
                }
            }
            destination$iv$iv.add("- " + p.getFullName() + ": " + state + (tools > 0 ? ", " + tools + " tools" : ""));
            all = all;
        }
        List lines = (List) destination$iv$iv;
        return "\nInstalled plugins (DSH): their tools appear as `plugin__<slug>__<tool>` while running; `plugin__<slug>__command` with action=list lists commands. A stopped plugin is started automatically when you call one of its tools.\n" + CollectionsKt.joinToString$default(lines, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public final List<String> importSkills(Context ctx, InstalledPlugin p, File dir) {
        Object obj;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(dir, "dir");
        ArrayList found = new ArrayList();
        importSkills$walk(found, dir, 0);
        Iterable $this$mapNotNull$iv = CollectionsKt.take(found, 12);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            File it = (File) element$iv$iv$iv;
            OmegaPlugins omegaPlugins = INSTANCE;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.constructor-impl(DshHostManager.INSTANCE.importSkill(ctx, p, it));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
            }
            if (Result.isFailure-impl(obj)) {
                obj = null;
            }
            String str = (String) obj;
            if (str != null) {
                destination$iv$iv.add(str);
            }
        }
        return (List) destination$iv$iv;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x008a  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d A[SYNTHETIC] */
    private static final void importSkills$walk(ArrayList<File> arrayList, File d, int depth) {
        boolean z;
        File[] kids;
        File[] fileArr;
        boolean z2;
        boolean z3;
        File[] kids2 = d.listFiles();
        if (kids2 == null) {
            return;
        }
        int length = kids2.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            File file = kids2[i];
            if (file.isFile() && Intrinsics.areEqual(file.getName(), "SKILL.md")) {
                z = true;
                break;
            }
            i++;
        }
        if (z) {
            arrayList.add(d);
            return;
        }
        if (depth >= 3) {
            return;
        }
        File[] fileArr2 = kids2;
        Collection destination$iv$iv = new ArrayList();
        int length2 = fileArr2.length;
        int i2 = 0;
        while (i2 < length2) {
            File file2 = fileArr2[i2];
            if (file2.isDirectory()) {
                String name = file2.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                kids = kids2;
                fileArr = fileArr2;
                z2 = false;
                if (!StringsKt.startsWith$default(name, ".", false, 2, (Object) null) && !Intrinsics.areEqual(file2.getName(), "node_modules")) {
                    z3 = true;
                }
                if (z3) {
                    destination$iv$iv.add(file2);
                }
                i2++;
                kids2 = kids;
                fileArr2 = fileArr;
            } else {
                kids = kids2;
                fileArr = fileArr2;
                z2 = false;
            }
            z3 = z2;
            if (z3) {
                destination$iv$iv.add(file2);
            }
            i2++;
            kids2 = kids;
            fileArr2 = fileArr;
        }
        Iterable $this$forEach$iv = (List) destination$iv$iv;
        for (Object element$iv : $this$forEach$iv) {
            File it = (File) element$iv;
            Intrinsics.checkNotNull(it);
            importSkills$walk(arrayList, it, depth + 1);
        }
    }
}
