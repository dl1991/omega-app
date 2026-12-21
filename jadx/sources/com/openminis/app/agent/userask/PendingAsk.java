package com.openminis.app.agent.userask;

import com.mibot.core.shell.HelperHandoff;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0087\b\u0018\u0000 i2\u00020\u0001:\u0001iBÉ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0018\u001a\u00020\r\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010 J\u000e\u0010@\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020\u0016J\u000e\u0010B\u001a\u00020\u00002\u0006\u0010A\u001a\u00020\u0016J\u0018\u0010C\u001a\u0004\u0018\u00010\u00002\u0006\u0010D\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0016J\"\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020G0F2\u0006\u0010D\u001a\u00020\r2\u0006\u0010A\u001a\u00020\u0016J\u0016\u0010H\u001a\u00020\u00002\u0006\u0010I\u001a\u00020\n2\u0006\u0010D\u001a\u00020\rJ\u0010\u0010J\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u0012J\b\u0010K\u001a\u0004\u0018\u00010\u0000J\u0010\u0010L\u001a\u0004\u0018\u00010\u00002\u0006\u0010M\u001a\u00020\u0014J\t\u0010Q\u001a\u00020\u0003HÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\u000f\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010U\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u0010V\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\t\u0010W\u001a\u00020\rHÆ\u0003J\t\u0010X\u001a\u00020\u0010HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\t\u0010[\u001a\u00020\u0016HÆ\u0003J\u0010\u0010\\\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0002\u00105J\t\u0010]\u001a\u00020\rHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010_\u001a\u00020\u001bHÆ\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010a\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0002\u0010=J\t\u0010b\u001a\u00020\u001bHÆ\u0003Jà\u0001\u0010c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0018\u001a\u00020\r2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u001e\u001a\u00020\u001bHÆ\u0001¢\u0006\u0002\u0010dJ\u0013\u0010e\u001a\u00020\u001b2\b\u0010f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010g\u001a\u00020\rHÖ\u0001J\t\u0010h\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\n\n\u0002\u00106\u001a\u0004\b4\u00105R\u0011\u0010\u0018\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b7\u0010+R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\r¢\u0006\n\n\u0002\u0010>\u001a\u0004\b<\u0010=R\u0011\u0010\u001e\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b?\u0010:R\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\u00078F¢\u0006\u0006\u001a\u0004\bP\u0010&¨\u0006j"}, d2 = {"Lcom/openminis/app/agent/userask/PendingAsk;", "", "requestId", "", "sessionId", "toolCallId", "questions", "", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "answers", "Lcom/openminis/app/agent/userask/UserAskAnswer;", "submitted", "", "", "currentIndex", "state", "Lcom/openminis/app/agent/userask/UserAskState;", "source", "Lcom/openminis/app/agent/userask/UserAskAnswerSource;", "dismissReason", "Lcom/openminis/app/agent/userask/UserAskDismissReason;", "createdAtMs", "", "expiresAtMs", "timeoutMinutes", "resultJson", "consumed", "", "sessionTitle", "notifiedIndex", UserAskDeferred.STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Set;ILcom/openminis/app/agent/userask/UserAskState;Lcom/openminis/app/agent/userask/UserAskAnswerSource;Lcom/openminis/app/agent/userask/UserAskDismissReason;JLjava/lang/Long;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Z)V", "getRequestId", "()Ljava/lang/String;", "getSessionId", "getToolCallId", "getQuestions", "()Ljava/util/List;", "getAnswers", "getSubmitted", "()Ljava/util/Set;", "getCurrentIndex", "()I", "getState", "()Lcom/openminis/app/agent/userask/UserAskState;", "getSource", "()Lcom/openminis/app/agent/userask/UserAskAnswerSource;", "getDismissReason", "()Lcom/openminis/app/agent/userask/UserAskDismissReason;", "getCreatedAtMs", "()J", "getExpiresAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getTimeoutMinutes", "getResultJson", "getConsumed", "()Z", "getSessionTitle", "getNotifiedIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDeferred", "isExpired", "nowMs", "noteInteraction", "goTo", "index", "submit", "Lkotlin/Pair;", "Lcom/openminis/app/agent/userask/UserAskSubmitOutcome;", "setAnswer", "a", "resolveAnswered", "resolveTimedOut", "resolveDismissed", HelperHandoff.KEY_REASON, "resultStatuses", "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "getResultStatuses", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/Set;ILcom/openminis/app/agent/userask/UserAskState;Lcom/openminis/app/agent/userask/UserAskAnswerSource;Lcom/openminis/app/agent/userask/UserAskDismissReason;JLjava/lang/Long;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Z)Lcom/openminis/app/agent/userask/PendingAsk;", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PendingAsk {
    private final List<UserAskAnswer> answers;
    private final boolean consumed;
    private final long createdAtMs;
    private final int currentIndex;
    private final boolean deferred;
    private final UserAskDismissReason dismissReason;
    private final Long expiresAtMs;
    private final Integer notifiedIndex;
    private final List<UserAskQuestion> questions;
    private final String requestId;
    private final String resultJson;
    private final String sessionId;
    private final String sessionTitle;
    private final UserAskAnswerSource source;
    private final UserAskState state;
    private final Set<Integer> submitted;
    private final int timeoutMinutes;
    private final String toolCallId;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PendingAsk copy$default(PendingAsk pendingAsk, String str, String str2, String str3, List list, List list2, Set set, int i, UserAskState userAskState, UserAskAnswerSource userAskAnswerSource, UserAskDismissReason userAskDismissReason, long j, Long l, int i2, String str4, boolean z, String str5, Integer num, boolean z2, int i3, Object obj) {
        return pendingAsk.copy((i3 & 1) != 0 ? pendingAsk.requestId : str, (i3 & 2) != 0 ? pendingAsk.sessionId : str2, (i3 & 4) != 0 ? pendingAsk.toolCallId : str3, (i3 & 8) != 0 ? pendingAsk.questions : list, (i3 & 16) != 0 ? pendingAsk.answers : list2, (i3 & 32) != 0 ? pendingAsk.submitted : set, (i3 & 64) != 0 ? pendingAsk.currentIndex : i, (i3 & 128) != 0 ? pendingAsk.state : userAskState, (i3 & 256) != 0 ? pendingAsk.source : userAskAnswerSource, (i3 & 512) != 0 ? pendingAsk.dismissReason : userAskDismissReason, (i3 & 1024) != 0 ? pendingAsk.createdAtMs : j, (i3 & 2048) != 0 ? pendingAsk.expiresAtMs : l, (i3 & 4096) != 0 ? pendingAsk.timeoutMinutes : i2, (i3 & 8192) != 0 ? pendingAsk.resultJson : str4, (i3 & 16384) != 0 ? pendingAsk.consumed : z, (i3 & 32768) != 0 ? pendingAsk.sessionTitle : str5, (i3 & 65536) != 0 ? pendingAsk.notifiedIndex : num, (i3 & 131072) != 0 ? pendingAsk.deferred : z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final UserAskDismissReason getDismissReason() {
        return this.dismissReason;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getTimeoutMinutes() {
        return this.timeoutMinutes;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getResultJson() {
        return this.resultJson;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getConsumed() {
        return this.consumed;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getSessionTitle() {
        return this.sessionTitle;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getNotifiedIndex() {
        return this.notifiedIndex;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getDeferred() {
        return this.deferred;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getToolCallId() {
        return this.toolCallId;
    }

    public final List<UserAskQuestion> component4() {
        return this.questions;
    }

    public final List<UserAskAnswer> component5() {
        return this.answers;
    }

    public final Set<Integer> component6() {
        return this.submitted;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final UserAskState getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final UserAskAnswerSource getSource() {
        return this.source;
    }

    public final PendingAsk copy(String requestId, String sessionId, String toolCallId, List<UserAskQuestion> questions, List<UserAskAnswer> answers, Set<Integer> submitted, int currentIndex, UserAskState state, UserAskAnswerSource source, UserAskDismissReason dismissReason, long createdAtMs, Long expiresAtMs, int timeoutMinutes, String resultJson, boolean consumed, String sessionTitle, Integer notifiedIndex, boolean deferred) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(toolCallId, "toolCallId");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(submitted, "submitted");
        Intrinsics.checkNotNullParameter(state, "state");
        return new PendingAsk(requestId, sessionId, toolCallId, questions, answers, submitted, currentIndex, state, source, dismissReason, createdAtMs, expiresAtMs, timeoutMinutes, resultJson, consumed, sessionTitle, notifiedIndex, deferred);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PendingAsk)) {
            return false;
        }
        PendingAsk pendingAsk = (PendingAsk) other;
        return Intrinsics.areEqual(this.requestId, pendingAsk.requestId) && Intrinsics.areEqual(this.sessionId, pendingAsk.sessionId) && Intrinsics.areEqual(this.toolCallId, pendingAsk.toolCallId) && Intrinsics.areEqual(this.questions, pendingAsk.questions) && Intrinsics.areEqual(this.answers, pendingAsk.answers) && Intrinsics.areEqual(this.submitted, pendingAsk.submitted) && this.currentIndex == pendingAsk.currentIndex && this.state == pendingAsk.state && this.source == pendingAsk.source && this.dismissReason == pendingAsk.dismissReason && this.createdAtMs == pendingAsk.createdAtMs && Intrinsics.areEqual(this.expiresAtMs, pendingAsk.expiresAtMs) && this.timeoutMinutes == pendingAsk.timeoutMinutes && Intrinsics.areEqual(this.resultJson, pendingAsk.resultJson) && this.consumed == pendingAsk.consumed && Intrinsics.areEqual(this.sessionTitle, pendingAsk.sessionTitle) && Intrinsics.areEqual(this.notifiedIndex, pendingAsk.notifiedIndex) && this.deferred == pendingAsk.deferred;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((this.requestId.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.toolCallId.hashCode()) * 31) + this.questions.hashCode()) * 31) + this.answers.hashCode()) * 31) + this.submitted.hashCode()) * 31) + Integer.hashCode(this.currentIndex)) * 31) + this.state.hashCode()) * 31) + (this.source == null ? 0 : this.source.hashCode())) * 31) + (this.dismissReason == null ? 0 : this.dismissReason.hashCode())) * 31) + Long.hashCode(this.createdAtMs)) * 31) + (this.expiresAtMs == null ? 0 : this.expiresAtMs.hashCode())) * 31) + Integer.hashCode(this.timeoutMinutes)) * 31) + (this.resultJson == null ? 0 : this.resultJson.hashCode())) * 31) + Boolean.hashCode(this.consumed)) * 31) + (this.sessionTitle == null ? 0 : this.sessionTitle.hashCode())) * 31) + (this.notifiedIndex != null ? this.notifiedIndex.hashCode() : 0)) * 31) + Boolean.hashCode(this.deferred);
    }

    public String toString() {
        return "PendingAsk(requestId=" + this.requestId + ", sessionId=" + this.sessionId + ", toolCallId=" + this.toolCallId + ", questions=" + this.questions + ", answers=" + this.answers + ", submitted=" + this.submitted + ", currentIndex=" + this.currentIndex + ", state=" + this.state + ", source=" + this.source + ", dismissReason=" + this.dismissReason + ", createdAtMs=" + this.createdAtMs + ", expiresAtMs=" + this.expiresAtMs + ", timeoutMinutes=" + this.timeoutMinutes + ", resultJson=" + this.resultJson + ", consumed=" + this.consumed + ", sessionTitle=" + this.sessionTitle + ", notifiedIndex=" + this.notifiedIndex + ", deferred=" + this.deferred + ")";
    }

    public PendingAsk(String requestId, String sessionId, String toolCallId, List<UserAskQuestion> questions, List<UserAskAnswer> answers, Set<Integer> submitted, int currentIndex, UserAskState state, UserAskAnswerSource source, UserAskDismissReason dismissReason, long createdAtMs, Long expiresAtMs, int timeoutMinutes, String resultJson, boolean consumed, String sessionTitle, Integer notifiedIndex, boolean deferred) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(toolCallId, "toolCallId");
        Intrinsics.checkNotNullParameter(questions, "questions");
        Intrinsics.checkNotNullParameter(answers, "answers");
        Intrinsics.checkNotNullParameter(submitted, "submitted");
        Intrinsics.checkNotNullParameter(state, "state");
        this.requestId = requestId;
        this.sessionId = sessionId;
        this.toolCallId = toolCallId;
        this.questions = questions;
        this.answers = answers;
        this.submitted = submitted;
        this.currentIndex = currentIndex;
        this.state = state;
        this.source = source;
        this.dismissReason = dismissReason;
        this.createdAtMs = createdAtMs;
        this.expiresAtMs = expiresAtMs;
        this.timeoutMinutes = timeoutMinutes;
        this.resultJson = resultJson;
        this.consumed = consumed;
        this.sessionTitle = sessionTitle;
        this.notifiedIndex = notifiedIndex;
        this.deferred = deferred;
    }

    public /* synthetic */ PendingAsk(String str, String str2, String str3, List list, List list2, Set set, int i, UserAskState userAskState, UserAskAnswerSource userAskAnswerSource, UserAskDismissReason userAskDismissReason, long j, Long l, int i2, String str4, boolean z, String str5, Integer num, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, list, list2, (i3 & 32) != 0 ? SetsKt.emptySet() : set, (i3 & 64) != 0 ? 0 : i, (i3 & 128) != 0 ? UserAskState.PENDING : userAskState, (i3 & 256) != 0 ? null : userAskAnswerSource, (i3 & 512) != 0 ? null : userAskDismissReason, j, l, i2, (i3 & 8192) != 0 ? null : str4, (i3 & 16384) != 0 ? false : z, (32768 & i3) != 0 ? null : str5, (65536 & i3) != 0 ? null : num, (i3 & 131072) != 0 ? false : z2);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getToolCallId() {
        return this.toolCallId;
    }

    public final List<UserAskQuestion> getQuestions() {
        return this.questions;
    }

    public final List<UserAskAnswer> getAnswers() {
        return this.answers;
    }

    public final Set<Integer> getSubmitted() {
        return this.submitted;
    }

    public final int getCurrentIndex() {
        return this.currentIndex;
    }

    public final UserAskState getState() {
        return this.state;
    }

    public final UserAskAnswerSource getSource() {
        return this.source;
    }

    public final UserAskDismissReason getDismissReason() {
        return this.dismissReason;
    }

    public final long getCreatedAtMs() {
        return this.createdAtMs;
    }

    public final Long getExpiresAtMs() {
        return this.expiresAtMs;
    }

    public final int getTimeoutMinutes() {
        return this.timeoutMinutes;
    }

    public final String getResultJson() {
        return this.resultJson;
    }

    public final boolean getConsumed() {
        return this.consumed;
    }

    public final String getSessionTitle() {
        return this.sessionTitle;
    }

    public final Integer getNotifiedIndex() {
        return this.notifiedIndex;
    }

    public final boolean getDeferred() {
        return this.deferred;
    }

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0010J\u0016\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0010¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/agent/userask/PendingAsk$Companion;", "", "<init>", "()V", "create", "Lcom/openminis/app/agent/userask/PendingAsk;", "requestId", "", "sessionId", "toolCallId", "questions", "", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "nowMs", "", "timeoutMinutes", "", "showsPrevious", "", "index", "preselectRecommended", "ask", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PendingAsk create(String requestId, String sessionId, String toolCallId, List<UserAskQuestion> questions, long nowMs, int timeoutMinutes) {
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(toolCallId, "toolCallId");
            Intrinsics.checkNotNullParameter(questions, "questions");
            int size = questions.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(new UserAskAnswer(null, null, null, false, null, 31, null));
            }
            return new PendingAsk(requestId, sessionId, toolCallId, questions, arrayList, null, 0, null, null, null, nowMs, timeoutMinutes > 0 ? Long.valueOf(nowMs + (((long) timeoutMinutes) * 60000)) : null, timeoutMinutes, null, false, null, null, false, 254944, null);
        }

        public final boolean showsPrevious(int index) {
            return index > 0;
        }

        public final PendingAsk preselectRecommended(PendingAsk ask, int index) {
            Intrinsics.checkNotNullParameter(ask, "ask");
            UserAskQuestion q = (UserAskQuestion) CollectionsKt.getOrNull(ask.getQuestions(), index);
            if (q != null && q.getType() == UserAskQuestionType.OPTIONS && !q.getMultiSelect()) {
                List<UserAskOption> options = q.getOptions();
                boolean z = true;
                if (!(options == null || options.isEmpty())) {
                    UserAskAnswer a = ask.getAnswers().get(index);
                    if (a.getSelected().isEmpty() && !a.getDelegated()) {
                        String otherText = a.getOtherText();
                        if (otherText != null && otherText.length() != 0) {
                            z = false;
                        }
                        if (z) {
                            List it = CollectionsKt.toMutableList((Collection) ask.getAnswers());
                            it.set(index, UserAskAnswer.copy$default(a, CollectionsKt.listOf(0), null, null, false, null, 30, null));
                            Unit unit = Unit.INSTANCE;
                            return PendingAsk.copy$default(ask, null, null, null, null, it, null, 0, null, null, null, 0L, null, 0, null, false, null, null, false, 262127, null);
                        }
                    }
                    return ask;
                }
            }
            return ask;
        }
    }

    public final boolean isExpired(long nowMs) {
        if (this.state != UserAskState.PENDING) {
            return false;
        }
        if (this.expiresAtMs != null) {
            return nowMs >= this.expiresAtMs.longValue();
        }
        return this.deferred && nowMs >= this.createdAtMs + 3600000;
    }

    public final PendingAsk noteInteraction(long nowMs) {
        if (this.state != UserAskState.PENDING || this.timeoutMinutes <= 0) {
            return this;
        }
        return copy$default(this, null, null, null, null, null, null, 0, null, null, null, 0L, Long.valueOf(nowMs + (((long) this.timeoutMinutes) * 60000)), 0, null, false, null, null, false, 260095, null);
    }

    public final PendingAsk goTo(int index, long nowMs) {
        if (this.state != UserAskState.PENDING) {
            return null;
        }
        boolean z = false;
        if (index >= 0 && index < this.questions.size()) {
            z = true;
        }
        if (z) {
            return copy$default(this, null, null, null, null, null, null, index, null, null, null, 0L, null, 0, null, false, null, null, false, 262079, null).noteInteraction(nowMs);
        }
        return null;
    }

    public final Pair<PendingAsk, UserAskSubmitOutcome> submit(int index, long nowMs) {
        Object element$iv;
        if (this.state == UserAskState.PENDING) {
            if ((index >= 0 && index < this.questions.size()) && this.answers.get(index).isComplete(this.questions.get(index))) {
                Set sub = SetsKt.plus(this.submitted, Integer.valueOf(index));
                Set sub2 = sub;
                PendingAsk touched = copy$default(this, null, null, null, null, null, sub, 0, null, null, null, 0L, null, 0, null, false, null, null, false, 262111, null).noteInteraction(nowMs);
                Iterable $this$firstOrNull$iv = CollectionsKt.getIndices(this.questions);
                Iterator<Integer> it = $this$firstOrNull$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        element$iv = null;
                        break;
                    }
                    element$iv = it.next();
                    int it2 = ((Number) element$iv).intValue();
                    Set sub3 = sub2;
                    if (!sub3.contains(Integer.valueOf(it2))) {
                        break;
                    }
                    sub2 = sub3;
                }
                Integer num = (Integer) element$iv;
                if (num == null) {
                    return TuplesKt.to(touched, UserAskSubmitOutcome.Complete.INSTANCE);
                }
                int firstOpen = num.intValue();
                int i = index + 1;
                int next = i >= 0 && i < this.questions.size() ? index + 1 : firstOpen;
                return TuplesKt.to(copy$default(touched, null, null, null, null, null, null, next, null, null, null, 0L, null, 0, null, false, null, null, false, 262079, null), new UserAskSubmitOutcome.Advanced(next));
            }
        }
        return TuplesKt.to(this, UserAskSubmitOutcome.Rejected.INSTANCE);
    }

    public final PendingAsk setAnswer(UserAskAnswer a, int index) {
        Intrinsics.checkNotNullParameter(a, "a");
        if (this.state == UserAskState.PENDING) {
            boolean z = false;
            if (index >= 0 && index < this.answers.size()) {
                z = true;
            }
            if (z) {
                List it = CollectionsKt.toMutableList((Collection) this.answers);
                it.set(index, a);
                Unit unit = Unit.INSTANCE;
                return copy$default(this, null, null, null, null, it, null, 0, null, null, null, 0L, null, 0, null, false, null, null, false, 262127, null);
            }
        }
        return this;
    }

    public final PendingAsk resolveAnswered(UserAskAnswerSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.state != UserAskState.PENDING) {
            return null;
        }
        Iterable $this$mapIndexed$iv = this.questions;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$mapIndexed$iv, 10));
        int index$iv$iv = 0;
        for (Object item$iv$iv : $this$mapIndexed$iv) {
            int index$iv$iv2 = index$iv$iv + 1;
            if (index$iv$iv < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            UserAskQuestion q = (UserAskQuestion) item$iv$iv;
            destination$iv$iv.add(UserAskResolver.INSTANCE.answered(q, index$iv$iv, this.answers.get(index$iv$iv)));
            index$iv$iv = index$iv$iv2;
        }
        List entries = (List) destination$iv$iv;
        return copy$default(this, null, null, null, null, null, null, 0, UserAskState.ANSWERED, source, null, 0L, null, 0, UserAskResolver.INSTANCE.encode(entries), false, null, null, false, 253567, null);
    }

    public final PendingAsk resolveTimedOut() {
        if (this.state != UserAskState.PENDING) {
            return null;
        }
        int minutes = (!this.deferred || this.timeoutMinutes > 0) ? this.timeoutMinutes : 60;
        return copy$default(this, null, null, null, null, null, null, 0, UserAskState.TIMED_OUT, UserAskAnswerSource.TIMEOUT, null, 0L, null, 0, UserAskResolver.INSTANCE.encode(UserAskResolver.INSTANCE.resolveOnTimeout(this.questions, this.answers, this.submitted, minutes)), false, null, null, false, 253567, null);
    }

    public final PendingAsk resolveDismissed(UserAskDismissReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.state != UserAskState.PENDING) {
            return null;
        }
        return copy$default(this, null, null, null, null, null, null, 0, reason == UserAskDismissReason.STOPPED ? UserAskState.CANCELLED : UserAskState.DISMISSED, null, reason, 0L, null, 0, UserAskResolver.INSTANCE.encode(UserAskResolver.INSTANCE.dismissed(this.questions)), false, null, null, false, 253311, null);
    }

    public final List<UserAskResultStatus> getResultStatuses() {
        return UserAskResolver.INSTANCE.statuses(this.resultJson);
    }
}
