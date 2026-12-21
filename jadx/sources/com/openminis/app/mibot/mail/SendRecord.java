package com.openminis.app.mibot.mail;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 +2\u00020\u0001:\u0001+BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u0018\u001a\n \u001a*\u0004\u0018\u00010\u00190\u0019¢\u0006\u0002\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006,"}, d2 = {"Lcom/openminis/app/mibot/mail/SendRecord;", "", "id", "", MainScreenWatch.KEY_AT, "", "to", "subject", "text", "state", "detail", "kind", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getAt", "()J", "getTo", "getSubject", "getText", "getState", "getDetail", "getKind", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SendRecord {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long at;
    private final String detail;
    private final String id;
    private final String kind;
    private final String state;
    private final String subject;
    private final String text;
    private final String to;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getAt() {
        return this.at;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    public final SendRecord copy(String id, long at, String to, String subject, String text, String state, String detail, String kind) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new SendRecord(id, at, to, subject, text, state, detail, kind);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendRecord)) {
            return false;
        }
        SendRecord sendRecord = (SendRecord) other;
        return Intrinsics.areEqual(this.id, sendRecord.id) && this.at == sendRecord.at && Intrinsics.areEqual(this.to, sendRecord.to) && Intrinsics.areEqual(this.subject, sendRecord.subject) && Intrinsics.areEqual(this.text, sendRecord.text) && Intrinsics.areEqual(this.state, sendRecord.state) && Intrinsics.areEqual(this.detail, sendRecord.detail) && Intrinsics.areEqual(this.kind, sendRecord.kind);
    }

    public int hashCode() {
        return (((((((((((((this.id.hashCode() * 31) + Long.hashCode(this.at)) * 31) + this.to.hashCode()) * 31) + this.subject.hashCode()) * 31) + this.text.hashCode()) * 31) + this.state.hashCode()) * 31) + this.detail.hashCode()) * 31) + this.kind.hashCode();
    }

    public String toString() {
        return "SendRecord(id=" + this.id + ", at=" + this.at + ", to=" + this.to + ", subject=" + this.subject + ", text=" + this.text + ", state=" + this.state + ", detail=" + this.detail + ", kind=" + this.kind + ")";
    }

    public SendRecord(String id, long at, String to, String subject, String text, String state, String detail, String kind) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.id = id;
        this.at = at;
        this.to = to;
        this.subject = subject;
        this.text = text;
        this.state = state;
        this.detail = detail;
        this.kind = kind;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SendRecord(String str, long j, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        if ((i & 64) == 0) {
            str8 = str6;
        } else {
            str8 = "";
        }
        if ((i & 128) == 0) {
            str9 = str7;
        } else {
            str9 = "send";
        }
        this(str, j, str2, str3, str4, str5, str8, str9);
    }

    public final long getAt() {
        return this.at;
    }

    public final String getId() {
        return this.id;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTo() {
        return this.to;
    }

    public final String getDetail() {
        return this.detail;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getState() {
        return this.state;
    }

    public final JSONObject toJson() {
        return new JSONObject().put("id", this.id).put(MainScreenWatch.KEY_AT, this.at).put("to", this.to).put("subject", this.subject).put("text", this.text).put("state", this.state).put("detail", this.detail).put("kind", this.kind);
    }

    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/mail/SendRecord$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/mibot/mail/SendRecord;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SendRecord from(JSONObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            String strOptString = o.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            long jOptLong = o.optLong(MainScreenWatch.KEY_AT);
            String strOptString2 = o.optString("to");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = o.optString("subject");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = o.optString("text");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = o.optString("state");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            String strOptString6 = o.optString("detail");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            String strOptString7 = o.optString("kind", "send");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            return new SendRecord(strOptString, jOptLong, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6, strOptString7);
        }
    }
}
