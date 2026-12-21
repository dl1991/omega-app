package com.openminis.app.mibot.mail;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: MailCore.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 #2\u00020\u0001:\u0001#B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u0012\u001a\n \u0014*\u0004\u0018\u00010\u00130\u0013¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006$"}, d2 = {"Lcom/openminis/app/mibot/mail/WatchRule;", "", "id", "", "mailbox", "fromContains", "subjectContains", "action", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getMailbox", "getFromContains", "getSubjectContains", "getAction", "getNote", "toJson", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "()Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class WatchRule {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String action;
    private final String fromContains;
    private final String id;
    private final String mailbox;
    private final String note;
    private final String subjectContains;

    public static /* synthetic */ WatchRule copy$default(WatchRule watchRule, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = watchRule.id;
        }
        if ((i & 2) != 0) {
            str2 = watchRule.mailbox;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = watchRule.fromContains;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = watchRule.subjectContains;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = watchRule.action;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = watchRule.note;
        }
        return watchRule.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMailbox() {
        return this.mailbox;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFromContains() {
        return this.fromContains;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubjectContains() {
        return this.subjectContains;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    public final WatchRule copy(String id, String mailbox, String fromContains, String subjectContains, String action, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mailbox, "mailbox");
        Intrinsics.checkNotNullParameter(fromContains, "fromContains");
        Intrinsics.checkNotNullParameter(subjectContains, "subjectContains");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(note, "note");
        return new WatchRule(id, mailbox, fromContains, subjectContains, action, note);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchRule)) {
            return false;
        }
        WatchRule watchRule = (WatchRule) other;
        return Intrinsics.areEqual(this.id, watchRule.id) && Intrinsics.areEqual(this.mailbox, watchRule.mailbox) && Intrinsics.areEqual(this.fromContains, watchRule.fromContains) && Intrinsics.areEqual(this.subjectContains, watchRule.subjectContains) && Intrinsics.areEqual(this.action, watchRule.action) && Intrinsics.areEqual(this.note, watchRule.note);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.mailbox.hashCode()) * 31) + this.fromContains.hashCode()) * 31) + this.subjectContains.hashCode()) * 31) + this.action.hashCode()) * 31) + this.note.hashCode();
    }

    public String toString() {
        return "WatchRule(id=" + this.id + ", mailbox=" + this.mailbox + ", fromContains=" + this.fromContains + ", subjectContains=" + this.subjectContains + ", action=" + this.action + ", note=" + this.note + ")";
    }

    public WatchRule(String id, String mailbox, String fromContains, String subjectContains, String action, String note) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mailbox, "mailbox");
        Intrinsics.checkNotNullParameter(fromContains, "fromContains");
        Intrinsics.checkNotNullParameter(subjectContains, "subjectContains");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(note, "note");
        this.id = id;
        this.mailbox = mailbox;
        this.fromContains = fromContains;
        this.subjectContains = subjectContains;
        this.action = action;
        this.note = note;
    }

    public final String getAction() {
        return this.action;
    }

    public final String getFromContains() {
        return this.fromContains;
    }

    public final String getId() {
        return this.id;
    }

    public final String getMailbox() {
        return this.mailbox;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getSubjectContains() {
        return this.subjectContains;
    }

    /* JADX INFO: compiled from: MailCore.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/mail/WatchRule$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/mibot/mail/WatchRule;", "o", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WatchRule from(JSONObject o) {
            Intrinsics.checkNotNullParameter(o, "o");
            String strOptString = o.optString("id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            String strOptString2 = o.optString("mailbox");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            String strOptString3 = o.optString(MainScreenWatch.KEY_FROM);
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = o.optString("subject");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
            String strOptString5 = o.optString("action", "notify");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
            String strOptString6 = o.optString(AppsAfterTask.KEY_NOTE);
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            return new WatchRule(strOptString, strOptString2, strOptString3, strOptString4, strOptString5, strOptString6);
        }
    }

    public final JSONObject toJson() {
        return new JSONObject().put("id", this.id).put("mailbox", this.mailbox).put(MainScreenWatch.KEY_FROM, this.fromContains).put("subject", this.subjectContains).put("action", this.action).put(AppsAfterTask.KEY_NOTE, this.note);
    }
}
