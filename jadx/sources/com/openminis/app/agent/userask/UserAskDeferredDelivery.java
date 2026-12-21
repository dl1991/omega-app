package com.openminis.app.agent.userask;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskRecoveryCoordinator.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskDeferredDelivery;", "", "sessionId", "", "toolUseId", "resultJson", "answerMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getToolUseId", "getResultJson", "getAnswerMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskDeferredDelivery {
    public static final int $stable = 0;
    private final String answerMessage;
    private final String resultJson;
    private final String sessionId;
    private final String toolUseId;

    public static /* synthetic */ UserAskDeferredDelivery copy$default(UserAskDeferredDelivery userAskDeferredDelivery, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userAskDeferredDelivery.sessionId;
        }
        if ((i & 2) != 0) {
            str2 = userAskDeferredDelivery.toolUseId;
        }
        if ((i & 4) != 0) {
            str3 = userAskDeferredDelivery.resultJson;
        }
        if ((i & 8) != 0) {
            str4 = userAskDeferredDelivery.answerMessage;
        }
        return userAskDeferredDelivery.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getToolUseId() {
        return this.toolUseId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getResultJson() {
        return this.resultJson;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAnswerMessage() {
        return this.answerMessage;
    }

    public final UserAskDeferredDelivery copy(String sessionId, String toolUseId, String resultJson, String answerMessage) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(resultJson, "resultJson");
        return new UserAskDeferredDelivery(sessionId, toolUseId, resultJson, answerMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskDeferredDelivery)) {
            return false;
        }
        UserAskDeferredDelivery userAskDeferredDelivery = (UserAskDeferredDelivery) other;
        return Intrinsics.areEqual(this.sessionId, userAskDeferredDelivery.sessionId) && Intrinsics.areEqual(this.toolUseId, userAskDeferredDelivery.toolUseId) && Intrinsics.areEqual(this.resultJson, userAskDeferredDelivery.resultJson) && Intrinsics.areEqual(this.answerMessage, userAskDeferredDelivery.answerMessage);
    }

    public int hashCode() {
        return (((((this.sessionId.hashCode() * 31) + this.toolUseId.hashCode()) * 31) + this.resultJson.hashCode()) * 31) + (this.answerMessage == null ? 0 : this.answerMessage.hashCode());
    }

    public String toString() {
        return "UserAskDeferredDelivery(sessionId=" + this.sessionId + ", toolUseId=" + this.toolUseId + ", resultJson=" + this.resultJson + ", answerMessage=" + this.answerMessage + ")";
    }

    public UserAskDeferredDelivery(String sessionId, String toolUseId, String resultJson, String answerMessage) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(toolUseId, "toolUseId");
        Intrinsics.checkNotNullParameter(resultJson, "resultJson");
        this.sessionId = sessionId;
        this.toolUseId = toolUseId;
        this.resultJson = resultJson;
        this.answerMessage = answerMessage;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getToolUseId() {
        return this.toolUseId;
    }

    public final String getResultJson() {
        return this.resultJson;
    }

    public final String getAnswerMessage() {
        return this.answerMessage;
    }
}
