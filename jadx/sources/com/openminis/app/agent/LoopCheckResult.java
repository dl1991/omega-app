package com.openminis.app.agent;

import com.mibot.core.knowledge.AppKnowledgeDrafter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ToolLoopDetector.kt */
/* JADX INFO: loaded from: classes21.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/agent/LoopCheckResult;", "", "level", "Lcom/openminis/app/agent/Level;", "message", "", "warningKey", "<init>", "(Lcom/openminis/app/agent/Level;Ljava/lang/String;Ljava/lang/String;)V", "getLevel", "()Lcom/openminis/app/agent/Level;", "getMessage", "()Ljava/lang/String;", "getWarningKey", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LoopCheckResult {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LoopCheckResult NONE = new LoopCheckResult(Level.NONE, null, null, 6, null);
    private final Level level;
    private final String message;
    private final String warningKey;

    public static /* synthetic */ LoopCheckResult copy$default(LoopCheckResult loopCheckResult, Level level, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            level = loopCheckResult.level;
        }
        if ((i & 2) != 0) {
            str = loopCheckResult.message;
        }
        if ((i & 4) != 0) {
            str2 = loopCheckResult.warningKey;
        }
        return loopCheckResult.copy(level, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Level getLevel() {
        return this.level;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getWarningKey() {
        return this.warningKey;
    }

    public final LoopCheckResult copy(Level level, String message, String warningKey) {
        Intrinsics.checkNotNullParameter(level, "level");
        return new LoopCheckResult(level, message, warningKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoopCheckResult)) {
            return false;
        }
        LoopCheckResult loopCheckResult = (LoopCheckResult) other;
        return this.level == loopCheckResult.level && Intrinsics.areEqual(this.message, loopCheckResult.message) && Intrinsics.areEqual(this.warningKey, loopCheckResult.warningKey);
    }

    public int hashCode() {
        return (((this.level.hashCode() * 31) + (this.message == null ? 0 : this.message.hashCode())) * 31) + (this.warningKey != null ? this.warningKey.hashCode() : 0);
    }

    public String toString() {
        return "LoopCheckResult(level=" + this.level + ", message=" + this.message + ", warningKey=" + this.warningKey + ")";
    }

    public LoopCheckResult(Level level, String message, String warningKey) {
        Intrinsics.checkNotNullParameter(level, "level");
        this.level = level;
        this.message = message;
        this.warningKey = warningKey;
    }

    public /* synthetic */ LoopCheckResult(Level level, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(level, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
    }

    public final Level getLevel() {
        return this.level;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getWarningKey() {
        return this.warningKey;
    }

    /* JADX INFO: compiled from: ToolLoopDetector.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/LoopCheckResult$Companion;", "", "<init>", "()V", AppKnowledgeDrafter.NOTHING, "Lcom/openminis/app/agent/LoopCheckResult;", "getNONE", "()Lcom/openminis/app/agent/LoopCheckResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LoopCheckResult getNONE() {
            return LoopCheckResult.NONE;
        }
    }
}
