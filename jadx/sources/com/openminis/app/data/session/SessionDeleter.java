package com.openminis.app.data.session;

import android.content.Context;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.data.repository.ChatRepository;
import com.openminis.app.ui.chat.ChatViewModelStore;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SessionDeleter.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000eJ&\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/data/session/SessionDeleter;", "", "<init>", "()V", "TAG", "", "deleteTree", "Lcom/openminis/app/data/session/SessionDeleter$Report;", "context", "Landroid/content/Context;", "repo", "Lcom/openminis/app/data/repository/ChatRepository;", "rootId", HelperHandoff.KEY_REASON, "(Landroid/content/Context;Lcom/openminis/app/data/repository/ChatRepository;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearTreeFiles", "", "(Landroid/content/Context;Lcom/openminis/app/data/repository/ChatRepository;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Report", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SessionDeleter {
    public static final int $stable = 0;
    public static final SessionDeleter INSTANCE = new SessionDeleter();
    private static final String TAG = "SessionDeleter";

    private SessionDeleter() {
    }

    /* JADX INFO: compiled from: SessionDeleter.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/data/session/SessionDeleter$Report;", "", "deletedIds", "", "", "bytesFreed", "", "jobsCancelled", "", "<init>", "(Ljava/util/List;JI)V", "getDeletedIds", "()Ljava/util/List;", "getBytesFreed", "()J", "getJobsCancelled", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Report {
        public static final int $stable = 8;
        private final long bytesFreed;
        private final List<String> deletedIds;
        private final int jobsCancelled;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Report copy$default(Report report, List list, long j, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = report.deletedIds;
            }
            if ((i2 & 2) != 0) {
                j = report.bytesFreed;
            }
            if ((i2 & 4) != 0) {
                i = report.jobsCancelled;
            }
            return report.copy(list, j, i);
        }

        public final List<String> component1() {
            return this.deletedIds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getBytesFreed() {
            return this.bytesFreed;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getJobsCancelled() {
            return this.jobsCancelled;
        }

        public final Report copy(List<String> deletedIds, long bytesFreed, int jobsCancelled) {
            Intrinsics.checkNotNullParameter(deletedIds, "deletedIds");
            return new Report(deletedIds, bytesFreed, jobsCancelled);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Report)) {
                return false;
            }
            Report report = (Report) other;
            return Intrinsics.areEqual(this.deletedIds, report.deletedIds) && this.bytesFreed == report.bytesFreed && this.jobsCancelled == report.jobsCancelled;
        }

        public int hashCode() {
            return (((this.deletedIds.hashCode() * 31) + Long.hashCode(this.bytesFreed)) * 31) + Integer.hashCode(this.jobsCancelled);
        }

        public String toString() {
            return "Report(deletedIds=" + this.deletedIds + ", bytesFreed=" + this.bytesFreed + ", jobsCancelled=" + this.jobsCancelled + ")";
        }

        public Report(List<String> deletedIds, long bytesFreed, int jobsCancelled) {
            Intrinsics.checkNotNullParameter(deletedIds, "deletedIds");
            this.deletedIds = deletedIds;
            this.bytesFreed = bytesFreed;
            this.jobsCancelled = jobsCancelled;
        }

        public final long getBytesFreed() {
            return this.bytesFreed;
        }

        public final List<String> getDeletedIds() {
            return this.deletedIds;
        }

        public final int getJobsCancelled() {
            return this.jobsCancelled;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.session.SessionDeleter$deleteTree$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SessionDeleter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/session/SessionDeleter$Report;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.session.SessionDeleter$deleteTree$2", f = "SessionDeleter.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {49, 81, 84, 88}, m = "invokeSuspend", n = {"$this$withContext", Routes.STORAGE, "$this$withContext", Routes.STORAGE, "ids", "jobs", "id", "freed", "$this$withContext", Routes.STORAGE, "ids", "jobs", "id", "freed", "$this$withContext", Routes.STORAGE, "ids", "jobs", "id", "freed"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$5", "J$0", "L$0", "L$1", "L$2", "L$3", "L$5", "J$0"})
    static final class C15432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Report>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $reason;
        final /* synthetic */ ChatRepository $repo;
        final /* synthetic */ String $rootId;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C15432(Context context, String str, String str2, ChatRepository chatRepository, Continuation<? super C15432> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$rootId = str;
            this.$reason = str2;
            this.$repo = chatRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15432 c15432 = new C15432(this.$context, this.$rootId, this.$reason, this.$repo, continuation);
            c15432.L$0 = obj;
            return c15432;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Report> continuation) {
            return ((C15432) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x00f9  */
        /* JADX WARN: Code duplicated, block: B:23:0x010a  */
        /* JADX WARN: Code duplicated, block: B:25:0x0114  */
        /* JADX WARN: Code duplicated, block: B:26:0x0146  */
        /* JADX WARN: Code duplicated, block: B:28:0x014a  */
        /* JADX WARN: Code duplicated, block: B:32:0x015d A[LOOP:0: B:30:0x0157->B:32:0x015d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:41:0x0200 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x0201  */
        /* JADX WARN: Code duplicated, block: B:52:0x024a A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:53:0x024b  */
        /* JADX WARN: Code duplicated, block: B:56:0x026f A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:58:0x0286  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x026d -> B:57:0x0270). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 760
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.openminis.app.data.session.SessionDeleter.C15432.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: com.openminis.app.data.session.SessionDeleter$deleteTree$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: SessionDeleter.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.openminis.app.data.session.SessionDeleter$deleteTree$2$4", f = "SessionDeleter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $id;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass4(String str, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$id = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$id, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        ChatViewModelStore.INSTANCE.release(this.$id);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
    }

    public final Object deleteTree(Context context, ChatRepository repo, String rootId, String reason, Continuation<? super Report> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C15432(context, rootId, reason, repo, null), continuation);
    }

    /* JADX INFO: renamed from: com.openminis.app.data.session.SessionDeleter$clearTreeFiles$2, reason: invalid class name */
    /* JADX INFO: compiled from: SessionDeleter.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.session.SessionDeleter$clearTreeFiles$2", f = "SessionDeleter.kt", i = {0}, l = {111}, m = "invokeSuspend", n = {Routes.STORAGE}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ChatRepository $repo;
        final /* synthetic */ String $rootId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, ChatRepository chatRepository, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$rootId = str;
            this.$repo = chatRepository;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$rootId, this.$repo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Long> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            SessionStorage storage;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    File filesDir = this.$context.getApplicationContext().getFilesDir();
                    Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
                    storage = new SessionStorage(filesDir);
                    this.L$0 = storage;
                    this.label = 1;
                    Object objSubtreeDeepestFirst = SessionTree.INSTANCE.subtreeDeepestFirst(this.$rootId, new SessionDeleter$clearTreeFiles$2$ids$1(this.$repo, null), this);
                    if (objSubtreeDeepestFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objSubtreeDeepestFirst;
                    break;
                    break;
                case 1:
                    SessionStorage storage2 = (SessionStorage) this.L$0;
                    ResultKt.throwOnFailure($result);
                    storage = storage2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List<String> ids = (List) $result;
            long jDeleteFiles = 0;
            for (String it : ids) {
                jDeleteFiles += storage.deleteFiles(it);
            }
            return Boxing.boxLong(jDeleteFiles);
        }
    }

    public final Object clearTreeFiles(Context context, ChatRepository repo, String rootId, Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, rootId, repo, null), continuation);
    }
}
