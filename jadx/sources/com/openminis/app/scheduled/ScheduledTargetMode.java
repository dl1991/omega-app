package com.openminis.app.scheduled;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: ScheduledTask.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\u0005\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetMode;", "", "<init>", "()V", "encode", "", "sessionIdOrNull", "getSessionIdOrNull", "()Ljava/lang/String;", "NewSession", "AppendToSession", "RerunMessage", "ChildOfCurrent", "Companion", "Lcom/openminis/app/scheduled/ScheduledTargetMode$AppendToSession;", "Lcom/openminis/app/scheduled/ScheduledTargetMode$ChildOfCurrent;", "Lcom/openminis/app/scheduled/ScheduledTargetMode$NewSession;", "Lcom/openminis/app/scheduled/ScheduledTargetMode$RerunMessage;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ScheduledTargetMode {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public /* synthetic */ ScheduledTargetMode(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetMode$NewSession;", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NewSession extends ScheduledTargetMode {
        public static final int $stable = 0;
        public static final NewSession INSTANCE = new NewSession();

        private NewSession() {
            super(null);
        }
    }

    private ScheduledTargetMode() {
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetMode$AppendToSession;", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AppendToSession extends ScheduledTargetMode {
        public static final int $stable = 0;
        private final String sessionId;

        public static /* synthetic */ AppendToSession copy$default(AppendToSession appendToSession, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appendToSession.sessionId;
            }
            return appendToSession.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final AppendToSession copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new AppendToSession(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AppendToSession) && Intrinsics.areEqual(this.sessionId, ((AppendToSession) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "AppendToSession(sessionId=" + this.sessionId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AppendToSession(String sessionId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetMode$RerunMessage;", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "sessionId", "", "messageId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getMessageId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class RerunMessage extends ScheduledTargetMode {
        public static final int $stable = 0;
        private final String messageId;
        private final String sessionId;

        public static /* synthetic */ RerunMessage copy$default(RerunMessage rerunMessage, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rerunMessage.sessionId;
            }
            if ((i & 2) != 0) {
                str2 = rerunMessage.messageId;
            }
            return rerunMessage.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        public final RerunMessage copy(String sessionId, String messageId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            return new RerunMessage(sessionId, messageId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RerunMessage)) {
                return false;
            }
            RerunMessage rerunMessage = (RerunMessage) other;
            return Intrinsics.areEqual(this.sessionId, rerunMessage.sessionId) && Intrinsics.areEqual(this.messageId, rerunMessage.messageId);
        }

        public int hashCode() {
            return (this.sessionId.hashCode() * 31) + this.messageId.hashCode();
        }

        public String toString() {
            return "RerunMessage(sessionId=" + this.sessionId + ", messageId=" + this.messageId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RerunMessage(String sessionId, String messageId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            this.sessionId = sessionId;
            this.messageId = messageId;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetMode$ChildOfCurrent;", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "sessionId", "", "<init>", "(Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ChildOfCurrent extends ScheduledTargetMode {
        public static final int $stable = 0;
        private final String sessionId;

        public static /* synthetic */ ChildOfCurrent copy$default(ChildOfCurrent childOfCurrent, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = childOfCurrent.sessionId;
            }
            return childOfCurrent.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        public final ChildOfCurrent copy(String sessionId) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            return new ChildOfCurrent(sessionId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChildOfCurrent) && Intrinsics.areEqual(this.sessionId, ((ChildOfCurrent) other).sessionId);
        }

        public int hashCode() {
            return this.sessionId.hashCode();
        }

        public String toString() {
            return "ChildOfCurrent(sessionId=" + this.sessionId + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChildOfCurrent(String sessionId) {
            super(null);
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            this.sessionId = sessionId;
        }

        public final String getSessionId() {
            return this.sessionId;
        }
    }

    public final String encode() {
        if (Intrinsics.areEqual(this, NewSession.INSTANCE)) {
            return "NEW_SESSION";
        }
        if (this instanceof AppendToSession) {
            return "APPEND_TO:" + ((AppendToSession) this).getSessionId();
        }
        if (this instanceof RerunMessage) {
            return "RERUN:" + ((RerunMessage) this).getSessionId() + ":" + ((RerunMessage) this).getMessageId();
        }
        if (!(this instanceof ChildOfCurrent)) {
            throw new NoWhenBranchMatchedException();
        }
        return "CHILD_OF:" + ((ChildOfCurrent) this).getSessionId();
    }

    public final String getSessionIdOrNull() {
        if (Intrinsics.areEqual(this, NewSession.INSTANCE)) {
            return null;
        }
        if (this instanceof AppendToSession) {
            return ((AppendToSession) this).getSessionId();
        }
        if (this instanceof RerunMessage) {
            return ((RerunMessage) this).getSessionId();
        }
        if (this instanceof ChildOfCurrent) {
            return ((ChildOfCurrent) this).getSessionId();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: compiled from: ScheduledTask.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetMode$Companion;", "", "<init>", "()V", "decode", "Lcom/openminis/app/scheduled/ScheduledTargetMode;", "raw", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ScheduledTargetMode decode(String raw) {
            String str = raw;
            if ((str == null || str.length() == 0) || Intrinsics.areEqual(raw, "NEW_SESSION")) {
                return NewSession.INSTANCE;
            }
            if (StringsKt.startsWith$default(raw, "APPEND_TO:", false, 2, (Object) null)) {
                return new AppendToSession(StringsKt.removePrefix(raw, (CharSequence) "APPEND_TO:"));
            }
            if (StringsKt.startsWith$default(raw, "CHILD_OF:", false, 2, (Object) null)) {
                return new ChildOfCurrent(StringsKt.removePrefix(raw, (CharSequence) "CHILD_OF:"));
            }
            if (StringsKt.startsWith$default(raw, "RERUN:", false, 2, (Object) null)) {
                String rest = StringsKt.removePrefix(raw, (CharSequence) "RERUN:");
                int idx = StringsKt.indexOf$default((CharSequence) rest, AbstractJsonLexerKt.COLON, 0, false, 6, (Object) null);
                if (idx > 0) {
                    String strSubstring = rest.substring(0, idx);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    String strSubstring2 = rest.substring(idx + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    return new RerunMessage(strSubstring, strSubstring2);
                }
            }
            return NewSession.INSTANCE;
        }
    }
}
