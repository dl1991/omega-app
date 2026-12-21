package com.mibot.core.remote;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.agent.TaskState;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.scheduled.ScheduledTaskManager;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import kotlinx.serialization.json.JsonArrayBuilder;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: RemoteTasks.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/mibot/core/remote/RemoteStatus;", "", "<init>", "()V", "STARTING", "", DebugCoroutineInfoImplKt.RUNNING, "QUEUED", "PAUSED", "WAITING_FOR_ANSWER", "WAITING_ON_PHONE", "DONE", "FAILED", "CANCELLED", "ON_PHONE_NOTE", "of", "state", "Lcom/mibot/core/agent/TaskState;", "finished", "", NotificationCompat.CATEGORY_STATUS, "describe", "Lkotlinx/serialization/json/JsonObject;", "t", "Lcom/mibot/core/remote/RemoteTask;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RemoteStatus {
    public static final String CANCELLED = "cancelled";
    public static final String DONE = "done";
    public static final String FAILED = "failed";
    public static final RemoteStatus INSTANCE = new RemoteStatus();
    public static final String ON_PHONE_NOTE = "This step needs the user on the phone and cannot be answered remotely. Omega has shown its usual notification there; keep waiting or cancel the task.";
    public static final String PAUSED = "paused";
    public static final String QUEUED = "queued";
    public static final String RUNNING = "running";
    public static final String STARTING = "starting";
    public static final String WAITING_FOR_ANSWER = "waiting_for_answer";
    public static final String WAITING_ON_PHONE = "waiting_on_phone";

    private RemoteStatus() {
    }

    public final String of(TaskState state) {
        if (state == null || Intrinsics.areEqual(state, TaskState.Idle.INSTANCE)) {
            return STARTING;
        }
        if (state instanceof TaskState.Running) {
            return "running";
        }
        if (state instanceof TaskState.Held) {
            if (((TaskState.Held) state).getReason().getNeedsYou()) {
                return WAITING_ON_PHONE;
            }
            return ((TaskState.Held) state).getReason().getQueued() ? "queued" : PAUSED;
        }
        if (state instanceof TaskState.WaitingInput) {
            return WAITING_FOR_ANSWER;
        }
        if ((state instanceof TaskState.WaitingConfirmation) || (state instanceof TaskState.WaitingTakeover)) {
            return WAITING_ON_PHONE;
        }
        if (state instanceof TaskState.Succeeded) {
            return "done";
        }
        if (state instanceof TaskState.Failed) {
            return "failed";
        }
        if (Intrinsics.areEqual(state, TaskState.Cancelled.INSTANCE)) {
            return CANCELLED;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean finished(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return Intrinsics.areEqual(status, "done") || Intrinsics.areEqual(status, "failed") || Intrinsics.areEqual(status, CANCELLED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v102, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v68, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v82, types: [java.lang.String] */
    public final JsonObject describe(final RemoteTask t) {
        Object obj;
        Intrinsics.checkNotNullParameter(t, "t");
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        final TaskState s = t.getState();
        String status = INSTANCE.of(s);
        JsonElementBuildersKt.put(builder$iv, ScheduledTaskManager.EXTRA_TASK_ID, t.getId());
        JsonElementBuildersKt.put(builder$iv, NotificationCompat.CATEGORY_STATUS, status);
        JsonElementBuildersKt.put(builder$iv, "conversation", t.getConversation());
        JsonElementBuildersKt.put(builder$iv, "goal", t.getGoal());
        JsonElementBuildersKt.put(builder$iv, "started_at_ms", Long.valueOf(t.getCreatedAtMs()));
        String it = t.getRunId();
        if (it != null) {
            JsonElementBuildersKt.put(builder$iv, "run_id", it);
        }
        if (s instanceof TaskState.Running) {
            JsonElementBuildersKt.put(builder$iv, "step", Integer.valueOf(((TaskState.Running) s).getStep()));
            String it2 = ((TaskState.Running) s).getNarration();
            if (it2 == null && (it2 = ((TaskState.Running) s).getReason()) == null) {
                it2 = ((TaskState.Running) s).getNote();
            }
            obj = StringsKt.isBlank(it2) ? null : it2;
            if (obj != null) {
                JsonElementBuildersKt.put(builder$iv, NotificationCompat.CATEGORY_PROGRESS, (String) obj);
            }
        } else if (s instanceof TaskState.Held) {
            JsonElementBuildersKt.put(builder$iv, "waiting_for", ((TaskState.Held) s).getReason().getCode());
            String it3 = ((TaskState.Held) s).getReason().getWhy();
            obj = StringsKt.isBlank(it3) ? null : it3;
            if (obj != null) {
                JsonElementBuildersKt.put(builder$iv, NotificationCompat.CATEGORY_PROGRESS, (String) obj);
            }
            if (((TaskState.Held) s).getReason().getNeedsYou()) {
                JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
            }
            Unit unit = Unit.INSTANCE;
        } else if (s instanceof TaskState.WaitingInput) {
            JsonElementBuildersKt.put(builder$iv, "question", ((TaskState.WaitingInput) s).getPrompt());
            List<String> options = ((TaskState.WaitingInput) s).getOptions();
            if (options != null) {
                obj = options.isEmpty() ? null : options;
                if (obj != null) {
                    final ?? r6 = obj;
                    JsonElementBuildersKt.putJsonArray(builder$iv, "options", new Function1() { // from class: com.mibot.core.remote.RemoteStatus$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return RemoteStatus.describe$lambda$19$lambda$8$lambda$7(r6, (JsonArrayBuilder) obj2);
                        }
                    });
                }
            }
            JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_NOTE, "Omega is asking a question. Answer this question remotely or on the phone.");
        } else if (s instanceof TaskState.WaitingConfirmation) {
            JsonElementBuildersKt.put(builder$iv, "waiting_for", "confirmation");
            JsonElementBuildersKt.put(builder$iv, KnowledgeIndex.APP, ((TaskState.WaitingConfirmation) s).getRequest().getApp());
            JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
        } else if (s instanceof TaskState.WaitingTakeover) {
            JsonElementBuildersKt.put(builder$iv, "waiting_for", "hand_to_user");
            JsonElementBuildersKt.put(builder$iv, HelperHandoff.KEY_REASON, ((TaskState.WaitingTakeover) s).getReason());
            JsonElementBuildersKt.put(builder$iv, "message", ((TaskState.WaitingTakeover) s).getMessage());
            JsonElementBuildersKt.put(builder$iv, AppsAfterTask.KEY_NOTE, ON_PHONE_NOTE);
        } else if (s instanceof TaskState.Succeeded) {
            JsonElementBuildersKt.put(builder$iv, "answer", ((TaskState.Succeeded) s).getAnswer());
            if (((TaskState.Succeeded) s).getReviewed()) {
                JsonElementBuildersKt.put(builder$iv, "verified", Boolean.valueOf(((TaskState.Succeeded) s).getVerified()));
            }
            String it4 = ((TaskState.Succeeded) s).getNote();
            if (it4 != null) {
                JsonElementBuildersKt.put(builder$iv, "verification_note", it4);
            }
            if (!((TaskState.Succeeded) s).getUnconfirmed().isEmpty()) {
                JsonElementBuildersKt.putJsonArray(builder$iv, "unconfirmed", new Function1() { // from class: com.mibot.core.remote.RemoteStatus$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return RemoteStatus.describe$lambda$19$lambda$11(s, (JsonArrayBuilder) obj2);
                    }
                });
            }
            Unit unit2 = Unit.INSTANCE;
        } else if (s instanceof TaskState.Failed) {
            JsonElementBuildersKt.put(builder$iv, HelperHandoff.KEY_REASON, ((TaskState.Failed) s).getReason());
            String lowerCase = ((TaskState.Failed) s).getKind().name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            JsonElementBuildersKt.put(builder$iv, "failure_kind", lowerCase);
        } else {
            if (s != null && !Intrinsics.areEqual(s, TaskState.Idle.INSTANCE) && !Intrinsics.areEqual(s, TaskState.Cancelled.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Unit unit3 = Unit.INSTANCE;
        }
        if (!t.getFiles().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(builder$iv, "files", new Function1() { // from class: com.mibot.core.remote.RemoteStatus$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RemoteStatus.describe$lambda$19$lambda$15(t, (JsonArrayBuilder) obj2);
                }
            });
        }
        JsonElementBuildersKt.put(builder$iv, "answerable", Boolean.valueOf(s instanceof TaskState.WaitingInput));
        if (!t.getSteers().isEmpty()) {
            JsonElementBuildersKt.putJsonArray(builder$iv, "steers", new Function1() { // from class: com.mibot.core.remote.RemoteStatus$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RemoteStatus.describe$lambda$19$lambda$18(t, (JsonArrayBuilder) obj2);
                }
            });
        }
        return builder$iv.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$8$lambda$7(List $o, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        List $this$forEach$iv = $o;
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            JsonElementBuildersKt.add(putJsonArray, it);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$11(TaskState $s, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterable $this$forEach$iv = ((TaskState.Succeeded) $s).getUnconfirmed();
        for (Object element$iv : $this$forEach$iv) {
            String it = (String) element$iv;
            JsonElementBuildersKt.add(putJsonArray, it);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$15(RemoteTask $t, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterable $this$forEach$iv = $t.getFiles();
        for (Object element$iv : $this$forEach$iv) {
            TaskFile file = (TaskFile) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "id", file.getId());
            JsonElementBuildersKt.put(builder$iv, HintConstants.AUTOFILL_HINT_NAME, file.getName());
            JsonElementBuildersKt.put(builder$iv, "size", Long.valueOf(file.getSize()));
            String it = file.getSha256();
            if (it != null) {
                JsonElementBuildersKt.put(builder$iv, "sha256", it);
            }
            putJsonArray.add(builder$iv.build());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit describe$lambda$19$lambda$18(RemoteTask $t, JsonArrayBuilder putJsonArray) {
        Intrinsics.checkNotNullParameter(putJsonArray, "$this$putJsonArray");
        Iterable $this$forEach$iv = $t.getSteers();
        for (Object element$iv : $this$forEach$iv) {
            RemoteSteer it = (RemoteSteer) element$iv;
            JsonObjectBuilder builder$iv = new JsonObjectBuilder();
            JsonElementBuildersKt.put(builder$iv, "message_id", it.getMessageId());
            JsonElementBuildersKt.put(builder$iv, "state", it.getState());
            putJsonArray.add(builder$iv.build());
        }
        return Unit.INSTANCE;
    }
}
