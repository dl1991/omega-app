package com.openminis.app.auth;

import androidx.autofill.HintConstants;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import com.google.common.net.HttpHeaders;
import com.mibot.core.shell.HelperHandoff;
import com.mibot.core.uistate.InterfacesKt;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: CopilotDeviceFlow.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005/0123B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0012\u001a\u00020\u0005J*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0005J\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0011J\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00112\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001e\u001a\u00020\u001bJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0015J\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#J\u0018\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010\u001e\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020#J \u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050*0)2\u0006\u0010\u001e\u001a\u00020\u001bJ\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0)2\u0006\u0010\u001e\u001a\u00020\u001bJ\u000e\u0010-\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow;", "", "<init>", "()V", "DEVICE_CODE_URL", "", "ACCESS_TOKEN_URL", "SCOPE", "CLIENT_ID", "COPILOT_TOKEN_URL", "API_BASE", "EDITOR_VERSION", "EDITOR_PLUGIN_VERSION", "USER_AGENT", "API_VERSION", "INTEGRATION_ID", "tokenExchangeHeaders", "", "githubToken", "chatHeaders", "isAgentInitiated", "", "hasImages", "requestId", "staticChatHeaders", "perRequestHeaders", ChatSearchUnits.BODY, "Lorg/json/JSONObject;", "parseDeviceAuthorization", "Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;", "json", "classifyPoll", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "httpOK", "bumpedInterval", "", "currentSeconds", "parseSessionToken", "Lcom/openminis/app/auth/CopilotDeviceFlow$SessionToken;", "nowEpochSeconds", "parseModelIds", "", "Lkotlin/Pair;", "parseModels", "Lcom/openminis/app/auth/CopilotDeviceFlow$CopilotModel;", "parseModelsDetailed", "Lcom/openminis/app/auth/CopilotDeviceFlow$ParsedModels;", "DeviceAuthorization", "PollResult", "SessionToken", "CopilotModel", "ParsedModels", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CopilotDeviceFlow {
    public static final int $stable = 0;
    public static final String ACCESS_TOKEN_URL = "https://github.com/login/oauth/access_token";
    public static final String API_BASE = "https://api.githubcopilot.com";
    public static final String API_VERSION = "2025-04-01";
    public static final String CLIENT_ID = "Iv1.b507a08c87ecfe98";
    public static final String COPILOT_TOKEN_URL = "https://api.github.com/copilot_internal/v2/token";
    public static final String DEVICE_CODE_URL = "https://github.com/login/device/code";
    public static final String EDITOR_PLUGIN_VERSION = "copilot-chat/0.31.0";
    public static final String EDITOR_VERSION = "vscode/1.104.0";
    public static final CopilotDeviceFlow INSTANCE = new CopilotDeviceFlow();
    public static final String INTEGRATION_ID = "vscode-chat";
    public static final String SCOPE = "read:user";
    public static final String USER_AGENT = "GitHubCopilotChat/0.31.0";

    private CopilotDeviceFlow() {
    }

    public final Map<String, String> tokenExchangeHeaders(String githubToken) {
        Intrinsics.checkNotNullParameter(githubToken, "githubToken");
        return MapsKt.mapOf(TuplesKt.to(HttpHeaders.AUTHORIZATION, "token " + githubToken), TuplesKt.to(HttpHeaders.USER_AGENT, USER_AGENT), TuplesKt.to("Editor-Version", EDITOR_VERSION), TuplesKt.to("Editor-Plugin-Version", EDITOR_PLUGIN_VERSION), TuplesKt.to("X-GitHub-Api-Version", API_VERSION), TuplesKt.to(HttpHeaders.ACCEPT, "application/json"));
    }

    public final Map<String, String> chatHeaders(boolean isAgentInitiated, boolean hasImages, String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Map $this$chatHeaders_u24lambda_u240 = MapsKt.createMapBuilder();
        $this$chatHeaders_u24lambda_u240.put("Copilot-Integration-Id", INTEGRATION_ID);
        $this$chatHeaders_u24lambda_u240.put("Editor-Version", EDITOR_VERSION);
        $this$chatHeaders_u24lambda_u240.put("Editor-Plugin-Version", EDITOR_PLUGIN_VERSION);
        $this$chatHeaders_u24lambda_u240.put(HttpHeaders.USER_AGENT, USER_AGENT);
        $this$chatHeaders_u24lambda_u240.put("Openai-Intent", "conversation-panel");
        $this$chatHeaders_u24lambda_u240.put("X-GitHub-Api-Version", API_VERSION);
        $this$chatHeaders_u24lambda_u240.put("X-Initiator", isAgentInitiated ? "agent" : "user");
        $this$chatHeaders_u24lambda_u240.put("X-Request-Id", requestId);
        if (hasImages) {
            $this$chatHeaders_u24lambda_u240.put("Copilot-Vision-Request", "true");
        }
        return MapsKt.build($this$chatHeaders_u24lambda_u240);
    }

    public final Map<String, String> staticChatHeaders() {
        return MapsKt.mapOf(TuplesKt.to("Copilot-Integration-Id", INTEGRATION_ID), TuplesKt.to("Editor-Version", EDITOR_VERSION), TuplesKt.to("Editor-Plugin-Version", EDITOR_PLUGIN_VERSION), TuplesKt.to(HttpHeaders.USER_AGENT, USER_AGENT), TuplesKt.to("Openai-Intent", "conversation-panel"), TuplesKt.to("X-GitHub-Api-Version", API_VERSION));
    }

    public final Map<String, String> perRequestHeaders(JSONObject body) {
        JSONArray parts;
        Intrinsics.checkNotNullParameter(body, "body");
        JSONArray messages = body.optJSONArray("messages");
        if (messages == null) {
            messages = body.optJSONArray("input");
        }
        boolean isAgentInitiated = false;
        boolean hasImages = false;
        if (messages != null && messages.length() > 0) {
            JSONObject jSONObjectOptJSONObject = messages.optJSONObject(messages.length() - 1);
            isAgentInitiated = Intrinsics.areEqual(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString(InterfacesKt.DESCRIBED_ROLE) : null, "tool");
            int length = messages.length();
            loop0: for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject2 = messages.optJSONObject(i);
                if (jSONObjectOptJSONObject2 != null && (parts = jSONObjectOptJSONObject2.optJSONArray("content")) != null) {
                    int length2 = parts.length();
                    for (int j = 0; j < length2; j++) {
                        JSONObject jSONObjectOptJSONObject3 = parts.optJSONObject(j);
                        String type = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY) : null;
                        if (Intrinsics.areEqual(type, "image_url") || Intrinsics.areEqual(type, "input_image")) {
                            hasImages = true;
                            break loop0;
                        }
                    }
                }
            }
        }
        Map $this$perRequestHeaders_u24lambda_u241 = MapsKt.createMapBuilder();
        $this$perRequestHeaders_u24lambda_u241.put("X-Initiator", isAgentInitiated ? "agent" : "user");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        $this$perRequestHeaders_u24lambda_u241.put("X-Request-Id", string);
        if (hasImages) {
            $this$perRequestHeaders_u24lambda_u241.put("Copilot-Vision-Request", "true");
        }
        return MapsKt.build($this$perRequestHeaders_u24lambda_u241);
    }

    /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$DeviceAuthorization;", "", "deviceCode", "", "userCode", "verificationUri", "expiresInSeconds", "", "intervalSeconds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJ)V", "getDeviceCode", "()Ljava/lang/String;", "getUserCode", "getVerificationUri", "getExpiresInSeconds", "()J", "getIntervalSeconds", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceAuthorization {
        public static final int $stable = 0;
        private final String deviceCode;
        private final long expiresInSeconds;
        private final long intervalSeconds;
        private final String userCode;
        private final String verificationUri;

        public static /* synthetic */ DeviceAuthorization copy$default(DeviceAuthorization deviceAuthorization, String str, String str2, String str3, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = deviceAuthorization.deviceCode;
            }
            if ((i & 2) != 0) {
                str2 = deviceAuthorization.userCode;
            }
            String str4 = str2;
            if ((i & 4) != 0) {
                str3 = deviceAuthorization.verificationUri;
            }
            String str5 = str3;
            if ((i & 8) != 0) {
                j = deviceAuthorization.expiresInSeconds;
            }
            long j3 = j;
            if ((i & 16) != 0) {
                j2 = deviceAuthorization.intervalSeconds;
            }
            return deviceAuthorization.copy(str, str4, str5, j3, j2);
        }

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
        public final long getExpiresInSeconds() {
            return this.expiresInSeconds;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public final DeviceAuthorization copy(String deviceCode, String userCode, String verificationUri, long expiresInSeconds, long intervalSeconds) {
            Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
            Intrinsics.checkNotNullParameter(userCode, "userCode");
            Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
            return new DeviceAuthorization(deviceCode, userCode, verificationUri, expiresInSeconds, intervalSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceAuthorization)) {
                return false;
            }
            DeviceAuthorization deviceAuthorization = (DeviceAuthorization) other;
            return Intrinsics.areEqual(this.deviceCode, deviceAuthorization.deviceCode) && Intrinsics.areEqual(this.userCode, deviceAuthorization.userCode) && Intrinsics.areEqual(this.verificationUri, deviceAuthorization.verificationUri) && this.expiresInSeconds == deviceAuthorization.expiresInSeconds && this.intervalSeconds == deviceAuthorization.intervalSeconds;
        }

        public int hashCode() {
            return (((((((this.deviceCode.hashCode() * 31) + this.userCode.hashCode()) * 31) + this.verificationUri.hashCode()) * 31) + Long.hashCode(this.expiresInSeconds)) * 31) + Long.hashCode(this.intervalSeconds);
        }

        public String toString() {
            return "DeviceAuthorization(deviceCode=" + this.deviceCode + ", userCode=" + this.userCode + ", verificationUri=" + this.verificationUri + ", expiresInSeconds=" + this.expiresInSeconds + ", intervalSeconds=" + this.intervalSeconds + ")";
        }

        public DeviceAuthorization(String deviceCode, String userCode, String verificationUri, long expiresInSeconds, long intervalSeconds) {
            Intrinsics.checkNotNullParameter(deviceCode, "deviceCode");
            Intrinsics.checkNotNullParameter(userCode, "userCode");
            Intrinsics.checkNotNullParameter(verificationUri, "verificationUri");
            this.deviceCode = deviceCode;
            this.userCode = userCode;
            this.verificationUri = verificationUri;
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

        public final long getExpiresInSeconds() {
            return this.expiresInSeconds;
        }

        public final long getIntervalSeconds() {
            return this.intervalSeconds;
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
        return new DeviceAuthorization(deviceCode, userCode, uri, jLongValue, l != null ? l.longValue() : 5L);
    }

    /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "", "<init>", "()V", "Success", "Pending", "SlowDown", "Denied", "Expired", "Fatal", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Denied;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Expired;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Fatal;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Pending;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$SlowDown;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Success;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class PollResult {
        public static final int $stable = 0;

        public /* synthetic */ PollResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Success;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "accessToken", "", "<init>", "(Ljava/lang/String;)V", "getAccessToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class Success extends PollResult {
            public static final int $stable = 0;
            private final String accessToken;

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.accessToken;
                }
                return success.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getAccessToken() {
                return this.accessToken;
            }

            public final Success copy(String accessToken) {
                Intrinsics.checkNotNullParameter(accessToken, "accessToken");
                return new Success(accessToken);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.accessToken, ((Success) other).accessToken);
            }

            public int hashCode() {
                return this.accessToken.hashCode();
            }

            public String toString() {
                return "Success(accessToken=" + this.accessToken + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(String accessToken) {
                super(null);
                Intrinsics.checkNotNullParameter(accessToken, "accessToken");
                this.accessToken = accessToken;
            }

            public final String getAccessToken() {
                return this.accessToken;
            }
        }

        private PollResult() {
        }

        /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Pending;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Pending extends PollResult {
            public static final int $stable = 0;
            public static final Pending INSTANCE = new Pending();

            private Pending() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$SlowDown;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "<init>", "()V", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class SlowDown extends PollResult {
            public static final int $stable = 0;
            public static final SlowDown INSTANCE = new SlowDown();

            private SlowDown() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Denied;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Expired;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult$Fatal;", "Lcom/openminis/app/auth/CopilotDeviceFlow$PollResult;", "description", "", "<init>", "(Ljava/lang/String;)V", "getDescription", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
                return new PollResult.Success(access);
            }
        }
        String strOptString = json.optString("error", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String str = lowerCase;
        if (str.length() == 0) {
            str = "unknown_error";
        }
        String error = str;
        String strOptString2 = json.optString("error_description", "");
        if (strOptString2.length() == 0) {
            strOptString2 = error;
        }
        String description = strOptString2;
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

    /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$SessionToken;", "", HelperHandoff.KEY_TOKEN, "", "expiresAtEpochSeconds", "", "<init>", "(Ljava/lang/String;J)V", "getToken", "()Ljava/lang/String;", "getExpiresAtEpochSeconds", "()J", "needsRefresh", "", "nowEpochSeconds", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SessionToken {
        public static final int $stable = 0;
        private final long expiresAtEpochSeconds;
        private final String token;

        public static /* synthetic */ SessionToken copy$default(SessionToken sessionToken, String str, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = sessionToken.token;
            }
            if ((i & 2) != 0) {
                j = sessionToken.expiresAtEpochSeconds;
            }
            return sessionToken.copy(str, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getExpiresAtEpochSeconds() {
            return this.expiresAtEpochSeconds;
        }

        public final SessionToken copy(String token, long expiresAtEpochSeconds) {
            Intrinsics.checkNotNullParameter(token, "token");
            return new SessionToken(token, expiresAtEpochSeconds);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SessionToken)) {
                return false;
            }
            SessionToken sessionToken = (SessionToken) other;
            return Intrinsics.areEqual(this.token, sessionToken.token) && this.expiresAtEpochSeconds == sessionToken.expiresAtEpochSeconds;
        }

        public int hashCode() {
            return (this.token.hashCode() * 31) + Long.hashCode(this.expiresAtEpochSeconds);
        }

        public String toString() {
            return "SessionToken(token=" + this.token + ", expiresAtEpochSeconds=" + this.expiresAtEpochSeconds + ")";
        }

        public SessionToken(String token, long expiresAtEpochSeconds) {
            Intrinsics.checkNotNullParameter(token, "token");
            this.token = token;
            this.expiresAtEpochSeconds = expiresAtEpochSeconds;
        }

        public final String getToken() {
            return this.token;
        }

        public final long getExpiresAtEpochSeconds() {
            return this.expiresAtEpochSeconds;
        }

        public final boolean needsRefresh(long nowEpochSeconds) {
            return nowEpochSeconds >= this.expiresAtEpochSeconds - ((long) 60);
        }
    }

    public final SessionToken parseSessionToken(JSONObject json, long nowEpochSeconds) {
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString = json.optString(HelperHandoff.KEY_TOKEN, "");
        if (strOptString.length() == 0) {
            return null;
        }
        String token = strOptString;
        long expiresAt = json.optLong("expires_at", 0L);
        if (expiresAt > 0) {
            Intrinsics.checkNotNull(token);
            return new SessionToken(token, expiresAt);
        }
        long refreshIn = json.optLong("refresh_in", 0L);
        if (refreshIn <= 0) {
            return null;
        }
        Intrinsics.checkNotNull(token);
        return new SessionToken(token, nowEpochSeconds + refreshIn);
    }

    public final List<Pair<String, String>> parseModelIds(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        Iterable $this$map$iv = parseModels(json);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            CopilotModel it = (CopilotModel) item$iv$iv;
            destination$iv$iv.add(TuplesKt.to(it.getId(), it.getDisplayName()));
        }
        return (List) destination$iv$iv;
    }

    /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010!\u001a\u00020\tHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003Jb\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010%J\u0013\u0010&\u001a\u00020\t2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$CopilotModel;", "", "id", "", "displayName", "contextWindow", "", "maxOutputTokens", "supportsVision", "", "supportsReasoning", "reasoningEffortValues", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/Boolean;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getDisplayName", "getContextWindow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMaxOutputTokens", "getSupportsVision", "()Z", "getSupportsReasoning", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getReasoningEffortValues", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/Boolean;Ljava/util/List;)Lcom/openminis/app/auth/CopilotDeviceFlow$CopilotModel;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CopilotModel {
        public static final int $stable = 8;
        private final Integer contextWindow;
        private final String displayName;
        private final String id;
        private final Integer maxOutputTokens;
        private final List<String> reasoningEffortValues;
        private final Boolean supportsReasoning;
        private final boolean supportsVision;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CopilotModel copy$default(CopilotModel copilotModel, String str, String str2, Integer num, Integer num2, boolean z, Boolean bool, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = copilotModel.id;
            }
            if ((i & 2) != 0) {
                str2 = copilotModel.displayName;
            }
            String str3 = str2;
            if ((i & 4) != 0) {
                num = copilotModel.contextWindow;
            }
            Integer num3 = num;
            if ((i & 8) != 0) {
                num2 = copilotModel.maxOutputTokens;
            }
            Integer num4 = num2;
            if ((i & 16) != 0) {
                z = copilotModel.supportsVision;
            }
            boolean z2 = z;
            if ((i & 32) != 0) {
                bool = copilotModel.supportsReasoning;
            }
            Boolean bool2 = bool;
            if ((i & 64) != 0) {
                list = copilotModel.reasoningEffortValues;
            }
            return copilotModel.copy(str, str3, num3, num4, z2, bool2, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getContextWindow() {
            return this.contextWindow;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getSupportsVision() {
            return this.supportsVision;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getSupportsReasoning() {
            return this.supportsReasoning;
        }

        public final List<String> component7() {
            return this.reasoningEffortValues;
        }

        public final CopilotModel copy(String id, String displayName, Integer contextWindow, Integer maxOutputTokens, boolean supportsVision, Boolean supportsReasoning, List<String> reasoningEffortValues) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            return new CopilotModel(id, displayName, contextWindow, maxOutputTokens, supportsVision, supportsReasoning, reasoningEffortValues);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CopilotModel)) {
                return false;
            }
            CopilotModel copilotModel = (CopilotModel) other;
            return Intrinsics.areEqual(this.id, copilotModel.id) && Intrinsics.areEqual(this.displayName, copilotModel.displayName) && Intrinsics.areEqual(this.contextWindow, copilotModel.contextWindow) && Intrinsics.areEqual(this.maxOutputTokens, copilotModel.maxOutputTokens) && this.supportsVision == copilotModel.supportsVision && Intrinsics.areEqual(this.supportsReasoning, copilotModel.supportsReasoning) && Intrinsics.areEqual(this.reasoningEffortValues, copilotModel.reasoningEffortValues);
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + (this.contextWindow == null ? 0 : this.contextWindow.hashCode())) * 31) + (this.maxOutputTokens == null ? 0 : this.maxOutputTokens.hashCode())) * 31) + Boolean.hashCode(this.supportsVision)) * 31) + (this.supportsReasoning == null ? 0 : this.supportsReasoning.hashCode())) * 31) + (this.reasoningEffortValues != null ? this.reasoningEffortValues.hashCode() : 0);
        }

        public String toString() {
            return "CopilotModel(id=" + this.id + ", displayName=" + this.displayName + ", contextWindow=" + this.contextWindow + ", maxOutputTokens=" + this.maxOutputTokens + ", supportsVision=" + this.supportsVision + ", supportsReasoning=" + this.supportsReasoning + ", reasoningEffortValues=" + this.reasoningEffortValues + ")";
        }

        public CopilotModel(String id, String displayName, Integer contextWindow, Integer maxOutputTokens, boolean supportsVision, Boolean supportsReasoning, List<String> list) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            this.id = id;
            this.displayName = displayName;
            this.contextWindow = contextWindow;
            this.maxOutputTokens = maxOutputTokens;
            this.supportsVision = supportsVision;
            this.supportsReasoning = supportsReasoning;
            this.reasoningEffortValues = list;
        }

        public final String getId() {
            return this.id;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final Integer getContextWindow() {
            return this.contextWindow;
        }

        public final Integer getMaxOutputTokens() {
            return this.maxOutputTokens;
        }

        public final boolean getSupportsVision() {
            return this.supportsVision;
        }

        public final Boolean getSupportsReasoning() {
            return this.supportsReasoning;
        }

        public final List<String> getReasoningEffortValues() {
            return this.reasoningEffortValues;
        }
    }

    /* JADX INFO: compiled from: CopilotDeviceFlow.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003JC\u0010\u0016\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\tHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/openminis/app/auth/CopilotDeviceFlow$ParsedModels;", "", "models", "", "Lcom/openminis/app/auth/CopilotDeviceFlow$CopilotModel;", "hiddenByPolicy", "", "droppedByType", "totalReturned", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getModels", "()Ljava/util/List;", "getHiddenByPolicy", "getDroppedByType", "getTotalReturned", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ParsedModels {
        public static final int $stable = 8;
        private final List<String> droppedByType;
        private final List<String> hiddenByPolicy;
        private final List<CopilotModel> models;
        private final int totalReturned;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ParsedModels copy$default(ParsedModels parsedModels, List list, List list2, List list3, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = parsedModels.models;
            }
            if ((i2 & 2) != 0) {
                list2 = parsedModels.hiddenByPolicy;
            }
            if ((i2 & 4) != 0) {
                list3 = parsedModels.droppedByType;
            }
            if ((i2 & 8) != 0) {
                i = parsedModels.totalReturned;
            }
            return parsedModels.copy(list, list2, list3, i);
        }

        public final List<CopilotModel> component1() {
            return this.models;
        }

        public final List<String> component2() {
            return this.hiddenByPolicy;
        }

        public final List<String> component3() {
            return this.droppedByType;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getTotalReturned() {
            return this.totalReturned;
        }

        public final ParsedModels copy(List<CopilotModel> models, List<String> hiddenByPolicy, List<String> droppedByType, int totalReturned) {
            Intrinsics.checkNotNullParameter(models, "models");
            Intrinsics.checkNotNullParameter(hiddenByPolicy, "hiddenByPolicy");
            Intrinsics.checkNotNullParameter(droppedByType, "droppedByType");
            return new ParsedModels(models, hiddenByPolicy, droppedByType, totalReturned);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParsedModels)) {
                return false;
            }
            ParsedModels parsedModels = (ParsedModels) other;
            return Intrinsics.areEqual(this.models, parsedModels.models) && Intrinsics.areEqual(this.hiddenByPolicy, parsedModels.hiddenByPolicy) && Intrinsics.areEqual(this.droppedByType, parsedModels.droppedByType) && this.totalReturned == parsedModels.totalReturned;
        }

        public int hashCode() {
            return (((((this.models.hashCode() * 31) + this.hiddenByPolicy.hashCode()) * 31) + this.droppedByType.hashCode()) * 31) + Integer.hashCode(this.totalReturned);
        }

        public String toString() {
            return "ParsedModels(models=" + this.models + ", hiddenByPolicy=" + this.hiddenByPolicy + ", droppedByType=" + this.droppedByType + ", totalReturned=" + this.totalReturned + ")";
        }

        public ParsedModels(List<CopilotModel> models, List<String> hiddenByPolicy, List<String> droppedByType, int totalReturned) {
            Intrinsics.checkNotNullParameter(models, "models");
            Intrinsics.checkNotNullParameter(hiddenByPolicy, "hiddenByPolicy");
            Intrinsics.checkNotNullParameter(droppedByType, "droppedByType");
            this.models = models;
            this.hiddenByPolicy = hiddenByPolicy;
            this.droppedByType = droppedByType;
            this.totalReturned = totalReturned;
        }

        public final List<CopilotModel> getModels() {
            return this.models;
        }

        public final List<String> getHiddenByPolicy() {
            return this.hiddenByPolicy;
        }

        public final List<String> getDroppedByType() {
            return this.droppedByType;
        }

        public final int getTotalReturned() {
            return this.totalReturned;
        }
    }

    public final List<CopilotModel> parseModels(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return parseModelsDetailed(json).getModels();
    }

    /* JADX WARN: Code duplicated, block: B:88:0x019d  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:91:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:92:0x01b4  */
    public final ParsedModels parseModelsDetailed(JSONObject json) {
        Set seen;
        Integer numValueOf;
        Integer numValueOf2;
        JSONObject limits;
        boolean z;
        boolean z2;
        Boolean boolValueOf;
        List list;
        JSONArray arr;
        Intrinsics.checkNotNullParameter(json, "json");
        JSONArray data = json.optJSONArray("data");
        boolean z3 = false;
        if (data == null) {
            return new ParsedModels(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), 0);
        }
        List out = new ArrayList();
        List hidden = new ArrayList();
        List dropped = new ArrayList();
        Set seen2 = new LinkedHashSet();
        int i = 0;
        int length = data.length();
        while (i < length) {
            JSONObject m = data.optJSONObject(i);
            if (m == null) {
                hidden = hidden;
                seen = seen2;
                length = length;
            } else {
                String id = m.optString("id", "");
                Intrinsics.checkNotNull(id);
                if (id.length() == 0 ? true : z3) {
                    hidden = hidden;
                    seen = seen2;
                    length = length;
                } else if (m.optBoolean("model_picker_enabled", true)) {
                    JSONObject caps = m.optJSONObject("capabilities");
                    String type = caps != null ? caps.optString(ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "") : null;
                    if (type == null) {
                        type = "";
                    }
                    if ((type.length() > 0 ? true : z3) && !Intrinsics.areEqual(type, "chat")) {
                        dropped.add(id + ":" + type);
                        hidden = hidden;
                        seen = seen2;
                        length = length;
                    } else if (seen2.add(id)) {
                        JSONObject limits2 = caps != null ? caps.optJSONObject("limits") : null;
                        JSONObject supports = caps != null ? caps.optJSONObject("supports") : null;
                        String strOptString = m.optString(HintConstants.AUTOFILL_HINT_NAME, "");
                        if (strOptString.length() == 0) {
                            strOptString = id;
                        }
                        Intrinsics.checkNotNullExpressionValue(strOptString, "ifEmpty(...)");
                        String str = strOptString;
                        if (limits2 != null) {
                            numValueOf = Integer.valueOf(limits2.optInt("max_context_window_tokens", 0));
                            int it = numValueOf.intValue();
                            int it2 = it > 0 ? 1 : 0;
                            if (it2 == 0) {
                                numValueOf = null;
                            }
                        } else {
                            numValueOf = null;
                        }
                        if (limits2 != null) {
                            seen = seen2;
                            numValueOf2 = Integer.valueOf(limits2.optInt("max_output_tokens", 0));
                            int it3 = numValueOf2.intValue();
                            int it4 = it3 > 0 ? 1 : 0;
                            if (it4 == 0) {
                                numValueOf2 = null;
                            }
                        } else {
                            seen = seen2;
                            numValueOf2 = null;
                        }
                        boolean zOptBoolean = supports != null ? supports.optBoolean("vision", false) : false;
                        if (supports == null) {
                            limits = limits2;
                            boolValueOf = null;
                        } else {
                            limits = limits2;
                            if (supports.optBoolean("adaptive_thinking", false)) {
                                boolValueOf = true;
                            } else {
                                JSONArray jSONArrayOptJSONArray = supports.optJSONArray("reasoning_effort");
                                if (jSONArrayOptJSONArray != null) {
                                    int it5 = jSONArrayOptJSONArray.length();
                                    int it6 = it5 > 0 ? 1 : 0;
                                    z = true;
                                    z2 = it6 == 1;
                                    if (z2) {
                                        boolValueOf = Boolean.valueOf(z);
                                    } else if (supports.has("thinking")) {
                                        boolValueOf = Boolean.valueOf(supports.optBoolean("thinking", false));
                                    } else {
                                        boolValueOf = false;
                                    }
                                } else {
                                    z = true;
                                }
                                if (z2) {
                                    boolValueOf = Boolean.valueOf(z);
                                } else if (supports.has("thinking")) {
                                    boolValueOf = Boolean.valueOf(supports.optBoolean("thinking", false));
                                } else {
                                    boolValueOf = false;
                                }
                            }
                        }
                        if (supports == null || (arr = supports.optJSONArray("reasoning_effort")) == null) {
                            list = null;
                        } else {
                            hidden = hidden;
                            Iterable $this$mapNotNull$iv = RangesKt.until(0, arr.length());
                            Collection destination$iv$iv = new ArrayList();
                            Iterator<Integer> it7 = $this$mapNotNull$iv.iterator();
                            while (it7.hasNext()) {
                                int element$iv$iv$iv = ((IntIterator) it7).nextInt();
                                Iterable $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                                String it8 = arr.optString(element$iv$iv$iv);
                                Intrinsics.checkNotNull(it8);
                                if (!(it8.length() > 0)) {
                                    it8 = null;
                                }
                                if (it8 != null) {
                                    destination$iv$iv.add(it8);
                                }
                                $this$mapNotNull$iv = $this$mapNotNull$iv2;
                            }
                            List it9 = (List) destination$iv$iv;
                            list = !it9.isEmpty() ? it9 : null;
                        }
                        out.add(new CopilotModel(id, str, numValueOf, numValueOf2, zOptBoolean, boolValueOf, list));
                    } else {
                        hidden = hidden;
                        seen = seen2;
                        length = length;
                    }
                } else {
                    hidden.add(id);
                    hidden = hidden;
                    seen = seen2;
                    length = length;
                }
            }
            i++;
            seen2 = seen;
            length = length;
            hidden = hidden;
            z3 = false;
        }
        return new ParsedModels(out, hidden, dropped, data.length());
    }
}
