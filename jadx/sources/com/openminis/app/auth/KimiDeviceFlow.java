package com.openminis.app.auth;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: KimiDeviceFlow.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0017\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow;", "", "<init>", "()V", "AUTH_HOST", "", "DEVICE_AUTHORIZATION_URL", "TOKEN_URL", "CODING_API_BASE", "parseDeviceAuthorization", "Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "json", "Lorg/json/JSONObject;", "classifyPoll", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "httpOK", "", "bumpedInterval", "", "currentSeconds", "shouldDeleteAfterInvalidGrant", "staleRefreshToken", "currentStoredRefreshToken", "DeviceAuthorization", "PollResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KimiDeviceFlow {
    public static final int $stable = 0;
    public static final String AUTH_HOST = "https://auth.kimi.com";
    public static final String CODING_API_BASE = "https://api.kimi.com/coding";
    public static final String DEVICE_AUTHORIZATION_URL = "https://auth.kimi.com/api/oauth/device_authorization";
    public static final KimiDeviceFlow INSTANCE = new KimiDeviceFlow();
    public static final String TOKEN_URL = "https://auth.kimi.com/api/oauth/token";

    private KimiDeviceFlow() {
    }

    /* JADX INFO: compiled from: KimiDeviceFlow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006#"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$DeviceAuthorization;", "", "deviceCode", "", "userCode", "verificationUri", "verificationUriComplete", "expiresInSeconds", "", "intervalSeconds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getDeviceCode", "()Ljava/lang/String;", "getUserCode", "getVerificationUri", "getVerificationUriComplete", "getExpiresInSeconds", "()J", "getIntervalSeconds", "openUrl", "getOpenUrl", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceAuthorization {
        public static final int $stable = 0;
        private final String deviceCode;
        private final long expiresInSeconds;
        private final long intervalSeconds;
        private final String userCode;
        private final String verificationUri;
        private final String verificationUriComplete;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceCode() {
            return this.deviceCode;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUserCode() {
            return this.userCode;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getVerificationUri() {
            return this.verificationUri;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getVerificationUriComplete() {
            return this.verificationUriComplete;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getExpiresInSeconds() {
            return this.expiresInSeconds;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public final DeviceAuthorization copy(String deviceCode, String userCode, String verificationUri, String verificationUriComplete, long expiresInSeconds, long intervalSeconds) {
            Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
            Intrinsics.checkNotNullParameter(userCode, "userCode");
            Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
            return new DeviceAuthorization(deviceCode, userCode, verificationUri, verificationUriComplete, expiresInSeconds, intervalSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceAuthorization)) {
                return false;
            }
            DeviceAuthorization deviceAuthorization = (DeviceAuthorization) other;
            return Intrinsics.areEqual(this.deviceCode, deviceAuthorization.deviceCode) && Intrinsics.areEqual(this.userCode, deviceAuthorization.userCode) && Intrinsics.areEqual(this.verificationUri, deviceAuthorization.verificationUri) && Intrinsics.areEqual(this.verificationUriComplete, deviceAuthorization.verificationUriComplete) && this.expiresInSeconds == deviceAuthorization.expiresInSeconds && this.intervalSeconds == deviceAuthorization.intervalSeconds;
        }

        public int hashCode() {
            return (((((((((this.deviceCode.hashCode() * 31) + this.userCode.hashCode()) * 31) + this.verificationUri.hashCode()) * 31) + (this.verificationUriComplete == null ? 0 : this.verificationUriComplete.hashCode())) * 31) + Long.hashCode(this.expiresInSeconds)) * 31) + Long.hashCode(this.intervalSeconds);
        }

        public String toString() {
            return "DeviceAuthorization(deviceCode=" + this.deviceCode + ", userCode=" + this.userCode + ", verificationUri=" + this.verificationUri + ", verificationUriComplete=" + this.verificationUriComplete + ", expiresInSeconds=" + this.expiresInSeconds + ", intervalSeconds=" + this.intervalSeconds + ")";
        }

        public DeviceAuthorization(String deviceCode, String userCode, String verificationUri, String verificationUriComplete, long expiresInSeconds, long intervalSeconds) {
            Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
            Intrinsics.checkNotNullParameter(userCode, "userCode");
            Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
            this.deviceCode = deviceCode;
            this.userCode = userCode;
            this.verificationUri = verificationUri;
            this.verificationUriComplete = verificationUriComplete;
            this.expiresInSeconds = expiresInSeconds;
            this.intervalSeconds = intervalSeconds;
        }

        public final String getDeviceCode() {
            return this.deviceCode;
        }

        public final String getUserCode() {
            return this.userCode;
        }

        public final String getVerificationUri() {
            return this.verificationUri;
        }

        public final String getVerificationUriComplete() {
            return this.verificationUriComplete;
        }

        public final long getExpiresInSeconds() {
            return this.expiresInSeconds;
        }

        public final long getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public final String getOpenUrl() {
            String str = this.verificationUriComplete;
            return str == null ? this.verificationUri : str;
        }
    }

    public final DeviceAuthorization parseDeviceAuthorization(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString("device_code", "");
        if (strOptString.length() == 0) {
            return null;
        }
        String deviceCode = strOptString;
        String strOptString2 = json.optString("user_code", "");
        if (strOptString2.length() == 0) {
            return null;
        }
        String userCode = strOptString2;
        String strOptString3 = json.optString("verification_uri", "");
        if (strOptString3.length() == 0) {
            strOptString3 = json.optString("verification_url", "");
        }
        String str = strOptString3;
        if (str.length() == 0) {
            return null;
        }
        String uri = str;
        String strOptString4 = json.optString("verification_uri_complete", "");
        if (strOptString4.length() == 0) {
            strOptString4 = json.optString("verification_url_complete", "");
        }
        String str2 = strOptString4;
        if (str2.length() == 0) {
            str2 = null;
        }
        String uriComplete = str2;
        Intrinsics.checkNotNull(deviceCode);
        Intrinsics.checkNotNull(userCode);
        Intrinsics.checkNotNull(uri);
        Long lValueOf = Long.valueOf(json.optLong("expires_in", 0L));
        long it = lValueOf.longValue();
        if ((it > 0 ? 1 : 0) == 0) {
            lValueOf = null;
        }
        long jLongValue = lValueOf != null ? lValueOf.longValue() : 900L;
        Long lValueOf2 = Long.valueOf(json.optLong("interval", 0L));
        long it2 = lValueOf2.longValue();
        Long l = it2 > 0 ? lValueOf2 : null;
        return new DeviceAuthorization(deviceCode, userCode, uri, uriComplete, jLongValue, l != null ? l.longValue() : 5L);
    }

    /* JADX INFO: compiled from: KimiDeviceFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "", "<init>", "()V", "Success", "Pending", "SlowDown", "Denied", "Expired", "Fatal", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Denied;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Expired;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Fatal;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Pending;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$SlowDown;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class PollResult {
        public static final int $stable = 0;

        public /* synthetic */ PollResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PollResult() {
        }

        /* JADX INFO: compiled from: KimiDeviceFlow.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Success;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "accessToken", "", "refreshToken", "expiresInSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getAccessToken", "()Ljava/lang/String;", "getRefreshToken", "getExpiresInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Success;", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends PollResult {
            public static final int $stable = 0;
            private final String accessToken;
            private final Long expiresInSeconds;
            private final String refreshToken;

            public static /* synthetic */ Success copy$default(Success success, String str, String str2, Long l, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.accessToken;
                }
                if ((i & 2) != 0) {
                    str2 = success.refreshToken;
                }
                if ((i & 4) != 0) {
                    l = success.expiresInSeconds;
                }
                return success.copy(str, str2, l);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getRefreshToken() {
                return this.refreshToken;
            }

            /* JADX INFO: renamed from: component3, reason: from getter */
            public final Long getExpiresInSeconds() {
                return this.expiresInSeconds;
            }

            public final Success copy(String accessToken, String refreshToken, Long expiresInSeconds) {
                Intrinsics.checkNotNullParameter(accessToken, "accessToken");
                return new Success(accessToken, refreshToken, expiresInSeconds);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.accessToken, success.accessToken) && Intrinsics.areEqual(this.refreshToken, success.refreshToken) && Intrinsics.areEqual(this.expiresInSeconds, success.expiresInSeconds);
            }

            public int hashCode() {
                return (((this.accessToken.hashCode() * 31) + (this.refreshToken == null ? 0 : this.refreshToken.hashCode())) * 31) + (this.expiresInSeconds != null ? this.expiresInSeconds.hashCode() : 0);
            }

            public String toString() {
                return "Success(accessToken=" + this.accessToken + ", refreshToken=" + this.refreshToken + ", expiresInSeconds=" + this.expiresInSeconds + ")";
            }

            public final String getAccessToken() {
                return this.accessToken;
            }

            public final String getRefreshToken() {
                return this.refreshToken;
            }

            public final Long getExpiresInSeconds() {
                return this.expiresInSeconds;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String accessToken, String refreshToken, Long expiresInSeconds) {
                super(null);
                Intrinsics.checkNotNullParameter(accessToken, "accessToken");
                this.accessToken = accessToken;
                this.refreshToken = refreshToken;
                this.expiresInSeconds = expiresInSeconds;
            }
        }

        /* JADX INFO: compiled from: KimiDeviceFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Pending;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Pending extends PollResult {
            public static final int $stable = 0;
            public static final Pending INSTANCE = new Pending();

            private Pending() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: KimiDeviceFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$SlowDown;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SlowDown extends PollResult {
            public static final int $stable = 0;
            public static final SlowDown INSTANCE = new SlowDown();

            private SlowDown() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: KimiDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Denied;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Denied extends PollResult {
            public static final int $stable = 0;
            private final String description;

            public static /* synthetic */ Denied copy$default(Denied denied, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = denied.description;
                }
                return denied.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final Denied copy(String description) {
                Intrinsics.checkNotNullParameter(description, "description");
                return new Denied(description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Denied) && Intrinsics.areEqual(this.description, ((Denied) other).description);
            }

            public int hashCode() {
                return this.description.hashCode();
            }

            public String toString() {
                return "Denied(description=" + this.description + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Denied(String description) {
                super(null);
                Intrinsics.checkNotNullParameter(description, "description");
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }
        }

        /* JADX INFO: compiled from: KimiDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Expired;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Expired extends PollResult {
            public static final int $stable = 0;
            private final String description;

            public static /* synthetic */ Expired copy$default(Expired expired, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = expired.description;
                }
                return expired.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final Expired copy(String description) {
                Intrinsics.checkNotNullParameter(description, "description");
                return new Expired(description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Expired) && Intrinsics.areEqual(this.description, ((Expired) other).description);
            }

            public int hashCode() {
                return this.description.hashCode();
            }

            public String toString() {
                return "Expired(description=" + this.description + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Expired(String description) {
                super(null);
                Intrinsics.checkNotNullParameter(description, "description");
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }
        }

        /* JADX INFO: compiled from: KimiDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/KimiDeviceFlow$PollResult$Fatal;", "Lcom/openminis/app/auth/KimiDeviceFlow$PollResult;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Fatal extends PollResult {
            public static final int $stable = 0;
            private final String description;

            public static /* synthetic */ Fatal copy$default(Fatal fatal, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = fatal.description;
                }
                return fatal.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final Fatal copy(String description) {
                Intrinsics.checkNotNullParameter(description, "description");
                return new Fatal(description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Fatal) && Intrinsics.areEqual(this.description, ((Fatal) other).description);
            }

            public int hashCode() {
                return this.description.hashCode();
            }

            public String toString() {
                return "Fatal(description=" + this.description + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Fatal(String description) {
                super(null);
                Intrinsics.checkNotNullParameter(description, "description");
                this.description = description;
            }

            public final String getDescription() {
                return this.description;
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final PollResult classifyPoll(JSONObject json, boolean httpOK) {
        Intrinsics.checkNotNullParameter(json, "json");
        if (httpOK) {
            String access = json.optString("access_token", "");
            Intrinsics.checkNotNull(access);
            if (access.length() > 0) {
                String strOptString = json.optString("refresh_token", "");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                String str = strOptString;
                Long lValueOf = Long.valueOf(json.optLong("expires_in", 0L));
                long it = lValueOf.longValue();
                return new PollResult.Success(access, str, it > 0 ? lValueOf : null);
            }
        }
        String strOptString2 = json.optString("error", "");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        String lowerCase = strOptString2.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str2 = lowerCase;
        if (str2.length() == 0) {
            str2 = "unknown_error";
        }
        String error = str2;
        String strOptString3 = json.optString("error_description", "");
        if (strOptString3.length() == 0) {
            strOptString3 = error;
        }
        String description = strOptString3;
        switch (error.hashCode()) {
            case -1916631087:
                if (error.equals("authorization_pending")) {
                    return PollResult.Pending.INSTANCE;
                }
                break;
            case -444618026:
                if (error.equals("access_denied")) {
                    Intrinsics.checkNotNull(description);
                    return new PollResult.Denied(description);
                }
                break;
            case 772475936:
                if (error.equals("slow_down")) {
                    return PollResult.SlowDown.INSTANCE;
                }
                break;
            case 1612125279:
                if (error.equals("expired_token")) {
                    Intrinsics.checkNotNull(description);
                    return new PollResult.Expired(description);
                }
                break;
        }
        Intrinsics.checkNotNull(description);
        return new PollResult.Fatal(description);
    }

    public final long bumpedInterval(long currentSeconds) {
        return ((long) 5) + currentSeconds;
    }

    public final boolean shouldDeleteAfterInvalidGrant(String staleRefreshToken, String currentStoredRefreshToken) {
        Intrinsics.checkNotNullParameter(staleRefreshToken, "staleRefreshToken");
        if (currentStoredRefreshToken == null) {
            return true;
        }
        return Intrinsics.areEqual(currentStoredRefreshToken, staleRefreshToken);
    }
}
