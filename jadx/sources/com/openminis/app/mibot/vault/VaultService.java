package com.openminis.app.mibot.vault;

import androidx.autofill.HintConstants;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.core.knowledge.KnowledgeIndex;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: compiled from: VaultServices.kt */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b?\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÓ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u00102\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\u000f\u0010?\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0012HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003Jï\u0001\u0010N\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0003HÆ\u0001J\u0013\u0010O\u001a\u00020\u00122\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020RHÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0011\u0010\u0017\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0011\u0010\u0018\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001cR\u0011\u00104\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b5\u0010+R\u0011\u00106\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b7\u0010+R\u0011\u00108\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b9\u0010\u001c¨\u0006T"}, d2 = {"Lcom/openminis/app/mibot/vault/VaultService;", "", "id", "", HintConstants.AUTOFILL_HINT_NAME, "sub", "cat", "domains", "", "packages", "auth", ImagesContract.URL, "manifest", "free", "keyRegex", "logo", "color", "freeModels", "", "keysUrl", "loginUrl", "appName", "probeUrl", "probeHeader", "probePrefix", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getSub", "getCat", "getDomains", "()Ljava/util/List;", "getPackages", "getAuth", "getUrl", "getManifest", "getFree", "getKeyRegex", "getLogo", "getColor", "getFreeModels", "()Z", "getKeysUrl", "getLoginUrl", "getAppName", "getProbeUrl", "getProbeHeader", "getProbePrefix", "matchesSite", KnowledgeIndex.SITE, "needsKey", "getNeedsKey", "hasApp", "getHasApp", "webStart", "getWebStart", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class VaultService {
    public static final int $stable = 8;
    private final String appName;
    private final String auth;
    private final String cat;
    private final String color;
    private final List<String> domains;
    private final String free;
    private final boolean freeModels;
    private final String id;
    private final String keyRegex;
    private final String keysUrl;
    private final String loginUrl;
    private final String logo;
    private final String manifest;
    private final String name;
    private final List<String> packages;
    private final String probeHeader;
    private final String probePrefix;
    private final String probeUrl;
    private final String sub;
    private final String url;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getFree() {
        return this.free;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getKeyRegex() {
        return this.keyRegex;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLogo() {
        return this.logo;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getFreeModels() {
        return this.freeModels;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getKeysUrl() {
        return this.keysUrl;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getLoginUrl() {
        return this.loginUrl;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getAppName() {
        return this.appName;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getProbeUrl() {
        return this.probeUrl;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getProbeHeader() {
        return this.probeHeader;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getProbePrefix() {
        return this.probePrefix;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSub() {
        return this.sub;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCat() {
        return this.cat;
    }

    public final List<String> component5() {
        return this.domains;
    }

    public final List<String> component6() {
        return this.packages;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAuth() {
        return this.auth;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getManifest() {
        return this.manifest;
    }

    public final VaultService copy(String id, String name, String sub, String cat, List<String> domains, List<String> packages, String auth, String url, String manifest, String free, String keyRegex, String logo, String color, boolean freeModels, String keysUrl, String loginUrl, String appName, String probeUrl, String probeHeader, String probePrefix) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(cat, "cat");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(probeHeader, "probeHeader");
        Intrinsics.checkNotNullParameter(probePrefix, "probePrefix");
        return new VaultService(id, name, sub, cat, domains, packages, auth, url, manifest, free, keyRegex, logo, color, freeModels, keysUrl, loginUrl, appName, probeUrl, probeHeader, probePrefix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VaultService)) {
            return false;
        }
        VaultService vaultService = (VaultService) other;
        return Intrinsics.areEqual(this.id, vaultService.id) && Intrinsics.areEqual(this.name, vaultService.name) && Intrinsics.areEqual(this.sub, vaultService.sub) && Intrinsics.areEqual(this.cat, vaultService.cat) && Intrinsics.areEqual(this.domains, vaultService.domains) && Intrinsics.areEqual(this.packages, vaultService.packages) && Intrinsics.areEqual(this.auth, vaultService.auth) && Intrinsics.areEqual(this.url, vaultService.url) && Intrinsics.areEqual(this.manifest, vaultService.manifest) && Intrinsics.areEqual(this.free, vaultService.free) && Intrinsics.areEqual(this.keyRegex, vaultService.keyRegex) && Intrinsics.areEqual(this.logo, vaultService.logo) && Intrinsics.areEqual(this.color, vaultService.color) && this.freeModels == vaultService.freeModels && Intrinsics.areEqual(this.keysUrl, vaultService.keysUrl) && Intrinsics.areEqual(this.loginUrl, vaultService.loginUrl) && Intrinsics.areEqual(this.appName, vaultService.appName) && Intrinsics.areEqual(this.probeUrl, vaultService.probeUrl) && Intrinsics.areEqual(this.probeHeader, vaultService.probeHeader) && Intrinsics.areEqual(this.probePrefix, vaultService.probePrefix);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.sub.hashCode()) * 31) + this.cat.hashCode()) * 31) + this.domains.hashCode()) * 31) + this.packages.hashCode()) * 31) + this.auth.hashCode()) * 31) + this.url.hashCode()) * 31) + (this.manifest == null ? 0 : this.manifest.hashCode())) * 31) + (this.free == null ? 0 : this.free.hashCode())) * 31) + (this.keyRegex == null ? 0 : this.keyRegex.hashCode())) * 31) + (this.logo == null ? 0 : this.logo.hashCode())) * 31) + (this.color == null ? 0 : this.color.hashCode())) * 31) + Boolean.hashCode(this.freeModels)) * 31) + (this.keysUrl == null ? 0 : this.keysUrl.hashCode())) * 31) + (this.loginUrl == null ? 0 : this.loginUrl.hashCode())) * 31) + (this.appName == null ? 0 : this.appName.hashCode())) * 31) + (this.probeUrl != null ? this.probeUrl.hashCode() : 0)) * 31) + this.probeHeader.hashCode()) * 31) + this.probePrefix.hashCode();
    }

    public String toString() {
        return "VaultService(id=" + this.id + ", name=" + this.name + ", sub=" + this.sub + ", cat=" + this.cat + ", domains=" + this.domains + ", packages=" + this.packages + ", auth=" + this.auth + ", url=" + this.url + ", manifest=" + this.manifest + ", free=" + this.free + ", keyRegex=" + this.keyRegex + ", logo=" + this.logo + ", color=" + this.color + ", freeModels=" + this.freeModels + ", keysUrl=" + this.keysUrl + ", loginUrl=" + this.loginUrl + ", appName=" + this.appName + ", probeUrl=" + this.probeUrl + ", probeHeader=" + this.probeHeader + ", probePrefix=" + this.probePrefix + ")";
    }

    public VaultService(String id, String name, String sub, String cat, List<String> domains, List<String> packages, String auth, String url, String manifest, String free, String keyRegex, String logo, String color, boolean freeModels, String keysUrl, String loginUrl, String appName, String probeUrl, String probeHeader, String probePrefix) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(cat, "cat");
        Intrinsics.checkNotNullParameter(domains, "domains");
        Intrinsics.checkNotNullParameter(packages, "packages");
        Intrinsics.checkNotNullParameter(auth, "auth");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(probeHeader, "probeHeader");
        Intrinsics.checkNotNullParameter(probePrefix, "probePrefix");
        this.id = id;
        this.name = name;
        this.sub = sub;
        this.cat = cat;
        this.domains = domains;
        this.packages = packages;
        this.auth = auth;
        this.url = url;
        this.manifest = manifest;
        this.free = free;
        this.keyRegex = keyRegex;
        this.logo = logo;
        this.color = color;
        this.freeModels = freeModels;
        this.keysUrl = keysUrl;
        this.loginUrl = loginUrl;
        this.appName = appName;
        this.probeUrl = probeUrl;
        this.probeHeader = probeHeader;
        this.probePrefix = probePrefix;
    }

    public /* synthetic */ VaultService(String str, String str2, String str3, String str4, List list, List list2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z, String str12, String str13, String str14, String str15, String str16, String str17, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, list, list2, str5, str6, str7, str8, str9, str10, str11, (i & 8192) != 0 ? false : z, (i & 16384) != 0 ? null : str12, (32768 & i) != 0 ? null : str13, (65536 & i) != 0 ? null : str14, (131072 & i) != 0 ? null : str15, (262144 & i) != 0 ? HttpHeaders.AUTHORIZATION : str16, (i & 524288) != 0 ? "Bearer " : str17);
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSub() {
        return this.sub;
    }

    public final String getCat() {
        return this.cat;
    }

    public final List<String> getDomains() {
        return this.domains;
    }

    public final List<String> getPackages() {
        return this.packages;
    }

    public final String getAuth() {
        return this.auth;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getManifest() {
        return this.manifest;
    }

    public final String getFree() {
        return this.free;
    }

    public final String getKeyRegex() {
        return this.keyRegex;
    }

    public final String getLogo() {
        return this.logo;
    }

    public final String getColor() {
        return this.color;
    }

    public final boolean getFreeModels() {
        return this.freeModels;
    }

    public final String getKeysUrl() {
        return this.keysUrl;
    }

    public final String getLoginUrl() {
        return this.loginUrl;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getProbeUrl() {
        return this.probeUrl;
    }

    public final String getProbeHeader() {
        return this.probeHeader;
    }

    public final String getProbePrefix() {
        return this.probePrefix;
    }

    public final boolean matchesSite(String site) {
        boolean z;
        Intrinsics.checkNotNullParameter(site, "site");
        String lowerCase = site.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String raw = StringsKt.removePrefix(StringsKt.removePrefix(lowerCase, (CharSequence) "https://"), (CharSequence) "http://");
        char c = IOUtils.DIR_SEPARATOR_UNIX;
        String s = StringsKt.substringBefore$default(raw, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
        if (s.length() > 0) {
            Iterable $this$any$iv = this.domains;
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object element$iv = it.next();
                        String d = (String) element$iv;
                        if (!StringsKt.contains$default((CharSequence) d, c, false, 2, (Object) null) ? !(Intrinsics.areEqual(s, d) || StringsKt.endsWith$default(s, new StringBuilder().append(".").append(d).toString(), false, 2, (Object) null)) : !(StringsKt.startsWith$default(raw, d, false, 2, (Object) null) || StringsKt.startsWith$default(raw, new StringBuilder().append("www.").append(d).toString(), false, 2, (Object) null))) {
                            z = true;
                            break;
                        }
                        c = IOUtils.DIR_SEPARATOR_UNIX;
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean getNeedsKey() {
        return Intrinsics.areEqual(this.auth, "api_key") || Intrinsics.areEqual(this.auth, "oauth_openrouter");
    }

    public final boolean getHasApp() {
        return !this.packages.isEmpty();
    }

    public final String getWebStart() {
        String str = this.keysUrl;
        if (str != null) {
            return str;
        }
        String str2 = this.loginUrl;
        return str2 == null ? this.url : str2;
    }
}
