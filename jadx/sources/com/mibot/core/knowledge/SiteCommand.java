package com.mibot.core.knowledge;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SiteCommands.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/mibot/core/knowledge/SiteCommand;", "", KnowledgeIndex.SITE, "", "decl", "Lcom/mibot/core/knowledge/SiteCommandDecl;", ChatSearchUnits.BODY, "<init>", "(Ljava/lang/String;Lcom/mibot/core/knowledge/SiteCommandDecl;Ljava/lang/String;)V", "getSite", "()Ljava/lang/String;", "getDecl", "()Lcom/mibot/core/knowledge/SiteCommandDecl;", "getBody", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SiteCommand {
    private final String body;
    private final SiteCommandDecl decl;
    private final String site;

    public static /* synthetic */ SiteCommand copy$default(SiteCommand siteCommand, String str, SiteCommandDecl siteCommandDecl, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = siteCommand.site;
        }
        if ((i & 2) != 0) {
            siteCommandDecl = siteCommand.decl;
        }
        if ((i & 4) != 0) {
            str2 = siteCommand.body;
        }
        return siteCommand.copy(str, siteCommandDecl, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSite() {
        return this.site;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SiteCommandDecl getDecl() {
        return this.decl;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final SiteCommand copy(String site, SiteCommandDecl decl, String body) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(decl, "decl");
        Intrinsics.checkNotNullParameter(body, "body");
        return new SiteCommand(site, decl, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SiteCommand)) {
            return false;
        }
        SiteCommand siteCommand = (SiteCommand) other;
        return Intrinsics.areEqual(this.site, siteCommand.site) && Intrinsics.areEqual(this.decl, siteCommand.decl) && Intrinsics.areEqual(this.body, siteCommand.body);
    }

    public int hashCode() {
        return (((this.site.hashCode() * 31) + this.decl.hashCode()) * 31) + this.body.hashCode();
    }

    public String toString() {
        return "SiteCommand(site=" + this.site + ", decl=" + this.decl + ", body=" + this.body + ")";
    }

    public SiteCommand(String site, SiteCommandDecl decl, String body) {
        Intrinsics.checkNotNullParameter(site, "site");
        Intrinsics.checkNotNullParameter(decl, "decl");
        Intrinsics.checkNotNullParameter(body, "body");
        this.site = site;
        this.decl = decl;
        this.body = body;
    }

    public final String getBody() {
        return this.body;
    }

    public final SiteCommandDecl getDecl() {
        return this.decl;
    }

    public final String getSite() {
        return this.site;
    }
}
