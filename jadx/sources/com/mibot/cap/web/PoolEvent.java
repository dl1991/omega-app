package com.mibot.cap.web;

import com.mibot.core.shell.HelperHandoff;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WebTabPool.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/mibot/cap/web/PoolEvent;", "", "NewTab", "Closed", "Crashed", "ExternalLink", "Reloaded", "Lcom/mibot/cap/web/PoolEvent$Closed;", "Lcom/mibot/cap/web/PoolEvent$Crashed;", "Lcom/mibot/cap/web/PoolEvent$ExternalLink;", "Lcom/mibot/cap/web/PoolEvent$NewTab;", "Lcom/mibot/cap/web/PoolEvent$Reloaded;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PoolEvent {

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/mibot/cap/web/PoolEvent$NewTab;", "Lcom/mibot/cap/web/PoolEvent;", "tabId", "", "taskId", "fromPopup", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTabId", "()Ljava/lang/String;", "getTaskId", "getFromPopup", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class NewTab implements PoolEvent {
        public static final int $stable = 0;
        private final boolean fromPopup;
        private final String tabId;
        private final String taskId;

        public static /* synthetic */ NewTab copy$default(NewTab newTab, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = newTab.tabId;
            }
            if ((i & 2) != 0) {
                str2 = newTab.taskId;
            }
            if ((i & 4) != 0) {
                z = newTab.fromPopup;
            }
            return newTab.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTaskId() {
            return this.taskId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getFromPopup() {
            return this.fromPopup;
        }

        public final NewTab copy(String tabId, String taskId, boolean fromPopup) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            return new NewTab(tabId, taskId, fromPopup);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NewTab)) {
                return false;
            }
            NewTab newTab = (NewTab) other;
            return Intrinsics.areEqual(this.tabId, newTab.tabId) && Intrinsics.areEqual(this.taskId, newTab.taskId) && this.fromPopup == newTab.fromPopup;
        }

        public int hashCode() {
            return (((this.tabId.hashCode() * 31) + this.taskId.hashCode()) * 31) + Boolean.hashCode(this.fromPopup);
        }

        public String toString() {
            return "NewTab(tabId=" + this.tabId + ", taskId=" + this.taskId + ", fromPopup=" + this.fromPopup + ")";
        }

        public NewTab(String tabId, String taskId, boolean fromPopup) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(taskId, "taskId");
            this.tabId = tabId;
            this.taskId = taskId;
            this.fromPopup = fromPopup;
        }

        public final boolean getFromPopup() {
            return this.fromPopup;
        }

        public final String getTabId() {
            return this.tabId;
        }

        public final String getTaskId() {
            return this.taskId;
        }
    }

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/mibot/cap/web/PoolEvent$Closed;", "Lcom/mibot/cap/web/PoolEvent;", "tabId", "", HelperHandoff.KEY_REASON, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTabId", "()Ljava/lang/String;", "getReason", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Closed implements PoolEvent {
        public static final int $stable = 0;
        private final String reason;
        private final String tabId;

        public static /* synthetic */ Closed copy$default(Closed closed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = closed.tabId;
            }
            if ((i & 2) != 0) {
                str2 = closed.reason;
            }
            return closed.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Closed copy(String tabId, String reason) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Closed(tabId, reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Closed)) {
                return false;
            }
            Closed closed = (Closed) other;
            return Intrinsics.areEqual(this.tabId, closed.tabId) && Intrinsics.areEqual(this.reason, closed.reason);
        }

        public int hashCode() {
            return (this.tabId.hashCode() * 31) + this.reason.hashCode();
        }

        public String toString() {
            return "Closed(tabId=" + this.tabId + ", reason=" + this.reason + ")";
        }

        public Closed(String tabId, String reason) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.tabId = tabId;
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }

        public final String getTabId() {
            return this.tabId;
        }
    }

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/web/PoolEvent$Crashed;", "Lcom/mibot/cap/web/PoolEvent;", "tabId", "", "<init>", "(Ljava/lang/String;)V", "getTabId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Crashed implements PoolEvent {
        public static final int $stable = 0;
        private final String tabId;

        public static /* synthetic */ Crashed copy$default(Crashed crashed, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = crashed.tabId;
            }
            return crashed.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        public final Crashed copy(String tabId) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            return new Crashed(tabId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Crashed) && Intrinsics.areEqual(this.tabId, ((Crashed) other).tabId);
        }

        public int hashCode() {
            return this.tabId.hashCode();
        }

        public String toString() {
            return "Crashed(tabId=" + this.tabId + ")";
        }

        public Crashed(String tabId) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            this.tabId = tabId;
        }

        public final String getTabId() {
            return this.tabId;
        }
    }

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/mibot/cap/web/PoolEvent$ExternalLink;", "Lcom/mibot/cap/web/PoolEvent;", "tabId", "", "link", "Lcom/mibot/core/cap/web/ExternalLink;", "<init>", "(Ljava/lang/String;Lcom/mibot/core/cap/web/ExternalLink;)V", "getTabId", "()Ljava/lang/String;", "getLink", "()Lcom/mibot/core/cap/web/ExternalLink;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ExternalLink implements PoolEvent {
        public static final int $stable = 8;
        private final com.mibot.core.cap.web.ExternalLink link;
        private final String tabId;

        public static /* synthetic */ ExternalLink copy$default(ExternalLink externalLink, String str, com.mibot.core.cap.web.ExternalLink externalLink2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = externalLink.tabId;
            }
            if ((i & 2) != 0) {
                externalLink2 = externalLink.link;
            }
            return externalLink.copy(str, externalLink2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final com.mibot.core.cap.web.ExternalLink getLink() {
            return this.link;
        }

        public final ExternalLink copy(String tabId, com.mibot.core.cap.web.ExternalLink link) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(link, "link");
            return new ExternalLink(tabId, link);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExternalLink)) {
                return false;
            }
            ExternalLink externalLink = (ExternalLink) other;
            return Intrinsics.areEqual(this.tabId, externalLink.tabId) && Intrinsics.areEqual(this.link, externalLink.link);
        }

        public int hashCode() {
            return (this.tabId.hashCode() * 31) + this.link.hashCode();
        }

        public String toString() {
            return "ExternalLink(tabId=" + this.tabId + ", link=" + this.link + ")";
        }

        public ExternalLink(String tabId, com.mibot.core.cap.web.ExternalLink link) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(link, "link");
            this.tabId = tabId;
            this.link = link;
        }

        public final com.mibot.core.cap.web.ExternalLink getLink() {
            return this.link;
        }

        public final String getTabId() {
            return this.tabId;
        }
    }

    /* JADX INFO: compiled from: WebTabPool.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/mibot/cap/web/PoolEvent$Reloaded;", "Lcom/mibot/cap/web/PoolEvent;", "tabId", "", "<init>", "(Ljava/lang/String;)V", "getTabId", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Reloaded implements PoolEvent {
        public static final int $stable = 0;
        private final String tabId;

        public static /* synthetic */ Reloaded copy$default(Reloaded reloaded, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reloaded.tabId;
            }
            return reloaded.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTabId() {
            return this.tabId;
        }

        public final Reloaded copy(String tabId) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            return new Reloaded(tabId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reloaded) && Intrinsics.areEqual(this.tabId, ((Reloaded) other).tabId);
        }

        public int hashCode() {
            return this.tabId.hashCode();
        }

        public String toString() {
            return "Reloaded(tabId=" + this.tabId + ")";
        }

        public Reloaded(String tabId) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            this.tabId = tabId;
        }

        public final String getTabId() {
            return this.tabId;
        }
    }
}
