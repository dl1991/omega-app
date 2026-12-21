package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.observation.ObservationKt;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: RemoteTaskService.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u00016B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ6\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u0019J\u000e\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0015J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00192\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u001c\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0015J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001b\u001a\u00020\u0015J \u0010$\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010&\u001a\u00020\u001eH\u0086@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0015J\u0016\u0010*\u001a\u00020+2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u0015J\u000e\u0010,\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u0015J \u0010.\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u001eH\u0002J\u0010\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u0015H\u0002J\u0010\u00105\u001a\u0002032\u0006\u00104\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u00067"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskService;", "", "tasks", "Lcom/mibot/core/remote/RemoteTasks;", "pollMs", "", "records", "Lcom/mibot/core/remote/RunExportSource;", "<init>", "(Lcom/mibot/core/remote/RemoteTasks;JLcom/mibot/core/remote/RunExportSource;)V", "fileAccess", "Lcom/mibot/core/remote/RemoteTaskFiles;", "getFileAccess", "()Lcom/mibot/core/remote/RemoteTaskFiles;", "exportEnabled", "", "getExportEnabled", "()Z", RootControl.KEY_START, "Lcom/mibot/core/remote/RemoteTask;", "goal", "", "conversation", "requestId", "attachments", "", "get", "id", "list", "limit", "", "page", "Lcom/mibot/core/remote/RemoteTaskPage;", "before", "export", "Lcom/mibot/core/remote/RunRecordExport$Payload;", "wait", "Lcom/mibot/core/remote/RemoteWait;", "timeoutS", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "answer", "text", "steer", "Lcom/mibot/core/remote/RemoteSteerReceipt;", "cancel", "Lcom/mibot/core/remote/RemoteCancellation;", "required", "value", HintConstants.AUTOFILL_HINT_NAME, "max", "invalid", "", "message", "conflict", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteTaskService {
    private static final String CONVERSATION_PREFIX = "mcp-";
    public static final int DEFAULT_LIST = 10;
    public static final int DEFAULT_WAIT_S = 30;
    public static final int MAX_ANSWER = 2000;
    public static final int MAX_GOAL = 4000;
    public static final int MAX_LIST = 50;
    public static final int MAX_STEER = 4000;
    public static final int MAX_WAIT_S = 50;
    private final long pollMs;
    private final RunExportSource records;
    private final RemoteTasks tasks;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Regex ID = new Regex("[A-Za-z0-9_-]+");

    /* JADX INFO: renamed from: com.mibot.core.remote.RemoteTaskService$wait$1, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mibot.core.remote.RemoteTaskService", f = "RemoteTaskService.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {81}, m = "wait", n = {"this", "first", MainScreenWatch.KEY_FROM, MainScreenWatch.KEY_NOW, "timeoutS", "waited", "interval"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "J$0", "J$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        long J$0;
        long J$1;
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
            return RemoteTaskService.this.wait(null, 0, this);
        }
    }

    public RemoteTaskService(RemoteTasks tasks, long pollMs, RunExportSource records) {
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        this.tasks = tasks;
        this.pollMs = pollMs;
        this.records = records;
        if (this.pollMs > 0) {
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public /* synthetic */ RemoteTaskService(RemoteTasks remoteTasks, long j, RunExportSource runExportSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(remoteTasks, (i & 2) != 0 ? 250L : j, (i & 4) != 0 ? null : runExportSource);
    }

    public final RemoteTaskFiles getFileAccess() {
        return this.tasks.getFileAccess();
    }

    public final boolean getExportEnabled() {
        return this.records != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteTask start$default(RemoteTaskService remoteTaskService, String str, String str2, String str3, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            list = CollectionsKt.emptyList();
        }
        return remoteTaskService.start(str, str2, str3, list);
    }

    public final RemoteTask start(String goal, String conversation, String requestId, List<String> attachments) throws RemoteTaskError.BadConversation, RemoteTaskError.General {
        Object element$iv;
        String it;
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        String clean = (attachments.isEmpty() || !StringsKt.isBlank(goal)) ? required(goal, "goal", 4000) : "";
        if (!attachments.isEmpty() && getFileAccess() == null) {
            invalid("This phone does not support task attachments");
            throw new KotlinNothingValueException();
        }
        boolean z = true;
        String thread = null;
        if (conversation != null && (it = StringsKt.trim((CharSequence) conversation).toString()) != null) {
            if (it.length() > 0) {
                thread = it;
            }
        }
        if (thread != null && !INSTANCE.isConversation(thread)) {
            throw new RemoteTaskError.BadConversation();
        }
        if (requestId != null && !INSTANCE.isUuid(requestId)) {
            invalid("request_id must be a canonical lowercase UUID");
            throw new KotlinNothingValueException();
        }
        List<String> $this$any$iv = attachments;
        if (!($this$any$iv instanceof Collection) || !$this$any$iv.isEmpty()) {
            Iterator it2 = $this$any$iv.iterator();
            do {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                }
                element$iv = it2.next();
            } while (ID.matches((String) element$iv));
        } else {
            z = false;
        }
        if (z) {
            invalid("Invalid attachment ID");
            throw new KotlinNothingValueException();
        }
        StartOutcome r = this.tasks.start(clean, thread, requestId, attachments);
        if (r instanceof StartOutcome.Started) {
            return ((StartOutcome.Started) r).getTask();
        }
        if (r instanceof StartOutcome.Refused) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.UNAVAILABLE, ((StartOutcome.Refused) r).getMessage());
        }
        throw new NoWhenBranchMatchedException();
    }

    public final RemoteTask get(String id) throws RemoteTaskError.General, RemoteTaskError.NoSuchTask {
        Intrinsics.checkNotNullParameter(id, "id");
        String clean = StringsKt.trim((CharSequence) id).toString();
        if (clean.length() == 0) {
            invalid("task_id is required and must be a string");
            throw new KotlinNothingValueException();
        }
        RemoteTask remoteTask = this.tasks.get(clean);
        if (remoteTask != null) {
            return remoteTask;
        }
        throw new RemoteTaskError.NoSuchTask(clean);
    }

    public static /* synthetic */ List list$default(RemoteTaskService remoteTaskService, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        return remoteTaskService.list(i);
    }

    public final List<RemoteTask> list(int limit) throws RemoteTaskError.General {
        boolean z = false;
        if (1 <= limit && limit < 51) {
            z = true;
        }
        if (!z) {
            invalid("limit must be between 1 and 50");
            throw new KotlinNothingValueException();
        }
        return this.tasks.list(limit);
    }

    public static /* synthetic */ RemoteTaskPage page$default(RemoteTaskService remoteTaskService, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 10;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return remoteTaskService.page(i, str);
    }

    public final RemoteTaskPage page(int limit, String before) {
        if (!(1 <= limit && limit < 51)) {
            invalid("limit must be between 1 and 50");
            throw new KotlinNothingValueException();
        }
        if (before != null) {
            if ((before.length() == 0) || before.length() > 256) {
                invalid("Invalid pagination cursor");
                throw new KotlinNothingValueException();
            }
        }
        return this.tasks.page(limit, before);
    }

    public final RunRecordExport.Payload export(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RunExportSource source = this.records;
        if (source == null) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.UNAVAILABLE, "Run export is unavailable");
        }
        RunExportLookup result = source.load(StringsKt.trim((CharSequence) id).toString());
        if (Intrinsics.areEqual(result, RunExportLookup.Missing.INSTANCE)) {
            throw new RemoteTaskError.NoSuchRecord(id);
        }
        if (result instanceof RunExportLookup.Gone) {
            throw new RemoteTaskError.General(RemoteTaskError.Code.GONE, "Run record " + ((RunExportLookup.Gone) result).getRunId() + " for task " + ((RunExportLookup.Gone) result).getTaskId() + " is no longer available");
        }
        if (result instanceof RunExportLookup.Found) {
            return RunRecordExport.INSTANCE.of(((RunExportLookup.Found) result).getRecord());
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ Object wait$default(RemoteTaskService remoteTaskService, String str, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 30;
        }
        return remoteTaskService.wait(str, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00d0 -> B:31:0x00d2). Please report as a decompilation issue!!! */
    public final Object wait(String id, int timeoutS, Continuation<? super RemoteWait> continuation) throws RemoteTaskError.General, RemoteTaskError.NoSuchTask {
        AnonymousClass1 anonymousClass1;
        RemoteTaskService remoteTaskService;
        int timeoutS2;
        RemoteTask first;
        String from;
        RemoteTask now;
        long waited;
        boolean z;
        boolean z2;
        long interval;
        RemoteTask remoteTask;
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
        boolean z3 = true;
        switch (anonymousClass1.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                RemoteTask first2 = get(id);
                if (!(1 <= timeoutS && timeoutS < 51)) {
                    invalid("timeout_s must be between 1 and 50");
                    throw new KotlinNothingValueException();
                }
                String from2 = RemoteStatus.INSTANCE.of(first2.getState());
                remoteTaskService = this;
                timeoutS2 = timeoutS;
                first = first2;
                from = from2;
                now = first2;
                waited = 0;
                if (RemoteStatus.INSTANCE.finished(RemoteStatus.INSTANCE.of(now.getState())) && Intrinsics.areEqual(RemoteStatus.INSTANCE.of(now.getState()), from) && waited < ((long) timeoutS2) * 1000) {
                    Object $result2 = $result;
                    interval = Math.min(remoteTaskService.pollMs, (((long) timeoutS2) * 1000) - waited);
                    anonymousClass1.L$0 = remoteTaskService;
                    anonymousClass1.L$1 = first;
                    anonymousClass1.L$2 = from;
                    anonymousClass1.L$3 = now;
                    anonymousClass1.I$0 = timeoutS2;
                    anonymousClass1.J$0 = waited;
                    anonymousClass1.J$1 = interval;
                    z = true;
                    anonymousClass1.label = 1;
                    if (DelayKt.delay(interval, anonymousClass1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = $result2;
                    waited += interval;
                    remoteTask = remoteTaskService.tasks.get(first.getId());
                    if (remoteTask != null) {
                        now = remoteTask;
                        z3 = z;
                        if (RemoteStatus.INSTANCE.finished(RemoteStatus.INSTANCE.of(now.getState()))) {
                        }
                        z = z3;
                    }
                } else {
                    z = z3;
                }
                if (Intrinsics.areEqual(RemoteStatus.INSTANCE.of(now.getState()), from)) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                return new RemoteWait(now, z2);
            case 1:
                interval = anonymousClass1.J$1;
                waited = anonymousClass1.J$0;
                timeoutS2 = anonymousClass1.I$0;
                now = (RemoteTask) anonymousClass1.L$3;
                from = (String) anonymousClass1.L$2;
                first = (RemoteTask) anonymousClass1.L$1;
                remoteTaskService = (RemoteTaskService) anonymousClass1.L$0;
                ResultKt.throwOnFailure($result);
                z = true;
                waited += interval;
                remoteTask = remoteTaskService.tasks.get(first.getId());
                if (remoteTask != null) {
                    now = remoteTask;
                    z3 = z;
                    if (RemoteStatus.INSTANCE.finished(RemoteStatus.INSTANCE.of(now.getState()))) {
                    }
                    z = z3;
                    break;
                }
                if (Intrinsics.areEqual(RemoteStatus.INSTANCE.of(now.getState()), from)) {
                    z2 = z;
                } else {
                    z2 = false;
                }
                return new RemoteWait(now, z2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final String answer(String id, String text) throws RemoteTaskError.General, RemoteTaskError.NoSuchTask, RemoteTaskError.NeedsPhone, RemoteTaskError.QuestionClosed {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        RemoteTask task = get(id);
        String clean = required(text, "text", 2000);
        String strOf = RemoteStatus.INSTANCE.of(task.getState());
        if (!Intrinsics.areEqual(strOf, RemoteStatus.WAITING_FOR_ANSWER)) {
            if (Intrinsics.areEqual(strOf, RemoteStatus.WAITING_ON_PHONE)) {
                throw new RemoteTaskError.NeedsPhone();
            }
            conflict("Task " + task.getId() + " is not waiting for an answer (status " + RemoteStatus.INSTANCE.of(task.getState()) + ").");
            throw new KotlinNothingValueException();
        }
        if (!this.tasks.answer(task.getId(), clean)) {
            throw new RemoteTaskError.QuestionClosed();
        }
        return task.getId();
    }

    public final RemoteSteerReceipt steer(String id, String text) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        RemoteTask task = get(id);
        String clean = required(text, "text", 4000);
        String status = RemoteStatus.INSTANCE.of(task.getState());
        if (Intrinsics.areEqual(status, RemoteStatus.WAITING_ON_PHONE)) {
            throw new RemoteTaskError.NeedsPhone();
        }
        if (!Intrinsics.areEqual(status, "running")) {
            conflict("Task " + task.getId() + " is not running (status " + status + "). Answer an open question or wait for it to run; steering does not start or resume a task.");
            throw new KotlinNothingValueException();
        }
        String messageId = this.tasks.steer(task.getId(), clean);
        if (messageId == null) {
            conflict("The task no longer accepts instructions; check its status. No new task was started.");
            throw new KotlinNothingValueException();
        }
        return new RemoteSteerReceipt(task.getId(), messageId);
    }

    public final RemoteCancellation cancel(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        RemoteTask task = get(id);
        String status = RemoteStatus.INSTANCE.of(task.getState());
        return RemoteStatus.INSTANCE.finished(status) ? new RemoteCancellation(task.getId(), false, status) : new RemoteCancellation(task.getId(), this.tasks.cancel(task.getId()), null, 4, null);
    }

    private final String required(String value, String name, int max) throws RemoteTaskError.General {
        String clean = StringsKt.trim((CharSequence) value).toString();
        if (clean.length() == 0) {
            invalid(name + " is required and must be a non-empty string");
            throw new KotlinNothingValueException();
        }
        if (clean.length() > max) {
            invalid(name + " is too long (at most " + max + " characters)");
            throw new KotlinNothingValueException();
        }
        return clean;
    }

    private final Void invalid(String message) throws RemoteTaskError.General {
        throw new RemoteTaskError.General(RemoteTaskError.Code.INVALID_ARGUMENT, message);
    }

    private final Void conflict(String message) throws RemoteTaskError.General {
        throw new RemoteTaskError.General(RemoteTaskError.Code.CONFLICT, message);
    }

    /* JADX INFO: compiled from: RemoteTaskService.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH\u0002J\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/remote/RemoteTaskService$Companion;", "", "<init>", "()V", "DEFAULT_WAIT_S", "", "MAX_WAIT_S", "DEFAULT_LIST", "MAX_LIST", "MAX_GOAL", "MAX_ANSWER", "MAX_STEER", "CONVERSATION_PREFIX", "", "ID", "Lkotlin/text/Regex;", "newConversation", "isUuid", "", "id", "isConversation", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String newConversation() {
            return RemoteTaskService.CONVERSATION_PREFIX + UUID.randomUUID();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isUuid(String id) {
            Object objM13175constructorimpl;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Intrinsics.areEqual(UUID.fromString(id).toString(), id)));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = false;
            }
            return ((Boolean) objM13175constructorimpl).booleanValue();
        }

        public final boolean isConversation(String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return StringsKt.startsWith$default(id, RemoteTaskService.CONVERSATION_PREFIX, false, 2, (Object) null) && isUuid(StringsKt.removePrefix(id, (CharSequence) RemoteTaskService.CONVERSATION_PREFIX));
        }
    }
}
