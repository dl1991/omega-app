package com.mibot.core.knowledge;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.setup.RootControl;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;

/* JADX INFO: compiled from: KnowledgeIndex.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 R2\u00020\u0001:\u0002QRBñ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\b¢\u0006\u0004\b\u0017\u0010\u0018B\u0087\u0002\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0013\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\b\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u0017\u0010\u001dJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u0015\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013HÆ\u0003J\u000f\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00160\bHÆ\u0003Jû\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\bHÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010G\u001a\u00020\u001aHÖ\u0001J\t\u0010H\u001a\u00020\u0003HÖ\u0001J%\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00002\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0001¢\u0006\u0002\bPR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010$R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b(\u0010$R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001fR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\b¢\u0006\b\n\u0000\u001a\u0004\b1\u0010$¨\u0006S"}, d2 = {"Lcom/mibot/core/knowledge/IndexEntry;", "", "kind", "", HintConstants.AUTOFILL_HINT_NAME, "display", "description", "packages", "", "domains", "aliases", "terms", "apps", "sites", AbstractCircuitBreaker.PROPERTY_NAME, "mode", "pace", "links", "packageAliases", "", "files", RootControl.KEY_COMMANDS, "Lcom/mibot/core/knowledge/SiteCommandDecl;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getKind", "()Ljava/lang/String;", "getName", "getDisplay", "getDescription", "getPackages", "()Ljava/util/List;", "getDomains", "getAliases", "getTerms", "getApps", "getSites", "getOpen", "getMode", "getPace", "getLinks", "getPackageAliases", "()Ljava/util/Map;", "getFiles", "getCommands", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$core", "$serializer", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
@Serializable
public final /* data */ class IndexEntry {
    private final List<String> aliases;
    private final List<String> apps;
    private final List<SiteCommandDecl> commands;
    private final String description;
    private final String display;
    private final List<String> domains;
    private final List<String> files;
    private final String kind;
    private final List<String> links;
    private final String mode;
    private final String name;
    private final String open;
    private final String pace;
    private final Map<String, String> packageAliases;
    private final List<String> packages;
    private final List<String> sites;
    private final List<String> terms;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KSerializer<Object>[] $childSerializers = {null, null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), new LinkedHashMapSerializer(StringSerializer.INSTANCE, StringSerializer.INSTANCE), new ArrayListSerializer(StringSerializer.INSTANCE), new ArrayListSerializer(SiteCommandDecl$$serializer.INSTANCE)};

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    public final List<String> component10() {
        return this.sites;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getOpen() {
        return this.open;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPace() {
        return this.pace;
    }

    public final List<String> component14() {
        return this.links;
    }

    public final Map<String, String> component15() {
        return this.packageAliases;
    }

    public final List<String> component16() {
        return this.files;
    }

    public final List<SiteCommandDecl> component17() {
        return this.commands;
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
        return this.packages;
    }

    public final List<String> component6() {
        return this.domains;
    }

    public final List<String> component7() {
        return this.aliases;
    }

    public final List<String> component8() {
        return this.terms;
    }

    public final List<String> component9() {
        return this.apps;
    }

    public final IndexEntry copy(String kind, String name, String display, String description, List<String> packages, List<String> domains, List<String> aliases, List<String> terms, List<String> apps, List<String> sites, String open, String mode, String pace, List<String> links, Map<String, String> packageAliases, List<String> files, List<SiteCommandDecl> commands) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(terms, "terms");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(sites, "sites");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(packageAliases, "packageAliases");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(commands, "commands");
        return new IndexEntry(kind, name, display, description, packages, domains, aliases, terms, apps, sites, open, mode, pace, links, packageAliases, files, commands);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IndexEntry)) {
            return false;
        }
        IndexEntry indexEntry = (IndexEntry) other;
        return Intrinsics.areEqual(this.kind, indexEntry.kind) && Intrinsics.areEqual(this.name, indexEntry.name) && Intrinsics.areEqual(this.display, indexEntry.display) && Intrinsics.areEqual(this.description, indexEntry.description) && Intrinsics.areEqual(this.packages, indexEntry.packages) && Intrinsics.areEqual(this.domains, indexEntry.domains) && Intrinsics.areEqual(this.aliases, indexEntry.aliases) && Intrinsics.areEqual(this.terms, indexEntry.terms) && Intrinsics.areEqual(this.apps, indexEntry.apps) && Intrinsics.areEqual(this.sites, indexEntry.sites) && Intrinsics.areEqual(this.open, indexEntry.open) && Intrinsics.areEqual(this.mode, indexEntry.mode) && Intrinsics.areEqual(this.pace, indexEntry.pace) && Intrinsics.areEqual(this.links, indexEntry.links) && Intrinsics.areEqual(this.packageAliases, indexEntry.packageAliases) && Intrinsics.areEqual(this.files, indexEntry.files) && Intrinsics.areEqual(this.commands, indexEntry.commands);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((this.kind.hashCode() * 31) + this.name.hashCode()) * 31) + this.display.hashCode()) * 31) + this.description.hashCode()) * 31) + this.packages.hashCode()) * 31) + this.domains.hashCode()) * 31) + this.aliases.hashCode()) * 31) + this.terms.hashCode()) * 31) + this.apps.hashCode()) * 31) + this.sites.hashCode()) * 31) + (this.open == null ? 0 : this.open.hashCode())) * 31) + (this.mode == null ? 0 : this.mode.hashCode())) * 31) + (this.pace != null ? this.pace.hashCode() : 0)) * 31) + this.links.hashCode()) * 31) + this.packageAliases.hashCode()) * 31) + this.files.hashCode()) * 31) + this.commands.hashCode();
    }

    public String toString() {
        return "IndexEntry(kind=" + this.kind + ", name=" + this.name + ", display=" + this.display + ", description=" + this.description + ", packages=" + this.packages + ", domains=" + this.domains + ", aliases=" + this.aliases + ", terms=" + this.terms + ", apps=" + this.apps + ", sites=" + this.sites + ", open=" + this.open + ", mode=" + this.mode + ", pace=" + this.pace + ", links=" + this.links + ", packageAliases=" + this.packageAliases + ", files=" + this.files + ", commands=" + this.commands + ")";
    }

    /* JADX INFO: compiled from: KnowledgeIndex.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/mibot/core/knowledge/IndexEntry$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/mibot/core/knowledge/IndexEntry;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<IndexEntry> serializer() {
            return IndexEntry$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ IndexEntry(int seen0, String kind, String name, String display, String description, List packages, List domains, List aliases, List terms, List apps, List sites, String open, String mode, String pace, List links, Map packageAliases, List files, List commands, SerializationConstructorMarker serializationConstructorMarker) {
        if (15 != (seen0 & 15)) {
            PluginExceptionsKt.throwMissingFieldException(seen0, 15, IndexEntry$$serializer.INSTANCE.getDescriptor());
        }
        this.kind = kind;
        this.name = name;
        this.display = display;
        this.description = description;
        if ((seen0 & 16) == 0) {
            this.packages = CollectionsKt.emptyList();
        } else {
            this.packages = packages;
        }
        if ((seen0 & 32) == 0) {
            this.domains = CollectionsKt.emptyList();
        } else {
            this.domains = domains;
        }
        if ((seen0 & 64) == 0) {
            this.aliases = CollectionsKt.emptyList();
        } else {
            this.aliases = aliases;
        }
        if ((seen0 & 128) == 0) {
            this.terms = CollectionsKt.emptyList();
        } else {
            this.terms = terms;
        }
        if ((seen0 & 256) == 0) {
            this.apps = CollectionsKt.emptyList();
        } else {
            this.apps = apps;
        }
        if ((seen0 & 512) == 0) {
            this.sites = CollectionsKt.emptyList();
        } else {
            this.sites = sites;
        }
        if ((seen0 & 1024) == 0) {
            this.open = null;
        } else {
            this.open = open;
        }
        if ((seen0 & 2048) == 0) {
            this.mode = null;
        } else {
            this.mode = mode;
        }
        if ((seen0 & 4096) == 0) {
            this.pace = null;
        } else {
            this.pace = pace;
        }
        if ((seen0 & 8192) == 0) {
            this.links = CollectionsKt.emptyList();
        } else {
            this.links = links;
        }
        if ((seen0 & 16384) == 0) {
            this.packageAliases = MapsKt.emptyMap();
        } else {
            this.packageAliases = packageAliases;
        }
        if ((seen0 & 32768) == 0) {
            this.files = CollectionsKt.emptyList();
        } else {
            this.files = files;
        }
        if ((seen0 & 65536) == 0) {
            this.commands = CollectionsKt.emptyList();
        } else {
            this.commands = commands;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$core(IndexEntry self, CompositeEncoder output, SerialDescriptor serialDesc) {
        KSerializer<Object>[] kSerializerArr = $childSerializers;
        output.encodeStringElement(serialDesc, 0, self.kind);
        output.encodeStringElement(serialDesc, 1, self.name);
        output.encodeStringElement(serialDesc, 2, self.display);
        output.encodeStringElement(serialDesc, 3, self.description);
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.packages, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 4, kSerializerArr[4], self.packages);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.domains, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 5, kSerializerArr[5], self.domains);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.aliases, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 6, kSerializerArr[6], self.aliases);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.terms, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 7, kSerializerArr[7], self.terms);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.apps, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 8, kSerializerArr[8], self.apps);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.sites, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 9, kSerializerArr[9], self.sites);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || self.open != null) {
            output.encodeNullableSerializableElement(serialDesc, 10, StringSerializer.INSTANCE, self.open);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || self.mode != null) {
            output.encodeNullableSerializableElement(serialDesc, 11, StringSerializer.INSTANCE, self.mode);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || self.pace != null) {
            output.encodeNullableSerializableElement(serialDesc, 12, StringSerializer.INSTANCE, self.pace);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 13) || !Intrinsics.areEqual(self.links, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 13, kSerializerArr[13], self.links);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 14) || !Intrinsics.areEqual(self.packageAliases, MapsKt.emptyMap())) {
            output.encodeSerializableElement(serialDesc, 14, kSerializerArr[14], self.packageAliases);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 15) || !Intrinsics.areEqual(self.files, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 15, kSerializerArr[15], self.files);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 16) || !Intrinsics.areEqual(self.commands, CollectionsKt.emptyList())) {
            output.encodeSerializableElement(serialDesc, 16, kSerializerArr[16], self.commands);
        }
    }

    public IndexEntry(String kind, String name, String display, String description, List<String> packages, List<String> domains, List<String> aliases, List<String> terms, List<String> apps, List<String> sites, String open, String mode, String pace, List<String> links, Map<String, String> packageAliases, List<String> files, List<SiteCommandDecl> commands) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(display, "display");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(aliases, "aliases");
        Intrinsics.checkNotNullParameter(terms, "terms");
        Intrinsics.checkNotNullParameter(apps, "apps");
        Intrinsics.checkNotNullParameter(sites, "sites");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(packageAliases, "packageAliases");
        Intrinsics.checkNotNullParameter(files, "files");
        Intrinsics.checkNotNullParameter(commands, "commands");
        this.kind = kind;
        this.name = name;
        this.display = display;
        this.description = description;
        this.packages = packages;
        this.domains = domains;
        this.aliases = aliases;
        this.terms = terms;
        this.apps = apps;
        this.sites = sites;
        this.open = open;
        this.mode = mode;
        this.pace = pace;
        this.links = links;
        this.packageAliases = packageAliases;
        this.files = files;
        this.commands = commands;
    }

    public /* synthetic */ IndexEntry(String str, String str2, String str3, String str4, List list, List list2, List list3, List list4, List list5, List list6, String str5, String str6, String str7, List list7, Map map, List list8, List list9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i & 16) != 0 ? CollectionsKt.emptyList() : list, (i & 32) != 0 ? CollectionsKt.emptyList() : list2, (i & 64) != 0 ? CollectionsKt.emptyList() : list3, (i & 128) != 0 ? CollectionsKt.emptyList() : list4, (i & 256) != 0 ? CollectionsKt.emptyList() : list5, (i & 512) != 0 ? CollectionsKt.emptyList() : list6, (i & 1024) != 0 ? null : str5, (i & 2048) != 0 ? null : str6, (i & 4096) != 0 ? null : str7, (i & 8192) != 0 ? CollectionsKt.emptyList() : list7, (i & 16384) != 0 ? MapsKt.emptyMap() : map, (32768 & i) != 0 ? CollectionsKt.emptyList() : list8, (i & 65536) != 0 ? CollectionsKt.emptyList() : list9);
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

    public final List<String> getPackages() {
        return this.packages;
    }

    public final List<String> getDomains() {
        return this.domains;
    }

    public final List<String> getAliases() {
        return this.aliases;
    }

    public final List<String> getTerms() {
        return this.terms;
    }

    public final List<String> getApps() {
        return this.apps;
    }

    public final List<String> getSites() {
        return this.sites;
    }

    public final String getOpen() {
        return this.open;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getPace() {
        return this.pace;
    }

    public final List<String> getLinks() {
        return this.links;
    }

    public final Map<String, String> getPackageAliases() {
        return this.packageAliases;
    }

    public final List<String> getFiles() {
        return this.files;
    }

    public final List<SiteCommandDecl> getCommands() {
        return this.commands;
    }
}
