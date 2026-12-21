package com.openminis.app.data;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import androidx.autofill.HintConstants;
import androidx.core.content.FileProvider;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.BuildConfig;
import com.openminis.app.R;
import com.openminis.app.data.db.FolderEntity;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.network.NetworkHttp;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: UpdateChecker.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003DEFB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0005H\u0002J0\u0010\u001f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!\u0018\u00010 2\u0006\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0005H\u0002J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010&\u001a\u00020'H\u0000¢\u0006\u0002\b(JH\u0010)\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+2\b\u0010$\u001a\u0004\u0018\u00010\u00052\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u00052\u0006\u00100\u001a\u00020\tH\u0002JX\u00102\u001a\u0002032\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u00052\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00106\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u00108\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;09H\u0086@¢\u0006\u0002\u0010<J\u000e\u0010=\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010>\u001a\u00020;2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010?\u001a\u0004\u0018\u00010@2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0018\u0010A\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020@J\u0016\u0010C\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010B\u001a\u00020@R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0014R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006G"}, d2 = {"Lcom/openminis/app/data/UpdateChecker;", "", "<init>", "()V", "TAG", "", "DOWNLOAD_FILENAME", "UPDATES_DIR", "PER_PAGE", "", "MAX_PAGES", "baseClient", "Lokhttp3/OkHttpClient;", "client", "getClient", "()Lokhttp3/OkHttpClient;", "inFlight", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isChecking", "", "()Z", "toResult", "Lcom/openminis/app/data/UpdateChecker$CheckResult$UpdateAvailable;", "Lcom/openminis/app/data/UpdateStateStore$Available;", "check", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "context", "Landroid/content/Context;", HelperHandoff.KEY_REASON, "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runCheck", "fetchPage", "Lkotlin/Pair;", "", "Lcom/openminis/app/data/UpdatePolicy$Release;", "page", "etag", "parseReleases", "arr", "Lorg/json/JSONArray;", "parseReleases$app_githubDebug", "decide", MainScreenWatch.KEY_NOW, "", "releases", "channel", "Lcom/openminis/app/data/UpdatePolicy$Channel;", "localName", "localCode", "RELEASES_URL", "download", "Lcom/openminis/app/data/UpdateChecker$DownloadResult;", ImagesContract.URL, "versionName", "versionCode", "expectedSha256", "onProgress", "Lkotlin/Function1;", "", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "canInstall", "openInstallPermissionSettings", "resumablePendingFile", "Ljava/io/File;", "archiveRefusal", "apk", "installApk", "CheckResult", "DownloadResult", "HttpFailure", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateChecker {
    private static final String DOWNLOAD_FILENAME = "minis-update.apk";
    private static final int MAX_PAGES = 5;
    private static final int PER_PAGE = 100;
    public static final String RELEASES_URL = "https://github.com/OpenMinis/OpenMinis/releases";
    private static final String TAG = "UpdateChecker";
    private static final String UPDATES_DIR = "updates";
    public static final UpdateChecker INSTANCE = new UpdateChecker();
    private static final OkHttpClient baseClient = new OkHttpClient.Builder().connectTimeout(15, TimeUnit.SECONDS).readTimeout(60, TimeUnit.SECONDS).build();
    private static final AtomicBoolean inFlight = new AtomicBoolean(false);
    public static final int $stable = 8;

    private UpdateChecker() {
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult;", "", "<init>", "()V", "UpdateAvailable", "UpToDate", "NoReleaseAvailable", "NoApkAsset", "Error", "Forbidden", "NetworkUnreachable", "Lcom/openminis/app/data/UpdateChecker$CheckResult$Error;", "Lcom/openminis/app/data/UpdateChecker$CheckResult$Forbidden;", "Lcom/openminis/app/data/UpdateChecker$CheckResult$NetworkUnreachable;", "Lcom/openminis/app/data/UpdateChecker$CheckResult$NoApkAsset;", "Lcom/openminis/app/data/UpdateChecker$CheckResult$NoReleaseAvailable;", "Lcom/openminis/app/data/UpdateChecker$CheckResult$UpToDate;", "Lcom/openminis/app/data/UpdateChecker$CheckResult$UpdateAvailable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class CheckResult {
        public static final int $stable = 0;

        public /* synthetic */ CheckResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private CheckResult() {
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jl\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020\u0006HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006."}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$UpdateAvailable;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "tagName", "", "versionName", "versionCode", "", "releaseName", "changelog", "apkUrl", "apkSizeBytes", "", "sha256", "releaseUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getTagName", "()Ljava/lang/String;", "getVersionName", "getVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getReleaseName", "getChangelog", "getApkUrl", "getApkSizeBytes", "()J", "getSha256", "getReleaseUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)Lcom/openminis/app/data/UpdateChecker$CheckResult$UpdateAvailable;", "equals", "", "other", "", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UpdateAvailable extends CheckResult {
            public static final int $stable = 0;
            private final long apkSizeBytes;
            private final String apkUrl;
            private final String changelog;
            private final String releaseName;
            private final String releaseUrl;
            private final String sha256;
            private final String tagName;
            private final Integer versionCode;
            private final String versionName;

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTagName() {
                return this.tagName;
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
            public final String getReleaseName() {
                return this.releaseName;
            }

            /* JADX INFO: renamed from: component5, reason: from getter */
            public final String getChangelog() {
                return this.changelog;
            }

            /* JADX INFO: renamed from: component6, reason: from getter */
            public final String getApkUrl() {
                return this.apkUrl;
            }

            /* JADX INFO: renamed from: component7, reason: from getter */
            public final long getApkSizeBytes() {
                return this.apkSizeBytes;
            }

            /* JADX INFO: renamed from: component8, reason: from getter */
            public final String getSha256() {
                return this.sha256;
            }

            /* JADX INFO: renamed from: component9, reason: from getter */
            public final String getReleaseUrl() {
                return this.releaseUrl;
            }

            public final UpdateAvailable copy(String tagName, String versionName, Integer versionCode, String releaseName, String changelog, String apkUrl, long apkSizeBytes, String sha256, String releaseUrl) {
                Intrinsics.checkNotNullParameter(tagName, "tagName");
                Intrinsics.checkNotNullParameter(versionName, "versionName");
                Intrinsics.checkNotNullParameter(releaseName, "releaseName");
                Intrinsics.checkNotNullParameter(changelog, "changelog");
                Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
                Intrinsics.checkNotNullParameter(releaseUrl, "releaseUrl");
                return new UpdateAvailable(tagName, versionName, versionCode, releaseName, changelog, apkUrl, apkSizeBytes, sha256, releaseUrl);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpdateAvailable)) {
                    return false;
                }
                UpdateAvailable updateAvailable = (UpdateAvailable) other;
                return Intrinsics.areEqual(this.tagName, updateAvailable.tagName) && Intrinsics.areEqual(this.versionName, updateAvailable.versionName) && Intrinsics.areEqual(this.versionCode, updateAvailable.versionCode) && Intrinsics.areEqual(this.releaseName, updateAvailable.releaseName) && Intrinsics.areEqual(this.changelog, updateAvailable.changelog) && Intrinsics.areEqual(this.apkUrl, updateAvailable.apkUrl) && this.apkSizeBytes == updateAvailable.apkSizeBytes && Intrinsics.areEqual(this.sha256, updateAvailable.sha256) && Intrinsics.areEqual(this.releaseUrl, updateAvailable.releaseUrl);
            }

            public int hashCode() {
                return (((((((((((((((this.tagName.hashCode() * 31) + this.versionName.hashCode()) * 31) + (this.versionCode == null ? 0 : this.versionCode.hashCode())) * 31) + this.releaseName.hashCode()) * 31) + this.changelog.hashCode()) * 31) + this.apkUrl.hashCode()) * 31) + Long.hashCode(this.apkSizeBytes)) * 31) + (this.sha256 != null ? this.sha256.hashCode() : 0)) * 31) + this.releaseUrl.hashCode();
            }

            public String toString() {
                return "UpdateAvailable(tagName=" + this.tagName + ", versionName=" + this.versionName + ", versionCode=" + this.versionCode + ", releaseName=" + this.releaseName + ", changelog=" + this.changelog + ", apkUrl=" + this.apkUrl + ", apkSizeBytes=" + this.apkSizeBytes + ", sha256=" + this.sha256 + ", releaseUrl=" + this.releaseUrl + ")";
            }

            public final String getTagName() {
                return this.tagName;
            }

            public final String getVersionName() {
                return this.versionName;
            }

            public final Integer getVersionCode() {
                return this.versionCode;
            }

            public final String getReleaseName() {
                return this.releaseName;
            }

            public final String getChangelog() {
                return this.changelog;
            }

            public final String getApkUrl() {
                return this.apkUrl;
            }

            public final long getApkSizeBytes() {
                return this.apkSizeBytes;
            }

            public final String getSha256() {
                return this.sha256;
            }

            public final String getReleaseUrl() {
                return this.releaseUrl;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public UpdateAvailable(String tagName, String versionName, Integer versionCode, String releaseName, String changelog, String apkUrl, long apkSizeBytes, String sha256, String releaseUrl) {
                super(null);
                Intrinsics.checkNotNullParameter(tagName, "tagName");
                Intrinsics.checkNotNullParameter(versionName, "versionName");
                Intrinsics.checkNotNullParameter(releaseName, "releaseName");
                Intrinsics.checkNotNullParameter(changelog, "changelog");
                Intrinsics.checkNotNullParameter(apkUrl, "apkUrl");
                Intrinsics.checkNotNullParameter(releaseUrl, "releaseUrl");
                this.tagName = tagName;
                this.versionName = versionName;
                this.versionCode = versionCode;
                this.releaseName = releaseName;
                this.changelog = changelog;
                this.apkUrl = apkUrl;
                this.apkSizeBytes = apkSizeBytes;
                this.sha256 = sha256;
                this.releaseUrl = releaseUrl;
            }
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$UpToDate;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class UpToDate extends CheckResult {
            public static final int $stable = 0;
            public static final UpToDate INSTANCE = new UpToDate();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof UpToDate)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -393977219;
            }

            public String toString() {
                return "UpToDate";
            }

            private UpToDate() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$NoReleaseAvailable;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoReleaseAvailable extends CheckResult {
            public static final int $stable = 0;
            public static final NoReleaseAvailable INSTANCE = new NoReleaseAvailable();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NoReleaseAvailable)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1594645924;
            }

            public String toString() {
                return "NoReleaseAvailable";
            }

            private NoReleaseAvailable() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$NoApkAsset;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "tagName", "", "<init>", "(Ljava/lang/String;)V", "getTagName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NoApkAsset extends CheckResult {
            public static final int $stable = 0;
            private final String tagName;

            public static /* synthetic */ NoApkAsset copy$default(NoApkAsset noApkAsset, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = noApkAsset.tagName;
                }
                return noApkAsset.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getTagName() {
                return this.tagName;
            }

            public final NoApkAsset copy(String tagName) {
                Intrinsics.checkNotNullParameter(tagName, "tagName");
                return new NoApkAsset(tagName);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NoApkAsset) && Intrinsics.areEqual(this.tagName, ((NoApkAsset) other).tagName);
            }

            public int hashCode() {
                return this.tagName.hashCode();
            }

            public String toString() {
                return "NoApkAsset(tagName=" + this.tagName + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NoApkAsset(String tagName) {
                super(null);
                Intrinsics.checkNotNullParameter(tagName, "tagName");
                this.tagName = tagName;
            }

            public final String getTagName() {
                return this.tagName;
            }
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$Error;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends CheckResult {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Error copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$Forbidden;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Forbidden extends CheckResult {
            public static final int $stable = 0;
            public static final Forbidden INSTANCE = new Forbidden();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Forbidden)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 788183008;
            }

            public String toString() {
                return "Forbidden";
            }

            private Forbidden() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$CheckResult$NetworkUnreachable;", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class NetworkUnreachable extends CheckResult {
            public static final int $stable = 0;
            public static final NetworkUnreachable INSTANCE = new NetworkUnreachable();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof NetworkUnreachable)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1690757055;
            }

            public String toString() {
                return "NetworkUnreachable";
            }

            private NetworkUnreachable() {
                super(null);
            }
        }
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$DownloadResult;", "", "<init>", "()V", "Success", "Error", "Lcom/openminis/app/data/UpdateChecker$DownloadResult$Error;", "Lcom/openminis/app/data/UpdateChecker$DownloadResult$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class DownloadResult {
        public static final int $stable = 0;

        public /* synthetic */ DownloadResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$DownloadResult$Success;", "Lcom/openminis/app/data/UpdateChecker$DownloadResult;", "file", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "getFile", "()Ljava/io/File;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends DownloadResult {
            public static final int $stable = 8;
            private final File file;

            public static /* synthetic */ Success copy$default(Success success, File file, int i, Object obj) {
                if ((i & 1) != 0) {
                    file = success.file;
                }
                return success.copy(file);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final File getFile() {
                return this.file;
            }

            public final Success copy(File file) {
                Intrinsics.checkNotNullParameter(file, "file");
                return new Success(file);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.file, ((Success) other).file);
            }

            public int hashCode() {
                return this.file.hashCode();
            }

            public String toString() {
                return "Success(file=" + this.file + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(File file) {
                super(null);
                Intrinsics.checkNotNullParameter(file, "file");
                this.file = file;
            }

            public final File getFile() {
                return this.file;
            }
        }

        private DownloadResult() {
        }

        /* JADX INFO: compiled from: UpdateChecker.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$DownloadResult$Error;", "Lcom/openminis/app/data/UpdateChecker$DownloadResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Error extends DownloadResult {
            public static final int $stable = 0;
            private final String message;

            public static /* synthetic */ Error copy$default(Error error, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                return error.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public final Error copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.message + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OkHttpClient getClient() {
        return NetworkHttp.INSTANCE.client("default", baseClient);
    }

    public final boolean isChecking() {
        return inFlight.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CheckResult.UpdateAvailable toResult(UpdateStateStore.Available $this$toResult) {
        return new CheckResult.UpdateAvailable($this$toResult.getTag(), $this$toResult.getVersionName(), $this$toResult.getVersionCode(), $this$toResult.getReleaseName(), $this$toResult.getChangelog(), $this$toResult.getApkUrl(), $this$toResult.getApkSize(), $this$toResult.getSha256(), $this$toResult.getReleaseUrl());
    }

    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/openminis/app/data/UpdateChecker$HttpFailure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "result", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "<init>", "(Lcom/openminis/app/data/UpdateChecker$CheckResult;)V", "getResult", "()Lcom/openminis/app/data/UpdateChecker$CheckResult;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class HttpFailure extends Exception {
        private final CheckResult result;

        public HttpFailure(CheckResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public final CheckResult getResult() {
            return this.result;
        }
    }

    /* JADX INFO: renamed from: com.openminis.app.data.UpdateChecker$check$2, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/UpdateChecker$CheckResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.UpdateChecker$check$2", f = "UpdateChecker.kt", i = {}, l = {123}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CheckResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$reason = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$context, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CheckResult> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            CheckResult result;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    UpdateStateStore.INSTANCE.init(this.$context);
                    if (UpdateChecker.inFlight.compareAndSet(false, true)) {
                        try {
                            return UpdateChecker.INSTANCE.runCheck(this.$context, this.$reason);
                        } finally {
                            UpdateChecker.inFlight.set(false);
                        }
                    }
                    AppLogger.INSTANCE.info(UpdateChecker.TAG, "[UpdateCheck] " + this.$reason + ": a check is already running");
                    break;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (UpdateChecker.inFlight.get()) {
                this.label = 1;
                if (DelayKt.delay(100L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            UpdateStateStore.Available available = UpdateStateStore.INSTANCE.available(this.$context);
            if (available == null || (result = UpdateChecker.INSTANCE.toResult(available)) == null) {
                result = CheckResult.UpToDate.INSTANCE;
            }
            return result;
        }
    }

    public static /* synthetic */ Object check$default(UpdateChecker updateChecker, Context context, String str, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            str = FolderEntity.ORIGIN_MANUAL;
        }
        return updateChecker.check(context, str, continuation);
    }

    public final Object check(Context context, String reason, Continuation<? super CheckResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, reason, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:90:0x01f5  */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x00ba: MOVE (r3 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:22:0x00b6 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x00c3: MOVE (r3 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:24:0x00bf */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x00cc: MOVE (r3 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:26:0x00c8 */
    /* JADX WARN: Not initialized variable reg: 20, insn: 0x00d5: MOVE (r3 I:??[OBJECT, ARRAY]) = (r20 I:??[OBJECT, ARRAY]), block:B:28:0x00d1 */
    public final CheckResult runCheck(Context context, String reason) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String message;
        String str6;
        String str7;
        String str8;
        String str9;
        CheckResult result;
        List<UpdatePolicy.Release> second;
        UpdatePolicy.Channel channel = UpdateStateStore.INSTANCE.getChannel().getValue();
        long now = System.currentTimeMillis();
        UpdateStateStore.INSTANCE.beginAttempt(context, now, channel, 11);
        String etag = UpdateStateStore.INSTANCE.etag(context);
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] request reason=" + reason + " channel=" + channel.getId() + " local=" + BuildConfig.VERSION_NAME + " (11) repo=omegabot/omegabot etag=" + (etag != null));
        try {
            try {
                Pair<String, List<UpdatePolicy.Release>> pairFetchPage = fetchPage(1, etag);
                try {
                    try {
                        if (pairFetchPage == null) {
                            try {
                                AppLogger.INSTANCE.info(TAG, "[UpdateCheck] 304 not modified");
                                UpdateStateStore.INSTANCE.markSuccess(context, now, etag, null, true);
                                UpdateStateStore.Available available = UpdateStateStore.INSTANCE.available(context);
                                if (available == null || (result = toResult(available)) == null) {
                                    result = CheckResult.UpToDate.INSTANCE;
                                }
                                return result;
                            } catch (ConnectException e) {
                                e = e;
                                str5 = TAG;
                                AppLogger.INSTANCE.error(str5, "check failed: ConnectException: " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (SocketTimeoutException e2) {
                                e = e2;
                                str4 = TAG;
                                AppLogger.INSTANCE.error(str4, "check failed: SocketTimeoutException: " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (UnknownHostException e3) {
                                e = e3;
                                str3 = TAG;
                                AppLogger.INSTANCE.error(str3, "check failed: UnknownHostException: " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (IOException e4) {
                                e = e4;
                                str2 = TAG;
                                AppLogger.INSTANCE.error(str2, "check failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (Exception e5) {
                                e = e5;
                                str = TAG;
                                AppLogger.INSTANCE.error(str, "check failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                return new CheckResult.Error(message);
                            }
                        }
                        str = TAG;
                        try {
                            List<UpdatePolicy.Release> mutableList = CollectionsKt.toMutableList((Collection) pairFetchPage.getSecond());
                            int page = 1;
                            int lastSize = pairFetchPage.getSecond().size();
                            try {
                                while (lastSize >= 100 && page < 5) {
                                    page++;
                                    Pair<String, List<UpdatePolicy.Release>> pairFetchPage2 = fetchPage(page, null);
                                    if (pairFetchPage2 != null && (second = pairFetchPage2.getSecond()) != null) {
                                        CollectionsKt.addAll(mutableList, second);
                                        lastSize = second.size();
                                    }
                                    return decide(context, now, pairFetchPage.getFirst(), mutableList, channel, BuildConfig.VERSION_NAME, 11);
                                }
                                return decide(context, now, pairFetchPage.getFirst(), mutableList, channel, BuildConfig.VERSION_NAME, 11);
                            } catch (HttpFailure e6) {
                                f = e6;
                            } catch (ConnectException e7) {
                                e = e7;
                                str5 = str;
                                AppLogger.INSTANCE.error(str5, "check failed: ConnectException: " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (SocketTimeoutException e8) {
                                e = e8;
                                str4 = str;
                                AppLogger.INSTANCE.error(str4, "check failed: SocketTimeoutException: " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (UnknownHostException e9) {
                                e = e9;
                                str3 = str;
                                AppLogger.INSTANCE.error(str3, "check failed: UnknownHostException: " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (IOException e10) {
                                e = e10;
                                str2 = str;
                                AppLogger.INSTANCE.error(str2, "check failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                return CheckResult.NetworkUnreachable.INSTANCE;
                            } catch (Exception e11) {
                                e = e11;
                                AppLogger.INSTANCE.error(str, "check failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                return new CheckResult.Error(message);
                            }
                        } catch (ConnectException e12) {
                            e = e12;
                            str5 = str;
                        } catch (SocketTimeoutException e13) {
                            e = e13;
                            str4 = str;
                        } catch (UnknownHostException e14) {
                            e = e14;
                            str3 = str;
                        } catch (IOException e15) {
                            e = e15;
                            str2 = str;
                        } catch (Exception e16) {
                            e = e16;
                            AppLogger.INSTANCE.error(str, "check failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            Intrinsics.checkNotNull(message);
                            return new CheckResult.Error(message);
                        }
                    } catch (HttpFailure e17) {
                        f = e17;
                    }
                } catch (ConnectException e18) {
                    e = e18;
                    str5 = str9;
                } catch (SocketTimeoutException e19) {
                    e = e19;
                    str4 = str8;
                } catch (UnknownHostException e20) {
                    e = e20;
                    str3 = str7;
                } catch (IOException e21) {
                    e = e21;
                    str2 = str6;
                } catch (Exception e22) {
                    e = e22;
                }
            } catch (HttpFailure e23) {
                f = e23;
            }
        } catch (ConnectException e24) {
            e = e24;
            str5 = TAG;
        } catch (SocketTimeoutException e25) {
            e = e25;
            str4 = TAG;
        } catch (UnknownHostException e26) {
            e = e26;
            str3 = TAG;
        } catch (IOException e27) {
            e = e27;
            str2 = TAG;
        } catch (Exception e28) {
            e = e28;
            str = TAG;
        }
        return f.getResult();
    }

    private final Pair<String, List<UpdatePolicy.Release>> fetchPage(int page, String etag) throws IOException {
        String body;
        Object objM13175constructorimpl;
        String url = "https://api.github.com/repos/omegabot/omegabot/releases?per_page=100&page=" + page;
        Request.Builder b = new Request.Builder().url(url).header(HttpHeaders.ACCEPT, "application/vnd.github+json").header("X-GitHub-Api-Version", "2022-11-28");
        if (etag != null) {
            b.header(HttpHeaders.IF_NONE_MATCH, etag);
        }
        Response responseExecute = getClient().newCall(b.build()).execute();
        try {
            Response resp = responseExecute;
            AppLogger.INSTANCE.info(TAG, "GET releases page=" + page + " HTTP " + resp.code());
            if (resp.code() == 304) {
                CloseableKt.closeFinally(responseExecute, null);
                return null;
            }
            if (resp.code() == 404) {
                Pair<String, List<UpdatePolicy.Release>> pair = TuplesKt.to(null, CollectionsKt.emptyList());
                CloseableKt.closeFinally(responseExecute, null);
                return pair;
            }
            if (resp.code() == 403 || resp.code() == 451) {
                AppLogger.INSTANCE.warning(TAG, "GitHub API " + resp.code() + " — geo-block or rate-limit");
                throw new HttpFailure(CheckResult.Forbidden.INSTANCE);
            }
            if (!resp.isSuccessful()) {
                AppLogger.INSTANCE.warning(TAG, "GitHub API " + resp.code());
                throw new HttpFailure(new CheckResult.Error("GitHub API " + resp.code()));
            }
            ResponseBody responseBodyBody = resp.body();
            if (responseBodyBody == null || (body = responseBodyBody.string()) == null) {
                throw new HttpFailure(new CheckResult.Error("empty body"));
            }
            UpdateChecker updateChecker = INSTANCE;
            try {
                Result.Companion companion = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(new JSONArray(body));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            JSONArray arr = (JSONArray) objM13175constructorimpl;
            if (arr == null) {
                throw new HttpFailure(new CheckResult.Error("bad JSON"));
            }
            Pair<String, List<UpdatePolicy.Release>> pair2 = TuplesKt.to(Response.header$default(resp, HttpHeaders.ETAG, null, 2, null), INSTANCE.parseReleases$app_githubDebug(arr));
            CloseableKt.closeFinally(responseExecute, null);
            return pair2;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(responseExecute, th2);
                throw th3;
            }
        }
    }

    public final List<UpdatePolicy.Release> parseReleases$app_githubDebug(JSONArray arr) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(arr, "arr");
        List out = new ArrayList();
        int i3 = 0;
        int length = arr.length();
        while (i3 < length) {
            JSONObject r = arr.optJSONObject(i3);
            if (r == null) {
                i = i3;
                i2 = length;
            } else {
                String tag = r.optString("tag_name");
                Intrinsics.checkNotNull(tag);
                if (tag.length() == 0) {
                    i = i3;
                    i2 = length;
                } else {
                    List assets = new ArrayList();
                    JSONArray ja = r.optJSONArray("assets");
                    int j = 0;
                    int length2 = ja != null ? ja.length() : 0;
                    while (j < length2) {
                        Intrinsics.checkNotNull(ja);
                        JSONObject a = ja.optJSONObject(j);
                        if (a != null) {
                            String strOptString = a.optString("browser_download_url");
                            String str = null;
                            if (strOptString.length() == 0) {
                                strOptString = null;
                            }
                            String url = strOptString;
                            if (url != null) {
                                UpdatePolicy updatePolicy = UpdatePolicy.INSTANCE;
                                String strOptString2 = a.optString("digest", "");
                                if (!(strOptString2.length() == 0)) {
                                    str = strOptString2;
                                }
                                String sha = updatePolicy.parseDigest(str);
                                String strOptString3 = a.optString(HintConstants.AUTOFILL_HINT_NAME);
                                Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                                assets.add(new UpdatePolicy.Asset(strOptString3, url, a.optLong("size", 0L), sha));
                            }
                        }
                        j++;
                        length = length;
                        i3 = i3;
                    }
                    i = i3;
                    i2 = length;
                    List list = out;
                    String strOptString4 = r.optString(HintConstants.AUTOFILL_HINT_NAME);
                    if (strOptString4.length() == 0) {
                        strOptString4 = tag;
                    }
                    Intrinsics.checkNotNullExpressionValue(strOptString4, "ifEmpty(...)");
                    String str2 = strOptString4;
                    boolean zOptBoolean = r.optBoolean("prerelease", false);
                    boolean zOptBoolean2 = r.optBoolean("draft", false);
                    String strOptString5 = r.optString(ChatSearchUnits.BODY, "");
                    Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                    String strOptString6 = r.optString("html_url", "");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                    list.add(new UpdatePolicy.Release(tag, str2, zOptBoolean, zOptBoolean2, strOptString5, assets, strOptString6));
                }
            }
            i3 = i + 1;
            length = i2;
        }
        return out;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x01dd A[LOOP:2: B:24:0x01a3->B:37:0x01dd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x01e7 A[EDGE_INSN: B:55:0x01e7->B:39:0x01e7 BREAK  A[LOOP:2: B:24:0x01a3->B:37:0x01dd], SYNTHETIC] */
    private final CheckResult decide(Context context, long now, String etag, List<UpdatePolicy.Release> releases, UpdatePolicy.Channel channel, String localName, int localCode) {
        Object element$iv;
        List eligible;
        List candidates;
        boolean z;
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        List<String> list = ArraysKt.toList(SUPPORTED_ABIS);
        List<UpdatePolicy.Release> $this$filter$iv = releases;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            UpdatePolicy.Release it = (UpdatePolicy.Release) element$iv$iv;
            if (UpdatePolicy.INSTANCE.eligible(it, channel)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List eligible2 = (List) destination$iv$iv;
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] releases=" + releases.size() + " eligible=" + eligible2.size() + " channel=" + channel.getId());
        if (eligible2.isEmpty()) {
            UpdateStateStore.INSTANCE.markSuccess(context, now, etag, null, false);
            return CheckResult.NoReleaseAvailable.INSTANCE;
        }
        List $this$mapNotNull$iv = eligible2;
        int $i$f$mapNotNull = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
            UpdatePolicy.Release it2 = (UpdatePolicy.Release) element$iv$iv$iv;
            int $i$f$mapNotNull2 = $i$f$mapNotNull;
            UpdatePolicy.Candidate candidate = UpdatePolicy.INSTANCE.toCandidate(it2, list);
            if (candidate != null) {
                destination$iv$iv2.add(candidate);
            }
            $this$mapNotNull$iv = $this$mapNotNull$iv2;
            $i$f$mapNotNull = $i$f$mapNotNull2;
        }
        List candidates2 = (List) destination$iv$iv2;
        UpdatePolicy.Candidate chosen = UpdatePolicy.INSTANCE.pickUpdate(candidates2, channel, localName, localCode);
        if (chosen != null) {
            UpdateStateStore.Available available = new UpdateStateStore.Available(chosen.getTag(), chosen.getVersionName(), chosen.getVersionCode(), chosen.getApk().getUrl(), chosen.getApk().getSize(), chosen.getApk().getSha256(), chosen.getChangelog(), chosen.getReleaseName(), chosen.getHtmlUrl());
            UpdateStateStore.INSTANCE.markSuccess(context, now, etag, available, false);
            AppLogger.INSTANCE.info(TAG, "[UpdateCheck] update available: " + UpdatePolicy.INSTANCE.displayVersion(localName, Integer.valueOf(localCode)) + " -> " + UpdatePolicy.INSTANCE.displayVersion(chosen.getVersionName(), chosen.getVersionCode()) + " tag=" + chosen.getTag() + " apk=" + chosen.getApk().getName());
            return toResult(available);
        }
        UpdateStateStore.INSTANCE.markSuccess(context, now, etag, null, false);
        List $this$firstOrNull$iv = eligible2;
        Iterator it3 = $this$firstOrNull$iv.iterator();
        while (true) {
            if (!it3.hasNext()) {
                element$iv = null;
                break;
            }
            element$iv = it3.next();
            UpdatePolicy.Release r = (UpdatePolicy.Release) element$iv;
            if (r.getPrerelease()) {
                eligible = eligible2;
                candidates = candidates2;
            } else {
                eligible = eligible2;
                candidates = candidates2;
                if (UpdatePolicy.INSTANCE.compareVersionNames(r.getTag(), localName) > 0 && UpdatePolicy.INSTANCE.chooseApk(r.getAssets(), list) == null) {
                    z = true;
                }
                if (z) {
                    break;
                }
                eligible2 = eligible;
                candidates2 = candidates;
            }
            z = false;
            if (z) {
                break;
                break;
            }
            eligible2 = eligible;
            candidates2 = candidates;
        }
        UpdatePolicy.Release noApk = (UpdatePolicy.Release) element$iv;
        if (noApk != null && channel == UpdatePolicy.Channel.STABLE) {
            AppLogger.INSTANCE.info(TAG, "[UpdateCheck] " + noApk.getTag() + " is newer but has no APK for " + list);
            return new CheckResult.NoApkAsset(noApk.getTag());
        }
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] up to date: " + UpdatePolicy.INSTANCE.displayVersion(localName, Integer.valueOf(localCode)) + " channel=" + channel.getId());
        return CheckResult.UpToDate.INSTANCE;
    }

    /* JADX INFO: renamed from: com.openminis.app.data.UpdateChecker$download$3, reason: invalid class name */
    /* JADX INFO: compiled from: UpdateChecker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/data/UpdateChecker$DownloadResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.data.UpdateChecker$download$3", f = "UpdateChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super DownloadResult>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $expectedSha256;
        final /* synthetic */ Function1<Float, Unit> $onProgress;
        final /* synthetic */ String $url;
        final /* synthetic */ Integer $versionCode;
        final /* synthetic */ String $versionName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass3(Context context, String str, String str2, String str3, Integer num, Function1<? super Float, Unit> function1, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$versionName = str;
            this.$url = str2;
            this.$expectedSha256 = str3;
            this.$versionCode = num;
            this.$onProgress = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$context, this.$versionName, this.$url, this.$expectedSha256, this.$versionCode, this.$onProgress, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super DownloadResult> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:134:0x02ed  */
        /* JADX WARN: Code duplicated, block: B:25:0x0082  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String message;
            String str;
            Throwable th;
            Throwable th2;
            Throwable th3;
            File outFile;
            Object objM13175constructorimpl;
            int lastReported;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Object $result = obj;
                    CoroutineScope $this$withContext = (CoroutineScope) this.L$0;
                    try {
                        File $this$invokeSuspend_u24lambda_u240 = new File(this.$context.getFilesDir(), UpdateChecker.UPDATES_DIR);
                        $this$invokeSuspend_u24lambda_u240.mkdirs();
                        String str2 = this.$versionName;
                        if (str2 != null) {
                            try {
                                String it = new Regex("[^A-Za-z0-9._-]").replace(str2, "_");
                                if (it == null) {
                                    str = UpdateChecker.DOWNLOAD_FILENAME;
                                } else {
                                    if (!(it.length() > 0)) {
                                        it = null;
                                    }
                                    if (it == null || (str = "minis-" + it + ".apk") == null) {
                                        str = UpdateChecker.DOWNLOAD_FILENAME;
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                AppLogger.INSTANCE.error(UpdateChecker.TAG, "download failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                                message = e.getMessage();
                                if (message == null) {
                                    message = e.getClass().getSimpleName();
                                }
                                Intrinsics.checkNotNull(message);
                                return new DownloadResult.Error(message);
                            }
                        } else {
                            str = UpdateChecker.DOWNLOAD_FILENAME;
                        }
                        String safeName = str;
                        File outFile2 = new File($this$invokeSuspend_u24lambda_u240, safeName);
                        if (outFile2.exists()) {
                            outFile2.delete();
                        }
                        try {
                            Request req = new Request.Builder().url(this.$url).build();
                            Response responseExecute = UpdateChecker.INSTANCE.getClient().newCall(req).execute();
                            Function1<Float, Unit> function1 = this.$onProgress;
                            try {
                                Response resp = responseExecute;
                                try {
                                    if (!resp.isSuccessful()) {
                                        DownloadResult.Error error = new DownloadResult.Error("HTTP " + resp.code());
                                        CloseableKt.closeFinally(responseExecute, null);
                                        return error;
                                    }
                                    ResponseBody body = resp.body();
                                    if (body == null) {
                                        DownloadResult.Error error2 = new DownloadResult.Error("empty body");
                                        CloseableKt.closeFinally(responseExecute, null);
                                        return error2;
                                    }
                                    Long lBoxLong = Boxing.boxLong(body.getContentLength());
                                    if (!(lBoxLong.longValue() > 0)) {
                                        lBoxLong = null;
                                    }
                                    long total = lBoxLong != null ? lBoxLong.longValue() : -1L;
                                    try {
                                        InputStream inputStreamByteStream = body.byteStream();
                                        try {
                                            try {
                                                InputStream input = inputStreamByteStream;
                                                FileOutputStream fileOutputStream = new FileOutputStream(outFile2);
                                                try {
                                                    FileOutputStream output = fileOutputStream;
                                                    byte[] buf = new byte[65536];
                                                    long totalRead = 0;
                                                    int lastReported2 = -1;
                                                    while (true) {
                                                        int it2 = input.read(buf);
                                                        $this$withContext = $this$withContext;
                                                        if (it2 == -1) {
                                                            File outFile3 = outFile2;
                                                            Unit unit = Unit.INSTANCE;
                                                            CloseableKt.closeFinally(fileOutputStream, null);
                                                            Unit unit2 = Unit.INSTANCE;
                                                            CloseableKt.closeFinally(inputStreamByteStream, null);
                                                            Unit unit3 = Unit.INSTANCE;
                                                            CloseableKt.closeFinally(responseExecute, null);
                                                            AppLogger.INSTANCE.info(UpdateChecker.TAG, "Downloaded " + outFile3.length() + " bytes to " + outFile3.getAbsolutePath());
                                                            try {
                                                                Result.Companion companion = Result.INSTANCE;
                                                                outFile = outFile3;
                                                                try {
                                                                    objM13175constructorimpl = Result.m13175constructorimpl(PendingUpdateStore.INSTANCE.sha256(outFile));
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    Result.Companion companion2 = Result.INSTANCE;
                                                                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                                                                }
                                                                break;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                outFile = outFile3;
                                                            }
                                                            Throwable it3 = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
                                                            if (it3 != null) {
                                                                AppLogger.INSTANCE.warning(UpdateChecker.TAG, "sha256 compute failed: " + it3.getMessage());
                                                            }
                                                            String sha = (String) (Result.m13181isFailureimpl(objM13175constructorimpl) ? null : objM13175constructorimpl);
                                                            if (this.$expectedSha256 != null && !StringsKt.equals(this.$expectedSha256, sha, true)) {
                                                                AppLogger.INSTANCE.error(UpdateChecker.TAG, "[UpdateCheck] sha256 mismatch - discarding the download");
                                                                outFile.delete();
                                                                String string = this.$context.getString(R.string.check_update_verify_failed);
                                                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                                                return new DownloadResult.Error(string);
                                                            }
                                                            if (this.$versionName != null) {
                                                                PendingUpdateStore pendingUpdateStore = PendingUpdateStore.INSTANCE;
                                                                Context context = this.$context;
                                                                String str3 = this.$versionName;
                                                                Integer num = this.$versionCode;
                                                                String absolutePath = outFile.getAbsolutePath();
                                                                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                                                pendingUpdateStore.setPending(context, new PendingUpdateStore.PendingUpdate(str3, num, absolutePath, outFile.length(), sha, System.currentTimeMillis()));
                                                            }
                                                            return new DownloadResult.Success(outFile);
                                                        }
                                                        output = output;
                                                        $result = $result;
                                                        try {
                                                            output.write(buf, 0, it2);
                                                            outFile2 = outFile2;
                                                            totalRead += (long) it2;
                                                            if (total > 0) {
                                                                int pct = (int) ((((long) 100) * totalRead) / total);
                                                                lastReported = lastReported2;
                                                                if (pct != lastReported) {
                                                                    lastReported2 = pct;
                                                                    function1.invoke(Boxing.boxFloat(pct / 100.0f));
                                                                }
                                                            } else {
                                                                lastReported = lastReported2;
                                                            }
                                                            lastReported2 = lastReported;
                                                        } catch (Throwable th6) {
                                                            th3 = th6;
                                                        }
                                                        th3 = th6;
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th7) {
                                                            CloseableKt.closeFinally(fileOutputStream, th3);
                                                            throw th7;
                                                        }
                                                    }
                                                } catch (Throwable th8) {
                                                    th3 = th8;
                                                }
                                            } catch (Throwable th9) {
                                                th2 = th9;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th10) {
                                                    CloseableKt.closeFinally(inputStreamByteStream, th2);
                                                    throw th10;
                                                }
                                            }
                                        } catch (Throwable th11) {
                                            th2 = th11;
                                            throw th2;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                            }
                            try {
                                throw th;
                            } catch (Throwable th15) {
                                CloseableKt.closeFinally(responseExecute, th);
                                throw th15;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            AppLogger.INSTANCE.error(UpdateChecker.TAG, "download failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
                            message = e.getMessage();
                            if (message == null) {
                                message = e.getClass().getSimpleName();
                            }
                            Intrinsics.checkNotNull(message);
                            return new DownloadResult.Error(message);
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit download$lambda$8(float it) {
        return Unit.INSTANCE;
    }

    public final Object download(Context context, String url, String versionName, Integer versionCode, String expectedSha256, Function1<? super Float, Unit> function1, Continuation<? super DownloadResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass3(context, versionName, url, expectedSha256, versionCode, function1, null), continuation);
    }

    public final boolean canInstall(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getPackageManager().canRequestPackageInstalls();
    }

    public final void openInstallPermissionSettings(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
        intent.setData(Uri.parse("package:" + context.getPackageName()));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public final File resumablePendingFile(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PendingUpdateStore.PendingUpdate pending = PendingUpdateStore.INSTANCE.getPending(context);
        if (pending == null) {
            return null;
        }
        Integer targetVersionCode = pending.getTargetVersionCode();
        boolean z = true;
        if (targetVersionCode != null) {
            int it = targetVersionCode.intValue();
            if (it > 11) {
                z = false;
            }
        } else if (UpdatePolicy.INSTANCE.compareVersionNames(pending.getTargetVersionName(), BuildConfig.VERSION_NAME) > 0) {
            z = false;
        }
        boolean stale = z;
        if (stale) {
            AppLogger.INSTANCE.info(TAG, "pending target " + pending.getTargetVersionName() + " <= local; clearing");
            PendingUpdateStore.INSTANCE.clearPending(context);
            return null;
        }
        File file = PendingUpdateStore.INSTANCE.verify(pending);
        if (file == null) {
            AppLogger.INSTANCE.info(TAG, "pending APK failed integrity; clearing");
            PendingUpdateStore.INSTANCE.clearPending(context);
            return null;
        }
        return file;
    }

    public final String archiveRefusal(Context context, File apk) {
        Object objM13175constructorimpl;
        Long code;
        PackageInfo packageArchiveInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apk, "apk");
        try {
            Result.Companion companion = Result.INSTANCE;
            UpdateChecker updateChecker = this;
            if (Build.VERSION.SDK_INT >= 33) {
                packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(apk.getAbsolutePath(), PackageManager.PackageInfoFlags.of(0L));
            } else {
                packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(apk.getAbsolutePath(), 0);
            }
            objM13175constructorimpl = Result.m13175constructorimpl(packageArchiveInfo);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        PackageInfo info = (PackageInfo) objM13175constructorimpl;
        if (info != null) {
            code = Long.valueOf(Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode);
        } else {
            code = null;
        }
        UpdatePolicy updatePolicy = UpdatePolicy.INSTANCE;
        String str = info != null ? info.packageName : null;
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String refusal = updatePolicy.archiveRefusal(str, code, packageName, 11L);
        AppLogger.INSTANCE.info(TAG, "[UpdateCheck] archive package=" + (info != null ? info.packageName : null) + " versionCode=" + code + " refusal=" + refusal);
        return refusal;
    }

    public final boolean installApk(Context context, File apk) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(apk, "apk");
        if (archiveRefusal(context, apk) != null) {
            PendingUpdateStore.INSTANCE.clearPending(context);
            apk.delete();
            return false;
        }
        try {
            String authority = context.getPackageName() + ".fileprovider";
            Uri uri = FileProvider.getUriForFile(context, authority, apk);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.addFlags(1);
            intent.addFlags(268435456);
            context.startActivity(intent);
            AppLogger.INSTANCE.info(TAG, "installApk launched apk=" + apk.getAbsolutePath() + " size=" + apk.length());
            PendingUpdateStore.INSTANCE.clearPending(context);
            return true;
        } catch (Exception e) {
            AppLogger.INSTANCE.error(TAG, "installApk failed: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            return false;
        }
    }
}
