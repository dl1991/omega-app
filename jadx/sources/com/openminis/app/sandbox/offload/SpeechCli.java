package com.openminis.app.sandbox.offload;

import androidx.autofill.HintConstants;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.mibot.cap.web.WebDownloads;
import com.mibot.core.shell.HelperHandoff;
import com.openminis.app.speech.RecognizerErrorCodes;
import com.openminis.app.ui.chat.search.ChatSearchUnits;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SpeechCliModel.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\bÁ\u0002\u0018\u00002\u00020\u0001:\u000556789B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J4\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0012H\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00050 2\u0006\u0010\u001b\u001a\u00020\u001cJ\u001a\u0010!\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001c2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u000eJ:\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(2\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00050*2\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012J\u001a\u0010,\u001a\u00020\u001a2\u0006\u0010-\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010.\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u0005J\u0010\u0010/\u001a\u00020\u000e2\u0006\u0010-\u001a\u00020\u0005H\u0002J\u000e\u00100\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0007J0\u00101\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u00052\b\u00103\u001a\u0004\u0018\u00010\u00052\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli;", "", "<init>", "()V", "TOOL", "", "EXIT_OK", "", "EXIT_ERROR", "EXIT_INVALID_ARGS", "EXIT_NOT_AVAILABLE", "EXIT_PERMISSION", "EXIT_CANCELLED", "ok", "Lorg/json/JSONObject;", "action", "data", MainScreenWatch.KEY_NOW, "Ljava/util/Date;", "error", "code", "message", "extra", "iso", "date", "defaultVisible", "", "env", "Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "normalizeComponent", "c", "assess", "Lkotlin/Pair;", NotificationCompat.CATEGORY_STATUS, "probe", "languages", "Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult;", "details", "Lcom/openminis/app/sandbox/offload/SpeechCli$VoiceDetails;", "support", "Lcom/openminis/app/sandbox/offload/SpeechCli$Support;", "builtin", "", "prefix", "matches", "tag", "canonicalTag", "localeItem", "errorCode", "recognizerErrorMessage", "language", "defaultService", "hints", "Environment", "LastError", "VoiceDetails", "Support", "LanguagesResult", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechCli {
    public static final int $stable = 0;
    public static final int EXIT_CANCELLED = 130;
    public static final int EXIT_ERROR = 1;
    public static final int EXIT_INVALID_ARGS = 2;
    public static final int EXIT_NOT_AVAILABLE = 4;
    public static final int EXIT_OK = 0;
    public static final int EXIT_PERMISSION = 77;
    public static final SpeechCli INSTANCE = new SpeechCli();
    public static final String TOOL = "android-speech";

    private SpeechCli() {
    }

    public static /* synthetic */ JSONObject ok$default(SpeechCli speechCli, String str, JSONObject jSONObject, Date date, int i, Object obj) {
        if ((i & 4) != 0) {
            date = new Date();
        }
        return speechCli.ok(str, jSONObject, date);
    }

    public final JSONObject ok(String action, JSONObject data, Date now) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(now, "now");
        JSONObject out = new JSONObject().put("ok", true).put("tool", TOOL).put("action", action).put("data", data).put("timestamp", iso(now));
        Iterator<String> itKeys = data.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            if (!out.has(key)) {
                out.put(key, data.get(key));
            }
        }
        Intrinsics.checkNotNull(out);
        return out;
    }

    public static /* synthetic */ JSONObject error$default(SpeechCli speechCli, String str, String str2, String str3, JSONObject jSONObject, Date date, int i, Object obj) {
        JSONObject jSONObject2;
        Date date2;
        if ((i & 8) == 0) {
            jSONObject2 = jSONObject;
        } else {
            jSONObject2 = null;
        }
        if ((i & 16) == 0) {
            date2 = date;
        } else {
            date2 = new Date();
        }
        return speechCli.error(str, str2, str3, jSONObject2, date2);
    }

    public final JSONObject error(String action, String code, String message, JSONObject extra, Date now) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(now, "now");
        JSONObject err = new JSONObject().put("code", code).put("message", message);
        if (extra != null) {
            Iterator<String> itKeys = extra.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                err.put(key, extra.get(key));
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("ok", false).put("tool", TOOL).put("action", action).put("error", err).put("message", message).put("timestamp", iso(now));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final String iso(Date date) {
        SimpleDateFormat $this$iso_u24lambda_u240 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US);
        $this$iso_u24lambda_u240.setTimeZone(TimeZone.getDefault());
        String str = $this$iso_u24lambda_u240.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: compiled from: SpeechCliModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0015J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J`\u0010%\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0002\u0010&J\u0013\u0010'\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u000bHÖ\u0001J\t\u0010*\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "", "services", "", "", "defaultService", "onDeviceAvailable", "", "locale", "hasMicPermission", "sdkInt", "", "lastError", "Lcom/openminis/app/sandbox/offload/SpeechCli$LastError;", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZILcom/openminis/app/sandbox/offload/SpeechCli$LastError;)V", "getServices", "()Ljava/util/List;", "getDefaultService", "()Ljava/lang/String;", "getOnDeviceAvailable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLocale", "getHasMicPermission", "()Z", "getSdkInt", "()I", "getLastError", "()Lcom/openminis/app/sandbox/offload/SpeechCli$LastError;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZILcom/openminis/app/sandbox/offload/SpeechCli$LastError;)Lcom/openminis/app/sandbox/offload/SpeechCli$Environment;", "equals", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Environment {
        public static final int $stable = 8;
        private final String defaultService;
        private final boolean hasMicPermission;
        private final LastError lastError;
        private final String locale;
        private final Boolean onDeviceAvailable;
        private final int sdkInt;
        private final List<String> services;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Environment copy$default(Environment environment, List list, String str, Boolean bool, String str2, boolean z, int i, LastError lastError, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                list = environment.services;
            }
            if ((i2 & 2) != 0) {
                str = environment.defaultService;
            }
            String str3 = str;
            if ((i2 & 4) != 0) {
                bool = environment.onDeviceAvailable;
            }
            Boolean bool2 = bool;
            if ((i2 & 8) != 0) {
                str2 = environment.locale;
            }
            String str4 = str2;
            if ((i2 & 16) != 0) {
                z = environment.hasMicPermission;
            }
            boolean z2 = z;
            if ((i2 & 32) != 0) {
                i = environment.sdkInt;
            }
            int i3 = i;
            if ((i2 & 64) != 0) {
                lastError = environment.lastError;
            }
            return environment.copy(list, str3, bool2, str4, z2, i3, lastError);
        }

        public final List<String> component1() {
            return this.services;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDefaultService() {
            return this.defaultService;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Boolean getOnDeviceAvailable() {
            return this.onDeviceAvailable;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getLocale() {
            return this.locale;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getHasMicPermission() {
            return this.hasMicPermission;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getSdkInt() {
            return this.sdkInt;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final LastError getLastError() {
            return this.lastError;
        }

        public final Environment copy(List<String> services, String defaultService, Boolean onDeviceAvailable, String locale, boolean hasMicPermission, int sdkInt, LastError lastError) {
            Intrinsics.checkNotNullParameter(services, "services");
            Intrinsics.checkNotNullParameter(locale, "locale");
            return new Environment(services, defaultService, onDeviceAvailable, locale, hasMicPermission, sdkInt, lastError);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Environment)) {
                return false;
            }
            Environment environment = (Environment) other;
            return Intrinsics.areEqual(this.services, environment.services) && Intrinsics.areEqual(this.defaultService, environment.defaultService) && Intrinsics.areEqual(this.onDeviceAvailable, environment.onDeviceAvailable) && Intrinsics.areEqual(this.locale, environment.locale) && this.hasMicPermission == environment.hasMicPermission && this.sdkInt == environment.sdkInt && Intrinsics.areEqual(this.lastError, environment.lastError);
        }

        public int hashCode() {
            return (((((((((((this.services.hashCode() * 31) + (this.defaultService == null ? 0 : this.defaultService.hashCode())) * 31) + (this.onDeviceAvailable == null ? 0 : this.onDeviceAvailable.hashCode())) * 31) + this.locale.hashCode()) * 31) + Boolean.hashCode(this.hasMicPermission)) * 31) + Integer.hashCode(this.sdkInt)) * 31) + (this.lastError != null ? this.lastError.hashCode() : 0);
        }

        public String toString() {
            return "Environment(services=" + this.services + ", defaultService=" + this.defaultService + ", onDeviceAvailable=" + this.onDeviceAvailable + ", locale=" + this.locale + ", hasMicPermission=" + this.hasMicPermission + ", sdkInt=" + this.sdkInt + ", lastError=" + this.lastError + ")";
        }

        public Environment(List<String> services, String defaultService, Boolean onDeviceAvailable, String locale, boolean hasMicPermission, int sdkInt, LastError lastError) {
            Intrinsics.checkNotNullParameter(services, "services");
            Intrinsics.checkNotNullParameter(locale, "locale");
            this.services = services;
            this.defaultService = defaultService;
            this.onDeviceAvailable = onDeviceAvailable;
            this.locale = locale;
            this.hasMicPermission = hasMicPermission;
            this.sdkInt = sdkInt;
            this.lastError = lastError;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Environment(List list, String str, Boolean bool, String str2, boolean z, int i, LastError lastError, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            LastError lastError2;
            if ((i2 & 64) == 0) {
                lastError2 = lastError;
            } else {
                lastError2 = null;
            }
            this(list, str, bool, str2, z, i, lastError2);
        }

        public final List<String> getServices() {
            return this.services;
        }

        public final String getDefaultService() {
            return this.defaultService;
        }

        public final Boolean getOnDeviceAvailable() {
            return this.onDeviceAvailable;
        }

        public final String getLocale() {
            return this.locale;
        }

        public final boolean getHasMicPermission() {
            return this.hasMicPermission;
        }

        public final int getSdkInt() {
            return this.sdkInt;
        }

        public final LastError getLastError() {
            return this.lastError;
        }
    }

    /* JADX INFO: compiled from: SpeechCliModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$LastError;", "", "code", "", "atMillis", "", "recognizer", "", "<init>", "(IJLjava/lang/String;)V", "getCode", "()I", "getAtMillis", "()J", "getRecognizer", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LastError {
        public static final int $stable = 0;
        private final long atMillis;
        private final int code;
        private final String recognizer;

        public static /* synthetic */ LastError copy$default(LastError lastError, int i, long j, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = lastError.code;
            }
            if ((i2 & 2) != 0) {
                j = lastError.atMillis;
            }
            if ((i2 & 4) != 0) {
                str = lastError.recognizer;
            }
            return lastError.copy(i, j, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getAtMillis() {
            return this.atMillis;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getRecognizer() {
            return this.recognizer;
        }

        public final LastError copy(int code, long atMillis, String recognizer) {
            return new LastError(code, atMillis, recognizer);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LastError)) {
                return false;
            }
            LastError lastError = (LastError) other;
            return this.code == lastError.code && this.atMillis == lastError.atMillis && Intrinsics.areEqual(this.recognizer, lastError.recognizer);
        }

        public int hashCode() {
            return (((Integer.hashCode(this.code) * 31) + Long.hashCode(this.atMillis)) * 31) + (this.recognizer == null ? 0 : this.recognizer.hashCode());
        }

        public String toString() {
            return "LastError(code=" + this.code + ", atMillis=" + this.atMillis + ", recognizer=" + this.recognizer + ")";
        }

        public LastError(int code, long atMillis, String recognizer) {
            this.code = code;
            this.atMillis = atMillis;
            this.recognizer = recognizer;
        }

        public final long getAtMillis() {
            return this.atMillis;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getRecognizer() {
            return this.recognizer;
        }
    }

    public final boolean defaultVisible(Environment env) {
        Intrinsics.checkNotNullParameter(env, "env");
        String defaultService = env.getDefaultService();
        String def = defaultService != null ? StringsKt.trim((CharSequence) defaultService).toString() : null;
        if (def == null) {
            def = "";
        }
        if (def.length() == 0) {
            return false;
        }
        String norm = normalizeComponent(def);
        Iterable $this$any$iv = env.getServices();
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (Intrinsics.areEqual(INSTANCE.normalizeComponent(it), norm)) {
                return true;
            }
        }
        return false;
    }

    public final String normalizeComponent(String c) {
        Intrinsics.checkNotNullParameter(c, "c");
        int slash = StringsKt.indexOf$default((CharSequence) c, IOUtils.DIR_SEPARATOR_UNIX, 0, false, 6, (Object) null);
        if (slash <= 0) {
            return c;
        }
        String pkg = c.substring(0, slash);
        Intrinsics.checkNotNullExpressionValue(pkg, "substring(...)");
        String cls = c.substring(slash + 1);
        Intrinsics.checkNotNullExpressionValue(cls, "substring(...)");
        return pkg + "/" + (StringsKt.startsWith$default(cls, ".", false, 2, (Object) null) ? pkg + cls : cls);
    }

    public final Pair<Boolean, String> assess(Environment env) {
        Intrinsics.checkNotNullParameter(env, "env");
        if (env.getServices().isEmpty()) {
            return TuplesKt.to(false, "No speech recognition service is installed or visible to Omega, so the system recognizer cannot work on this device.");
        }
        String defaultService = env.getDefaultService();
        String def = defaultService != null ? StringsKt.trim((CharSequence) defaultService).toString() : null;
        if (def == null) {
            def = "";
        }
        if (def.length() == 0) {
            return TuplesKt.to(false, "No default voice recognition service is set (Settings.Secure voice_recognition_service is empty), so Android rejects recognition requests with ERROR_CLIENT.");
        }
        if (!defaultVisible(env)) {
            return TuplesKt.to(false, "The default recognition service (" + def + ") is not among the services Omega can see; the ROM hides it from third-party apps or it is disabled, so Android cannot connect Omega to it.");
        }
        LastError last = env.getLastError();
        if (last != null && last.getCode() == 5) {
            return TuplesKt.to(false, "The last recognition attempt failed with ERROR_CLIENT: Android could not connect Omega to the recognition service (" + def + "). On some ROMs (e.g. vivo OriginOS) the default recognizer does not serve third-party apps.");
        }
        if (!env.getHasMicPermission()) {
            return TuplesKt.to(true, "Microphone permission is not granted yet; transcribe will ask for it.");
        }
        return TuplesKt.to(true, null);
    }

    public static /* synthetic */ JSONObject status$default(SpeechCli speechCli, Environment environment, JSONObject jSONObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        return speechCli.status(environment, jSONObject);
    }

    public final JSONObject status(Environment env, JSONObject probe) throws JSONException {
        Intrinsics.checkNotNullParameter(env, "env");
        Pair<Boolean, String> pairAssess = assess(env);
        boolean isAvailable = pairAssess.component1().booleanValue();
        String reason = pairAssess.component2();
        JSONObject jSONObjectPut = new JSONObject().put("available", !env.getServices().isEmpty()).put("has_record_audio_permission", env.getHasMicPermission()).put("is_available", isAvailable).put("authorization_status", env.getHasMicPermission() ? "authorized" : "not_authorized").put("locale", env.getLocale());
        Object onDeviceAvailable = env.getOnDeviceAvailable();
        if (onDeviceAvailable == null) {
            onDeviceAvailable = JSONObject.NULL;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("supports_on_device", onDeviceAvailable).put("recognition_services", new JSONArray((Collection) env.getServices()));
        Object defaultService = env.getDefaultService();
        if (defaultService == null) {
            defaultService = JSONObject.NULL;
        }
        JSONObject data = jSONObjectPut2.put("default_service", defaultService).put("default_service_visible", defaultVisible(env)).put("sdk_int", env.getSdkInt()).put(HelperHandoff.KEY_REASON, reason == null ? JSONObject.NULL : reason);
        LastError it = env.getLastError();
        if (it != null) {
            JSONObject jSONObjectPut3 = new JSONObject().put("code", it.getCode()).put(HintConstants.AUTOFILL_HINT_NAME, RecognizerErrorCodes.INSTANCE.name(it.getCode()));
            Object recognizer = it.getRecognizer();
            if (recognizer == null) {
                recognizer = JSONObject.NULL;
            }
            data.put("last_error", jSONObjectPut3.put("recognizer", recognizer).put(MainScreenWatch.KEY_AT, INSTANCE.iso(new Date(it.getAtMillis()))));
        }
        if (probe != null) {
            data.put("probe", probe);
        }
        Intrinsics.checkNotNull(data);
        return data;
    }

    /* JADX INFO: compiled from: SpeechCliModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0004HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$VoiceDetails;", "", "tags", "", "", AppsAfterTask.KEY_NOTE, "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "getTags", "()Ljava/util/List;", "getNote", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class VoiceDetails {
        public static final int $stable = 8;
        private final String note;
        private final List<String> tags;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VoiceDetails copy$default(VoiceDetails voiceDetails, List list, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = voiceDetails.tags;
            }
            if ((i & 2) != 0) {
                str = voiceDetails.note;
            }
            return voiceDetails.copy(list, str);
        }

        public final List<String> component1() {
            return this.tags;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        public final VoiceDetails copy(List<String> tags, String note) {
            Intrinsics.checkNotNullParameter(note, "note");
            return new VoiceDetails(tags, note);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceDetails)) {
                return false;
            }
            VoiceDetails voiceDetails = (VoiceDetails) other;
            return Intrinsics.areEqual(this.tags, voiceDetails.tags) && Intrinsics.areEqual(this.note, voiceDetails.note);
        }

        public int hashCode() {
            return ((this.tags == null ? 0 : this.tags.hashCode()) * 31) + this.note.hashCode();
        }

        public String toString() {
            return "VoiceDetails(tags=" + this.tags + ", note=" + this.note + ")";
        }

        public VoiceDetails(List<String> list, String note) {
            Intrinsics.checkNotNullParameter(note, "note");
            this.tags = list;
            this.note = note;
        }

        public final String getNote() {
            return this.note;
        }

        public final List<String> getTags() {
            return this.tags;
        }
    }

    /* JADX INFO: compiled from: SpeechCliModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\tHÆ\u0003JW\u0010\u001d\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006#"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$Support;", "", CustomTabsCallback.ONLINE_EXTRAS_KEY, "", "", "installedOnDevice", "supportedOnDevice", AppsAfterTask.KEY_NOTE, "regularAnswered", "", "onDeviceAnswered", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;ZZ)V", "getOnline", "()Ljava/util/List;", "getInstalledOnDevice", "getSupportedOnDevice", "getNote", "()Ljava/lang/String;", "getRegularAnswered", "()Z", "getOnDeviceAnswered", "isEmpty", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Support {
        public static final int $stable = 8;
        private final List<String> installedOnDevice;
        private final String note;
        private final boolean onDeviceAnswered;
        private final List<String> online;
        private final boolean regularAnswered;
        private final List<String> supportedOnDevice;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Support copy$default(Support support, List list, List list2, List list3, String str, boolean z, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = support.online;
            }
            if ((i & 2) != 0) {
                list2 = support.installedOnDevice;
            }
            List list4 = list2;
            if ((i & 4) != 0) {
                list3 = support.supportedOnDevice;
            }
            List list5 = list3;
            if ((i & 8) != 0) {
                str = support.note;
            }
            String str2 = str;
            if ((i & 16) != 0) {
                z = support.regularAnswered;
            }
            boolean z3 = z;
            if ((i & 32) != 0) {
                z2 = support.onDeviceAnswered;
            }
            return support.copy(list, list4, list5, str2, z3, z2);
        }

        public final List<String> component1() {
            return this.online;
        }

        public final List<String> component2() {
            return this.installedOnDevice;
        }

        public final List<String> component3() {
            return this.supportedOnDevice;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getNote() {
            return this.note;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getRegularAnswered() {
            return this.regularAnswered;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getOnDeviceAnswered() {
            return this.onDeviceAnswered;
        }

        public final Support copy(List<String> online, List<String> installedOnDevice, List<String> supportedOnDevice, String note, boolean regularAnswered, boolean onDeviceAnswered) {
            Intrinsics.checkNotNullParameter(online, "online");
            Intrinsics.checkNotNullParameter(installedOnDevice, "installedOnDevice");
            Intrinsics.checkNotNullParameter(supportedOnDevice, "supportedOnDevice");
            Intrinsics.checkNotNullParameter(note, "note");
            return new Support(online, installedOnDevice, supportedOnDevice, note, regularAnswered, onDeviceAnswered);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Support)) {
                return false;
            }
            Support support = (Support) other;
            return Intrinsics.areEqual(this.online, support.online) && Intrinsics.areEqual(this.installedOnDevice, support.installedOnDevice) && Intrinsics.areEqual(this.supportedOnDevice, support.supportedOnDevice) && Intrinsics.areEqual(this.note, support.note) && this.regularAnswered == support.regularAnswered && this.onDeviceAnswered == support.onDeviceAnswered;
        }

        public int hashCode() {
            return (((((((((this.online.hashCode() * 31) + this.installedOnDevice.hashCode()) * 31) + this.supportedOnDevice.hashCode()) * 31) + this.note.hashCode()) * 31) + Boolean.hashCode(this.regularAnswered)) * 31) + Boolean.hashCode(this.onDeviceAnswered);
        }

        public String toString() {
            return "Support(online=" + this.online + ", installedOnDevice=" + this.installedOnDevice + ", supportedOnDevice=" + this.supportedOnDevice + ", note=" + this.note + ", regularAnswered=" + this.regularAnswered + ", onDeviceAnswered=" + this.onDeviceAnswered + ")";
        }

        public Support(List<String> online, List<String> installedOnDevice, List<String> supportedOnDevice, String note, boolean regularAnswered, boolean onDeviceAnswered) {
            Intrinsics.checkNotNullParameter(online, "online");
            Intrinsics.checkNotNullParameter(installedOnDevice, "installedOnDevice");
            Intrinsics.checkNotNullParameter(supportedOnDevice, "supportedOnDevice");
            Intrinsics.checkNotNullParameter(note, "note");
            this.online = online;
            this.installedOnDevice = installedOnDevice;
            this.supportedOnDevice = supportedOnDevice;
            this.note = note;
            this.regularAnswered = regularAnswered;
            this.onDeviceAnswered = onDeviceAnswered;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Support(List list, List list2, List list3, String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            boolean z3;
            boolean z4;
            if ((i & 16) == 0) {
                z3 = z;
            } else {
                z3 = true;
            }
            if ((i & 32) == 0) {
                z4 = z2;
            } else {
                z4 = true;
            }
            this(list, list2, list3, str, z3, z4);
        }

        public final List<String> getOnline() {
            return this.online;
        }

        public final List<String> getInstalledOnDevice() {
            return this.installedOnDevice;
        }

        public final List<String> getSupportedOnDevice() {
            return this.supportedOnDevice;
        }

        public final String getNote() {
            return this.note;
        }

        public final boolean getRegularAnswered() {
            return this.regularAnswered;
        }

        public final boolean getOnDeviceAnswered() {
            return this.onDeviceAnswered;
        }

        public final boolean isEmpty() {
            return this.online.isEmpty() && this.installedOnDevice.isEmpty() && this.supportedOnDevice.isEmpty();
        }
    }

    /* JADX INFO: compiled from: SpeechCliModel.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b\u0082\u0001\u0002\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult;", "", "<init>", "()V", ChatSearchUnits.BODY, "Lorg/json/JSONObject;", "getBody", "()Lorg/json/JSONObject;", "exitCode", "", "getExitCode", "()I", "Found", "Unavailable", "Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult$Found;", "Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult$Unavailable;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class LanguagesResult {
        public static final int $stable = 0;

        public /* synthetic */ LanguagesResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract JSONObject getBody();

        public abstract int getExitCode();

        private LanguagesResult() {
        }

        /* JADX INFO: compiled from: SpeechCliModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult$Found;", "Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult;", ChatSearchUnits.BODY, "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "getBody", "()Lorg/json/JSONObject;", "exitCode", "", "getExitCode", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Found extends LanguagesResult {
            public static final int $stable = 8;
            private final JSONObject body;
            private final int exitCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Found(JSONObject body) {
                super(null);
                Intrinsics.checkNotNullParameter(body, "body");
                this.body = body;
            }

            @Override // com.openminis.app.sandbox.offload.SpeechCli.LanguagesResult
            public JSONObject getBody() {
                return this.body;
            }

            @Override // com.openminis.app.sandbox.offload.SpeechCli.LanguagesResult
            public int getExitCode() {
                return this.exitCode;
            }
        }

        /* JADX INFO: compiled from: SpeechCliModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult$Unavailable;", "Lcom/openminis/app/sandbox/offload/SpeechCli$LanguagesResult;", ChatSearchUnits.BODY, "Lorg/json/JSONObject;", "<init>", "(Lorg/json/JSONObject;)V", "getBody", "()Lorg/json/JSONObject;", "exitCode", "", "getExitCode", "()I", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Unavailable extends LanguagesResult {
            public static final int $stable = 8;
            private final JSONObject body;
            private final int exitCode;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Unavailable(JSONObject body) {
                super(null);
                Intrinsics.checkNotNullParameter(body, "body");
                this.body = body;
                this.exitCode = 4;
            }

            @Override // com.openminis.app.sandbox.offload.SpeechCli.LanguagesResult
            public JSONObject getBody() {
                return this.body;
            }

            @Override // com.openminis.app.sandbox.offload.SpeechCli.LanguagesResult
            public int getExitCode() {
                return this.exitCode;
            }
        }
    }

    public static /* synthetic */ LanguagesResult languages$default(SpeechCli speechCli, VoiceDetails voiceDetails, Support support, List list, String str, Date date, int i, Object obj) {
        Date date2;
        if ((i & 16) == 0) {
            date2 = date;
        } else {
            date2 = new Date();
        }
        return speechCli.languages(voiceDetails, support, list, str, date2);
    }

    public final LanguagesResult languages(VoiceDetails details, Support support, List<String> builtin, String prefix, Date now) throws JSONException {
        String note;
        Iterator it;
        boolean z;
        boolean z2;
        boolean z3;
        String note2;
        Intrinsics.checkNotNullParameter(details, "details");
        Intrinsics.checkNotNullParameter(builtin, "builtin");
        Intrinsics.checkNotNullParameter(now, "now");
        List<String> tags = details.getTags();
        if (tags == null) {
            tags = CollectionsKt.emptyList();
        }
        List<String> list = tags;
        JSONArray sources = new JSONArray();
        if (!list.isEmpty()) {
            sources.put("voice_details");
        }
        if (support != null && !support.isEmpty()) {
            sources.put("recognition_support");
        }
        LinkedHashSet all = new LinkedHashSet();
        all.addAll(list);
        if (support != null) {
            all.addAll(support.getOnline());
            all.addAll(support.getInstalledOnDevice());
            all.addAll(support.getSupportedOnDevice());
        }
        LinkedHashSet $this$map$iv = all;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it2 = (String) item$iv$iv;
            destination$iv$iv.add(INSTANCE.canonicalTag(it2));
            $this$map$iv = $this$map$iv;
        }
        Iterable $this$filter$iv = CollectionsKt.distinct((List) destination$iv$iv);
        int $i$f$filter = 0;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            Iterable $this$filter$iv2 = $this$filter$iv;
            int $i$f$filter2 = $i$f$filter;
            String it3 = (String) element$iv$iv;
            if (INSTANCE.matches(it3, prefix)) {
                destination$iv$iv2.add(element$iv$iv);
            }
            $this$filter$iv = $this$filter$iv2;
            $i$f$filter = $i$f$filter2;
        }
        List tags2 = CollectionsKt.sorted((List) destination$iv$iv2);
        if (sources.length() == 0) {
            JSONArray fallback = new JSONArray();
            List<String> $this$map$iv2 = builtin;
            Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            Iterable $this$mapTo$iv$iv = $this$map$iv2;
            for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                Iterable $this$map$iv3 = $this$map$iv2;
                String it4 = (String) item$iv$iv2;
                destination$iv$iv3.add(INSTANCE.canonicalTag(it4));
                $this$map$iv2 = $this$map$iv3;
                $this$mapTo$iv$iv = $this$mapTo$iv$iv;
            }
            Iterable $this$filter$iv3 = CollectionsKt.distinct((List) destination$iv$iv3);
            int $i$f$filter3 = 0;
            Collection destination$iv$iv4 = new ArrayList();
            for (Object element$iv$iv2 : $this$filter$iv3) {
                Iterable $this$filter$iv4 = $this$filter$iv3;
                int $i$f$filter4 = $i$f$filter3;
                String it5 = (String) element$iv$iv2;
                List<String> list2 = list;
                if (INSTANCE.matches(it5, prefix)) {
                    destination$iv$iv4.add(element$iv$iv2);
                }
                $this$filter$iv3 = $this$filter$iv4;
                $i$f$filter3 = $i$f$filter4;
                list = list2;
            }
            Iterable $this$forEach$iv = (List) destination$iv$iv4;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                String it6 = (String) element$iv;
                fallback.put(INSTANCE.localeItem(it6));
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach;
            }
            JSONObject extra = new JSONObject().put("voice_details", details.getNote()).put("recognition_support", (support == null || (note2 = support.getNote()) == null) ? "not available below Android 13" : note2).put("fallback", new JSONObject().put("source", "builtin").put(AppsAfterTask.KEY_NOTE, "Omega's built-in list (the one the chat voice input offers). It is NOT what this device's recognizer reported and may include languages it cannot recognize.").put("locales", fallback).put("count", fallback.length()));
            return new LanguagesResult.Unavailable(error("languages", "unavailable", "The system did not report which languages its speech recognizer supports. This says nothing about whether recognition works; try `android-speech transcribe --language <tag>` directly.", extra, now));
        }
        JSONArray items = new JSONArray();
        Iterator it7 = tags2.iterator();
        while (it7.hasNext()) {
            String tag = (String) it7.next();
            JSONObject item = localeItem(tag);
            if (support == null || support.isEmpty()) {
                it = it7;
            } else {
                if (support.getRegularAnswered()) {
                    Iterable $this$any$iv = support.getOnline();
                    if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
                        it = it7;
                        z3 = false;
                    } else {
                        Iterator it8 = $this$any$iv.iterator();
                        while (true) {
                            if (!it8.hasNext()) {
                                it = it7;
                                z3 = false;
                                break;
                            }
                            Object element$iv2 = it8.next();
                            it = it7;
                            String it9 = (String) element$iv2;
                            if (Intrinsics.areEqual(INSTANCE.canonicalTag(it9), tag)) {
                                z3 = true;
                                break;
                            }
                            it7 = it;
                        }
                    }
                    item.put(CustomTabsCallback.ONLINE_EXTRAS_KEY, z3);
                } else {
                    it = it7;
                }
                if (support.getOnDeviceAnswered()) {
                    Iterable $this$any$iv2 = support.getInstalledOnDevice();
                    int $i$f$any = 0;
                    if (($this$any$iv2 instanceof Collection) && ((Collection) $this$any$iv2).isEmpty()) {
                        z = false;
                    } else {
                        Iterator it10 = $this$any$iv2.iterator();
                        while (true) {
                            if (!it10.hasNext()) {
                                z = false;
                                break;
                            }
                            Object element$iv3 = it10.next();
                            Iterable $this$any$iv3 = $this$any$iv2;
                            String it11 = (String) element$iv3;
                            int $i$f$any2 = $i$f$any;
                            if (Intrinsics.areEqual(INSTANCE.canonicalTag(it11), tag)) {
                                z = true;
                                break;
                            }
                            $this$any$iv2 = $this$any$iv3;
                            $i$f$any = $i$f$any2;
                        }
                    }
                    item.put("on_device_installed", z);
                    Iterable $this$any$iv4 = support.getSupportedOnDevice();
                    int $i$f$any3 = 0;
                    if (($this$any$iv4 instanceof Collection) && ((Collection) $this$any$iv4).isEmpty()) {
                        z2 = false;
                    } else {
                        Iterator it12 = $this$any$iv4.iterator();
                        while (true) {
                            if (!it12.hasNext()) {
                                z2 = false;
                                break;
                            }
                            Object element$iv4 = it12.next();
                            Iterable $this$any$iv5 = $this$any$iv4;
                            String it13 = (String) element$iv4;
                            int $i$f$any4 = $i$f$any3;
                            if (Intrinsics.areEqual(INSTANCE.canonicalTag(it13), tag)) {
                                z2 = true;
                                break;
                            }
                            $this$any$iv4 = $this$any$iv5;
                            $i$f$any3 = $i$f$any4;
                        }
                    }
                    item.put("on_device_supported", z2);
                }
            }
            items.put(item);
            it7 = it;
        }
        JSONObject jSONObjectPut = new JSONObject().put("locales", items).put("count", items.length()).put("sources", sources);
        JSONObject jSONObjectPut2 = new JSONObject().put("voice_details", details.getNote());
        if (support == null || (note = support.getNote()) == null) {
            note = "not available below Android 13";
        }
        JSONObject data = jSONObjectPut.put("notes", jSONObjectPut2.put("recognition_support", note).put("flags", "online / on_device_* are what each recognizer reported about itself and are omitted for a recognizer that did not answer."));
        Intrinsics.checkNotNull(data);
        return new LanguagesResult.Found(ok("languages", data, now));
    }

    private final boolean matches(String tag, String prefix) {
        String str = prefix;
        if (str == null || StringsKt.isBlank(str)) {
            return true;
        }
        String lowerCase = tag.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String lowerCase2 = canonicalTag(prefix).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return StringsKt.startsWith$default(lowerCase, lowerCase2, false, 2, (Object) null);
    }

    public final String canonicalTag(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return StringsKt.replace$default(StringsKt.trim((CharSequence) tag).toString(), '_', Soundex.SILENT_MARKER, false, 4, (Object) null);
    }

    private final JSONObject localeItem(String tag) throws JSONException {
        String name = Locale.forLanguageTag(tag).getDisplayName();
        JSONObject jSONObjectPut = new JSONObject().put("locale", tag);
        String str = name;
        if (str.length() == 0) {
            str = tag;
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("display_name", str);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    public final String errorCode(int code) {
        switch (code) {
            case 1:
            case 2:
                return WebDownloads.NETWORK_ERROR;
            case 3:
                return "audio_error";
            case 4:
                return "server_error";
            case 5:
                return "client_error";
            case 6:
            case 7:
                return "no_speech";
            case 8:
                return "recognizer_busy";
            case 9:
                return "permission_denied";
            case 10:
                return "too_many_requests";
            case 11:
                return "service_disconnected";
            case 12:
                return "language_not_supported";
            case 13:
                return "language_unavailable";
            default:
                return "recognizer_error";
        }
    }

    public final String recognizerErrorMessage(int code, String language, String defaultService, List<String> hints) {
        String base;
        Intrinsics.checkNotNullParameter(hints, "hints");
        switch (code) {
            case 5:
                base = "Android could not connect Omega to a speech recognition service (ERROR_CLIENT). Default service: " + (defaultService == null ? "none set" : defaultService) + ". On some ROMs (e.g. vivo OriginOS and other China ROMs) the default recognizer does not serve third-party apps; that is a system restriction Omega cannot change.";
                break;
            case 12:
            case 13:
                base = RecognizerErrorCodes.INSTANCE.describe(code) + " (requested: " + (language == null ? "device default" : language) + ").";
                break;
            default:
                base = RecognizerErrorCodes.INSTANCE.describe(code) + " (" + RecognizerErrorCodes.INSTANCE.name(code) + ").";
                break;
        }
        List tips = CollectionsKt.plus((Collection<? extends String>) hints, "Run `android-speech status` for the services on this device.");
        return base + " Try: " + CollectionsKt.joinToString$default(tips, StringUtils.SPACE, null, null, 0, null, null, 62, null);
    }
}
