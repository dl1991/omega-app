package com.openminis.app.agent.userask;

import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0016\u001a\u00020\bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/openminis/app/agent/userask/UserAskResultEntry;", "", "index", "", NotificationCompat.CATEGORY_STATUS, "Lcom/openminis/app/agent/userask/UserAskResultStatus;", "answer", "", "", AppsAfterTask.KEY_NOTE, "suggestion", "<init>", "(ILcom/openminis/app/agent/userask/UserAskResultStatus;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getIndex", "()I", "getStatus", "()Lcom/openminis/app/agent/userask/UserAskResultStatus;", "getAnswer", "()Ljava/util/List;", "getNote", "()Ljava/lang/String;", "getSuggestion", "toJson", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskResultEntry {
    public static final int $stable = 8;
    private final List<String> answer;
    private final int index;
    private final String note;
    private final UserAskResultStatus status;
    private final String suggestion;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserAskResultEntry copy$default(UserAskResultEntry userAskResultEntry, int i, UserAskResultStatus userAskResultStatus, List list, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = userAskResultEntry.index;
        }
        if ((i2 & 2) != 0) {
            userAskResultStatus = userAskResultEntry.status;
        }
        UserAskResultStatus userAskResultStatus2 = userAskResultStatus;
        if ((i2 & 4) != 0) {
            list = userAskResultEntry.answer;
        }
        List list2 = list;
        if ((i2 & 8) != 0) {
            str = userAskResultEntry.note;
        }
        String str3 = str;
        if ((i2 & 16) != 0) {
            str2 = userAskResultEntry.suggestion;
        }
        return userAskResultEntry.copy(i, userAskResultStatus2, list2, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final UserAskResultStatus getStatus() {
        return this.status;
    }

    public final List<String> component3() {
        return this.answer;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSuggestion() {
        return this.suggestion;
    }

    public final UserAskResultEntry copy(int index, UserAskResultStatus status, List<String> answer, String note, String suggestion) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new UserAskResultEntry(index, status, answer, note, suggestion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskResultEntry)) {
            return false;
        }
        UserAskResultEntry userAskResultEntry = (UserAskResultEntry) other;
        return this.index == userAskResultEntry.index && this.status == userAskResultEntry.status && Intrinsics.areEqual(this.answer, userAskResultEntry.answer) && Intrinsics.areEqual(this.note, userAskResultEntry.note) && Intrinsics.areEqual(this.suggestion, userAskResultEntry.suggestion);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.index) * 31) + this.status.hashCode()) * 31) + (this.answer == null ? 0 : this.answer.hashCode())) * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + (this.suggestion != null ? this.suggestion.hashCode() : 0);
    }

    public String toString() {
        return "UserAskResultEntry(index=" + this.index + ", status=" + this.status + ", answer=" + this.answer + ", note=" + this.note + ", suggestion=" + this.suggestion + ")";
    }

    public UserAskResultEntry(int index, UserAskResultStatus status, List<String> list, String note, String suggestion) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.index = index;
        this.status = status;
        this.answer = list;
        this.note = note;
        this.suggestion = suggestion;
    }

    public /* synthetic */ UserAskResultEntry(int i, UserAskResultStatus userAskResultStatus, List list, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, userAskResultStatus, (i2 & 4) != 0 ? null : list, (i2 & 8) != 0 ? null : str, (i2 & 16) != 0 ? null : str2);
    }

    public final int getIndex() {
        return this.index;
    }

    public final UserAskResultStatus getStatus() {
        return this.status;
    }

    public final List<String> getAnswer() {
        return this.answer;
    }

    public final String getNote() {
        return this.note;
    }

    public final String getSuggestion() {
        return this.suggestion;
    }

    public final String toJson() {
        StringBuilder $this$toJson_u24lambda_u245 = new StringBuilder();
        $this$toJson_u24lambda_u245.append(AbstractJsonLexerKt.BEGIN_OBJ);
        Ref.BooleanRef first = new Ref.BooleanRef();
        first.element = true;
        List<String> list = this.answer;
        if (list != null) {
            toJson$lambda$5$key(first, $this$toJson_u24lambda_u245, "answer");
            if (list.size() == 1) {
                $this$toJson_u24lambda_u245.append(JSONObject.quote(list.get(0)));
            } else {
                $this$toJson_u24lambda_u245.append(CollectionsKt.joinToString$default(list, ",", "[", "]", 0, null, new Function1() { // from class: com.openminis.app.agent.userask.UserAskResultEntry$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return UserAskResultEntry.toJson$lambda$5$lambda$1$lambda$0((String) obj);
                    }
                }, 24, null));
            }
        }
        String it = this.suggestion;
        if (it != null) {
            toJson$lambda$5$key(first, $this$toJson_u24lambda_u245, "default");
            $this$toJson_u24lambda_u245.append(JSONObject.quote(it));
        }
        toJson$lambda$5$key(first, $this$toJson_u24lambda_u245, "i");
        $this$toJson_u24lambda_u245.append(this.index);
        String it2 = this.note;
        if (it2 != null) {
            if (!(it2.length() > 0)) {
                it2 = null;
            }
            if (it2 != null) {
                toJson$lambda$5$key(first, $this$toJson_u24lambda_u245, AppsAfterTask.KEY_NOTE);
                $this$toJson_u24lambda_u245.append(JSONObject.quote(it2));
            }
        }
        toJson$lambda$5$key(first, $this$toJson_u24lambda_u245, NotificationCompat.CATEGORY_STATUS);
        $this$toJson_u24lambda_u245.append(JSONObject.quote(this.status.getWire()));
        $this$toJson_u24lambda_u245.append(AbstractJsonLexerKt.END_OBJ);
        return $this$toJson_u24lambda_u245.toString();
    }

    private static final void toJson$lambda$5$key(Ref.BooleanRef first, StringBuilder $this_buildString, String k) {
        if (!first.element) {
            $this_buildString.append(AbstractJsonLexerKt.COMMA);
        }
        first.element = false;
        $this_buildString.append(JSONObject.quote(k)).append(AbstractJsonLexerKt.COLON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toJson$lambda$5$lambda$1$lambda$0(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        String strQuote = JSONObject.quote(s);
        Intrinsics.checkNotNullExpressionValue(strQuote, "quote(...)");
        return strQuote;
    }
}
