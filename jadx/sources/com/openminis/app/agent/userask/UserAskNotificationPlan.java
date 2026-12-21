package com.openminis.app.agent.userask;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.location.LocationRequestCompat;
import androidx.window.reflection.WindowExtensionsConstants;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: UserAskNotificationPlan.kt */
/* JADX INFO: loaded from: classes22.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003'()B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005J\u0015\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u0007¢\u0006\u0002\u0010\u000eJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005J\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00070\u00162\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0005J-\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 ¢\u0006\u0002\u0010!J\u000e\u0010\"\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011J<\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskNotificationPlan;", "", "<init>", "()V", "MAX_ACTIONS", "", "ACTION_OTHER", "", "ACTION_CANCEL", "ACTION_ALLOW", "optionActionId", "index", "optionIndex", "actionId", "(Ljava/lang/String;)Ljava/lang/Integer;", "notifiedIndex", "ask", "Lcom/openminis/app/agent/userask/PendingAsk;", "(Lcom/openminis/app/agent/userask/PendingAsk;)Ljava/lang/Integer;", "tag", "requestId", "allTags", "", "questionCount", "content", "Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Content;", ChatSearchUnits.BODY, "indexToPost", "appInForeground", "", "enabled", "nowMs", "", "(Lcom/openminis/app/agent/userask/PendingAsk;ZZJ)Ljava/lang/Integer;", "alertsWithSound", "apply", "Lkotlin/Pair;", "Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Outcome;", "text", "Layout", "Content", "Outcome", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UserAskNotificationPlan {
    public static final int $stable = 0;
    public static final String ACTION_ALLOW = "confirm.allow";
    public static final String ACTION_CANCEL = "confirm.cancel";
    public static final String ACTION_OTHER = "other";
    public static final UserAskNotificationPlan INSTANCE = new UserAskNotificationPlan();
    public static final int MAX_ACTIONS = 3;

    private UserAskNotificationPlan() {
    }

    public final String optionActionId(int index) {
        return "opt:" + index;
    }

    public final Integer optionIndex(String actionId) {
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        if (StringsKt.startsWith$default(actionId, "opt:", false, 2, (Object) null)) {
            return StringsKt.toIntOrNull(StringsKt.removePrefix(actionId, (CharSequence) "opt:"));
        }
        return null;
    }

    public final Integer notifiedIndex(PendingAsk ask) {
        Object element$iv;
        Intrinsics.checkNotNullParameter(ask, "ask");
        Iterable $this$firstOrNull$iv = CollectionsKt.getIndices(ask.getQuestions());
        Iterator<Integer> it = $this$firstOrNull$iv.iterator();
        while (it.hasNext()) {
            element$iv = it.next();
            int it2 = ((Number) element$iv).intValue();
            if (!ask.getSubmitted().contains(Integer.valueOf(it2))) {
                return (Integer) element$iv;
            }
        }
        element$iv = null;
        return (Integer) element$iv;
    }

    public final String tag(String requestId, int index) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return "user-ask-" + requestId + "-q" + index;
    }

    public final List<String> allTags(String requestId, int questionCount) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Iterable $this$map$iv = RangesKt.until(0, Math.max(questionCount, 1));
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        Iterator<Integer> it = $this$map$iv.iterator();
        while (it.hasNext()) {
            int item$iv$iv = ((IntIterator) it).nextInt();
            destination$iv$iv.add(INSTANCE.tag(requestId, item$iv$iv));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: UserAskNotificationPlan.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Layout;", "", "<init>", "(Ljava/lang/String;I)V", "CONFIRM", "OPTIONS", "REPLY_ONLY", "OPEN_ONLY", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Layout {
        CONFIRM,
        OPTIONS,
        REPLY_ONLY,
        OPEN_ONLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Layout> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: UserAskNotificationPlan.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\t\u0010\u001f\u001a\u00020\u000bHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003JU\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017R\u0011\u0010\r\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017¨\u0006'"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Content;", "", "index", "", WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Layout;", "optionButtons", "", "textReply", "", ChatSearchUnits.BODY, "", "isApproval", "highRisk", "<init>", "(ILcom/openminis/app/agent/userask/UserAskNotificationPlan$Layout;Ljava/util/List;ZLjava/lang/String;ZZ)V", "getIndex", "()I", "getLayout", "()Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Layout;", "getOptionButtons", "()Ljava/util/List;", "getTextReply", "()Z", "getBody", "()Ljava/lang/String;", "getHighRisk", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Content {
        public static final int $stable = 8;
        private final String body;
        private final boolean highRisk;
        private final int index;
        private final boolean isApproval;
        private final Layout layout;
        private final List<Integer> optionButtons;
        private final boolean textReply;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Content copy$default(Content content, int i, Layout layout, List list, boolean z, String str, boolean z2, boolean z3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = content.index;
            }
            if ((i2 & 2) != 0) {
                layout = content.layout;
            }
            Layout layout2 = layout;
            if ((i2 & 4) != 0) {
                list = content.optionButtons;
            }
            List list2 = list;
            if ((i2 & 8) != 0) {
                z = content.textReply;
            }
            boolean z4 = z;
            if ((i2 & 16) != 0) {
                str = content.body;
            }
            String str2 = str;
            if ((i2 & 32) != 0) {
                z2 = content.isApproval;
            }
            boolean z5 = z2;
            if ((i2 & 64) != 0) {
                z3 = content.highRisk;
            }
            return content.copy(i, layout2, list2, z4, str2, z5, z3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getIndex() {
            return this.index;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Layout getLayout() {
            return this.layout;
        }

        public final List<Integer> component3() {
            return this.optionButtons;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getTextReply() {
            return this.textReply;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getIsApproval() {
            return this.isApproval;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getHighRisk() {
            return this.highRisk;
        }

        public final Content copy(int index, Layout layout, List<Integer> optionButtons, boolean textReply, String body, boolean isApproval, boolean highRisk) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(optionButtons, "optionButtons");
            Intrinsics.checkNotNullParameter(body, "body");
            return new Content(index, layout, optionButtons, textReply, body, isApproval, highRisk);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return this.index == content.index && this.layout == content.layout && Intrinsics.areEqual(this.optionButtons, content.optionButtons) && this.textReply == content.textReply && Intrinsics.areEqual(this.body, content.body) && this.isApproval == content.isApproval && this.highRisk == content.highRisk;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.index) * 31) + this.layout.hashCode()) * 31) + this.optionButtons.hashCode()) * 31) + Boolean.hashCode(this.textReply)) * 31) + this.body.hashCode()) * 31) + Boolean.hashCode(this.isApproval)) * 31) + Boolean.hashCode(this.highRisk);
        }

        public String toString() {
            return "Content(index=" + this.index + ", layout=" + this.layout + ", optionButtons=" + this.optionButtons + ", textReply=" + this.textReply + ", body=" + this.body + ", isApproval=" + this.isApproval + ", highRisk=" + this.highRisk + ")";
        }

        public Content(int index, Layout layout, List<Integer> optionButtons, boolean textReply, String body, boolean isApproval, boolean highRisk) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            Intrinsics.checkNotNullParameter(optionButtons, "optionButtons");
            Intrinsics.checkNotNullParameter(body, "body");
            this.index = index;
            this.layout = layout;
            this.optionButtons = optionButtons;
            this.textReply = textReply;
            this.body = body;
            this.isApproval = isApproval;
            this.highRisk = highRisk;
        }

        public /* synthetic */ Content(int i, Layout layout, List list, boolean z, String str, boolean z2, boolean z3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, layout, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? false : z, str, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? false : z3);
        }

        public final int getIndex() {
            return this.index;
        }

        public final Layout getLayout() {
            return this.layout;
        }

        public final List<Integer> getOptionButtons() {
            return this.optionButtons;
        }

        public final boolean getTextReply() {
            return this.textReply;
        }

        public final String getBody() {
            return this.body;
        }

        public final boolean isApproval() {
            return this.isApproval;
        }

        public final boolean getHighRisk() {
            return this.highRisk;
        }
    }

    public final Content content(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        Integer numNotifiedIndex = notifiedIndex(ask);
        if (numNotifiedIndex == null) {
            return null;
        }
        int i = numNotifiedIndex.intValue();
        UserAskQuestion q = ask.getQuestions().get(i);
        String body = body(ask, i);
        if (q.getType() == UserAskQuestionType.CONFIRM) {
            return new Content(i, Layout.CONFIRM, null, false, body, true, q.getRisk() == UserAskRisk.HIGH, 12, null);
        }
        List<UserAskOption> options = q.getOptions();
        if (options == null) {
            options = CollectionsKt.emptyList();
        }
        List<UserAskOption> list = options;
        if (q.getMultiSelect()) {
            return new Content(i, Layout.OPEN_ONLY, null, false, body, false, false, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
        }
        if (list.isEmpty()) {
            return new Content(i, Layout.REPLY_ONLY, null, true, body, false, false, 100, null);
        }
        if (list.size() + 1 <= 3) {
            return new Content(i, Layout.OPTIONS, CollectionsKt.toList(CollectionsKt.getIndices(list)), true, body, false, false, 96, null);
        }
        if (list.size() <= 3) {
            return new Content(i, Layout.OPTIONS, CollectionsKt.toList(CollectionsKt.getIndices(list)), false, body, false, false, LocationRequestCompat.QUALITY_LOW_POWER, null);
        }
        return new Content(i, Layout.OPEN_ONLY, null, false, body, false, false, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
    }

    public final String body(PendingAsk ask, int index) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        UserAskQuestion q = ask.getQuestions().get(index);
        String text = q.getType() == UserAskQuestionType.CONFIRM ? StringsKt.take(q.getQuestion(), 100) : q.getQuestion();
        if (ask.getQuestions().size() > 1) {
            return (index + 1) + "/" + ask.getQuestions().size() + ScheduledTaskDetailModel.CARD_SEPARATOR + text;
        }
        return text;
    }

    public final Integer indexToPost(PendingAsk ask, boolean appInForeground, boolean enabled, long nowMs) {
        Integer numNotifiedIndex;
        Intrinsics.checkNotNullParameter(ask, "ask");
        if (!enabled || appInForeground || ask.getState() != UserAskState.PENDING || ask.isExpired(nowMs) || (numNotifiedIndex = notifiedIndex(ask)) == null) {
            return null;
        }
        int i = numNotifiedIndex.intValue();
        Integer numValueOf = Integer.valueOf(i);
        int it = numValueOf.intValue();
        Integer notifiedIndex = ask.getNotifiedIndex();
        if (notifiedIndex == null || it != notifiedIndex.intValue()) {
            return numValueOf;
        }
        return null;
    }

    public final boolean alertsWithSound(PendingAsk ask) {
        Intrinsics.checkNotNullParameter(ask, "ask");
        return ask.getNotifiedIndex() == null;
    }

    /* JADX INFO: compiled from: UserAskNotificationPlan.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/agent/userask/UserAskNotificationPlan$Outcome;", "", "<init>", "(Ljava/lang/String;I)V", "ADVANCED", "COMPLETE", "REJECTED", "STALE", "NOT_FOUND", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Outcome {
        ADVANCED,
        COMPLETE,
        REJECTED,
        STALE,
        NOT_FOUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Outcome> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    public final Pair<PendingAsk, Outcome> apply(PendingAsk ask, int index, String actionId, String text, long nowMs) {
        UserAskAnswer answer;
        Intrinsics.checkNotNullParameter(ask, "ask");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        if (ask.getState() != UserAskState.PENDING || ask.isExpired(nowMs)) {
            return TuplesKt.to(ask, Outcome.STALE);
        }
        Integer numNotifiedIndex = notifiedIndex(ask);
        if (numNotifiedIndex == null || index != numNotifiedIndex.intValue()) {
            return TuplesKt.to(ask, Outcome.STALE);
        }
        UserAskQuestion q = ask.getQuestions().get(index);
        UserAskAnswer cur = ask.getAnswers().get(index);
        Integer opt = optionIndex(actionId);
        if (q.getType() == UserAskQuestionType.OPTIONS && !q.getMultiSelect() && opt != null) {
            List<UserAskOption> options = q.getOptions();
            if (options == null) {
                options = CollectionsKt.emptyList();
            }
            if (CollectionsKt.getIndices(options).contains(opt.intValue())) {
                answer = UserAskAnswer.copy$default(cur, CollectionsKt.listOf(opt), null, null, false, null, 20, null);
            } else {
                if (q.getType() != UserAskQuestionType.OPTIONS) {
                    if (q.getType() != UserAskQuestionType.CONFIRM) {
                        if (q.getType() == UserAskQuestionType.CONFIRM) {
                        }
                        return TuplesKt.to(ask, Outcome.REJECTED);
                    }
                    if (q.getType() == UserAskQuestionType.CONFIRM) {
                    }
                    return TuplesKt.to(ask, Outcome.REJECTED);
                }
                if (q.getType() != UserAskQuestionType.CONFIRM) {
                    if (q.getType() == UserAskQuestionType.CONFIRM) {
                    }
                    return TuplesKt.to(ask, Outcome.REJECTED);
                }
                if (q.getType() == UserAskQuestionType.CONFIRM) {
                }
                return TuplesKt.to(ask, Outcome.REJECTED);
            }
        } else if (q.getType() != UserAskQuestionType.OPTIONS && !q.getMultiSelect() && Intrinsics.areEqual(actionId, "other")) {
            String str = text;
            if (!(str == null || StringsKt.isBlank(str))) {
                answer = UserAskAnswer.copy$default(cur, CollectionsKt.emptyList(), StringsKt.take(StringsKt.trim((CharSequence) text).toString(), 1000), null, false, null, 20, null);
            } else {
                if (q.getType() != UserAskQuestionType.CONFIRM) {
                    if (q.getType() == UserAskQuestionType.CONFIRM) {
                    }
                    return TuplesKt.to(ask, Outcome.REJECTED);
                }
                if (q.getType() == UserAskQuestionType.CONFIRM) {
                }
                return TuplesKt.to(ask, Outcome.REJECTED);
            }
        } else if (q.getType() != UserAskQuestionType.CONFIRM && Intrinsics.areEqual(actionId, ACTION_ALLOW)) {
            answer = UserAskAnswer.copy$default(cur, null, null, null, false, UserAskConfirmChoice.APPROVE, 15, null);
        } else {
            if (q.getType() == UserAskQuestionType.CONFIRM || !Intrinsics.areEqual(actionId, ACTION_CANCEL)) {
                return TuplesKt.to(ask, Outcome.REJECTED);
            }
            answer = UserAskAnswer.copy$default(cur, null, null, null, false, UserAskConfirmChoice.DENY, 15, null);
        }
        Pair<PendingAsk, UserAskSubmitOutcome> pairSubmit = ask.setAnswer(answer, index).submit(index, nowMs);
        PendingAsk next = pairSubmit.component1();
        UserAskSubmitOutcome outcome = pairSubmit.component2();
        if (outcome instanceof UserAskSubmitOutcome.Advanced) {
            return TuplesKt.to(PendingAsk.INSTANCE.preselectRecommended(next, ((UserAskSubmitOutcome.Advanced) outcome).getTo()), Outcome.ADVANCED);
        }
        if (Intrinsics.areEqual(outcome, UserAskSubmitOutcome.Complete.INSTANCE)) {
            return TuplesKt.to(next, Outcome.COMPLETE);
        }
        if (Intrinsics.areEqual(outcome, UserAskSubmitOutcome.Rejected.INSTANCE)) {
            return TuplesKt.to(ask, Outcome.REJECTED);
        }
        throw new NoWhenBranchMatchedException();
    }
}
