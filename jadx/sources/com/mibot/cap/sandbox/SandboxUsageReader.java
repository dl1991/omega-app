package com.mibot.cap.sandbox;

import com.mibot.chat.ConversationSummary;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SandboxUsage.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nH\u0086@¢\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u0017H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/sandbox/SandboxUsageReader;", "", "dirs", "Lcom/mibot/cap/sandbox/SandboxDirs;", "conversations", "Lkotlin/Function0;", "", "Lcom/mibot/chat/ConversationSummary;", "active", "", "", "<init>", "(Lcom/mibot/cap/sandbox/SandboxDirs;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "read", "Lcom/mibot/cap/sandbox/SandboxUsage;", "clear", "", "dirName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "busyDirs", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SandboxUsageReader {
    public static final int $stable = 8;
    private final Function0<Collection<String>> active;
    private final Function0<List<ConversationSummary>> conversations;
    private final SandboxDirs dirs;

    /* JADX WARN: Multi-variable type inference failed */
    public SandboxUsageReader(SandboxDirs dirs, Function0<? extends List<ConversationSummary>> conversations, Function0<? extends Collection<String>> active) {
        Intrinsics.checkNotNullParameter(dirs, "dirs");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(active, "active");
        this.dirs = dirs;
        this.conversations = conversations;
        this.active = active;
    }

    public final SandboxUsage read() throws IOException {
        Iterable $this$associateBy$iv = this.conversations.invoke();
        int capacity$iv = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateBy$iv, 10)), 16);
        Map destination$iv$iv = new LinkedHashMap(capacity$iv);
        for (Object element$iv$iv : $this$associateBy$iv) {
            ConversationSummary it = (ConversationSummary) element$iv$iv;
            destination$iv$iv.put(this.dirs.workspace(it.getId()).getName(), element$iv$iv);
        }
        Map byDir = destination$iv$iv;
        Iterable $this$map$iv = this.active.invoke();
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            destination$iv$iv2.add(this.dirs.workspace(it2).getName());
        }
        Set busy = CollectionsKt.toSet((List) destination$iv$iv2);
        File[] fileArrListFiles = this.dirs.getWork().listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        Collection destination$iv$iv3 = new ArrayList();
        for (File file : fileArrListFiles) {
            if (!Files.isSymbolicLink(file.toPath()) && file.isDirectory()) {
                destination$iv$iv3.add(file);
            }
        }
        Iterable $this$map$iv2 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            File dir = (File) item$iv$iv2;
            ConversationSummary c = (ConversationSummary) byDir.get(dir.getName());
            String name = dir.getName();
            Map byDir2 = byDir;
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String title = null;
            String id = c != null ? c.getId() : null;
            if (c != null) {
                title = c.getTitle();
            }
            String str = title;
            AndroidSandbox.Companion companion = AndroidSandbox.INSTANCE;
            Iterable $this$map$iv3 = $this$map$iv2;
            Path path = dir.toPath();
            Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
            destination$iv$iv4.add(new WorkspaceUsage(name, id, str, companion.treeBytes$app_githubDebug(path), busy.contains(dir.getName())));
            byDir = byDir2;
            $this$map$iv2 = $this$map$iv3;
        }
        Iterable $this$sortedByDescending$iv = (List) destination$iv$iv4;
        List workspaces = CollectionsKt.sortedWith($this$sortedByDescending$iv, new Comparator() { // from class: com.mibot.cap.sandbox.SandboxUsageReader$read$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                WorkspaceUsage it3 = (WorkspaceUsage) t2;
                WorkspaceUsage it4 = (WorkspaceUsage) t;
                return ComparisonsKt.compareValues(Long.valueOf(it3.getBytes()), Long.valueOf(it4.getBytes()));
            }
        });
        AndroidSandbox.Companion companion2 = AndroidSandbox.INSTANCE;
        Path path2 = this.dirs.getRootfs().toPath();
        Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
        long jTreeBytes$app_githubDebug = companion2.treeBytes$app_githubDebug(path2);
        AndroidSandbox.Companion companion3 = AndroidSandbox.INSTANCE;
        Path path3 = this.dirs.getSkills().toPath();
        Intrinsics.checkNotNullExpressionValue(path3, "toPath(...)");
        return new SandboxUsage(jTreeBytes$app_githubDebug, companion3.treeBytes$app_githubDebug(path3), workspaces);
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.SandboxUsageReader$clear$2, reason: invalid class name */
    /* JADX INFO: compiled from: SandboxUsage.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.SandboxUsageReader$clear$2", f = "SandboxUsage.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $dirName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.$dirName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SandboxUsageReader.this.new AnonymousClass2(this.$dirName, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (SandboxUsageReader.this.busyDirs().contains(this.$dirName)) {
                        return Boxing.boxBoolean(false);
                    }
                    this.label = 1;
                    if (SandboxUsageReader.this.dirs.deleteWorkDir(this.$dirName, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Boxing.boxBoolean(true);
        }
    }

    public final Object clear(String dirName, Continuation<? super Boolean> continuation) {
        return this.dirs.exclusiveWrite(new AnonymousClass2(dirName, null), continuation);
    }

    /* JADX INFO: renamed from: com.mibot.cap.sandbox.SandboxUsageReader$clearAll$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SandboxUsage.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.cap.sandbox.SandboxUsageReader$clearAll$2", f = "SandboxUsage.kt", i = {0}, l = {56}, m = "invokeSuspend", n = {"busy"}, s = {"I$0"})
    static final class C09542 extends SuspendLambda implements Function1<Continuation<? super Integer>, Object> {
        int I$0;
        Object L$0;
        int label;

        C09542(Continuation<? super C09542> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return SandboxUsageReader.this.new C09542(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Integer> continuation) {
            return ((C09542) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x006b  */
        /* JADX WARN: Code duplicated, block: B:22:0x007d A[LOOP:0: B:18:0x0065->B:22:0x007d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:26:0x00a0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:27:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:46:0x0087 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a1 -> B:41:0x00a5). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b4 -> B:35:0x00be). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mibot.cap.sandbox.SandboxUsageReader.C09542.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final Object clearAll(Continuation<? super Integer> continuation) {
        return this.dirs.exclusiveWrite(new C09542(null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Set<String> busyDirs() {
        Iterable $this$map$iv = this.active.invoke();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(this.dirs.workspace(it).getName());
        }
        return CollectionsKt.toSet((List) destination$iv$iv);
    }
}
