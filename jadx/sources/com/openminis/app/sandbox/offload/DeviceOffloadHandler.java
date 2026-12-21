package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import androidx.core.app.NotificationCompat;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.core.remote.RemoteOwnership;
import com.omegabot.core.OmegaSelfCheck;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.data.model.VoiceRole;
import com.openminis.app.data.session.SessionStorage;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.ui.navigation.Routes;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DeviceOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0016\u0010\n\u001a\u00020\u000b*\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/openminis/app/sandbox/offload/DeviceOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "orFallback", "", "alt", "deviceInfo", "Lorg/json/JSONObject;", "batteryInfo", "storageInfo", "dirSize", "", "dir", "Ljava/io/File;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-device — device model, OS, battery, storage (JSON)\n\nUsage:\n  android-device [all]       Everything (default)\n  android-device info        Model, OS, memory\n  android-device battery     Battery level, charging state, temperature\n  android-device storage     Internal storage, app data/cache size\n";
    private final Context context;
    public static final int $stable = 8;

    public DeviceOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) throws JSONException {
        String out;
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
        if (sub == null) {
            sub = "all";
        }
        try {
            switch (sub.hashCode()) {
                case -1884274053:
                    if (!sub.equals(Routes.STORAGE)) {
                        return new NativeOffloadResult(2, "android-device: unknown subcommand '" + sub + "'\nandroid-device — device model, OS, battery, storage (JSON)\n\nUsage:\n  android-device [all]       Everything (default)\n  android-device info        Model, OS, memory\n  android-device battery     Battery level, charging state, temperature\n  android-device storage     Internal storage, app data/cache size\n");
                    }
                    out = storageInfo().toString(2);
                    OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
                    Intrinsics.checkNotNull(out);
                    return new NativeOffloadResult(0, offloadOutput.formatBody(out, args) + StringUtils.LF);
                case -331239923:
                    if (!sub.equals(OmegaSelfCheck.ACT_BATTERY)) {
                        return new NativeOffloadResult(2, "android-device: unknown subcommand '" + sub + "'\nandroid-device — device model, OS, battery, storage (JSON)\n\nUsage:\n  android-device [all]       Everything (default)\n  android-device info        Model, OS, memory\n  android-device battery     Battery level, charging state, temperature\n  android-device storage     Internal storage, app data/cache size\n");
                    }
                    out = batteryInfo().toString(2);
                    OffloadOutput offloadOutput2 = OffloadOutput.INSTANCE;
                    Intrinsics.checkNotNull(out);
                    return new NativeOffloadResult(0, offloadOutput2.formatBody(out, args) + StringUtils.LF);
                case 96673:
                    if (!sub.equals("all")) {
                        return new NativeOffloadResult(2, "android-device: unknown subcommand '" + sub + "'\nandroid-device — device model, OS, battery, storage (JSON)\n\nUsage:\n  android-device [all]       Everything (default)\n  android-device info        Model, OS, memory\n  android-device battery     Battery level, charging state, temperature\n  android-device storage     Internal storage, app data/cache size\n");
                    }
                    out = new JSONObject().put("device", deviceInfo()).put(OmegaSelfCheck.ACT_BATTERY, batteryInfo()).put(Routes.STORAGE, storageInfo()).toString(2);
                    OffloadOutput offloadOutput3 = OffloadOutput.INSTANCE;
                    Intrinsics.checkNotNull(out);
                    return new NativeOffloadResult(0, offloadOutput3.formatBody(out, args) + StringUtils.LF);
                case 3237038:
                    if (sub.equals("info")) {
                        out = deviceInfo().toString(2);
                        OffloadOutput offloadOutput4 = OffloadOutput.INSTANCE;
                        Intrinsics.checkNotNull(out);
                        return new NativeOffloadResult(0, offloadOutput4.formatBody(out, args) + StringUtils.LF);
                    }
                    return new NativeOffloadResult(2, "android-device: unknown subcommand '" + sub + "'\nandroid-device — device model, OS, battery, storage (JSON)\n\nUsage:\n  android-device [all]       Everything (default)\n  android-device info        Model, OS, memory\n  android-device battery     Battery level, charging state, temperature\n  android-device storage     Internal storage, app data/cache size\n");
                default:
                    return new NativeOffloadResult(2, "android-device: unknown subcommand '" + sub + "'\nandroid-device — device model, OS, battery, storage (JSON)\n\nUsage:\n  android-device [all]       Everything (default)\n  android-device info        Model, OS, memory\n  android-device battery     Battery level, charging state, temperature\n  android-device storage     Internal storage, app data/cache size\n");
            }
        } catch (Throwable e) {
            JSONObject jSONObjectPut = new JSONObject().put("error", "internal");
            String message = e.getMessage();
            if (message == null) {
                message = "unknown";
            }
            String body = jSONObjectPut.put("message", message).toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        }
    }

    private final String orFallback(String $this$orFallback, String alt) {
        if ($this$orFallback != null) {
            String str = !StringsKt.isBlank($this$orFallback) && !Intrinsics.areEqual($this$orFallback, "unknown") ? $this$orFallback : null;
            if (str != null) {
                return str;
            }
        }
        return alt;
    }

    private final JSONObject deviceInfo() throws JSONException {
        Object objM13175constructorimpl;
        Runtime runtime = Runtime.getRuntime();
        String manufacturer = orFallback(Build.MANUFACTURER, orFallback(Build.BRAND, "unknown"));
        String model = orFallback(Build.MODEL, orFallback(Build.DEVICE, orFallback(Build.PRODUCT, "unknown")));
        JSONObject jSONObjectPut = new JSONObject().put("manufacturer", manufacturer).put("model", model).put("brand", orFallback(Build.BRAND, "unknown")).put("device", orFallback(Build.DEVICE, "unknown")).put("product", orFallback(Build.PRODUCT, "unknown")).put("android_version", orFallback(Build.VERSION.RELEASE, "unknown")).put("sdk_level", Build.VERSION.SDK_INT).put("security_patch", orFallback(Build.VERSION.SECURITY_PATCH, "unknown")).put("board", orFallback(Build.BOARD, "unknown")).put("hardware", orFallback(Build.HARDWARE, "unknown"));
        try {
            Result.Companion companion = Result.INSTANCE;
            DeviceOffloadHandler deviceOffloadHandler = this;
            String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
            Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
            objM13175constructorimpl = Result.m13175constructorimpl(ArraysKt.joinToString$default(SUPPORTED_ABIS, ReadableCore.listSeparatorKey, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = "";
        }
        long j = 1048576;
        JSONObject jSONObjectPut2 = jSONObjectPut.put("supported_abis", objM13175constructorimpl).put("available_processors", runtime.availableProcessors()).put("total_memory_mb", runtime.totalMemory() / j).put("free_memory_mb", runtime.freeMemory() / j).put("max_memory_mb", runtime.maxMemory() / j);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut2, "put(...)");
        return jSONObjectPut2;
    }

    private final JSONObject batteryInfo() throws JSONException {
        String str;
        JSONObject json = new JSONObject();
        Intent bi = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (bi == null) {
            JSONObject jSONObjectPut = json.put("error", "Battery info unavailable");
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        int level = bi.getIntExtra("level", -1);
        int scale = bi.getIntExtra("scale", -1);
        int pct = (level < 0 || scale <= 0) ? -1 : (level * 100) / scale;
        json.put("level_percent", pct);
        int status = bi.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1);
        String str2 = "charging";
        json.put("charging", status == 2 || status == 5);
        String str3 = "unknown";
        switch (status) {
            case 2:
                break;
            case 3:
                str2 = "discharging";
                break;
            case 4:
                str2 = "not_charging";
                break;
            case 5:
                str2 = "full";
                break;
            default:
                str2 = "unknown";
                break;
        }
        json.put(NotificationCompat.CATEGORY_STATUS, str2);
        switch (bi.getIntExtra("plugged", -1)) {
            case 1:
                str = "ac";
                break;
            case 2:
                str = RemoteOwnership.USB;
                break;
            case 3:
            default:
                str = VoiceRole.NONE;
                break;
            case 4:
                str = "wireless";
                break;
        }
        json.put("power_source", str);
        int temp = bi.getIntExtra("temperature", -1);
        if (temp > 0) {
            double c = ((double) temp) / 10.0d;
            if (-20.0d <= c && c <= 80.0d) {
                json.put("temperature_celsius", c);
            } else {
                json.put("temperature_celsius_raw", temp);
            }
        }
        switch (bi.getIntExtra("health", -1)) {
            case 2:
                str3 = "good";
                break;
            case 3:
                str3 = "overheat";
                break;
            case 4:
                str3 = "dead";
                break;
            case 5:
                str3 = "over_voltage";
                break;
            case 7:
                str3 = "cold";
                break;
        }
        json.put("health", str3);
        return json;
    }

    private final JSONObject storageInfo() throws JSONException {
        JSONObject json = new JSONObject();
        try {
            StatFs s = new StatFs(Environment.getDataDirectory().getPath());
            long total = s.getTotalBytes();
            long free = s.getAvailableBytes();
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(total / 1.0E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            JSONObject jSONObjectPut = json.put("internal_total_gb", str);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(free / 1.0E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            JSONObject jSONObjectPut2 = jSONObjectPut.put("internal_free_gb", str2);
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            String str3 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf((total - free) / 1.0E9d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            jSONObjectPut2.put("internal_used_gb", str3).put(AppsAfterTask.KEY_NOTE, "Active partition only; Huawei PrivateSpace / Xiaomi Second Space figures reflect the currently unlocked container.");
        } catch (Throwable e) {
            String message = e.getMessage();
            if (message == null) {
                message = "StatFs unavailable";
            }
            json.put("error", message);
        }
        StringCompanionObject stringCompanionObject4 = StringCompanionObject.INSTANCE;
        File filesDir = this.context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        String str4 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dirSize(filesDir) / 1000000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        JSONObject jSONObjectPut3 = json.put("app_data_mb", str4);
        StringCompanionObject stringCompanionObject5 = StringCompanionObject.INSTANCE;
        File cacheDir = this.context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
        String str5 = String.format("%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dirSize(cacheDir) / 1000000.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
        jSONObjectPut3.put("app_cache_mb", str5);
        return json;
    }

    private final long dirSize(File dir) {
        return SessionStorage.INSTANCE.directorySize(dir);
    }
}
