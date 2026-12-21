package com.openminis.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import com.openminis.app.logging.AppLogger;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONObject;

/* JADX INFO: compiled from: PendingUpdateStore.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0016\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/data/PendingUpdateStore;", "", "<init>", "()V", "TAG", "", "PREFS", "KEY", "MAX_AGE_MS", "", "prefs", "Landroid/content/SharedPreferences;", "init", "", "context", "Landroid/content/Context;", "requirePrefs", "setPending", PendingUpdateStore.KEY, "Lcom/openminis/app/data/PendingUpdateStore$PendingUpdate;", "getPending", "clearPending", "verify", "Ljava/io/File;", "sha256", "file", "PendingUpdate", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PendingUpdateStore {
    private static final String KEY = "pending";
    private static final long MAX_AGE_MS = 86400000;
    private static final String PREFS = "pending_update";
    private static final String TAG = "PendingUpdateStore";
    private static SharedPreferences prefs;
    public static final PendingUpdateStore INSTANCE = new PendingUpdateStore();
    public static final int $stable = 8;

    private PendingUpdateStore() {
    }

    /* JADX INFO: compiled from: PendingUpdateStore.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003JN\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/openminis/app/data/PendingUpdateStore$PendingUpdate;", "", "targetVersionName", "", "targetVersionCode", "", "apkPath", "apkSize", "", "sha256", "downloadedAtMs", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;J)V", "getTargetVersionName", "()Ljava/lang/String;", "getTargetVersionCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getApkPath", "getApkSize", "()J", "getSha256", "getDownloadedAtMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;J)Lcom/openminis/app/data/PendingUpdateStore$PendingUpdate;", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PendingUpdate {
        public static final int $stable = 0;
        private final String apkPath;
        private final long apkSize;
        private final long downloadedAtMs;
        private final String sha256;
        private final Integer targetVersionCode;
        private final String targetVersionName;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTargetVersionName() {
            return this.targetVersionName;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getTargetVersionCode() {
            return this.targetVersionCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getApkPath() {
            return this.apkPath;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getApkSize() {
            return this.apkSize;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getDownloadedAtMs() {
            return this.downloadedAtMs;
        }

        public final PendingUpdate copy(String targetVersionName, Integer targetVersionCode, String apkPath, long apkSize, String sha256, long downloadedAtMs) {
            Intrinsics.checkNotNullParameter(targetVersionName, "targetVersionName");
            Intrinsics.checkNotNullParameter(apkPath, "apkPath");
            return new PendingUpdate(targetVersionName, targetVersionCode, apkPath, apkSize, sha256, downloadedAtMs);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingUpdate)) {
                return false;
            }
            PendingUpdate pendingUpdate = (PendingUpdate) other;
            return Intrinsics.areEqual(this.targetVersionName, pendingUpdate.targetVersionName) && Intrinsics.areEqual(this.targetVersionCode, pendingUpdate.targetVersionCode) && Intrinsics.areEqual(this.apkPath, pendingUpdate.apkPath) && this.apkSize == pendingUpdate.apkSize && Intrinsics.areEqual(this.sha256, pendingUpdate.sha256) && this.downloadedAtMs == pendingUpdate.downloadedAtMs;
        }

        public int hashCode() {
            return (((((((((this.targetVersionName.hashCode() * 31) + (this.targetVersionCode == null ? 0 : this.targetVersionCode.hashCode())) * 31) + this.apkPath.hashCode()) * 31) + Long.hashCode(this.apkSize)) * 31) + (this.sha256 != null ? this.sha256.hashCode() : 0)) * 31) + Long.hashCode(this.downloadedAtMs);
        }

        public String toString() {
            return "PendingUpdate(targetVersionName=" + this.targetVersionName + ", targetVersionCode=" + this.targetVersionCode + ", apkPath=" + this.apkPath + ", apkSize=" + this.apkSize + ", sha256=" + this.sha256 + ", downloadedAtMs=" + this.downloadedAtMs + ")";
        }

        public PendingUpdate(String targetVersionName, Integer targetVersionCode, String apkPath, long apkSize, String sha256, long downloadedAtMs) {
            Intrinsics.checkNotNullParameter(targetVersionName, "targetVersionName");
            Intrinsics.checkNotNullParameter(apkPath, "apkPath");
            this.targetVersionName = targetVersionName;
            this.targetVersionCode = targetVersionCode;
            this.apkPath = apkPath;
            this.apkSize = apkSize;
            this.sha256 = sha256;
            this.downloadedAtMs = downloadedAtMs;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ PendingUpdate(String str, Integer num, String str2, long j, String str3, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num2;
            if ((i & 2) == 0) {
                num2 = num;
            } else {
                num2 = null;
            }
            this(str, num2, str2, j, str3, j2);
        }

        public final String getTargetVersionName() {
            return this.targetVersionName;
        }

        public final Integer getTargetVersionCode() {
            return this.targetVersionCode;
        }

        public final String getApkPath() {
            return this.apkPath;
        }

        public final long getApkSize() {
            return this.apkSize;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final long getDownloadedAtMs() {
            return this.downloadedAtMs;
        }
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (prefs != null) {
            return;
        }
        prefs = context.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    private final SharedPreferences requirePrefs(Context context) {
        SharedPreferences it = prefs;
        if (it != null) {
            return it;
        }
        init(context);
        SharedPreferences sharedPreferences = prefs;
        Intrinsics.checkNotNull(sharedPreferences);
        return sharedPreferences;
    }

    public final void setPending(Context context, PendingUpdate pending) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pending, "pending");
        JSONObject json = new JSONObject();
        json.put("targetVersionName", pending.getTargetVersionName());
        if (pending.getTargetVersionCode() != null) {
            json.put("targetVersionCode", pending.getTargetVersionCode().intValue());
        }
        json.put("apkPath", pending.getApkPath());
        json.put("apkSize", pending.getApkSize());
        json.put("sha256", pending.getSha256() != null ? pending.getSha256() : JSONObject.NULL);
        json.put("downloadedAtMs", pending.getDownloadedAtMs());
        requirePrefs(context).edit().putString(KEY, json.toString()).apply();
        AppLogger.INSTANCE.info(TAG, "setPending version=" + pending.getTargetVersionName() + " size=" + pending.getApkSize() + " sha256=" + (pending.getSha256() != null));
    }

    public final PendingUpdate getPending(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences p = requirePrefs(context);
        String raw = p.getString(KEY, null);
        if (raw == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            PendingUpdateStore pendingUpdateStore = this;
            objM13175constructorimpl = Result.m13175constructorimpl(new JSONObject(raw));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        JSONObject obj = (JSONObject) objM13175constructorimpl;
        if (obj == null) {
            AppLogger.INSTANCE.warning(TAG, "stored JSON malformed, discarding");
            p.edit().remove(KEY).apply();
            return null;
        }
        String strOptString = obj.optString("targetVersionName");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        Integer numValueOf = obj.has("targetVersionCode") ? Integer.valueOf(obj.optInt("targetVersionCode")) : null;
        String strOptString2 = obj.optString("apkPath");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        long jOptLong = obj.optLong("apkSize");
        String it = obj.optString("sha256", "");
        Intrinsics.checkNotNull(it);
        PendingUpdate pending = new PendingUpdate(strOptString, numValueOf, strOptString2, jOptLong, (it.length() > 0) && !Intrinsics.areEqual(it, AbstractJsonLexerKt.NULL) ? it : null, obj.optLong("downloadedAtMs"));
        long age = System.currentTimeMillis() - pending.getDownloadedAtMs();
        if (age > 86400000) {
            AppLogger.INSTANCE.info(TAG, "pending update expired age=" + age + "ms; clearing");
            clearPending(context);
            return null;
        }
        return pending;
    }

    public final void clearPending(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        requirePrefs(context).edit().remove(KEY).apply();
        AppLogger.INSTANCE.info(TAG, "clearPending");
    }

    public final File verify(PendingUpdate pending) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(pending, "pending");
        File f = new File(pending.getApkPath());
        if (!f.exists()) {
            AppLogger.INSTANCE.warning(TAG, "verify: file missing " + pending.getApkPath());
            return null;
        }
        if (f.length() != pending.getApkSize()) {
            AppLogger.INSTANCE.warning(TAG, "verify: size mismatch expected=" + pending.getApkSize() + " actual=" + f.length());
            return null;
        }
        if (pending.getSha256() != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                PendingUpdateStore $this$verify_u24lambda_u244 = this;
                objM13175constructorimpl = Result.m13175constructorimpl($this$verify_u24lambda_u244.sha256(f));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            String actual = (String) objM13175constructorimpl;
            if (actual == null || !StringsKt.equals(actual, pending.getSha256(), true)) {
                AppLogger.INSTANCE.warning(TAG, "verify: sha256 mismatch expected=" + pending.getSha256() + " actual=" + actual);
                return null;
            }
        }
        return f;
    }

    public final String sha256(File file) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(file, "file");
        MessageDigest md = MessageDigest.getInstance(MessageDigestAlgorithms.SHA_256);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream input = fileInputStream;
            byte[] buf = new byte[65536];
            while (true) {
                int n = input.read(buf);
                if (n <= 0) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(fileInputStream, null);
                    byte[] bArrDigest = md.digest();
                    Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                    return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.openminis.app.data.PendingUpdateStore$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PendingUpdateStore.sha256$lambda$6(((Byte) obj).byteValue());
                        }
                    }, 30, (Object) null);
                }
                md.update(buf, 0, n);
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence sha256$lambda$6(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
