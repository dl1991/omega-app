package com.openminis.app.mibot.mail;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015¢\u0006\u0002\u0010\u0017J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006&"}, d2 = {"Lcom/openminis/app/mibot/mail/MailMessage;", "", "id", "", MainScreenWatch.KEY_FROM, "subject", "date", "preview", "text", "html", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getFrom", "getSubject", "getDate", "getPreview", "getText", "getHtml", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MailMessage {
    public static final int $stable = 0;
    private final String date;
    private final String from;
    private final String html;
    private final String id;
    private final String preview;
    private final String subject;
    private final String text;

    public static /* synthetic */ MailMessage copy$default(MailMessage mailMessage, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mailMessage.id;
        }
        if ((i & 2) != 0) {
            str2 = mailMessage.from;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = mailMessage.subject;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = mailMessage.date;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = mailMessage.preview;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = mailMessage.text;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = mailMessage.html;
        }
        return mailMessage.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubject() {
        return this.subject;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPreview() {
        return this.preview;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getHtml() {
        return this.html;
    }

    public final MailMessage copy(String id, String from, String subject, String date, String preview, String text, String html) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(preview, "preview");
        return new MailMessage(id, from, subject, date, preview, text, html);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MailMessage)) {
            return false;
        }
        MailMessage mailMessage = (MailMessage) other;
        return Intrinsics.areEqual(this.id, mailMessage.id) && Intrinsics.areEqual(this.from, mailMessage.from) && Intrinsics.areEqual(this.subject, mailMessage.subject) && Intrinsics.areEqual(this.date, mailMessage.date) && Intrinsics.areEqual(this.preview, mailMessage.preview) && Intrinsics.areEqual(this.text, mailMessage.text) && Intrinsics.areEqual(this.html, mailMessage.html);
    }

    public int hashCode() {
        return (((((((((((this.id.hashCode() * 31) + this.from.hashCode()) * 31) + this.subject.hashCode()) * 31) + this.date.hashCode()) * 31) + this.preview.hashCode()) * 31) + (this.text == null ? 0 : this.text.hashCode())) * 31) + (this.html != null ? this.html.hashCode() : 0);
    }

    public String toString() {
        return "MailMessage(id=" + this.id + ", from=" + this.from + ", subject=" + this.subject + ", date=" + this.date + ", preview=" + this.preview + ", text=" + this.text + ", html=" + this.html + ")";
    }

    public MailMessage(String id, String from, String subject, String date, String preview, String text, String html) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(preview, "preview");
        this.id = id;
        this.from = from;
        this.subject = subject;
        this.date = date;
        this.preview = preview;
        this.text = text;
        this.html = html;
    }

    public final String getDate() {
        return this.date;
    }

    public final String getFrom() {
        return this.from;
    }

    public final String getHtml() {
        return this.html;
    }

    public final String getId() {
        return this.id;
    }

    public final String getPreview() {
        return this.preview;
    }

    public final String getSubject() {
        return this.subject;
    }

    public final String getText() {
        return this.text;
    }

    public final JSONObject toJson() {
        return new JSONObject().put("id", this.id).put(MainScreenWatch.KEY_FROM, this.from).put("subject", this.subject).put("date", this.date).put("preview", this.preview);
    }
}
