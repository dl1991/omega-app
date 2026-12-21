package com.openminis.app.ui.chat;

import com.google.common.net.HttpHeaders;
import com.openminis.app.scheduled.PrefilledToolCall;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatModels.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000eHÆ\u0003J]\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010%\u001a\u00020\u000e2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001c\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b¨\u0006*"}, d2 = {"Lcom/openminis/app/ui/chat/QueuedPrompt;", "", "id", "", "text", "attachments", "", "Lcom/openminis/app/ui/chat/InputAttachment;", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/openminis/app/ui/chat/QueuedPromptOrigin;", "prefill", "Lcom/openminis/app/scheduled/PrefilledToolCall;", "scheduledTaskId", "reminderSent", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/openminis/app/ui/chat/QueuedPromptOrigin;Ljava/util/List;Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getText", "getAttachments", "()Ljava/util/List;", "getOrigin", "()Lcom/openminis/app/ui/chat/QueuedPromptOrigin;", "getPrefill", "getScheduledTaskId", "getReminderSent", "()Z", "isScheduledFire", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class QueuedPrompt {
    public static final int $stable = 8;
    private final List<InputAttachment> attachments;
    private final String id;
    private final QueuedPromptOrigin origin;
    private final List<PrefilledToolCall> prefill;
    private final boolean reminderSent;
    private final String scheduledTaskId;
    private final String text;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueuedPrompt copy$default(QueuedPrompt queuedPrompt, String str, String str2, List list, QueuedPromptOrigin queuedPromptOrigin, List list2, String str3, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = queuedPrompt.id;
        }
        if ((i & 2) != 0) {
            str2 = queuedPrompt.text;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            list = queuedPrompt.attachments;
        }
        List list3 = list;
        if ((i & 8) != 0) {
            queuedPromptOrigin = queuedPrompt.origin;
        }
        QueuedPromptOrigin queuedPromptOrigin2 = queuedPromptOrigin;
        if ((i & 16) != 0) {
            list2 = queuedPrompt.prefill;
        }
        List list4 = list2;
        if ((i & 32) != 0) {
            str3 = queuedPrompt.scheduledTaskId;
        }
        String str5 = str3;
        if ((i & 64) != 0) {
            z = queuedPrompt.reminderSent;
        }
        return queuedPrompt.copy(str, str4, list3, queuedPromptOrigin2, list4, str5, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final List<InputAttachment> component3() {
        return this.attachments;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final QueuedPromptOrigin getOrigin() {
        return this.origin;
    }

    public final List<PrefilledToolCall> component5() {
        return this.prefill;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScheduledTaskId() {
        return this.scheduledTaskId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getReminderSent() {
        return this.reminderSent;
    }

    public final QueuedPrompt copy(String id, String text, List<InputAttachment> attachments, QueuedPromptOrigin origin, List<PrefilledToolCall> prefill, String scheduledTaskId, boolean reminderSent) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(prefill, "prefill");
        return new QueuedPrompt(id, text, attachments, origin, prefill, scheduledTaskId, reminderSent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueuedPrompt)) {
            return false;
        }
        QueuedPrompt queuedPrompt = (QueuedPrompt) other;
        return Intrinsics.areEqual(this.id, queuedPrompt.id) && Intrinsics.areEqual(this.text, queuedPrompt.text) && Intrinsics.areEqual(this.attachments, queuedPrompt.attachments) && this.origin == queuedPrompt.origin && Intrinsics.areEqual(this.prefill, queuedPrompt.prefill) && Intrinsics.areEqual(this.scheduledTaskId, queuedPrompt.scheduledTaskId) && this.reminderSent == queuedPrompt.reminderSent;
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.text.hashCode()) * 31) + this.attachments.hashCode()) * 31) + this.origin.hashCode()) * 31) + this.prefill.hashCode()) * 31) + (this.scheduledTaskId == null ? 0 : this.scheduledTaskId.hashCode())) * 31) + Boolean.hashCode(this.reminderSent);
    }

    public String toString() {
        return "QueuedPrompt(id=" + this.id + ", text=" + this.text + ", attachments=" + this.attachments + ", origin=" + this.origin + ", prefill=" + this.prefill + ", scheduledTaskId=" + this.scheduledTaskId + ", reminderSent=" + this.reminderSent + ")";
    }

    public QueuedPrompt(String id, String text, List<InputAttachment> attachments, QueuedPromptOrigin origin, List<PrefilledToolCall> prefill, String scheduledTaskId, boolean reminderSent) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(prefill, "prefill");
        this.id = id;
        this.text = text;
        this.attachments = attachments;
        this.origin = origin;
        this.prefill = prefill;
        this.scheduledTaskId = scheduledTaskId;
        this.reminderSent = reminderSent;
    }

    public /* synthetic */ QueuedPrompt(String str, String str2, List list, QueuedPromptOrigin queuedPromptOrigin, List list2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? QueuedPromptOrigin.USER : queuedPromptOrigin, (i & 16) != 0 ? CollectionsKt.emptyList() : list2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? false : z);
    }

    public final String getId() {
        return this.id;
    }

    public final String getText() {
        return this.text;
    }

    public final List<InputAttachment> getAttachments() {
        return this.attachments;
    }

    public final QueuedPromptOrigin getOrigin() {
        return this.origin;
    }

    public final List<PrefilledToolCall> getPrefill() {
        return this.prefill;
    }

    public final String getScheduledTaskId() {
        return this.scheduledTaskId;
    }

    public final boolean getReminderSent() {
        return this.reminderSent;
    }

    public final boolean isScheduledFire() {
        return this.scheduledTaskId != null;
    }
}
