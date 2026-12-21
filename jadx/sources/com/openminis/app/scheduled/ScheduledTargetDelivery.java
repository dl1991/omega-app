package com.openminis.app.scheduled;

import com.mibot.cap.phone.shell.ShellService;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ScheduledTargetDelivery.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\"\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00102\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0007J\u001a\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0006H\u0002¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetDelivery;", "", "<init>", "()V", "resolveTarget", "Lkotlin/Pair;", "", "", "explicit", "session", "callerSession", "sentence", "d", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination;", "defaulted", ShellService.KEY_COPY_SUMMARY, "", "sessionName", "sid", ChatSearchUnits.TITLE, "Destination", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScheduledTargetDelivery {
    public static final int $stable = 0;
    public static final ScheduledTargetDelivery INSTANCE = new ScheduledTargetDelivery();

    private ScheduledTargetDelivery() {
    }

    public final Pair<String, Boolean> resolveTarget(String explicit, String session, String callerSession) {
        String e = explicit != null ? StringsKt.trim((CharSequence) explicit).toString() : null;
        String str = e;
        if (str == null || str.length() == 0) {
            return TuplesKt.to((session == null ? callerSession : session) != null ? "follow-up" : "new", true);
        }
        String lowerCase = e.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return TuplesKt.to(lowerCase, false);
    }

    /* JADX INFO: compiled from: ScheduledTargetDelivery.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination;", "", "<init>", "()V", "kind", "", "getKind", "()Ljava/lang/String;", "FollowUp", "NewChat", "Rerun", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination$FollowUp;", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination$NewChat;", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination$Rerun;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Destination {
        public static final int $stable = 0;

        public /* synthetic */ Destination(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract String getKind();

        private Destination() {
        }

        /* JADX INFO: compiled from: ScheduledTargetDelivery.kt */
        @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\fR\u0014\u0010\r\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination$FollowUp;", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination;", "sessionId", "", ChatSearchUnits.TITLE, "isCallerSession", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getSessionId", "()Ljava/lang/String;", "getTitle", "()Z", "kind", "getKind", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class FollowUp extends Destination {
            public static final int $stable = 0;
            private final boolean isCallerSession;
            private final String kind;
            private final String sessionId;
            private final String title;

            public static /* synthetic */ FollowUp copy$default(FollowUp followUp, String str, String str2, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = followUp.sessionId;
                }
                if ((i & 2) != 0) {
                    str2 = followUp.title;
                }
                if ((i & 4) != 0) {
                    z = followUp.isCallerSession;
                }
                return followUp.copy(str, str2, z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final boolean getIsCallerSession() {
                return this.isCallerSession;
            }

            public final FollowUp copy(String sessionId, String title, boolean isCallerSession) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                return new FollowUp(sessionId, title, isCallerSession);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof FollowUp)) {
                    return false;
                }
                FollowUp followUp = (FollowUp) other;
                return Intrinsics.areEqual(this.sessionId, followUp.sessionId) && Intrinsics.areEqual(this.title, followUp.title) && this.isCallerSession == followUp.isCallerSession;
            }

            public int hashCode() {
                return (((this.sessionId.hashCode() * 31) + (this.title == null ? 0 : this.title.hashCode())) * 31) + Boolean.hashCode(this.isCallerSession);
            }

            public String toString() {
                return "FollowUp(sessionId=" + this.sessionId + ", title=" + this.title + ", isCallerSession=" + this.isCallerSession + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FollowUp(String sessionId, String title, boolean isCallerSession) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                this.sessionId = sessionId;
                this.title = title;
                this.isCallerSession = isCallerSession;
                this.kind = "follow-up";
            }

            public final String getSessionId() {
                return this.sessionId;
            }

            public final String getTitle() {
                return this.title;
            }

            public final boolean isCallerSession() {
                return this.isCallerSession;
            }

            @Override // com.openminis.app.scheduled.ScheduledTargetDelivery.Destination
            public String getKind() {
                return this.kind;
            }
        }

        /* JADX INFO: compiled from: ScheduledTargetDelivery.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination$NewChat;", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination;", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "kind", "getKind", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NewChat extends Destination {
            public static final int $stable = 0;
            private final String kind;
            private final String label;

            public static /* synthetic */ NewChat copy$default(NewChat newChat, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = newChat.label;
                }
                return newChat.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            public final NewChat copy(String label) {
                return new NewChat(label);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NewChat) && Intrinsics.areEqual(this.label, ((NewChat) other).label);
            }

            public int hashCode() {
                if (this.label == null) {
                    return 0;
                }
                return this.label.hashCode();
            }

            public String toString() {
                return "NewChat(label=" + this.label + ")";
            }

            public NewChat(String label) {
                super(null);
                this.label = label;
                this.kind = "new";
            }

            public final String getLabel() {
                return this.label;
            }

            @Override // com.openminis.app.scheduled.ScheduledTargetDelivery.Destination
            public String getKind() {
                return this.kind;
            }
        }

        /* JADX INFO: compiled from: ScheduledTargetDelivery.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u00020\u0003X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination$Rerun;", "Lcom/openminis/app/scheduled/ScheduledTargetDelivery$Destination;", "sessionId", "", "messageId", ChatSearchUnits.TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getMessageId", "getTitle", "kind", "getKind", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Rerun extends Destination {
            public static final int $stable = 0;
            private final String kind;
            private final String messageId;
            private final String sessionId;
            private final String title;

            public static /* synthetic */ Rerun copy$default(Rerun rerun, String str, String str2, String str3, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = rerun.sessionId;
                }
                if ((i & 2) != 0) {
                    str2 = rerun.messageId;
                }
                if ((i & 4) != 0) {
                    str3 = rerun.title;
                }
                return rerun.copy(str, str2, str3);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getSessionId() {
                return this.sessionId;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getMessageId() {
                return this.messageId;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getTitle() {
                return this.title;
            }

            public final Rerun copy(String sessionId, String messageId, String title) {
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                return new Rerun(sessionId, messageId, title);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Rerun)) {
                    return false;
                }
                Rerun rerun = (Rerun) other;
                return Intrinsics.areEqual(this.sessionId, rerun.sessionId) && Intrinsics.areEqual(this.messageId, rerun.messageId) && Intrinsics.areEqual(this.title, rerun.title);
            }

            public int hashCode() {
                return (((this.sessionId.hashCode() * 31) + this.messageId.hashCode()) * 31) + (this.title == null ? 0 : this.title.hashCode());
            }

            public String toString() {
                return "Rerun(sessionId=" + this.sessionId + ", messageId=" + this.messageId + ", title=" + this.title + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Rerun(String sessionId, String messageId, String title) {
                super(null);
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                Intrinsics.checkNotNullParameter(messageId, "messageId");
                this.sessionId = sessionId;
                this.messageId = messageId;
                this.title = title;
                this.kind = "rerun";
            }

            public final String getMessageId() {
                return this.messageId;
            }

            public final String getSessionId() {
                return this.sessionId;
            }

            public final String getTitle() {
                return this.title;
            }

            @Override // com.openminis.app.scheduled.ScheduledTargetDelivery.Destination
            public String getKind() {
                return this.kind;
            }
        }
    }

    public final String sentence(Destination d, boolean defaulted) {
        String str;
        String it;
        Intrinsics.checkNotNullParameter(d, "d");
        String str2 = "";
        if (d instanceof Destination.FollowUp) {
            String name = sessionName(((Destination.FollowUp) d).getSessionId(), ((Destination.FollowUp) d).getTitle());
            if (((Destination.FollowUp) d).isCallerSession()) {
                return "Delivery: each fire runs as a new turn IN THIS CHAT (" + name + ")." + (defaulted ? " --target defaulted to follow-up because this command ran inside a chat; to use a separate chat instead, delete this task and re-create it with --target new." : "");
            }
            return "Delivery: each fire runs as a new turn in ANOTHER chat (" + name + "), NOT in this conversation. If the result should come back here, delete this task and re-create it without --session.";
        }
        if (d instanceof Destination.NewChat) {
            String it2 = ((Destination.NewChat) d).getLabel();
            if (it2 != null) {
                if (StringsKt.isBlank(it2)) {
                    it2 = null;
                }
                if (it2 != null && (it = " titled “Scheduled · " + it2 + "”") != null) {
                    str2 = it;
                }
            }
            String titled = str2;
            if (defaulted) {
                str = " --target defaulted to new because no chat was running this command.";
            } else {
                str = " If the user wanted it in this chat, delete this task and re-create it with --target follow-up.";
            }
            return "Delivery: each fire opens a NEW, separate chat" + titled + "; the result will NOT appear in this conversation." + str;
        }
        if (d instanceof Destination.Rerun) {
            return "Delivery: each fire RE-RUNS user message " + StringsKt.take(((Destination.Rerun) d).getMessageId(), 8) + " in " + sessionName(((Destination.Rerun) d).getSessionId(), ((Destination.Rerun) d).getTitle()) + ": the existing reply is regenerated, and no new prompt is added.";
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Map<String, Object> summary(Destination d, boolean defaulted) {
        Intrinsics.checkNotNullParameter(d, "d");
        LinkedHashMap out = MapsKt.linkedMapOf(TuplesKt.to("target", d.getKind()), TuplesKt.to("defaulted", Boolean.valueOf(defaulted)));
        if (d instanceof Destination.FollowUp) {
            out.put("sessionId", ((Destination.FollowUp) d).getSessionId());
            out.put("isThisChat", Boolean.valueOf(((Destination.FollowUp) d).isCallerSession()));
            String it = ((Destination.FollowUp) d).getTitle();
            if (it != null) {
                out.put("sessionTitle", it);
            }
        } else if (d instanceof Destination.NewChat) {
            String it2 = ((Destination.NewChat) d).getLabel();
            if (it2 != null) {
                if (StringsKt.isBlank(it2)) {
                    it2 = null;
                }
                if (it2 != null) {
                    out.put("newChatTitle", "Scheduled · " + it2);
                }
            }
        } else {
            if (!(d instanceof Destination.Rerun)) {
                throw new NoWhenBranchMatchedException();
            }
            out.put("sessionId", ((Destination.Rerun) d).getSessionId());
            out.put("messageId", ((Destination.Rerun) d).getMessageId());
            String it3 = ((Destination.Rerun) d).getTitle();
            if (it3 != null) {
                out.put("sessionTitle", it3);
            }
        }
        return out;
    }

    private final String sessionName(String sid, String title) {
        StringBuilder sbAppend;
        String str = title;
        if (str == null || str.length() == 0) {
            sbAppend = new StringBuilder().append("session ").append(StringsKt.take(sid, 8));
        } else {
            sbAppend = new StringBuilder().append("session ").append(StringsKt.take(sid, 8)).append(" “").append(title).append("”");
        }
        return sbAppend.toString();
    }
}
