package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChannelAdvisor.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001b"}, d2 = {"Lcom/mibot/core/knowledge/ChannelFacts;", "", "installed", "", "", "loggedInSites", "webAvailable", "", "challengedSites", "<init>", "(Ljava/util/Set;Ljava/util/Set;ZLjava/util/Set;)V", "getInstalled", "()Ljava/util/Set;", "getLoggedInSites", "getWebAvailable", "()Z", "getChallengedSites", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChannelFacts {
    private final Set<String> challengedSites;
    private final Set<String> installed;
    private final Set<String> loggedInSites;
    private final boolean webAvailable;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChannelFacts copy$default(ChannelFacts channelFacts, Set set, Set set2, boolean z, Set set3, int i, Object obj) {
        if ((i & 1) != 0) {
            set = channelFacts.installed;
        }
        if ((i & 2) != 0) {
            set2 = channelFacts.loggedInSites;
        }
        if ((i & 4) != 0) {
            z = channelFacts.webAvailable;
        }
        if ((i & 8) != 0) {
            set3 = channelFacts.challengedSites;
        }
        return channelFacts.copy(set, set2, z, set3);
    }

    public final Set<String> component1() {
        return this.installed;
    }

    public final Set<String> component2() {
        return this.loggedInSites;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWebAvailable() {
        return this.webAvailable;
    }

    public final Set<String> component4() {
        return this.challengedSites;
    }

    public final ChannelFacts copy(Set<String> installed, Set<String> loggedInSites, boolean webAvailable, Set<String> challengedSites) {
        Intrinsics.checkNotNullParameter(installed, "installed");
        Intrinsics.checkNotNullParameter(loggedInSites, "loggedInSites");
        Intrinsics.checkNotNullParameter(challengedSites, "challengedSites");
        return new ChannelFacts(installed, loggedInSites, webAvailable, challengedSites);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChannelFacts)) {
            return false;
        }
        ChannelFacts channelFacts = (ChannelFacts) other;
        return Intrinsics.areEqual(this.installed, channelFacts.installed) && Intrinsics.areEqual(this.loggedInSites, channelFacts.loggedInSites) && this.webAvailable == channelFacts.webAvailable && Intrinsics.areEqual(this.challengedSites, channelFacts.challengedSites);
    }

    public int hashCode() {
        return (((((this.installed.hashCode() * 31) + this.loggedInSites.hashCode()) * 31) + Boolean.hashCode(this.webAvailable)) * 31) + this.challengedSites.hashCode();
    }

    public String toString() {
        return "ChannelFacts(installed=" + this.installed + ", loggedInSites=" + this.loggedInSites + ", webAvailable=" + this.webAvailable + ", challengedSites=" + this.challengedSites + ")";
    }

    public ChannelFacts(Set<String> installed, Set<String> loggedInSites, boolean webAvailable, Set<String> challengedSites) {
        Intrinsics.checkNotNullParameter(installed, "installed");
        Intrinsics.checkNotNullParameter(loggedInSites, "loggedInSites");
        Intrinsics.checkNotNullParameter(challengedSites, "challengedSites");
        this.installed = installed;
        this.loggedInSites = loggedInSites;
        this.webAvailable = webAvailable;
        this.challengedSites = challengedSites;
    }

    public /* synthetic */ ChannelFacts(Set set, Set set2, boolean z, Set set3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, set2, z, (i & 8) != 0 ? SetsKt.emptySet() : set3);
    }

    public final Set<String> getInstalled() {
        return this.installed;
    }

    public final Set<String> getLoggedInSites() {
        return this.loggedInSites;
    }

    public final boolean getWebAvailable() {
        return this.webAvailable;
    }

    public final Set<String> getChallengedSites() {
        return this.challengedSites;
    }
}
