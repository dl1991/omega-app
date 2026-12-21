package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: Knowledge.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0006HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000fHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00110\bHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00140\bHÆ\u0003J\t\u0010;\u001a\u00020\u0016HÆ\u0003JÉ\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016HÆ\u0001J\u0013\u0010=\u001a\u00020\u00162\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020@HÖ\u0001J\t\u0010A\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0011\u0010\u0015\u001a\u00020\u0016¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010,\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b-\u0010\u001a¨\u0006B"}, d2 = {"Lcom/mibot/core/knowledge/KnowledgeEntry;", "", HintConstants.AUTOFILL_HINT_NAME, "", "display", "surface", "Lcom/mibot/core/knowledge/Surface;", "packages", "", "domains", "aliases", AbstractCircuitBreaker.PROPERTY_NAME, "description", ChatSearchUnits.BODY, "packageAliases", "", "links", "Lcom/mibot/core/knowledge/Link;", "related", RootControl.KEY_COMMANDS, "Lcom/mibot/core/knowledge/SiteCommandDecl;", "trial", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/mibot/core/knowledge/Surface;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getName", "()Ljava/lang/String;", "getDisplay", "getSurface", "()Lcom/mibot/core/knowledge/Surface;", "getPackages", "()Ljava/util/List;", "getDomains", "getAliases", "getOpen", "getDescription", "getBody", "getPackageAliases", "()Ljava/util/Map;", "getLinks", "getRelated", "getCommands", "getTrial", "()Z", NotificationCompat.CATEGORY_SERVICE, "getService", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class KnowledgeEntry {
    private final List<String> aliases;
    private final String body;
    private final List<SiteCommandDecl> commands;
    private final String description;
    private final String display;
    private final List<String> domains;
    private final List<Link> links;
    private final String name;
    private final String open;
    private final Map<String, String> packageAliases;
    private final List<String> packages;
    private final List<String> related;
    private final Surface surface;
    private final boolean trial;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final Map<String, String> component10() {
        return this.packageAliases;
    }

    public final List<Link> component11() {
        return this.links;
    }

    public final List<String> component12() {
        return this.related;
    }

    public final List<SiteCommandDecl> component13() {
        return this.commands;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getTrial() {
        return this.trial;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Surface getSurface() {
        return this.surface;
    }

    public final List<String> component4() {
        return this.packages;
    }

    public final List<String> component5() {
        return this.domains;
    }

    public final List<String> component6() {
        return this.aliases;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final KnowledgeEntry copy(String name, String display, Surface surface, List<String> packages, List<String> domains, List<String> aliases, String open, String description, String body, Map<String, String> packageAliases, List<Link> links, List<String> related, List<SiteCommandDecl> commands, boolean trial) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(packageAliases, "packageAliases");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(related, "related");
        Intrinsics.checkNotNullParameter(commands, "commands");
        return new KnowledgeEntry(name, display, surface, packages, domains, aliases, open, description, body, packageAliases, links, related, commands, trial);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KnowledgeEntry)) {
            return false;
        }
        KnowledgeEntry knowledgeEntry = (KnowledgeEntry) other;
        return Intrinsics.areEqual(this.name, knowledgeEntry.name) && Intrinsics.areEqual(this.display, knowledgeEntry.display) && this.surface == knowledgeEntry.surface && Intrinsics.areEqual(this.packages, knowledgeEntry.packages) && Intrinsics.areEqual(this.domains, knowledgeEntry.domains) && Intrinsics.areEqual(this.aliases, knowledgeEntry.aliases) && Intrinsics.areEqual(this.open, knowledgeEntry.open) && Intrinsics.areEqual(this.description, knowledgeEntry.description) && Intrinsics.areEqual(this.body, knowledgeEntry.body) && Intrinsics.areEqual(this.packageAliases, knowledgeEntry.packageAliases) && Intrinsics.areEqual(this.links, knowledgeEntry.links) && Intrinsics.areEqual(this.related, knowledgeEntry.related) && Intrinsics.areEqual(this.commands, knowledgeEntry.commands) && this.trial == knowledgeEntry.trial;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.name.hashCode() * 31) + this.display.hashCode()) * 31) + this.surface.hashCode()) * 31) + this.packages.hashCode()) * 31) + this.domains.hashCode()) * 31) + this.aliases.hashCode()) * 31) + (this.open == null ? 0 : this.open.hashCode())) * 31) + this.description.hashCode()) * 31) + (this.body != null ? this.body.hashCode() : 0)) * 31) + this.packageAliases.hashCode()) * 31) + this.links.hashCode()) * 31) + this.related.hashCode()) * 31) + this.commands.hashCode()) * 31) + Boolean.hashCode(this.trial);
    }

    public String toString() {
        return "KnowledgeEntry(name=" + this.name + ", display=" + this.display + ", surface=" + this.surface + ", packages=" + this.packages + ", domains=" + this.domains + ", aliases=" + this.aliases + ", open=" + this.open + ", description=" + this.description + ", body=" + this.body + ", packageAliases=" + this.packageAliases + ", links=" + this.links + ", related=" + this.related + ", commands=" + this.commands + ", trial=" + this.trial + ")";
    }

    public KnowledgeEntry(String name, String display, Surface surface, List<String> packages, List<String> domains, List<String> aliases, String open, String description, String body, Map<String, String> packageAliases, List<Link> links, List<String> related, List<SiteCommandDecl> commands, boolean trial) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(surface, "surface");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(packageAliases, "packageAliases");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(related, "related");
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.name = name;
        this.display = display;
        this.surface = surface;
        this.packages = packages;
        this.domains = domains;
        this.aliases = aliases;
        this.open = open;
        this.description = description;
        this.body = body;
        this.packageAliases = packageAliases;
        this.links = links;
        this.related = related;
        this.commands = commands;
        this.trial = trial;
    }

    public /* synthetic */ KnowledgeEntry(String str, String str2, Surface surface, List list, List list2, List list3, String str3, String str4, String str5, Map map, List list4, List list5, List list6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, surface, list, list2, list3, str3, str4, str5, (i & 512) != 0 ? MapsKt.emptyMap() : map, (i & 1024) != 0 ? CollectionsKt.emptyList() : list4, (i & 2048) != 0 ? CollectionsKt.emptyList() : list5, (i & 4096) != 0 ? CollectionsKt.emptyList() : list6, (i & 8192) != 0 ? false : z);
    }

    public final String getName() {
        return this.name;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final Surface getSurface() {
        return this.surface;
    }

    public final List<String> getPackages() {
        return this.packages;
    }

    public final List<String> getDomains() {
        return this.domains;
    }

    public final List<String> getAliases() {
        return this.aliases;
    }

    public final String getOpen() {
        return this.open;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getPackageAliases() {
        return this.packageAliases;
    }

    public final List<Link> getLinks() {
        return this.links;
    }

    public final List<String> getRelated() {
        return this.related;
    }

    public final List<SiteCommandDecl> getCommands() {
        return this.commands;
    }

    public final boolean getTrial() {
        return this.trial;
    }

    public final String getService() {
        String str;
        return (this.surface != Surface.Web || (str = (String) CollectionsKt.firstOrNull((List) this.related)) == null) ? this.name : str;
    }
}
