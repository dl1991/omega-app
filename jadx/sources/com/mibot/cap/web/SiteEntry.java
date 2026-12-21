package com.mibot.cap.web;

import com.mibot.cap.phone.shell.MainScreenWatch;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteRegistry.kt */
/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0005J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JD\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006$"}, d2 = {"Lcom/mibot/cap/web/SiteEntry;", "", "host", "", "lastVisitMs", "", "loggedInByUser", "", "challengedAtMs", "challenge", "<init>", "(Ljava/lang/String;JZLjava/lang/Long;Ljava/lang/String;)V", "getHost", "()Ljava/lang/String;", "getLastVisitMs", "()J", "getLoggedInByUser", "()Z", "getChallengedAtMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getChallenge", "challenged", MainScreenWatch.KEY_NOW, "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;JZLjava/lang/Long;Ljava/lang/String;)Lcom/mibot/cap/web/SiteEntry;", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SiteEntry {
    public static final int $stable = 0;
    private final String challenge;
    private final Long challengedAtMs;
    private final String host;
    private final long lastVisitMs;
    private final boolean loggedInByUser;

    public static /* synthetic */ SiteEntry copy$default(SiteEntry siteEntry, String str, long j, boolean z, Long l, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = siteEntry.host;
        }
        if ((i & 2) != 0) {
            j = siteEntry.lastVisitMs;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            z = siteEntry.loggedInByUser;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            l = siteEntry.challengedAtMs;
        }
        Long l2 = l;
        if ((i & 16) != 0) {
            str2 = siteEntry.challenge;
        }
        return siteEntry.copy(str, j2, z2, l2, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getLastVisitMs() {
        return this.lastVisitMs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getLoggedInByUser() {
        return this.loggedInByUser;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getChallengedAtMs() {
        return this.challengedAtMs;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getChallenge() {
        return this.challenge;
    }

    public final SiteEntry copy(String host, long lastVisitMs, boolean loggedInByUser, Long challengedAtMs, String challenge) {
        Intrinsics.checkNotNullParameter(host, "host");
        return new SiteEntry(host, lastVisitMs, loggedInByUser, challengedAtMs, challenge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteEntry)) {
            return false;
        }
        SiteEntry siteEntry = (SiteEntry) other;
        return Intrinsics.areEqual(this.host, siteEntry.host) && this.lastVisitMs == siteEntry.lastVisitMs && this.loggedInByUser == siteEntry.loggedInByUser && Intrinsics.areEqual(this.challengedAtMs, siteEntry.challengedAtMs) && Intrinsics.areEqual(this.challenge, siteEntry.challenge);
    }

    public int hashCode() {
        return (((((((this.host.hashCode() * 31) + Long.hashCode(this.lastVisitMs)) * 31) + Boolean.hashCode(this.loggedInByUser)) * 31) + (this.challengedAtMs == null ? 0 : this.challengedAtMs.hashCode())) * 31) + (this.challenge != null ? this.challenge.hashCode() : 0);
    }

    public String toString() {
        return "SiteEntry(host=" + this.host + ", lastVisitMs=" + this.lastVisitMs + ", loggedInByUser=" + this.loggedInByUser + ", challengedAtMs=" + this.challengedAtMs + ", challenge=" + this.challenge + ")";
    }

    public SiteEntry(String host, long lastVisitMs, boolean loggedInByUser, Long challengedAtMs, String challenge) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
        this.lastVisitMs = lastVisitMs;
        this.loggedInByUser = loggedInByUser;
        this.challengedAtMs = challengedAtMs;
        this.challenge = challenge;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SiteEntry(String str, long j, boolean z, Long l, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Long l2;
        String str3;
        if ((i & 8) == 0) {
            l2 = l;
        } else {
            l2 = null;
        }
        if ((i & 16) == 0) {
            str3 = str2;
        } else {
            str3 = null;
        }
        this(str, j, z, l2, str3);
    }

    public final String getHost() {
        return this.host;
    }

    public final long getLastVisitMs() {
        return this.lastVisitMs;
    }

    public final boolean getLoggedInByUser() {
        return this.loggedInByUser;
    }

    public final Long getChallengedAtMs() {
        return this.challengedAtMs;
    }

    public final String getChallenge() {
        return this.challenge;
    }

    public final boolean challenged(long now) {
        Long l = this.challengedAtMs;
        if (l == null) {
            return false;
        }
        long it = l.longValue();
        return (((now - it) > 604800000L ? 1 : ((now - it) == 604800000L ? 0 : -1)) < 0 ? 1 : 0) == 1;
    }
}
