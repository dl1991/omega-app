package com.mibot.chat;

import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationSummary.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003JP\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006("}, d2 = {"Lcom/mibot/chat/ConversationSummary;", "", "id", "", ChatSearchUnits.TITLE, "updatedAt", "", "pinnedAt", "page", "Lcom/mibot/chat/PageOrigin;", "branchOf", "Lcom/mibot/chat/BranchOrigin;", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/mibot/chat/PageOrigin;Lcom/mibot/chat/BranchOrigin;)V", "getId", "()Ljava/lang/String;", "getTitle", "getUpdatedAt", "()J", "getPinnedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPage", "()Lcom/mibot/chat/PageOrigin;", "getBranchOf", "()Lcom/mibot/chat/BranchOrigin;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Lcom/mibot/chat/PageOrigin;Lcom/mibot/chat/BranchOrigin;)Lcom/mibot/chat/ConversationSummary;", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConversationSummary {
    public static final int $stable = 0;
    private final BranchOrigin branchOf;
    private final String id;
    private final PageOrigin page;
    private final Long pinnedAt;
    private final String title;
    private final long updatedAt;

    public static /* synthetic */ ConversationSummary copy$default(ConversationSummary conversationSummary, String str, String str2, long j, Long l, PageOrigin pageOrigin, BranchOrigin branchOrigin, int i, Object obj) {
        if ((i & 1) != 0) {
            str = conversationSummary.id;
        }
        if ((i & 2) != 0) {
            str2 = conversationSummary.title;
        }
        String str3 = str2;
        if ((i & 4) != 0) {
            j = conversationSummary.updatedAt;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            l = conversationSummary.pinnedAt;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            pageOrigin = conversationSummary.page;
        }
        PageOrigin pageOrigin2 = pageOrigin;
        if ((i & 32) != 0) {
            branchOrigin = conversationSummary.branchOf;
        }
        return conversationSummary.copy(str, str3, j2, l2, pageOrigin2, branchOrigin);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getPinnedAt() {
        return this.pinnedAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PageOrigin getPage() {
        return this.page;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final BranchOrigin getBranchOf() {
        return this.branchOf;
    }

    public final ConversationSummary copy(String id, String title, long updatedAt, Long pinnedAt, PageOrigin page, BranchOrigin branchOf) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        return new ConversationSummary(id, title, updatedAt, pinnedAt, page, branchOf);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationSummary)) {
            return false;
        }
        ConversationSummary conversationSummary = (ConversationSummary) other;
        return Intrinsics.areEqual(this.id, conversationSummary.id) && Intrinsics.areEqual(this.title, conversationSummary.title) && this.updatedAt == conversationSummary.updatedAt && Intrinsics.areEqual(this.pinnedAt, conversationSummary.pinnedAt) && Intrinsics.areEqual(this.page, conversationSummary.page) && Intrinsics.areEqual(this.branchOf, conversationSummary.branchOf);
    }

    public int hashCode() {
        return (((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + Long.hashCode(this.updatedAt)) * 31) + (this.pinnedAt == null ? 0 : this.pinnedAt.hashCode())) * 31) + (this.page == null ? 0 : this.page.hashCode())) * 31) + (this.branchOf != null ? this.branchOf.hashCode() : 0);
    }

    public String toString() {
        return "ConversationSummary(id=" + this.id + ", title=" + this.title + ", updatedAt=" + this.updatedAt + ", pinnedAt=" + this.pinnedAt + ", page=" + this.page + ", branchOf=" + this.branchOf + ")";
    }

    public ConversationSummary(String id, String title, long updatedAt, Long pinnedAt, PageOrigin page, BranchOrigin branchOf) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        this.id = id;
        this.title = title;
        this.updatedAt = updatedAt;
        this.pinnedAt = pinnedAt;
        this.page = page;
        this.branchOf = branchOf;
    }

    public /* synthetic */ ConversationSummary(String str, String str2, long j, Long l, PageOrigin pageOrigin, BranchOrigin branchOrigin, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, (i & 8) != 0 ? null : l, (i & 16) != 0 ? null : pageOrigin, (i & 32) != 0 ? null : branchOrigin);
    }

    public final String getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUpdatedAt() {
        return this.updatedAt;
    }

    public final Long getPinnedAt() {
        return this.pinnedAt;
    }

    public final PageOrigin getPage() {
        return this.page;
    }

    public final BranchOrigin getBranchOf() {
        return this.branchOf;
    }
}
