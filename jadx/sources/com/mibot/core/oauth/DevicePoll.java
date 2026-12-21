package com.mibot.core.oauth;

import com.mibot.core.model.ModelError;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceCode.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/oauth/DevicePoll;", "", "Pending", "SlowDown", "Tokens", "Rejected", "Failed", "Lcom/mibot/core/oauth/DevicePoll$Failed;", "Lcom/mibot/core/oauth/DevicePoll$Pending;", "Lcom/mibot/core/oauth/DevicePoll$Rejected;", "Lcom/mibot/core/oauth/DevicePoll$SlowDown;", "Lcom/mibot/core/oauth/DevicePoll$Tokens;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface DevicePoll {

    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/oauth/DevicePoll$Pending;", "Lcom/mibot/core/oauth/DevicePoll;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Pending implements DevicePoll {
        public static final Pending INSTANCE = new Pending();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pending)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1398612460;
        }

        public String toString() {
            return "Pending";
        }

        private Pending() {
        }
    }

    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/oauth/DevicePoll$SlowDown;", "Lcom/mibot/core/oauth/DevicePoll;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SlowDown implements DevicePoll {
        public static final SlowDown INSTANCE = new SlowDown();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SlowDown)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -1806183066;
        }

        public String toString() {
            return "SlowDown";
        }

        private SlowDown() {
        }
    }

    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/oauth/DevicePoll$Tokens;", "Lcom/mibot/core/oauth/DevicePoll;", "tokens", "Lcom/mibot/core/oauth/OauthTokens;", "<init>", "(Lcom/mibot/core/oauth/OauthTokens;)V", "getTokens", "()Lcom/mibot/core/oauth/OauthTokens;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Tokens implements DevicePoll {
        private final OauthTokens tokens;

        public static /* synthetic */ Tokens copy$default(Tokens tokens, OauthTokens oauthTokens, int i, Object obj) {
            if ((i & 1) != 0) {
                oauthTokens = tokens.tokens;
            }
            return tokens.copy(oauthTokens);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OauthTokens getTokens() {
            return this.tokens;
        }

        public final Tokens copy(OauthTokens tokens) {
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            return new Tokens(tokens);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Tokens) && Intrinsics.areEqual(this.tokens, ((Tokens) other).tokens);
        }

        public int hashCode() {
            return this.tokens.hashCode();
        }

        public String toString() {
            return "Tokens(tokens=" + this.tokens + ")";
        }

        public Tokens(OauthTokens tokens) {
            Intrinsics.checkNotNullParameter(tokens, "tokens");
            this.tokens = tokens;
        }

        public final OauthTokens getTokens() {
            return this.tokens;
        }
    }

    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/mibot/core/oauth/DevicePoll$Rejected;", "Lcom/mibot/core/oauth/DevicePoll;", "code", "", "terminal", "", "<init>", "(Ljava/lang/String;Z)V", "getCode", "()Ljava/lang/String;", "getTerminal", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Rejected implements DevicePoll {
        private final String code;
        private final boolean terminal;

        public static /* synthetic */ Rejected copy$default(Rejected rejected, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rejected.code;
            }
            if ((i & 2) != 0) {
                z = rejected.terminal;
            }
            return rejected.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getTerminal() {
            return this.terminal;
        }

        public final Rejected copy(String code, boolean terminal) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new Rejected(code, terminal);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rejected)) {
                return false;
            }
            Rejected rejected = (Rejected) other;
            return Intrinsics.areEqual(this.code, rejected.code) && this.terminal == rejected.terminal;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + Boolean.hashCode(this.terminal);
        }

        public String toString() {
            return "Rejected(code=" + this.code + ", terminal=" + this.terminal + ")";
        }

        public Rejected(String code, boolean terminal) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
            this.terminal = terminal;
        }

        public final String getCode() {
            return this.code;
        }

        public final boolean getTerminal() {
            return this.terminal;
        }
    }

    /* JADX INFO: compiled from: DeviceCode.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/mibot/core/oauth/DevicePoll$Failed;", "Lcom/mibot/core/oauth/DevicePoll;", "error", "Lcom/mibot/core/model/ModelError;", "<init>", "(Lcom/mibot/core/model/ModelError;)V", "getError", "()Lcom/mibot/core/model/ModelError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Failed implements DevicePoll {
        private final ModelError error;

        public static /* synthetic */ Failed copy$default(Failed failed, ModelError modelError, int i, Object obj) {
            if ((i & 1) != 0) {
                modelError = failed.error;
            }
            return failed.copy(modelError);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ModelError getError() {
            return this.error;
        }

        public final Failed copy(ModelError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) other).error);
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        public String toString() {
            return "Failed(error=" + this.error + ")";
        }

        public Failed(ModelError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public final ModelError getError() {
            return this.error;
        }
    }
}
