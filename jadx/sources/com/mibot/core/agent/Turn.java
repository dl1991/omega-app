package com.mibot.core.agent;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.memory.MemoryNote;
import com.mibot.core.observation.ObservationKt;
import com.mibot.core.skills.SkillNote;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b4\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bÿ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\u000f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010=\u001a\b\u0012\u0004\u0012\u00020\r0\tHÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0002\u00100J\u0010\u0010G\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0002\u00103J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008c\u0002\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00192\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020NHÖ\u0001J\t\u0010O\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001eR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010$R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001eR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001eR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\n\n\u0002\u00101\u001a\u0004\b/\u00100R\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001e¨\u0006P"}, d2 = {"Lcom/mibot/core/agent/Turn;", "", "userText", "", "outcome", NotificationCompat.CATEGORY_STATUS, AppsAfterTask.KEY_NOTE, "runId", "memoryNotes", "", "Lcom/mibot/core/memory/MemoryNote;", "usedMemory", "skillNotes", "Lcom/mibot/core/skills/SkillNote;", "unconfirmed", "result", "steers", "interruptedReplies", "finishedReplies", "groups", "keptPage", "keptPageClosed", "atMs", "", "verified", "", "remoteTaskId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)V", "getUserText", "()Ljava/lang/String;", "getOutcome", "getStatus", "getNote", "getRunId", "getMemoryNotes", "()Ljava/util/List;", "getUsedMemory", "getSkillNotes", "getUnconfirmed", "getResult", "getSteers", "getInterruptedReplies", "getFinishedReplies", "getGroups", "getKeptPage", "getKeptPageClosed", "getAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getVerified", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRemoteTaskId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/mibot/core/agent/Turn;", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Turn {
    private final Long atMs;
    private final List<String> finishedReplies;
    private final List<String> groups;
    private final List<String> interruptedReplies;
    private final String keptPage;
    private final String keptPageClosed;
    private final List<MemoryNote> memoryNotes;
    private final String note;
    private final String outcome;
    private final String remoteTaskId;
    private final String result;
    private final String runId;
    private final List<SkillNote> skillNotes;
    private final String status;
    private final List<String> steers;
    private final List<String> unconfirmed;
    private final List<String> usedMemory;
    private final String userText;
    private final Boolean verified;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserText() {
        return this.userText;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    public final List<String> component11() {
        return this.steers;
    }

    public final List<String> component12() {
        return this.interruptedReplies;
    }

    public final List<String> component13() {
        return this.finishedReplies;
    }

    public final List<String> component14() {
        return this.groups;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getKeptPage() {
        return this.keptPage;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getKeptPageClosed() {
        return this.keptPageClosed;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Long getAtMs() {
        return this.atMs;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Boolean getVerified() {
        return this.verified;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getRemoteTaskId() {
        return this.remoteTaskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOutcome() {
        return this.outcome;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    public final List<MemoryNote> component6() {
        return this.memoryNotes;
    }

    public final List<String> component7() {
        return this.usedMemory;
    }

    public final List<SkillNote> component8() {
        return this.skillNotes;
    }

    public final List<String> component9() {
        return this.unconfirmed;
    }

    public final Turn copy(String userText, String outcome, String status, String note, String runId, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes, List<String> unconfirmed, String result, List<String> steers, List<String> interruptedReplies, List<String> finishedReplies, List<String> groups, String keptPage, String keptPageClosed, Long atMs, Boolean verified, String remoteTaskId) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(interruptedReplies, "interruptedReplies");
        Intrinsics.checkNotNullParameter(finishedReplies, "finishedReplies");
        Intrinsics.checkNotNullParameter(groups, "groups");
        return new Turn(userText, outcome, status, note, runId, memoryNotes, usedMemory, skillNotes, unconfirmed, result, steers, interruptedReplies, finishedReplies, groups, keptPage, keptPageClosed, atMs, verified, remoteTaskId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Turn)) {
            return false;
        }
        Turn turn = (Turn) other;
        return Intrinsics.areEqual(this.userText, turn.userText) && Intrinsics.areEqual(this.outcome, turn.outcome) && Intrinsics.areEqual(this.status, turn.status) && Intrinsics.areEqual(this.note, turn.note) && Intrinsics.areEqual(this.runId, turn.runId) && Intrinsics.areEqual(this.memoryNotes, turn.memoryNotes) && Intrinsics.areEqual(this.usedMemory, turn.usedMemory) && Intrinsics.areEqual(this.skillNotes, turn.skillNotes) && Intrinsics.areEqual(this.unconfirmed, turn.unconfirmed) && Intrinsics.areEqual(this.result, turn.result) && Intrinsics.areEqual(this.steers, turn.steers) && Intrinsics.areEqual(this.interruptedReplies, turn.interruptedReplies) && Intrinsics.areEqual(this.finishedReplies, turn.finishedReplies) && Intrinsics.areEqual(this.groups, turn.groups) && Intrinsics.areEqual(this.keptPage, turn.keptPage) && Intrinsics.areEqual(this.keptPageClosed, turn.keptPageClosed) && Intrinsics.areEqual(this.atMs, turn.atMs) && Intrinsics.areEqual(this.verified, turn.verified) && Intrinsics.areEqual(this.remoteTaskId, turn.remoteTaskId);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.userText.hashCode() * 31) + this.outcome.hashCode()) * 31) + this.status.hashCode()) * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + (this.runId == null ? 0 : this.runId.hashCode())) * 31) + this.memoryNotes.hashCode()) * 31) + this.usedMemory.hashCode()) * 31) + this.skillNotes.hashCode()) * 31) + this.unconfirmed.hashCode()) * 31) + (this.result == null ? 0 : this.result.hashCode())) * 31) + this.steers.hashCode()) * 31) + this.interruptedReplies.hashCode()) * 31) + this.finishedReplies.hashCode()) * 31) + this.groups.hashCode()) * 31) + (this.keptPage == null ? 0 : this.keptPage.hashCode())) * 31) + (this.keptPageClosed == null ? 0 : this.keptPageClosed.hashCode())) * 31) + (this.atMs == null ? 0 : this.atMs.hashCode())) * 31) + (this.verified == null ? 0 : this.verified.hashCode())) * 31) + (this.remoteTaskId != null ? this.remoteTaskId.hashCode() : 0);
    }

    public String toString() {
        return "Turn(userText=" + this.userText + ", outcome=" + this.outcome + ", status=" + this.status + ", note=" + this.note + ", runId=" + this.runId + ", memoryNotes=" + this.memoryNotes + ", usedMemory=" + this.usedMemory + ", skillNotes=" + this.skillNotes + ", unconfirmed=" + this.unconfirmed + ", result=" + this.result + ", steers=" + this.steers + ", interruptedReplies=" + this.interruptedReplies + ", finishedReplies=" + this.finishedReplies + ", groups=" + this.groups + ", keptPage=" + this.keptPage + ", keptPageClosed=" + this.keptPageClosed + ", atMs=" + this.atMs + ", verified=" + this.verified + ", remoteTaskId=" + this.remoteTaskId + ")";
    }

    public Turn(String userText, String outcome, String status, String note, String runId, List<MemoryNote> memoryNotes, List<String> usedMemory, List<SkillNote> skillNotes, List<String> unconfirmed, String result, List<String> steers, List<String> interruptedReplies, List<String> finishedReplies, List<String> groups, String keptPage, String keptPageClosed, Long atMs, Boolean verified, String remoteTaskId) {
        Intrinsics.checkNotNullParameter(userText, "userText");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(memoryNotes, "memoryNotes");
        Intrinsics.checkNotNullParameter(usedMemory, "usedMemory");
        Intrinsics.checkNotNullParameter(skillNotes, "skillNotes");
        Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
        Intrinsics.checkNotNullParameter(steers, "steers");
        Intrinsics.checkNotNullParameter(interruptedReplies, "interruptedReplies");
        Intrinsics.checkNotNullParameter(finishedReplies, "finishedReplies");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.userText = userText;
        this.outcome = outcome;
        this.status = status;
        this.note = note;
        this.runId = runId;
        this.memoryNotes = memoryNotes;
        this.usedMemory = usedMemory;
        this.skillNotes = skillNotes;
        this.unconfirmed = unconfirmed;
        this.result = result;
        this.steers = steers;
        this.interruptedReplies = interruptedReplies;
        this.finishedReplies = finishedReplies;
        this.groups = groups;
        this.keptPage = keptPage;
        this.keptPageClosed = keptPageClosed;
        this.atMs = atMs;
        this.verified = verified;
        this.remoteTaskId = remoteTaskId;
    }

    public /* synthetic */ Turn(String str, String str2, String str3, String str4, String str5, List list, List list2, List list3, List list4, String str6, List list5, List list6, List list7, List list8, String str7, String str8, Long l, Boolean bool, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? CollectionsKt.emptyList() : list, (i & 64) != 0 ? CollectionsKt.emptyList() : list2, (i & 128) != 0 ? CollectionsKt.emptyList() : list3, (i & 256) != 0 ? CollectionsKt.emptyList() : list4, (i & 512) != 0 ? null : str6, (i & 1024) != 0 ? CollectionsKt.emptyList() : list5, (i & 2048) != 0 ? CollectionsKt.emptyList() : list6, (i & 4096) != 0 ? CollectionsKt.emptyList() : list7, (i & 8192) != 0 ? CollectionsKt.emptyList() : list8, (i & 16384) != 0 ? null : str7, (32768 & i) != 0 ? null : str8, (65536 & i) != 0 ? null : l, (131072 & i) != 0 ? null : bool, (i & 262144) != 0 ? null : str9);
    }

    public final String getNote() {
        return this.note;
    }

    public final String getOutcome() {
        return this.outcome;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getUserText() {
        return this.userText;
    }

    public final List<MemoryNote> getMemoryNotes() {
        return this.memoryNotes;
    }

    public final List<String> getUsedMemory() {
        return this.usedMemory;
    }

    public final List<SkillNote> getSkillNotes() {
        return this.skillNotes;
    }

    public final List<String> getUnconfirmed() {
        return this.unconfirmed;
    }

    public final String getResult() {
        return this.result;
    }

    public final List<String> getSteers() {
        return this.steers;
    }

    public final List<String> getInterruptedReplies() {
        return this.interruptedReplies;
    }

    public final List<String> getFinishedReplies() {
        return this.finishedReplies;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final String getKeptPage() {
        return this.keptPage;
    }

    public final String getKeptPageClosed() {
        return this.keptPageClosed;
    }

    public final Long getAtMs() {
        return this.atMs;
    }

    public final Boolean getVerified() {
        return this.verified;
    }

    public final String getRemoteTaskId() {
        return this.remoteTaskId;
    }
}
