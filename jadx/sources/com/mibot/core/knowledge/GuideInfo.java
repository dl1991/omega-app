package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GuideCatalog.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u0081\u0001\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u0006*"}, d2 = {"Lcom/mibot/core/knowledge/GuideInfo;", "", "kind", "", HintConstants.AUTOFILL_HINT_NAME, "display", "description", "aliases", "", "terms", "files", "apps", "sites", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getKind", "()Ljava/lang/String;", "getName", "getDisplay", "getDescription", "getAliases", "()Ljava/util/List;", "getTerms", "getFiles", "getApps", "getSites", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class GuideInfo {
    private final List<String> aliases;
    private final List<String> apps;
    private final String description;
    private final String display;
    private final List<String> files;
    private final String kind;
    private final String name;
    private final List<String> sites;
    private final List<String> terms;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component5() {
        return this.aliases;
    }

    public final List<String> component6() {
        return this.terms;
    }

    public final List<String> component7() {
        return this.files;
    }

    public final List<String> component8() {
        return this.apps;
    }

    public final List<String> component9() {
        return this.sites;
    }

    public final GuideInfo copy(String kind, String name, String display, String description, List<String> aliases, List<String> terms, List<String> files, List<String> apps, List<String> sites) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(terms, "terms");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(sites, "sites");
        return new GuideInfo(kind, name, display, description, aliases, terms, files, apps, sites);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuideInfo)) {
            return false;
        }
        GuideInfo guideInfo = (GuideInfo) other;
        return Intrinsics.areEqual(this.kind, guideInfo.kind) && Intrinsics.areEqual(this.name, guideInfo.name) && Intrinsics.areEqual(this.display, guideInfo.display) && Intrinsics.areEqual(this.description, guideInfo.description) && Intrinsics.areEqual(this.aliases, guideInfo.aliases) && Intrinsics.areEqual(this.terms, guideInfo.terms) && Intrinsics.areEqual(this.files, guideInfo.files) && Intrinsics.areEqual(this.apps, guideInfo.apps) && Intrinsics.areEqual(this.sites, guideInfo.sites);
    }

    public int hashCode() {
        return (((((((((((((((this.kind.hashCode() * 31) + this.name.hashCode()) * 31) + this.display.hashCode()) * 31) + this.description.hashCode()) * 31) + this.aliases.hashCode()) * 31) + this.terms.hashCode()) * 31) + this.files.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.sites.hashCode();
    }

    public String toString() {
        return "GuideInfo(kind=" + this.kind + ", name=" + this.name + ", display=" + this.display + ", description=" + this.description + ", aliases=" + this.aliases + ", terms=" + this.terms + ", files=" + this.files + ", apps=" + this.apps + ", sites=" + this.sites + ")";
    }

    public GuideInfo(String kind, String name, String display, String description, List<String> aliases, List<String> terms, List<String> files, List<String> apps, List<String> sites) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(terms, "terms");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(sites, "sites");
        this.kind = kind;
        this.name = name;
        this.display = display;
        this.description = description;
        this.aliases = aliases;
        this.terms = terms;
        this.files = files;
        this.apps = apps;
        this.sites = sites;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GuideInfo(String str, String str2, String str3, String str4, List list, List list2, List list3, List list4, List list5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List listEmptyList;
        List listEmptyList2;
        if ((i & 128) == 0) {
            listEmptyList = list4;
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        if ((i & 256) == 0) {
            listEmptyList2 = list5;
        } else {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        this(str, str2, str3, str4, list, list2, list3, listEmptyList, listEmptyList2);
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDisplay() {
        return this.display;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<String> getAliases() {
        return this.aliases;
    }

    public final List<String> getTerms() {
        return this.terms;
    }

    public final List<String> getFiles() {
        return this.files;
    }

    public final List<String> getApps() {
        return this.apps;
    }

    public final List<String> getSites() {
        return this.sites;
    }
}
