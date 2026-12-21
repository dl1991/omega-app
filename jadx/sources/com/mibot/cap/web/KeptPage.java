package com.mibot.cap.web;

import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: KeptPageSlot.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003Ji\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006*"}, d2 = {"Lcom/mibot/cap/web/KeptPage;", "", "id", "", "conversationId", "", "runId", "goal", "host", ImagesContract.URL, ChatSearchUnits.TITLE, "keptAt", "closesAt", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getId", "()J", "getConversationId", "()Ljava/lang/String;", "getRunId", "getGoal", "getHost", "getUrl", "getTitle", "getKeptAt", "getClosesAt", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KeptPage {
    public static final int $stable = 0;
    private final long closesAt;
    private final String conversationId;
    private final String goal;
    private final String host;
    private final long id;
    private final long keptAt;
    private final String runId;
    private final String title;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRunId() {
        return this.runId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGoal() {
        return this.goal;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getKeptAt() {
        return this.keptAt;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getClosesAt() {
        return this.closesAt;
    }

    public final KeptPage copy(long id, String conversationId, String runId, String goal, String host, String url, String title, long keptAt, long closesAt) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(host, "host");
        return new KeptPage(id, conversationId, runId, goal, host, url, title, keptAt, closesAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeptPage)) {
            return false;
        }
        KeptPage keptPage = (KeptPage) other;
        return this.id == keptPage.id && Intrinsics.areEqual(this.conversationId, keptPage.conversationId) && Intrinsics.areEqual(this.runId, keptPage.runId) && Intrinsics.areEqual(this.goal, keptPage.goal) && Intrinsics.areEqual(this.host, keptPage.host) && Intrinsics.areEqual(this.url, keptPage.url) && Intrinsics.areEqual(this.title, keptPage.title) && this.keptAt == keptPage.keptAt && this.closesAt == keptPage.closesAt;
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(this.id) * 31) + this.conversationId.hashCode()) * 31) + (this.runId == null ? 0 : this.runId.hashCode())) * 31) + this.goal.hashCode()) * 31) + this.host.hashCode()) * 31) + (this.url == null ? 0 : this.url.hashCode())) * 31) + (this.title != null ? this.title.hashCode() : 0)) * 31) + Long.hashCode(this.keptAt)) * 31) + Long.hashCode(this.closesAt);
    }

    public String toString() {
        return "KeptPage(id=" + this.id + ", conversationId=" + this.conversationId + ", runId=" + this.runId + ", goal=" + this.goal + ", host=" + this.host + ", url=" + this.url + ", title=" + this.title + ", keptAt=" + this.keptAt + ", closesAt=" + this.closesAt + ")";
    }

    public KeptPage(long id, String conversationId, String runId, String goal, String host, String url, String title, long keptAt, long closesAt) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(goal, "goal");
        Intrinsics.checkNotNullParameter(host, "host");
        this.id = id;
        this.conversationId = conversationId;
        this.runId = runId;
        this.goal = goal;
        this.host = host;
        this.url = url;
        this.title = title;
        this.keptAt = keptAt;
        this.closesAt = closesAt;
    }

    public final long getId() {
        return this.id;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getRunId() {
        return this.runId;
    }

    public final String getGoal() {
        return this.goal;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getKeptAt() {
        return this.keptAt;
    }

    public final long getClosesAt() {
        return this.closesAt;
    }
}
