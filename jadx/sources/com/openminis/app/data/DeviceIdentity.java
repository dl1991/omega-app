package com.openminis.app.data;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import com.openminis.app.scheduled.ScheduledTaskDetailModel;
import com.openminis.app.util.EncryptedPrefsFactory;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: DeviceIdentity.kt */
/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0014\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\u0005J\u000e\u0010\u0017\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/openminis/app/data/DeviceIdentity;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_DEVICE_ID", "cached", DeviceIdentity.KEY_DEVICE_ID, "context", "Landroid/content/Context;", "deviceName", "NAME_PREFS", "CUSTOM_NAME_KEY", "CUSTOM_NAME_MAX_LENGTH", "", "customName", "setCustomName", "", "value", "automaticName", "displayName", "osVersion", "zoneName", "encryptedPrefs", "Landroid/content/SharedPreferences;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceIdentity {
    public static final String CUSTOM_NAME_KEY = "device.customName";
    public static final int CUSTOM_NAME_MAX_LENGTH = 48;
    private static final String KEY_DEVICE_ID = "deviceId";
    private static final String NAME_PREFS = "minis_device_name";
    private static final String PREFS_NAME = "minis_device_identity";
    private static volatile String cached;
    public static final DeviceIdentity INSTANCE = new DeviceIdentity();
    public static final int $stable = 8;

    private DeviceIdentity() {
    }

    public final String deviceId(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String it = cached;
        if (it != null) {
            return it;
        }
        SharedPreferences prefs = encryptedPrefs(context);
        String existing = prefs.getString(KEY_DEVICE_ID, null);
        if (existing != null) {
            cached = existing;
            return existing;
        }
        String fresh = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(fresh, "toString(...)");
        prefs.edit().putString(KEY_DEVICE_ID, fresh).apply();
        cached = fresh;
        return fresh;
    }

    public final String deviceName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String shortId = StringsKt.takeLast(deviceId(context), 4).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(shortId, "toUpperCase(...)");
        return displayName(context) + ScheduledTaskDetailModel.CARD_SEPARATOR + shortId;
    }

    public final String customName(Context context) {
        String it;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getSharedPreferences(NAME_PREFS, 0).getString(CUSTOM_NAME_KEY, null);
        if (string == null || (it = StringsKt.trim((CharSequence) string).toString()) == null) {
            return null;
        }
        if (it.length() > 0) {
            return it;
        }
        return null;
    }

    public final void setCustomName(Context context, String value) {
        Intrinsics.checkNotNullParameter(context, "context");
        String trimmed = value != null ? StringsKt.trim((CharSequence) value).toString() : null;
        if (trimmed == null) {
            trimmed = "";
        }
        SharedPreferences.Editor prefs = context.getSharedPreferences(NAME_PREFS, 0).edit();
        if (trimmed.length() == 0) {
            prefs.remove(CUSTOM_NAME_KEY);
        } else {
            prefs.putString(CUSTOM_NAME_KEY, StringsKt.take(trimmed, 48));
        }
        prefs.apply();
    }

    public final String automaticName(Context context) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceIdentity deviceIdentity = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Settings.Global.getString(context.getContentResolver(), "device_name"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String str = (String) objM13175constructorimpl;
        String system = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        String str2 = system;
        if (!(str2 == null || str2.length() == 0)) {
            return system;
        }
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        if (MANUFACTURER.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char it = MANUFACTURER.charAt(0);
            StringBuilder sbAppend = sb.append((Object) CharsKt.titlecase(it));
            String strSubstring = MANUFACTURER.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            MANUFACTURER = sbAppend.append(strSubstring).toString();
        }
        String model = Build.MODEL;
        Intrinsics.checkNotNull(model);
        return StringsKt.startsWith(model, MANUFACTURER, true) ? model : MANUFACTURER + StringUtils.SPACE + model;
    }

    public final String displayName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strCustomName = customName(context);
        return strCustomName == null ? automaticName(context) : strCustomName;
    }

    public final String osVersion() {
        return "Android " + Build.VERSION.RELEASE;
    }

    public final String zoneName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "device-" + deviceId(context);
    }

    private final SharedPreferences encryptedPrefs(Context context) {
        return EncryptedPrefsFactory.INSTANCE.safeCreate(context, PREFS_NAME);
    }
}
