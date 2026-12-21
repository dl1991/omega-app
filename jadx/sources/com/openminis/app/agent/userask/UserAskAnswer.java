package com.openminis.app.agent.userask;

import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.uistate.UiStates;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskCore.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0019\u001a\u00020\u001aJ\u0016\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001aJ\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003JG\u0010#\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0004HÖ\u0001J\t\u0010'\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/openminis/app/agent/userask/UserAskAnswer;", "", UiStates.SELECTED, "", "", "otherText", "", AppsAfterTask.KEY_NOTE, "delegated", "", "confirmChoice", "Lcom/openminis/app/agent/userask/UserAskConfirmChoice;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZLcom/openminis/app/agent/userask/UserAskConfirmChoice;)V", "getSelected", "()Ljava/util/List;", "getOtherText", "()Ljava/lang/String;", "getNote", "getDelegated", "()Z", "getConfirmChoice", "()Lcom/openminis/app/agent/userask/UserAskConfirmChoice;", "withOtherText", "text", "q", "Lcom/openminis/app/agent/userask/UserAskQuestion;", "withOption", "i", "isComplete", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserAskAnswer {
    public static final int $stable = 8;
    private final UserAskConfirmChoice confirmChoice;
    private final boolean delegated;
    private final String note;
    private final String otherText;
    private final List<Integer> selected;

    /* JADX INFO: compiled from: UserAskCore.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAskQuestionType.values().length];
            try {
                iArr[UserAskQuestionType.CONFIRM.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAskQuestionType.OPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UserAskAnswer() {
        this(null, null, null, false, null, 31, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserAskAnswer copy$default(UserAskAnswer userAskAnswer, List list, String str, String str2, boolean z, UserAskConfirmChoice userAskConfirmChoice, int i, Object obj) {
        if ((i & 1) != 0) {
            list = userAskAnswer.selected;
        }
        if ((i & 2) != 0) {
            str = userAskAnswer.otherText;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            str2 = userAskAnswer.note;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            z = userAskAnswer.delegated;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            userAskConfirmChoice = userAskAnswer.confirmChoice;
        }
        return userAskAnswer.copy(list, str3, str4, z2, userAskConfirmChoice);
    }

    public final List<Integer> component1() {
        return this.selected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOtherText() {
        return this.otherText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getDelegated() {
        return this.delegated;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UserAskConfirmChoice getConfirmChoice() {
        return this.confirmChoice;
    }

    public final UserAskAnswer copy(List<Integer> selected, String otherText, String note, boolean delegated, UserAskConfirmChoice confirmChoice) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        return new UserAskAnswer(selected, otherText, note, delegated, confirmChoice);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserAskAnswer)) {
            return false;
        }
        UserAskAnswer userAskAnswer = (UserAskAnswer) other;
        return Intrinsics.areEqual(this.selected, userAskAnswer.selected) && Intrinsics.areEqual(this.otherText, userAskAnswer.otherText) && Intrinsics.areEqual(this.note, userAskAnswer.note) && this.delegated == userAskAnswer.delegated && this.confirmChoice == userAskAnswer.confirmChoice;
    }

    public int hashCode() {
        return (((((((this.selected.hashCode() * 31) + (this.otherText == null ? 0 : this.otherText.hashCode())) * 31) + (this.note == null ? 0 : this.note.hashCode())) * 31) + Boolean.hashCode(this.delegated)) * 31) + (this.confirmChoice != null ? this.confirmChoice.hashCode() : 0);
    }

    public String toString() {
        return "UserAskAnswer(selected=" + this.selected + ", otherText=" + this.otherText + ", note=" + this.note + ", delegated=" + this.delegated + ", confirmChoice=" + this.confirmChoice + ")";
    }

    public UserAskAnswer(List<Integer> selected, String otherText, String note, boolean delegated, UserAskConfirmChoice confirmChoice) {
        Intrinsics.checkNotNullParameter(selected, "selected");
        this.selected = selected;
        this.otherText = otherText;
        this.note = note;
        this.delegated = delegated;
        this.confirmChoice = confirmChoice;
    }

    public /* synthetic */ UserAskAnswer(List list, String str, String str2, boolean z, UserAskConfirmChoice userAskConfirmChoice, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z, (i & 16) == 0 ? userAskConfirmChoice : null);
    }

    public final List<Integer> getSelected() {
        return this.selected;
    }

    public final String getOtherText() {
        return this.otherText;
    }

    public final String getNote() {
        return this.note;
    }

    public final boolean getDelegated() {
        return this.delegated;
    }

    public final UserAskConfirmChoice getConfirmChoice() {
        return this.confirmChoice;
    }

    public final UserAskAnswer withOtherText(String text, UserAskQuestion q) {
        Intrinsics.checkNotNullParameter(q, "q");
        String str = text;
        boolean typed = !(str == null || StringsKt.isBlank(str));
        if (typed) {
            return q.getMultiSelect() ? copy$default(this, null, text, null, false, null, 21, null) : copy$default(this, CollectionsKt.emptyList(), text, null, false, null, 20, null);
        }
        return copy$default(this, null, text, null, false, null, 29, null);
    }

    public final UserAskAnswer withOption(int i, UserAskQuestion q) {
        Intrinsics.checkNotNullParameter(q, "q");
        if (q.getMultiSelect()) {
            return copy$default(this, this.selected.contains(Integer.valueOf(i)) ? CollectionsKt.minus(this.selected, Integer.valueOf(i)) : CollectionsKt.plus((Collection<? extends Integer>) this.selected, Integer.valueOf(i)), null, null, false, null, 22, null);
        }
        return copy$default(this, CollectionsKt.listOf(Integer.valueOf(i)), null, null, false, null, 20, null);
    }

    public final boolean isComplete(UserAskQuestion q) {
        Intrinsics.checkNotNullParameter(q, "q");
        switch (WhenMappings.$EnumSwitchMapping$0[q.getType().ordinal()]) {
            case 1:
                return this.confirmChoice != null;
            case 2:
                if (this.delegated) {
                    return true;
                }
                String str = this.otherText;
                String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
                return ((string == null || string.length() == 0) && this.selected.isEmpty()) ? false : true;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
