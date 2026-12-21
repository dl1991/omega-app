package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.mibot.cap.phone.shell.AppsAfterTask;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.WeatherManager;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: WeatherOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0018\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0017\u001a\u00020\u0010H\u0002J0\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0010\u0010\u001c\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0018\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/openminis/app/sandbox/offload/WeatherOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleSubcommand", "sub", "", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "currentBlock", "Lorg/json/JSONObject;", "json", "hourlyBlock", "maxHours", "", "dailyBlock", "maxDays", "alertsBlock", "reportBlock", "lat", "", "lon", "handleLegacy", "augmentedError", "text", "looksChina", "", "weatherCodeToDescription", "code", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WeatherOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-weather — current, hourly, daily forecast, alerts, combined report\n                              (mirrors apple-weather, Open-Meteo backend, no API key)\n\nUsage:\n  android-weather current   --lat L --lon N\n  android-weather hourly    --lat L --lon N [--hours N (default 24, max 48)]\n  android-weather daily     --lat L --lon N [--days N (default 7, max 10)]\n  android-weather alerts    --lat L --lon N\n  android-weather report    --lat L --lon N [--hours N] [--days N]\n\nLegacy form (kept for backwards compatibility):\n  android-weather <lat> <lon>           Plain-text combined report\n\nAliases:\n  --lng                                 Apple-weather naming alias for --lon\n\nNotes:\n  - Coordinates are decimal degrees (latitude -90..90, longitude -180..180).\n  - alerts always returns an empty list — Open-Meteo doesn't expose\n    government weather alerts. The structured note in `data` points the\n    model at region-specific services for severe-weather alerts.\n  - On mainland-China cellular networks api.open-meteo.com may time out;\n    the error envelope adds a CN-specific hint when the SIM/locale matches.\n\nErrors return JSON: {\"error\":\"weather_fetch_failed\",\"message\":\"...\",\"endpoint\":\"...\"}.\n";
    private static final String TAG = "WeatherOffload";
    private final Context context;
    public static final int $stable = 8;
    private static final Set<String> SUBCOMMANDS = SetsKt.setOf((Object[]) new String[]{"current", "hourly", "daily", "alerts", "report"});

    public WeatherOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
        if (CollectionsKt.contains(SUBCOMMANDS, sub)) {
            Intrinsics.checkNotNull(sub);
            return handleSubcommand(sub, args);
        }
        return handleLegacy(args);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x014f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0187  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final NativeOffloadResult handleSubcommand(String sub, OffloadArgs args) throws JSONException {
        JSONObject json;
        JSONObject data;
        Double d = args.getDouble("lat");
        if (d == null) {
            return new NativeOffloadResult(2, "android-weather " + sub + ": --lat <latitude> is required\n");
        }
        double lat = d.doubleValue();
        Double d2 = args.getDouble("lon", "lng");
        if (d2 == null) {
            return new NativeOffloadResult(2, "android-weather " + sub + ": --lon <longitude> is required\n");
        }
        double lon = d2.doubleValue();
        if (!(-90.0d <= lat && lat <= 90.0d)) {
            return new NativeOffloadResult(2, "android-weather: latitude out of range\n");
        }
        if (!(-180.0d <= lon && lon <= 180.0d)) {
            return new NativeOffloadResult(2, "android-weather: longitude out of range\n");
        }
        Integer num = args.getInt("hours");
        int maxHours = RangesKt.coerceIn(num != null ? num.intValue() : 24, 1, 48);
        Integer num2 = args.getInt("days");
        int maxDays = RangesKt.coerceIn(num2 != null ? num2.intValue() : 7, 1, 10);
        try {
            json = WeatherManager.INSTANCE.fetchWeatherJson(lat, lon);
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "fetchWeatherJson uncaught: " + e.getMessage());
            json = null;
        }
        if (json == null) {
            return new NativeOffloadResult(1, augmentedError(WeatherManager.INSTANCE.getLastError(), args));
        }
        AppLogger.INSTANCE.info(TAG, sub + ": lat=" + lat + " lon=" + lon + " hours=" + maxHours + " days=" + maxDays);
        switch (sub.hashCode()) {
            case -1415077225:
                if (!sub.equals("alerts")) {
                    data = new JSONObject();
                } else {
                    data = alertsBlock();
                }
                break;
            case -1211426191:
                if (!sub.equals("hourly")) {
                    data = new JSONObject();
                } else {
                    data = hourlyBlock(json, maxHours);
                }
                break;
            case -934521548:
                if (!sub.equals("report")) {
                    data = new JSONObject();
                } else {
                    data = reportBlock(json, maxHours, maxDays, lat, lon);
                }
                break;
            case 95346201:
                if (!sub.equals("daily")) {
                    data = new JSONObject();
                } else {
                    data = dailyBlock(json, maxDays);
                }
                break;
            case 1126940025:
                if (!sub.equals("current")) {
                    data = new JSONObject();
                } else {
                    data = currentBlock(json);
                }
                break;
            default:
                data = new JSONObject();
                break;
        }
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string = data.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
    }

    private final JSONObject currentBlock(JSONObject json) throws JSONException {
        String strOptString;
        String strOptString2;
        JSONObject current = json.optJSONObject("current");
        if (current == null) {
            return new JSONObject();
        }
        JSONObject units = json.optJSONObject("current_units");
        String tempUnit = "°C";
        if (units != null && (strOptString2 = units.optString("temperature_2m", "°C")) != null) {
            tempUnit = strOptString2;
        }
        String windUnit = "km/h";
        if (units != null && (strOptString = units.optString("wind_speed_10m", "km/h")) != null) {
            windUnit = strOptString;
        }
        JSONObject jSONObjectPut = new JSONObject().put("time", current.optString("time", "")).put("temperature", current.optDouble("temperature_2m")).put("temperature_unit", tempUnit).put("feels_like", current.optDouble("apparent_temperature")).put("humidity", current.optInt("relative_humidity_2m")).put("precipitation_mm", current.optDouble("precipitation")).put("wind_speed", current.optDouble("wind_speed_10m")).put("wind_speed_unit", windUnit).put("wind_direction", current.optInt("wind_direction_10m")).put("weather_code", current.optInt("weather_code")).put("conditions", weatherCodeToDescription(current.optInt("weather_code")));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final JSONObject hourlyBlock(JSONObject json, int maxHours) throws JSONException {
        int i;
        int iOptInt;
        String strOptString;
        JSONObject hourly = json.optJSONObject("hourly");
        if (hourly == null) {
            JSONObject jSONObjectPut = new JSONObject().put("hourly", new JSONArray()).put("count", 0);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        String str = "time";
        JSONArray times = hourly.optJSONArray("time");
        JSONArray temps = hourly.optJSONArray("temperature_2m");
        JSONArray precips = hourly.optJSONArray("precipitation_probability");
        JSONArray codes = hourly.optJSONArray("weather_code");
        JSONArray winds = hourly.optJSONArray("wind_speed_10m");
        JSONArray arr = new JSONArray();
        int n = Math.min(times != null ? times.length() : 0, maxHours);
        int i2 = 0;
        while (i2 < n) {
            JSONObject hourly2 = hourly;
            JSONObject jSONObject = new JSONObject();
            String str2 = "";
            if (times != null && (strOptString = times.optString(i2, "")) != null) {
                str2 = strOptString;
            }
            String str3 = str;
            JSONArray times2 = times;
            JSONObject jSONObjectPut2 = jSONObject.put(str, str2).put("temperature", temps != null ? temps.optDouble(i2, 0.0d) : 0.0d).put("precipitation_probability", precips != null ? precips.optInt(i2, 0) : 0).put("wind_speed", winds != null ? winds.optDouble(i2, 0.0d) : 0.0d);
            if (codes != null) {
                i = 0;
                iOptInt = codes.optInt(i2, 0);
            } else {
                i = 0;
                iOptInt = 0;
            }
            JSONObject item = jSONObjectPut2.put("weather_code", iOptInt).put("conditions", weatherCodeToDescription(codes != null ? codes.optInt(i2, i) : i));
            arr.put(item);
            i2++;
            hourly = hourly2;
            str = str3;
            times = times2;
        }
        JSONObject jSONObjectPut3 = new JSONObject().put("hourly", arr).put("count", arr.length());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut3, "put(...)");
        return jSONObjectPut3;
    }

    private final JSONObject dailyBlock(JSONObject json, int maxDays) throws JSONException {
        String strOptString;
        int i;
        int iOptInt;
        String strOptString2;
        String strOptString3;
        String str = "daily";
        JSONObject daily = json.optJSONObject("daily");
        String str2 = "count";
        if (daily == null) {
            JSONObject jSONObjectPut = new JSONObject().put("daily", new JSONArray()).put("count", 0);
            Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
            return jSONObjectPut;
        }
        JSONArray codes = daily.optJSONArray("time");
        JSONArray highs = daily.optJSONArray("temperature_2m_max");
        JSONArray lows = daily.optJSONArray("temperature_2m_min");
        String str3 = "weather_code";
        JSONArray codes2 = daily.optJSONArray("weather_code");
        JSONArray precSum = daily.optJSONArray("precipitation_sum");
        JSONArray precProb = daily.optJSONArray("precipitation_probability_max");
        JSONArray sunrises = daily.optJSONArray("sunrise");
        JSONArray sunsets = daily.optJSONArray("sunset");
        JSONArray arr = new JSONArray();
        int n = Math.min(codes != null ? codes.length() : 0, maxDays);
        int i2 = 0;
        while (i2 < n) {
            int n2 = n;
            String str4 = str2;
            String str5 = "";
            String str6 = str;
            JSONObject jSONObjectPut2 = new JSONObject().put("date", (codes == null || (strOptString3 = codes.optString(i2, "")) == null) ? "" : strOptString3);
            String str7 = str3;
            JSONArray codes3 = codes2;
            JSONArray highs2 = highs;
            JSONObject jSONObjectPut3 = jSONObjectPut2.put("temperature_max", highs != null ? highs.optDouble(i2, 0.0d) : 0.0d).put("temperature_min", lows != null ? lows.optDouble(i2, 0.0d) : 0.0d).put("precipitation_sum_mm", precSum != null ? precSum.optDouble(i2, 0.0d) : 0.0d).put("precipitation_probability_max", precProb != null ? precProb.optInt(i2, 0) : 0);
            if (sunrises == null || (strOptString = sunrises.optString(i2, "")) == null) {
                strOptString = "";
            }
            JSONObject jSONObjectPut4 = jSONObjectPut3.put("sunrise", strOptString);
            if (sunsets != null && (strOptString2 = sunsets.optString(i2, "")) != null) {
                str5 = strOptString2;
            }
            JSONObject jSONObjectPut5 = jSONObjectPut4.put("sunset", str5);
            if (codes3 != null) {
                i = 0;
                iOptInt = codes3.optInt(i2, 0);
            } else {
                i = 0;
                iOptInt = 0;
            }
            JSONObject item = jSONObjectPut5.put(str7, iOptInt).put("conditions", weatherCodeToDescription(codes3 != null ? codes3.optInt(i2, i) : i));
            arr.put(item);
            i2++;
            str3 = str7;
            codes2 = codes3;
            n = n2;
            str2 = str4;
            codes = codes;
            str = str6;
            highs = highs2;
        }
        JSONObject jSONObjectPut6 = new JSONObject().put(str, arr).put(str2, arr.length());
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut6, "put(...)");
        return jSONObjectPut6;
    }

    private final JSONObject alertsBlock() throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("alerts", new JSONArray()).put("count", 0).put(AppsAfterTask.KEY_NOTE, "Open-Meteo does not provide weather alerts. For severe-weather alerts use a region-specific service (e.g. NWS in the US, JMA in Japan, NMC in China).");
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
        return jSONObjectPut;
    }

    private final JSONObject reportBlock(JSONObject json, int maxHours, int maxDays, double lat, double lon) throws JSONException {
        String timezone = json.optString("timezone", "unknown");
        JSONObject jSONObjectPut = new JSONObject().put("current", currentBlock(json));
        JSONArray jSONArrayOptJSONArray = hourlyBlock(json, maxHours).optJSONArray("hourly");
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
        }
        JSONObject jSONObjectPut2 = jSONObjectPut.put("hourly", jSONArrayOptJSONArray);
        JSONArray jSONArrayOptJSONArray2 = dailyBlock(json, maxDays).optJSONArray("daily");
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = new JSONArray();
        }
        JSONObject jSONObjectPut3 = jSONObjectPut2.put("daily", jSONArrayOptJSONArray2);
        JSONArray jSONArrayOptJSONArray3 = alertsBlock().optJSONArray("alerts");
        if (jSONArrayOptJSONArray3 == null) {
            jSONArrayOptJSONArray3 = new JSONArray();
        }
        JSONObject jSONObjectPut4 = jSONObjectPut3.put("alerts", jSONArrayOptJSONArray3).put("location", new JSONObject().put("latitude", lat).put("longitude", lon).put("timezone", timezone));
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut4, "put(...)");
        return jSONObjectPut4;
    }

    private final NativeOffloadResult handleLegacy(OffloadArgs args) {
        NativeOffloadResult nativeOffloadResult;
        if (args.getPositional().size() < 2) {
            return new NativeOffloadResult(2, HELP);
        }
        Double lat = StringsKt.toDoubleOrNull(args.getPositional().get(0));
        Double lon = StringsKt.toDoubleOrNull(args.getPositional().get(1));
        if (lat == null || lon == null) {
            return new NativeOffloadResult(2, "android-weather: <latitude> and <longitude> must be numeric\n");
        }
        if (!RangesKt.rangeTo(-90.0d, 90.0d).contains(lat)) {
            return new NativeOffloadResult(2, "android-weather: latitude out of range\n");
        }
        if (!RangesKt.rangeTo(-180.0d, 180.0d).contains(lon)) {
            return new NativeOffloadResult(2, "android-weather: longitude out of range\n");
        }
        try {
            String text = WeatherManager.INSTANCE.fetchWeather(lat.doubleValue(), lon.doubleValue());
            boolean err = StringsKt.startsWith$default(text, "Error", false, 2, (Object) null);
            if (err) {
                nativeOffloadResult = new NativeOffloadResult(1, augmentedError(text, args));
            } else {
                nativeOffloadResult = new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(StringsKt.trimEnd(text, '\n'), args) + StringUtils.LF);
            }
            return nativeOffloadResult;
        } catch (Throwable e) {
            return new NativeOffloadResult(1, augmentedError("Error: " + e.getMessage(), args));
        }
    }

    private final String augmentedError(String text, OffloadArgs args) throws JSONException {
        String string = StringsKt.trim((CharSequence) StringsKt.removePrefix(StringsKt.trimEnd((CharSequence) text).toString(), (CharSequence) "Error:")).toString();
        if (string.length() == 0) {
            string = "unknown network error";
        }
        String msg = string;
        boolean inChina = looksChina();
        JSONObject obj = new JSONObject().put("error", "weather_fetch_failed").put("message", msg).put("endpoint", "api.open-meteo.com");
        if (inChina) {
            obj.put("hint", "api.open-meteo.com is hosted in Europe and may time out from Chinese mobile networks. Ask the user to retry on Wi-Fi, or use a CN-resident weather service (e.g. QWeather / 和风天气) when available.");
        }
        OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
        String string2 = obj.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return offloadOutput.formatBody(string2, args) + StringUtils.LF;
    }

    private final boolean looksChina() {
        String networkOperator;
        String simOperator;
        String strTake;
        if (StringsKt.equals(Locale.getDefault().getCountry(), "CN", true)) {
            return true;
        }
        try {
            Object systemService = this.context.getSystemService("phone");
            String strTake2 = null;
            TelephonyManager tm = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
            if (tm != null && (simOperator = tm.getSimOperator()) != null && (strTake = StringsKt.take(simOperator, 3)) != null) {
                strTake2 = strTake;
            } else if (tm != null && (networkOperator = tm.getNetworkOperator()) != null) {
                strTake2 = StringsKt.take(networkOperator, 3);
            }
            String mcc = strTake2;
            return Intrinsics.areEqual(mcc, "460");
        } catch (Throwable th) {
            return false;
        }
    }

    private final String weatherCodeToDescription(int code) {
        switch (code) {
            case 0:
                return "Clear sky";
            case 1:
                return "Mainly clear";
            case 2:
                return "Partly cloudy";
            case 3:
                return "Overcast";
            case 45:
                return "Foggy";
            case 48:
                return "Depositing rime fog";
            case 51:
                return "Light drizzle";
            case 53:
                return "Moderate drizzle";
            case 55:
                return "Dense drizzle";
            case 56:
                return "Light freezing drizzle";
            case 57:
                return "Dense freezing drizzle";
            case LockFreeTaskQueueCore.CLOSED_SHIFT /* 61 */:
                return "Slight rain";
            case 63:
                return "Moderate rain";
            case 65:
                return "Heavy rain";
            case 66:
                return "Light freezing rain";
            case 67:
                return "Heavy freezing rain";
            case 71:
                return "Slight snow";
            case 73:
                return "Moderate snow";
            case 75:
                return "Heavy snow";
            case 77:
                return "Snow grains";
            case 80:
                return "Slight rain showers";
            case 81:
                return "Moderate rain showers";
            case 82:
                return "Violent rain showers";
            case DesktopProfile.WINDOW_CHROME_PX /* 85 */:
                return "Slight snow showers";
            case 86:
                return "Heavy snow showers";
            case 95:
                return "Thunderstorm";
            case 96:
                return "Thunderstorm with slight hail";
            case 99:
                return "Thunderstorm with heavy hail";
            default:
                return "Unknown (code " + code + ")";
        }
    }
}
