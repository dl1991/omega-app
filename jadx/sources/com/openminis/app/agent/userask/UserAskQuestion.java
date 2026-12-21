package com.openminis.app.agent.userask;

import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0002\u0010 Jl\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u000b2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0010HÖ\u0001J\t\u00102\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001bR\u0013\u0010#\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0006\u001a\u0004\b$\u0010\u0016¨\u00063"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskQuestion;", "", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Lcom/openminis/app/agent/userask/UserAskQuestionType;", "question", "", "header", "options", "", "Lcom/openminis/app/agent/userask/UserAskOption;", "multiSelect", "", "impact", "risk", "Lcom/openminis/app/agent/userask/UserAskRisk;", "defaultIndex", "", "<init>", "(Lcom/openminis/app/agent/userask/UserAskQuestionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Lcom/openminis/app/agent/userask/UserAskRisk;Ljava/lang/Integer;)V", "getType", "()Lcom/openminis/app/agent/userask/UserAskQuestionType;", "getQuestion", "()Ljava/lang/String;", "getHeader", "getOptions", "()Ljava/util/List;", "getMultiSelect", "()Z", "getImpact", "getRisk", "()Lcom/openminis/app/agent/userask/UserAskRisk;", "getDefaultIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "isOpenEnded", "timeoutSuggestion", "getTimeoutSuggestion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Lcom/openminis/app/agent/userask/UserAskQuestionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;Lcom/openminis/app/agent/userask/UserAskRisk;Ljava/lang/Integer;)Lcom/openminis/app/agent/userask/UserAskQuestion;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskQuestion {
    public static final int $stable = 8;
    private final Integer defaultIndex;
    private final String header;
    private final String impact;
    private final boolean multiSelect;
    private final List<UserAskOption> options;
    private final String question;
    private final UserAskRisk risk;
    private final UserAskQuestionType type;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final UserAskQuestionType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    public final List<UserAskOption> component4() {
        return this.options;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getMultiSelect() {
        return this.multiSelect;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImpact() {
        return this.impact;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UserAskRisk getRisk() {
        return this.risk;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getDefaultIndex() {
        return this.defaultIndex;
    }

    public final UserAskQuestion copy(UserAskQuestionType type, String question, String header, List<UserAskOption> options, boolean multiSelect, String impact, UserAskRisk risk, Integer defaultIndex) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(risk, "risk");
        return new UserAskQuestion(type, question, header, options, multiSelect, impact, risk, defaultIndex);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskQuestion)) {
            return false;
        }
        UserAskQuestion userAskQuestion = (UserAskQuestion) other;
        return this.type == userAskQuestion.type && Intrinsics.areEqual(this.question, userAskQuestion.question) && Intrinsics.areEqual(this.header, userAskQuestion.header) && Intrinsics.areEqual(this.options, userAskQuestion.options) && this.multiSelect == userAskQuestion.multiSelect && Intrinsics.areEqual(this.impact, userAskQuestion.impact) && this.risk == userAskQuestion.risk && Intrinsics.areEqual(this.defaultIndex, userAskQuestion.defaultIndex);
    }

    public int hashCode() {
        return (((((((((((((this.type.hashCode() * 31) + this.question.hashCode()) * 31) + (this.header == null ? 0 : this.header.hashCode())) * 31) + (this.options == null ? 0 : this.options.hashCode())) * 31) + Boolean.hashCode(this.multiSelect)) * 31) + (this.impact == null ? 0 : this.impact.hashCode())) * 31) + this.risk.hashCode()) * 31) + (this.defaultIndex != null ? this.defaultIndex.hashCode() : 0);
    }

    public String toString() {
        return "UserAskQuestion(type=" + this.type + ", question=" + this.question + ", header=" + this.header + ", options=" + this.options + ", multiSelect=" + this.multiSelect + ", impact=" + this.impact + ", risk=" + this.risk + ", defaultIndex=" + this.defaultIndex + ")";
    }

    public UserAskQuestion(UserAskQuestionType type, String question, String header, List<UserAskOption> list, boolean multiSelect, String impact, UserAskRisk risk, Integer defaultIndex) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(question, "question");
        Intrinsics.checkNotNullParameter(risk, "risk");
        this.type = type;
        this.question = question;
        this.header = header;
        this.options = list;
        this.multiSelect = multiSelect;
        this.impact = impact;
        this.risk = risk;
        this.defaultIndex = defaultIndex;
    }

    public /* synthetic */ UserAskQuestion(UserAskQuestionType userAskQuestionType, String str, String str2, List list, boolean z, String str3, UserAskRisk userAskRisk, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(userAskQuestionType, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : list, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? UserAskRisk.MEDIUM : userAskRisk, (i & 128) != 0 ? null : num);
    }

    public final UserAskQuestionType getType() {
        return this.type;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final String getHeader() {
        return this.header;
    }

    public final List<UserAskOption> getOptions() {
        return this.options;
    }

    public final boolean getMultiSelect() {
        return this.multiSelect;
    }

    public final String getImpact() {
        return this.impact;
    }

    public final UserAskRisk getRisk() {
        return this.risk;
    }

    public final Integer getDefaultIndex() {
        return this.defaultIndex;
    }

    public final boolean isOpenEnded() {
        if (this.type != UserAskQuestionType.OPTIONS) {
            return false;
        }
        List<UserAskOption> list = this.options;
        return list == null || list.isEmpty();
    }

    public final String getTimeoutSuggestion() {
        List<UserAskOption> list;
        if (this.type == UserAskQuestionType.OPTIONS && (list = this.options) != null) {
            if (list.isEmpty()) {
                list = null;
            }
            if (list != null) {
                Integer num = this.defaultIndex;
                if (num != null) {
                    int i = num.intValue();
                    if (i >= 0 && i < list.size()) {
                        return list.get(i).getLabel();
                    }
                }
                return list.get(0).getLabel();
            }
        }
        return null;
    }
}
