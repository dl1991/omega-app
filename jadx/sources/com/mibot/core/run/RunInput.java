package com.mibot.core.run;

import com.mibot.core.action.ConfirmChoice;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RunContracts.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/mibot/core/run/RunInput;", "", "Steer", "Redirect", "Answer", "Confirm", "HandBack", "Cancel", "Lcom/mibot/core/run/RunInput$Answer;", "Lcom/mibot/core/run/RunInput$Cancel;", "Lcom/mibot/core/run/RunInput$Confirm;", "Lcom/mibot/core/run/RunInput$HandBack;", "Lcom/mibot/core/run/RunInput$Redirect;", "Lcom/mibot/core/run/RunInput$Steer;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RunInput {

    /* JADX INFO: compiled from: RunContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/run/RunInput$Steer;", "Lcom/mibot/core/run/RunInput;", "messageId", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Steer implements RunInput {
        private final String messageId;
        private final String text;

        public static /* synthetic */ Steer copy$default(Steer steer, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = steer.messageId;
            }
            if ((i & 2) != 0) {
                str2 = steer.text;
            }
            return steer.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Steer copy(String messageId, String text) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Steer(messageId, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Steer)) {
                return false;
            }
            Steer steer = (Steer) other;
            return Intrinsics.areEqual(this.messageId, steer.messageId) && Intrinsics.areEqual(this.text, steer.text);
        }

        public int hashCode() {
            return (this.messageId.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Steer(messageId=" + this.messageId + ", text=" + this.text + ")";
        }

        public Steer(String messageId, String text) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.messageId = messageId;
            this.text = text;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: RunContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/run/RunInput$Redirect;", "Lcom/mibot/core/run/RunInput;", "messageId", "", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getText", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Redirect implements RunInput {
        private final String messageId;
        private final String text;

        public static /* synthetic */ Redirect copy$default(Redirect redirect, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = redirect.messageId;
            }
            if ((i & 2) != 0) {
                str2 = redirect.text;
            }
            return redirect.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Redirect copy(String messageId, String text) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Redirect(messageId, text);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Redirect)) {
                return false;
            }
            Redirect redirect = (Redirect) other;
            return Intrinsics.areEqual(this.messageId, redirect.messageId) && Intrinsics.areEqual(this.text, redirect.text);
        }

        public int hashCode() {
            return (this.messageId.hashCode() * 31) + this.text.hashCode();
        }

        public String toString() {
            return "Redirect(messageId=" + this.messageId + ", text=" + this.text + ")";
        }

        public Redirect(String messageId, String text) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.messageId = messageId;
            this.text = text;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: RunContracts.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/core/run/RunInput$Answer;", "Lcom/mibot/core/run/RunInput;", "text", "", "askId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAskId", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Answer implements RunInput {
        private final String askId;
        private final String text;

        public static /* synthetic */ Answer copy$default(Answer answer, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = answer.text;
            }
            if ((i & 2) != 0) {
                str2 = answer.askId;
            }
            return answer.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAskId() {
            return this.askId;
        }

        public final Answer copy(String text, String askId) {
            Intrinsics.checkNotNullParameter(text, "text");
            return new Answer(text, askId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Answer)) {
                return false;
            }
            Answer answer = (Answer) other;
            return Intrinsics.areEqual(this.text, answer.text) && Intrinsics.areEqual(this.askId, answer.askId);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + (this.askId == null ? 0 : this.askId.hashCode());
        }

        public String toString() {
            return "Answer(text=" + this.text + ", askId=" + this.askId + ")";
        }

        public Answer(String text, String askId) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.askId = askId;
        }

        public /* synthetic */ Answer(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        public final String getAskId() {
            return this.askId;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: RunContracts.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/run/RunInput$Confirm;", "Lcom/mibot/core/run/RunInput;", "choice", "Lcom/mibot/core/action/ConfirmChoice;", "askId", "", "<init>", "(Lcom/mibot/core/action/ConfirmChoice;Ljava/lang/String;)V", "getChoice", "()Lcom/mibot/core/action/ConfirmChoice;", "getAskId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Confirm implements RunInput {
        private final String askId;
        private final ConfirmChoice choice;

        public static /* synthetic */ Confirm copy$default(Confirm confirm, ConfirmChoice confirmChoice, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                confirmChoice = confirm.choice;
            }
            if ((i & 2) != 0) {
                str = confirm.askId;
            }
            return confirm.copy(confirmChoice, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ConfirmChoice getChoice() {
            return this.choice;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAskId() {
            return this.askId;
        }

        public final Confirm copy(ConfirmChoice choice, String askId) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            return new Confirm(choice, askId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Confirm)) {
                return false;
            }
            Confirm confirm = (Confirm) other;
            return this.choice == confirm.choice && Intrinsics.areEqual(this.askId, confirm.askId);
        }

        public int hashCode() {
            return (this.choice.hashCode() * 31) + (this.askId == null ? 0 : this.askId.hashCode());
        }

        public String toString() {
            return "Confirm(choice=" + this.choice + ", askId=" + this.askId + ")";
        }

        public Confirm(ConfirmChoice choice, String askId) {
            Intrinsics.checkNotNullParameter(choice, "choice");
            this.choice = choice;
            this.askId = askId;
        }

        public /* synthetic */ Confirm(ConfirmChoice confirmChoice, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(confirmChoice, (i & 2) != 0 ? null : str);
        }

        public final String getAskId() {
            return this.askId;
        }

        public final ConfirmChoice getChoice() {
            return this.choice;
        }
    }

    /* JADX INFO: compiled from: RunContracts.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/core/run/RunInput$HandBack;", "Lcom/mibot/core/run/RunInput;", "result", "Lcom/mibot/core/tool/HandBack;", "askId", "", "<init>", "(Lcom/mibot/core/tool/HandBack;Ljava/lang/String;)V", "getResult", "()Lcom/mibot/core/tool/HandBack;", "getAskId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class HandBack implements RunInput {
        private final String askId;
        private final com.mibot.core.tool.HandBack result;

        public static /* synthetic */ HandBack copy$default(HandBack handBack, com.mibot.core.tool.HandBack handBack2, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                handBack2 = handBack.result;
            }
            if ((i & 2) != 0) {
                str = handBack.askId;
            }
            return handBack.copy(handBack2, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final com.mibot.core.tool.HandBack getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAskId() {
            return this.askId;
        }

        public final HandBack copy(com.mibot.core.tool.HandBack result, String askId) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new HandBack(result, askId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandBack)) {
                return false;
            }
            HandBack handBack = (HandBack) other;
            return Intrinsics.areEqual(this.result, handBack.result) && Intrinsics.areEqual(this.askId, handBack.askId);
        }

        public int hashCode() {
            return (this.result.hashCode() * 31) + (this.askId == null ? 0 : this.askId.hashCode());
        }

        public String toString() {
            return "HandBack(result=" + this.result + ", askId=" + this.askId + ")";
        }

        public HandBack(com.mibot.core.tool.HandBack result, String askId) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
            this.askId = askId;
        }

        public /* synthetic */ HandBack(com.mibot.core.tool.HandBack handBack, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(handBack, (i & 2) != 0 ? null : str);
        }

        public final String getAskId() {
            return this.askId;
        }

        public final com.mibot.core.tool.HandBack getResult() {
            return this.result;
        }
    }

    /* JADX INFO: compiled from: RunContracts.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/mibot/core/run/RunInput$Cancel;", "Lcom/mibot/core/run/RunInput;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Cancel implements RunInput {
        public static final Cancel INSTANCE = new Cancel();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Cancel)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -449741561;
        }

        public String toString() {
            return "Cancel";
        }

        private Cancel() {
        }
    }
}
