package com.mibot.core.run;

import com.mibot.core.action.ConfirmChoice;
import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/core/run/ChannelInput;", "", "peer", "Lcom/mibot/core/run/ChannelPeer;", "getPeer", "()Lcom/mibot/core/run/ChannelPeer;", "Text", "Confirm", "Stop", "Lcom/mibot/core/run/ChannelInput$Confirm;", "Lcom/mibot/core/run/ChannelInput$Stop;", "Lcom/mibot/core/run/ChannelInput$Text;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ChannelInput {
    ChannelPeer getPeer();

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/mibot/core/run/ChannelInput$Text;", "Lcom/mibot/core/run/ChannelInput;", "peer", "Lcom/mibot/core/run/ChannelPeer;", "messageId", "", "text", "replyToAskId", "<init>", "(Lcom/mibot/core/run/ChannelPeer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPeer", "()Lcom/mibot/core/run/ChannelPeer;", "getMessageId", "()Ljava/lang/String;", "getText", "getReplyToAskId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Text implements ChannelInput {
        private final String messageId;
        private final ChannelPeer peer;
        private final String replyToAskId;
        private final String text;

        public static /* synthetic */ Text copy$default(Text text, ChannelPeer channelPeer, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                channelPeer = text.peer;
            }
            if ((i & 2) != 0) {
                str = text.messageId;
            }
            if ((i & 4) != 0) {
                str2 = text.text;
            }
            if ((i & 8) != 0) {
                str3 = text.replyToAskId;
            }
            return text.copy(channelPeer, str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChannelPeer getPeer() {
            return this.peer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReplyToAskId() {
            return this.replyToAskId;
        }

        public final Text copy(ChannelPeer peer, String messageId, String text, String replyToAskId) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new Text(peer, messageId, text, replyToAskId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.peer, text.peer) && Intrinsics.areEqual(this.messageId, text.messageId) && Intrinsics.areEqual(this.text, text.text) && Intrinsics.areEqual(this.replyToAskId, text.replyToAskId);
        }

        public int hashCode() {
            return (((((this.peer.hashCode() * 31) + this.messageId.hashCode()) * 31) + this.text.hashCode()) * 31) + (this.replyToAskId == null ? 0 : this.replyToAskId.hashCode());
        }

        public String toString() {
            return "Text(peer=" + this.peer + ", messageId=" + this.messageId + ", text=" + this.text + ", replyToAskId=" + this.replyToAskId + ")";
        }

        public Text(ChannelPeer peer, String messageId, String text, String replyToAskId) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.peer = peer;
            this.messageId = messageId;
            this.text = text;
            this.replyToAskId = replyToAskId;
        }

        public /* synthetic */ Text(ChannelPeer channelPeer, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(channelPeer, str, str2, (i & 8) != 0 ? null : str3);
        }

        public final String getMessageId() {
            return this.messageId;
        }

        @Override // com.mibot.core.run.ChannelInput
        public ChannelPeer getPeer() {
            return this.peer;
        }

        public final String getReplyToAskId() {
            return this.replyToAskId;
        }

        public final String getText() {
            return this.text;
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/run/ChannelInput$Confirm;", "Lcom/mibot/core/run/ChannelInput;", "peer", "Lcom/mibot/core/run/ChannelPeer;", "askId", "", "choice", "Lcom/mibot/core/action/ConfirmChoice;", "<init>", "(Lcom/mibot/core/run/ChannelPeer;Ljava/lang/String;Lcom/mibot/core/action/ConfirmChoice;)V", "getPeer", "()Lcom/mibot/core/run/ChannelPeer;", "getAskId", "()Ljava/lang/String;", "getChoice", "()Lcom/mibot/core/action/ConfirmChoice;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Confirm implements ChannelInput {
        private final String askId;
        private final ConfirmChoice choice;
        private final ChannelPeer peer;

        public static /* synthetic */ Confirm copy$default(Confirm confirm, ChannelPeer channelPeer, String str, ConfirmChoice confirmChoice, int i, Object obj) {
            if ((i & 1) != 0) {
                channelPeer = confirm.peer;
            }
            if ((i & 2) != 0) {
                str = confirm.askId;
            }
            if ((i & 4) != 0) {
                confirmChoice = confirm.choice;
            }
            return confirm.copy(channelPeer, str, confirmChoice);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChannelPeer getPeer() {
            return this.peer;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAskId() {
            return this.askId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ConfirmChoice getChoice() {
            return this.choice;
        }

        public final Confirm copy(ChannelPeer peer, String askId, ConfirmChoice choice) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(askId, "askId");
            Intrinsics.checkNotNullParameter(choice, "choice");
            return new Confirm(peer, askId, choice);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Confirm)) {
                return false;
            }
            Confirm confirm = (Confirm) other;
            return Intrinsics.areEqual(this.peer, confirm.peer) && Intrinsics.areEqual(this.askId, confirm.askId) && this.choice == confirm.choice;
        }

        public int hashCode() {
            return (((this.peer.hashCode() * 31) + this.askId.hashCode()) * 31) + this.choice.hashCode();
        }

        public String toString() {
            return "Confirm(peer=" + this.peer + ", askId=" + this.askId + ", choice=" + this.choice + ")";
        }

        public Confirm(ChannelPeer peer, String askId, ConfirmChoice choice) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(askId, "askId");
            Intrinsics.checkNotNullParameter(choice, "choice");
            this.peer = peer;
            this.askId = askId;
            this.choice = choice;
        }

        public final String getAskId() {
            return this.askId;
        }

        public final ConfirmChoice getChoice() {
            return this.choice;
        }

        @Override // com.mibot.core.run.ChannelInput
        public ChannelPeer getPeer() {
            return this.peer;
        }
    }

    /* JADX INFO: compiled from: Channel.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ$\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/run/ChannelInput$Stop;", "Lcom/mibot/core/run/ChannelInput;", "peer", "Lcom/mibot/core/run/ChannelPeer;", "runId", "Lcom/mibot/core/run/RunId;", "<init>", "(Lcom/mibot/core/run/ChannelPeer;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPeer", "()Lcom/mibot/core/run/ChannelPeer;", "getRunId-EeC5-jE", "()Ljava/lang/String;", "Ljava/lang/String;", "component1", "component2", "component2-EeC5-jE", "copy", "copy-cqIe8W0", "(Lcom/mibot/core/run/ChannelPeer;Ljava/lang/String;)Lcom/mibot/core/run/ChannelInput$Stop;", "equals", "", "other", "", "hashCode", "", "toString", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Stop implements ChannelInput {
        private final ChannelPeer peer;
        private final String runId;

        public /* synthetic */ Stop(ChannelPeer channelPeer, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(channelPeer, str);
        }

        /* JADX INFO: renamed from: copy-cqIe8W0$default, reason: not valid java name */
        public static /* synthetic */ Stop m8818copycqIe8W0$default(Stop stop, ChannelPeer channelPeer, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                channelPeer = stop.peer;
            }
            if ((i & 2) != 0) {
                str = stop.runId;
            }
            return stop.m8820copycqIe8W0(channelPeer, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ChannelPeer getPeer() {
            return this.peer;
        }

        /* JADX INFO: renamed from: component2-EeC5-jE, reason: not valid java name and from getter */
        public final String getRunId() {
            return this.runId;
        }

        /* JADX INFO: renamed from: copy-cqIe8W0, reason: not valid java name */
        public final Stop m8820copycqIe8W0(ChannelPeer peer, String runId) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(runId, "runId");
            return new Stop(peer, runId, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Stop)) {
                return false;
            }
            Stop stop = (Stop) other;
            return Intrinsics.areEqual(this.peer, stop.peer) && RunId.m8827equalsimpl0(this.runId, stop.runId);
        }

        public int hashCode() {
            return (this.peer.hashCode() * 31) + RunId.m8828hashCodeimpl(this.runId);
        }

        public String toString() {
            return "Stop(peer=" + this.peer + ", runId=" + RunId.m8829toStringimpl(this.runId) + ")";
        }

        private Stop(ChannelPeer peer, String runId) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            Intrinsics.checkNotNullParameter(runId, "runId");
            this.peer = peer;
            this.runId = runId;
        }

        @Override // com.mibot.core.run.ChannelInput
        public ChannelPeer getPeer() {
            return this.peer;
        }

        /* JADX INFO: renamed from: getRunId-EeC5-jE, reason: not valid java name */
        public final String m8821getRunIdEeC5jE() {
            return this.runId;
        }
    }
}
