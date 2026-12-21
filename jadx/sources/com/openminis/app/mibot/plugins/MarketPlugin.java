package com.openminis.app.mibot.plugins;

import androidx.autofill.HintConstants;
import com.mibot.cap.phone.shell.MainScreenWatch;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PluginMarket.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001>Bw\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0010HÆ\u0003J\u000f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0003J\u0093\u0001\u00109\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012HÆ\u0001J\u0013\u0010:\u001a\u00020)2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\tHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b'\u0010\u0016R\u0011\u0010(\u001a\u00020)8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/openminis/app/mibot/plugins/MarketPlugin;", "", "fullName", "", "owner", HintConstants.AUTOFILL_HINT_NAME, "description", "avatarUrl", "stars", "", "license", "categoryKey", "installability", "repoUrl", "defaultBranch", "pushedAt", "", "topics", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/util/List;)V", "getFullName", "()Ljava/lang/String;", "getOwner", "getName", "getDescription", "getAvatarUrl", "getStars", "()I", "getLicense", "getCategoryKey", "getInstallability", "getRepoUrl", "getDefaultBranch", "getPushedAt", "()J", "getTopics", "()Ljava/util/List;", "id", "getId", "oneClick", "", "getOneClick", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MarketPlugin {
    private final String avatarUrl;
    private final String categoryKey;
    private final String defaultBranch;
    private final String description;
    private final String fullName;
    private final String installability;
    private final String license;
    private final String name;
    private final String owner;
    private final long pushedAt;
    private final String repoUrl;
    private final int stars;
    private final List<String> topics;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFullName() {
        return this.fullName;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getRepoUrl() {
        return this.repoUrl;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDefaultBranch() {
        return this.defaultBranch;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getPushedAt() {
        return this.pushedAt;
    }

    public final List<String> component13() {
        return this.topics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getStars() {
        return this.stars;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLicense() {
        return this.license;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCategoryKey() {
        return this.categoryKey;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getInstallability() {
        return this.installability;
    }

    public final MarketPlugin copy(String fullName, String owner, String name, String description, String avatarUrl, int stars, String license, String categoryKey, String installability, String repoUrl, String defaultBranch, long pushedAt, List<String> topics) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(license, "license");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(installability, "installability");
        Intrinsics.checkNotNullParameter(repoUrl, "repoUrl");
        Intrinsics.checkNotNullParameter(defaultBranch, "defaultBranch");
        Intrinsics.checkNotNullParameter(topics, "topics");
        return new MarketPlugin(fullName, owner, name, description, avatarUrl, stars, license, categoryKey, installability, repoUrl, defaultBranch, pushedAt, topics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarketPlugin)) {
            return false;
        }
        MarketPlugin marketPlugin = (MarketPlugin) other;
        return Intrinsics.areEqual(this.fullName, marketPlugin.fullName) && Intrinsics.areEqual(this.owner, marketPlugin.owner) && Intrinsics.areEqual(this.name, marketPlugin.name) && Intrinsics.areEqual(this.description, marketPlugin.description) && Intrinsics.areEqual(this.avatarUrl, marketPlugin.avatarUrl) && this.stars == marketPlugin.stars && Intrinsics.areEqual(this.license, marketPlugin.license) && Intrinsics.areEqual(this.categoryKey, marketPlugin.categoryKey) && Intrinsics.areEqual(this.installability, marketPlugin.installability) && Intrinsics.areEqual(this.repoUrl, marketPlugin.repoUrl) && Intrinsics.areEqual(this.defaultBranch, marketPlugin.defaultBranch) && this.pushedAt == marketPlugin.pushedAt && Intrinsics.areEqual(this.topics, marketPlugin.topics);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.fullName.hashCode() * 31) + this.owner.hashCode()) * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + (this.avatarUrl == null ? 0 : this.avatarUrl.hashCode())) * 31) + Integer.hashCode(this.stars)) * 31) + this.license.hashCode()) * 31) + this.categoryKey.hashCode()) * 31) + this.installability.hashCode()) * 31) + this.repoUrl.hashCode()) * 31) + this.defaultBranch.hashCode()) * 31) + Long.hashCode(this.pushedAt)) * 31) + this.topics.hashCode();
    }

    public String toString() {
        return "MarketPlugin(fullName=" + this.fullName + ", owner=" + this.owner + ", name=" + this.name + ", description=" + this.description + ", avatarUrl=" + this.avatarUrl + ", stars=" + this.stars + ", license=" + this.license + ", categoryKey=" + this.categoryKey + ", installability=" + this.installability + ", repoUrl=" + this.repoUrl + ", defaultBranch=" + this.defaultBranch + ", pushedAt=" + this.pushedAt + ", topics=" + this.topics + ")";
    }

    public MarketPlugin(String fullName, String owner, String name, String description, String avatarUrl, int stars, String license, String categoryKey, String installability, String repoUrl, String defaultBranch, long pushedAt, List<String> topics) {
        Intrinsics.checkNotNullParameter(fullName, "fullName");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(license, "license");
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(installability, "installability");
        Intrinsics.checkNotNullParameter(repoUrl, "repoUrl");
        Intrinsics.checkNotNullParameter(defaultBranch, "defaultBranch");
        Intrinsics.checkNotNullParameter(topics, "topics");
        this.fullName = fullName;
        this.owner = owner;
        this.name = name;
        this.description = description;
        this.avatarUrl = avatarUrl;
        this.stars = stars;
        this.license = license;
        this.categoryKey = categoryKey;
        this.installability = installability;
        this.repoUrl = repoUrl;
        this.defaultBranch = defaultBranch;
        this.pushedAt = pushedAt;
        this.topics = topics;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final String getOwner() {
        return this.owner;
    }

    public final String getName() {
        return this.name;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final int getStars() {
        return this.stars;
    }

    public final String getLicense() {
        return this.license;
    }

    public final String getCategoryKey() {
        return this.categoryKey;
    }

    public final String getInstallability() {
        return this.installability;
    }

    public final String getRepoUrl() {
        return this.repoUrl;
    }

    public final String getDefaultBranch() {
        return this.defaultBranch;
    }

    public final long getPushedAt() {
        return this.pushedAt;
    }

    public final List<String> getTopics() {
        return this.topics;
    }

    public final String getId() {
        String lowerCase = StringsKt.replace$default(this.fullName, IOUtils.DIR_SEPARATOR_UNIX, '_', false, 4, (Object) null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public final boolean getOneClick() {
        return Intrinsics.areEqual(this.installability, "verified");
    }

    /* JADX INFO: compiled from: PluginMarket.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/mibot/plugins/MarketPlugin$Companion;", "", "<init>", "()V", MainScreenWatch.KEY_FROM, "Lcom/openminis/app/mibot/plugins/MarketPlugin;", "j", "Lorg/json/JSONObject;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
        public final MarketPlugin from(JSONObject j) {
            Object objM13175constructorimpl;
            List listEmptyList;
            Intrinsics.checkNotNullParameter(j, "j");
            String strOptString = j.optString("fullName");
            String str = null;
            if (StringsKt.isBlank(strOptString)) {
                return null;
            }
            String full = strOptString;
            String strOptString2 = j.optString("repositoryUrl");
            if (StringsKt.isBlank(strOptString2)) {
                strOptString2 = "https://github.com/" + full;
            }
            String repo = strOptString2;
            try {
                Result.Companion companion = Result.INSTANCE;
                Companion companion2 = this;
                String path = new URL(repo).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                objM13175constructorimpl = Result.m13175constructorimpl(StringsKt.trim(path, IOUtils.DIR_SEPARATOR_UNIX));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String path2 = (String) objM13175constructorimpl;
            if (path2 != null) {
                String $this$count$iv = path2;
                int count$iv = 0;
                for (int i = 0; i < $this$count$iv.length(); i++) {
                    char element$iv = $this$count$iv.charAt(i);
                    char c = element$iv == '/' ? (char) 1 : (char) 0;
                    if (c != 0) {
                        count$iv++;
                    }
                }
                if (!(count$iv == 1)) {
                    path2 = null;
                }
                if (path2 == null) {
                    path2 = full;
                }
            } else {
                path2 = full;
            }
            Intrinsics.checkNotNull(full);
            Intrinsics.checkNotNull(path2);
            String strSubstringBefore$default = StringsKt.substringBefore$default(path2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            String strSubstringAfter$default = StringsKt.substringAfter$default(path2, IOUtils.DIR_SEPARATOR_UNIX, (String) null, 2, (Object) null);
            String strOptString3 = j.optString("description");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
            String strOptString4 = j.optString("avatarUrl");
            if (!StringsKt.isBlank(strOptString4)) {
                str = strOptString4;
            }
            String repo2 = str;
            int iOptInt = j.optInt("stars");
            String strOptString5 = j.optString("license");
            if (StringsKt.isBlank(strOptString5)) {
                strOptString5 = "—";
            }
            Intrinsics.checkNotNullExpressionValue(strOptString5, "ifBlank(...)");
            String str2 = strOptString5;
            String strOptString6 = j.optString("categoryKey");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            String strOptString7 = j.optString("installability");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            Intrinsics.checkNotNull(repo);
            String strOptString8 = j.optString("defaultBranch");
            if (StringsKt.isBlank(strOptString8)) {
                strOptString8 = "main";
            }
            Intrinsics.checkNotNullExpressionValue(strOptString8, "ifBlank(...)");
            String str3 = strOptString8;
            long jOptLong = j.optLong("pushedAt");
            JSONArray a = j.optJSONArray("topics");
            if (a != null) {
                int length = a.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i2 = 0; i2 < length; i2++) {
                    int it = i2;
                    arrayList.add(a.optString(it));
                }
                listEmptyList = arrayList;
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            return new MarketPlugin(full, strSubstringBefore$default, strSubstringAfter$default, strOptString3, repo2, iOptInt, str2, strOptString6, strOptString7, repo, str3, jOptLong, listEmptyList);
        }
    }
}
