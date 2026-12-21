package com.openminis.app.mibot.mail;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011¢\u0006\u0002\u0010\u0013J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006 "}, d2 = {"Lcom/openminis/app/mibot/mail/FoundCode;", "", "code", "", "link", "messageId", MainScreenWatch.KEY_FROM, "subject", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getLink", "getMessageId", "getFrom", "getSubject", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FoundCode {
    public static final int $stable = 0;
    private final String code;
    private final String from;
    private final String link;
    private final String messageId;
    private final String subject;

    public static /* synthetic */ FoundCode copy$default(FoundCode foundCode, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = foundCode.code;
        }
        if ((i & 2) != 0) {
            str2 = foundCode.link;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = foundCode.messageId;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = foundCode.from;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = foundCode.subject;
        }
        return foundCode.copy(str, str6, str7, str8, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    public final FoundCode copy(String code, String link, String messageId, String from, String subject) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(subject, "subject");
        return new FoundCode(code, link, messageId, from, subject);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FoundCode)) {
            return false;
        }
        FoundCode foundCode = (FoundCode) other;
        return Intrinsics.areEqual(this.code, foundCode.code) && Intrinsics.areEqual(this.link, foundCode.link) && Intrinsics.areEqual(this.messageId, foundCode.messageId) && Intrinsics.areEqual(this.from, foundCode.from) && Intrinsics.areEqual(this.subject, foundCode.subject);
    }

    public int hashCode() {
        return ((((((((this.code == null ? 0 : this.code.hashCode()) * 31) + (this.link != null ? this.link.hashCode() : 0)) * 31) + this.messageId.hashCode()) * 31) + this.from.hashCode()) * 31) + this.subject.hashCode();
    }

    public String toString() {
        return "FoundCode(code=" + this.code + ", link=" + this.link + ", messageId=" + this.messageId + ", from=" + this.from + ", subject=" + this.subject + ")";
    }

    public FoundCode(String code, String link, String messageId, String from, String subject) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(subject, "subject");
        this.code = code;
        this.link = link;
        this.messageId = messageId;
        this.from = from;
        this.subject = subject;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Object obj = this.code;
        if (obj == null) {
            obj = JSONObject.NULL;
        }
        JSONObject jSONObjectPut = jSONObject.put("code", obj);
        Object obj2 = this.link;
        if (obj2 == null) {
            obj2 = JSONObject.NULL;
        }
        return jSONObjectPut.put("link", obj2).put("message_id", this.messageId).put(MainScreenWatch.KEY_FROM, this.from).put("subject", this.subject);
    }
}
