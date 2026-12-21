package com.openminis.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.cap.phone.PhoneGroupKt;
import com.openminis.app.BuildConfig;
import com.openminis.app.logging.AppLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: UpdateStateStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001JB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020,H\u0002J\u0016\u0010.\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010/\u001a\u00020\u001dJ\u0016\u00100\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u00101\u001a\u00020#J\u000e\u00102\u001a\u0002032\u0006\u0010+\u001a\u00020,J&\u00104\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u00105\u001a\u0002062\u0006\u0010/\u001a\u00020\u001d2\u0006\u00107\u001a\u000208J\u0010\u00109\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020,J2\u0010:\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u00105\u001a\u0002062\b\u00109\u001a\u0004\u0018\u00010\u00052\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020#J\u001a\u0010>\u001a\u00020*2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010<H\u0002J\u0010\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010+\u001a\u00020,J \u0010B\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010C\u001a\u00020\u00052\u0006\u0010D\u001a\u00020#H\u0002J\u001d\u0010E\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010F\u001a\u0004\u0018\u000108¢\u0006\u0002\u0010GJ\u001d\u0010H\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010F\u001a\u0004\u0018\u000108¢\u0006\u0002\u0010GJ\b\u0010I\u001a\u00020*H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020#0\u001f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!¨\u0006K"}, d2 = {"Lcom/openminis/app/data/UpdateStateStore;", "", "<init>", "()V", "TAG", "", "PREFS", "K_CHANNEL", "K_AUTO", "K_SUCCESS", "K_ATTEMPT", "K_CACHE_CHANNEL", "K_CACHE_CODE", "K_ETAG", "K_AV_NAME", "K_AV_CODE", "K_AV_TAG", "K_AV_URL", "K_AV_SIZE", "K_AV_SHA", "K_AV_LOG", "K_AV_TITLE", "K_AV_PAGE", "K_SKIPPED", "K_DOWNLOADED", "prefs", "Landroid/content/SharedPreferences;", "_channel", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/openminis/app/data/UpdatePolicy$Channel;", UpdateStateStore.K_CHANNEL, "Lkotlinx/coroutines/flow/StateFlow;", "getChannel", "()Lkotlinx/coroutines/flow/StateFlow;", "_autoEnabled", "", "autoEnabled", "getAutoEnabled", "_hasUpdateBadge", "hasUpdateBadge", "getHasUpdateBadge", "init", "", "context", "Landroid/content/Context;", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "setChannel", "ch", "setAutoEnabled", "on", "throttleState", "Lcom/openminis/app/data/UpdatePolicy$ThrottleState;", "beginAttempt", MainScreenWatch.KEY_NOW, "", "localCode", "", UpdateStateStore.K_ETAG, "markSuccess", "available", "Lcom/openminis/app/data/UpdateStateStore$Available;", "notModified", "writeAvailable", "e", "Landroid/content/SharedPreferences$Editor;", "a", "clearCache", "why", "clearAttempt", "skip", "versionCode", "(Landroid/content/Context;Ljava/lang/Integer;)V", "markDownloaded", "refreshBadge", "Available", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateStateStore {
    private static final String K_ATTEMPT = "lastAttemptAt";
    private static final String K_AUTO = "autoCheckEnabled";
    private static final String K_AV_CODE = "availableVersionCode";
    private static final String K_AV_LOG = "changelog";
    private static final String K_AV_NAME = "availableVersionName";
    private static final String K_AV_PAGE = "releaseUrl";
    private static final String K_AV_SHA = "apkSha256";
    private static final String K_AV_SIZE = "apkSize";
    private static final String K_AV_TAG = "availableTag";
    private static final String K_AV_TITLE = "releaseName";
    private static final String K_AV_URL = "apkUrl";
    private static final String K_CACHE_CHANNEL = "cacheChannel";
    private static final String K_CACHE_CODE = "cacheVersionCode";
    private static final String K_CHANNEL = "channel";
    private static final String K_DOWNLOADED = "downloadedVersionCode";
    private static final String K_ETAG = "etag";
    private static final String K_SKIPPED = "skippedVersionCode";
    private static final String K_SUCCESS = "lastCheckSuccessAt";
    private static final String PREFS = "update_state";
    private static final String TAG = "UpdateState";
    private static volatile SharedPreferences prefs;
    public static final UpdateStateStore INSTANCE = new UpdateStateStore();
    private static final MutableStateFlow<UpdatePolicy.Channel> _channel = StateFlowKt.MutableStateFlow(UpdatePolicy.Channel.INSTANCE.parse(BuildConfig.UPDATE_CHANNEL));
    private static final StateFlow<UpdatePolicy.Channel> channel = FlowKt.asStateFlow(_channel);
    private static final MutableStateFlow<Boolean> _autoEnabled = StateFlowKt.MutableStateFlow(true);
    private static final StateFlow<Boolean> autoEnabled = FlowKt.asStateFlow(_autoEnabled);
    private static final MutableStateFlow<Boolean> _hasUpdateBadge = StateFlowKt.MutableStateFlow(false);
    private static final StateFlow<Boolean> hasUpdateBadge = FlowKt.asStateFlow(_hasUpdateBadge);
    public static final int $stable = 8;

    private UpdateStateStore() {
    }

    /* JADX INFO: compiled from: UpdateStateStore.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jl\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\u0006HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006-"}, d2 = {"Lcom/openminis/app/data/UpdateStateStore$Available;", "", "tag", "", "versionName", "versionCode", "", UpdateStateStore.K_AV_URL, UpdateStateStore.K_AV_SIZE, "", "sha256", UpdateStateStore.K_AV_LOG, UpdateStateStore.K_AV_TITLE, UpdateStateStore.K_AV_PAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Ljava/lang/String;", "getVersionName", "getVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getApkUrl", "getApkSize", "()J", "getSha256", "getChangelog", "getReleaseName", "getReleaseUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/openminis/app/data/UpdateStateStore$Available;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Available {
        public static final int $stable = 0;
        private final long apkSize;
        private final String apkUrl;
        private final String changelog;
        private final String releaseName;
        private final String releaseUrl;
        private final String sha256;
        private final String tag;
        private final Integer versionCode;
        private final String versionName;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getVersionName() {
            return this.versionName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getVersionCode() {
            return this.versionCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getApkUrl() {
            return this.apkUrl;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getApkSize() {
            return this.apkSize;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getChangelog() {
            return this.changelog;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getReleaseName() {
            return this.releaseName;
        }

        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getReleaseUrl() {
            return this.releaseUrl;
        }

        public final Available copy(String tag, String versionName, Integer versionCode, String apkUrl, long apkSize, String sha256, String changelog, String releaseName, String releaseUrl) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
            Intrinsics.checkNotNullParameter(changelog, "changelog");
            Intrinsics.checkNotNullParameter(releaseName, "releaseName");
            Intrinsics.checkNotNullParameter(releaseUrl, "releaseUrl");
            return new Available(tag, versionName, versionCode, apkUrl, apkSize, sha256, changelog, releaseName, releaseUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Available)) {
                return false;
            }
            Available available = (Available) other;
            return Intrinsics.areEqual(this.tag, available.tag) && Intrinsics.areEqual(this.versionName, available.versionName) && Intrinsics.areEqual(this.versionCode, available.versionCode) && Intrinsics.areEqual(this.apkUrl, available.apkUrl) && this.apkSize == available.apkSize && Intrinsics.areEqual(this.sha256, available.sha256) && Intrinsics.areEqual(this.changelog, available.changelog) && Intrinsics.areEqual(this.releaseName, available.releaseName) && Intrinsics.areEqual(this.releaseUrl, available.releaseUrl);
        }

        public int hashCode() {
            return (((((((((((((((this.tag.hashCode() * 31) + this.versionName.hashCode()) * 31) + (this.versionCode == null ? 0 : this.versionCode.hashCode())) * 31) + this.apkUrl.hashCode()) * 31) + Long.hashCode(this.apkSize)) * 31) + (this.sha256 != null ? this.sha256.hashCode() : 0)) * 31) + this.changelog.hashCode()) * 31) + this.releaseName.hashCode()) * 31) + this.releaseUrl.hashCode();
        }

        public String toString() {
            return "Available(tag=" + this.tag + ", versionName=" + this.versionName + ", versionCode=" + this.versionCode + ", apkUrl=" + this.apkUrl + ", apkSize=" + this.apkSize + ", sha256=" + this.sha256 + ", changelog=" + this.changelog + ", releaseName=" + this.releaseName + ", releaseUrl=" + this.releaseUrl + ")";
        }

        public Available(String tag, String versionName, Integer versionCode, String apkUrl, long apkSize, String sha256, String changelog, String releaseName, String releaseUrl) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            Intrinsics.checkNotNullParameter(versionName, "versionName");
            Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
            Intrinsics.checkNotNullParameter(changelog, "changelog");
            Intrinsics.checkNotNullParameter(releaseName, "releaseName");
            Intrinsics.checkNotNullParameter(releaseUrl, "releaseUrl");
            this.tag = tag;
            this.versionName = versionName;
            this.versionCode = versionCode;
            this.apkUrl = apkUrl;
            this.apkSize = apkSize;
            this.sha256 = sha256;
            this.changelog = changelog;
            this.releaseName = releaseName;
            this.releaseUrl = releaseUrl;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public final Integer getVersionCode() {
            return this.versionCode;
        }

        public final String getApkUrl() {
            return this.apkUrl;
        }

        public final long getApkSize() {
            return this.apkSize;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final String getChangelog() {
            return this.changelog;
        }

        public final String getReleaseName() {
            return this.releaseName;
        }

        public final String getReleaseUrl() {
            return this.releaseUrl;
        }
    }

    public final StateFlow<UpdatePolicy.Channel> getChannel() {
        return channel;
    }

    public final StateFlow<Boolean> getAutoEnabled() {
        return autoEnabled;
    }

    public final StateFlow<Boolean> getHasUpdateBadge() {
        return hasUpdateBadge;
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefs != null) {
            return;
        }
        synchronized (this) {
            if (prefs != null) {
                return;
            }
            SharedPreferences p = context.getApplicationContext().getSharedPreferences(PREFS, 0);
            prefs = p;
            _channel.setValue(UpdatePolicy.Channel.INSTANCE.parse(p.getString(K_CHANNEL, BuildConfig.UPDATE_CHANNEL)));
            _autoEnabled.setValue(Boolean.valueOf(p.getBoolean(K_AUTO, true)));
            INSTANCE.refreshBadge();
            Unit unit = Unit.INSTANCE;
        }
    }

    private final SharedPreferences p(Context context) {
        init(context);
        SharedPreferences sharedPreferences = prefs;
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    public final void setChannel(Context context, UpdatePolicy.Channel ch) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch, "ch");
        if (_channel.getValue() == ch) {
            return;
        }
        p(context).edit().putString(K_CHANNEL, ch.getId()).apply();
        _channel.setValue(ch);
        clearCache(context, "channel -> " + ch.getId(), true);
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] channel=" + ch.getId());
    }

    public final void setAutoEnabled(Context context, boolean on) {
        Intrinsics.checkNotNullParameter(context, "context");
        p(context).edit().putBoolean(K_AUTO, on).apply();
        _autoEnabled.setValue(Boolean.valueOf(on));
        refreshBadge();
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] autoCheck=" + on);
    }

    public final UpdatePolicy.ThrottleState throttleState(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences p = p(context);
        Long lValueOf = Long.valueOf(p.getLong(K_SUCCESS, -1L));
        long it = lValueOf.longValue();
        if (!(it >= 0)) {
            lValueOf = null;
        }
        Long lValueOf2 = Long.valueOf(p.getLong(K_ATTEMPT, -1L));
        long it2 = lValueOf2.longValue();
        if (!Boolean.valueOf(it2 >= 0).booleanValue()) {
            lValueOf2 = null;
        }
        String it3 = p.getString(K_CACHE_CHANNEL, null);
        UpdatePolicy.Channel channel2 = it3 != null ? UpdatePolicy.Channel.INSTANCE.parse(it3) : null;
        Integer numValueOf = Integer.valueOf(p.getInt(K_CACHE_CODE, -1));
        int it4 = numValueOf.intValue();
        return new UpdatePolicy.ThrottleState(lValueOf, lValueOf2, channel2, it4 >= 0 ? numValueOf : null);
    }

    public final void beginAttempt(Context context, long now, UpdatePolicy.Channel ch, int localCode) {
        Integer cacheVersionCode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ch, "ch");
        UpdatePolicy.ThrottleState s = throttleState(context);
        boolean bound = (s.getCacheChannel() == null && s.getCacheVersionCode() == null) ? false : true;
        if (bound && (s.getCacheChannel() != ch || (cacheVersionCode = s.getCacheVersionCode()) == null || cacheVersionCode.intValue() != localCode)) {
            UpdatePolicy.Channel cacheChannel = s.getCacheChannel();
            clearCache(context, "cache was for " + (cacheChannel != null ? cacheChannel.getId() : null) + "/" + s.getCacheVersionCode(), false);
        }
        p(context).edit().putLong(K_ATTEMPT, now).putString(K_CACHE_CHANNEL, ch.getId()).putInt(K_CACHE_CODE, localCode).apply();
    }

    public final String etag(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return p(context).getString(K_ETAG, null);
    }

    public final void markSuccess(Context context, long now, String etag, Available available, boolean notModified) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor e = p(context).edit().putLong(K_SUCCESS, now);
        if (!notModified) {
            if (etag != null) {
                e.putString(K_ETAG, etag);
            } else {
                e.remove(K_ETAG);
            }
            Intrinsics.checkNotNull(e);
            writeAvailable(e, available);
        }
        e.apply();
        refreshBadge();
    }

    private final void writeAvailable(SharedPreferences.Editor e, Available a) {
        if (a == null) {
            Iterable $this$forEach$iv = CollectionsKt.listOf((Object[]) new String[]{K_AV_NAME, K_AV_CODE, K_AV_TAG, K_AV_URL, K_AV_SIZE, K_AV_SHA, K_AV_LOG, K_AV_TITLE, K_AV_PAGE});
            for (Object element$iv : $this$forEach$iv) {
                String it = (String) element$iv;
                e.remove(it);
            }
            return;
        }
        e.putString(K_AV_NAME, a.getVersionName());
        if (a.getVersionCode() != null) {
            e.putInt(K_AV_CODE, a.getVersionCode().intValue());
        } else {
            e.remove(K_AV_CODE);
        }
        e.putString(K_AV_TAG, a.getTag());
        e.putString(K_AV_URL, a.getApkUrl());
        e.putLong(K_AV_SIZE, a.getApkSize());
        if (a.getSha256() != null) {
            e.putString(K_AV_SHA, a.getSha256());
        } else {
            e.remove(K_AV_SHA);
        }
        e.putString(K_AV_LOG, a.getChangelog());
        e.putString(K_AV_TITLE, a.getReleaseName());
        e.putString(K_AV_PAGE, a.getReleaseUrl());
    }

    public final Available available(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences p = p(context);
        String url = p.getString(K_AV_URL, null);
        if (url == null) {
            return null;
        }
        String string = p.getString(K_AV_TAG, "");
        String str = string == null ? "" : string;
        String string2 = p.getString(K_AV_NAME, "");
        String str2 = string2 == null ? "" : string2;
        Integer numValueOf = Integer.valueOf(p.getInt(K_AV_CODE, -1));
        int it = numValueOf.intValue();
        Integer num = it >= 0 ? numValueOf : null;
        long j = p.getLong(K_AV_SIZE, 0L);
        String string3 = p.getString(K_AV_SHA, null);
        String string4 = p.getString(K_AV_LOG, "");
        String str3 = string4 == null ? "" : string4;
        String string5 = p.getString(K_AV_TITLE, "");
        String str4 = string5 == null ? "" : string5;
        String string6 = p.getString(K_AV_PAGE, "");
        return new Available(str, str2, num, url, j, string3, str3, str4, string6 == null ? "" : string6);
    }

    private final void clearCache(Context context, String why, boolean clearAttempt) {
        SharedPreferences.Editor e = p(context).edit().remove(K_SUCCESS).remove(K_ETAG).remove(K_CACHE_CHANNEL).remove(K_CACHE_CODE);
        if (clearAttempt) {
            e.remove(K_ATTEMPT);
        }
        Intrinsics.checkNotNull(e);
        writeAvailable(e, null);
        e.apply();
        refreshBadge();
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] cache cleared (" + why + ")");
    }

    public final void skip(Context context, Integer versionCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (versionCode == null) {
            return;
        }
        p(context).edit().putInt(K_SKIPPED, versionCode.intValue()).apply();
        refreshBadge();
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] skipped build " + versionCode);
    }

    public final void markDownloaded(Context context, Integer versionCode) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (versionCode == null) {
            return;
        }
        p(context).edit().putInt(K_DOWNLOADED, versionCode.intValue()).apply();
        refreshBadge();
    }

    private final void refreshBadge() {
        SharedPreferences p = prefs;
        if (p == null) {
            return;
        }
        MutableStateFlow<Boolean> mutableStateFlow = _hasUpdateBadge;
        UpdatePolicy updatePolicy = UpdatePolicy.INSTANCE;
        boolean zBooleanValue = _autoEnabled.getValue().booleanValue();
        Integer numValueOf = Integer.valueOf(p.getInt(K_AV_CODE, -1));
        int it = numValueOf.intValue();
        int it2 = it >= 0 ? 1 : 0;
        Integer num = it2 != 0 ? numValueOf : null;
        Integer numValueOf2 = Integer.valueOf(p.getInt(K_SKIPPED, -1));
        int it3 = numValueOf2.intValue();
        int it4 = it3 >= 0 ? 1 : 0;
        Integer num2 = it4 != 0 ? numValueOf2 : null;
        Integer numValueOf3 = Integer.valueOf(p.getInt(K_DOWNLOADED, -1));
        int it5 = numValueOf3.intValue();
        mutableStateFlow.setValue(Boolean.valueOf(updatePolicy.hasUpdateBadge(true, zBooleanValue, num, 11, num2, it5 >= 0 ? numValueOf3 : null)));
    }
}
