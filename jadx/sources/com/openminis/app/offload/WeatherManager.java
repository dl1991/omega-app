package com.openminis.app.offload;

import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.mibot.cap.web.cdp.DesktopProfile;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.network.NetworkHttp;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: WeatherManager.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eJ \u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/offload/WeatherManager;", "", "<init>", "()V", "TAG", "", "BASE_URL", "baseClient", "Lokhttp3/OkHttpClient;", "client", "getClient", "()Lokhttp3/OkHttpClient;", "fetchWeather", "latitude", "", "longitude", "value", "lastError", "getLastError", "()Ljava/lang/String;", "fetchWeatherJson", "Lorg/json/JSONObject;", "formatWeatherResponse", "json", "lat", "lon", "weatherCodeToDescription", "code", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WeatherManager {
    private static final String BASE_URL = "https://api.open-meteo.com/v1/forecast";
    private static final String TAG = "WeatherManager";
    public static final WeatherManager INSTANCE = new WeatherManager();
    private static final OkHttpClient baseClient = new OkHttpClient.Builder().connectTimeout(5, TimeUnit.SECONDS).readTimeout(8, TimeUnit.SECONDS).callTimeout(12, TimeUnit.SECONDS).retryOnConnectionFailure(true).connectionPool(new ConnectionPool(5, 30, TimeUnit.SECONDS)).build();
    private static volatile String lastError = "";
    public static final int $stable = 8;

    private WeatherManager() {
    }

    private final OkHttpClient getClient() {
        return NetworkHttp.INSTANCE.client("default", baseClient);
    }

    public final String fetchWeather(double latitude, double longitude) {
        JSONObject json = fetchWeatherJson(latitude, longitude);
        if (json == null) {
            return "Error fetching weather: " + lastError;
        }
        return formatWeatherResponse(json, latitude, longitude);
    }

    public final String getLastError() {
        return lastError;
    }

    public final JSONObject fetchWeatherJson(double latitude, double longitude) {
        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + latitude + "&longitude=" + longitude + "&current=temperature_2m,relative_humidity_2m,apparent_temperature,precipitation,weather_code,wind_speed_10m,wind_direction_10m&hourly=temperature_2m,precipitation_probability,weather_code,wind_speed_10m&daily=weather_code,temperature_2m_max,temperature_2m_min,precipitation_sum,precipitation_probability_max,sunrise,sunset&forecast_hours=48&forecast_days=10&timezone=auto";
        Request request = new Request.Builder().url(url).get().build();
        try {
            Response response = getClient().newCall(request).execute();
            ResponseBody responseBodyBody = response.body();
            String body = responseBodyBody != null ? responseBodyBody.string() : null;
            if (response.isSuccessful() && body != null) {
                lastError = "";
                return new JSONObject(body);
            }
            lastError = "Open-Meteo API returned " + response.code() + ": " + (body == null ? "no body" : body);
            return null;
        } catch (Exception e) {
            Log.e(TAG, "Weather fetch failed", e);
            String message = e.getMessage();
            if (message == null) {
                message = "unknown network error";
            }
            lastError = message;
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:94:0x039c  */
    private final String formatWeatherResponse(JSONObject json, double lat, double lon) {
        String str;
        String str2;
        String str3;
        JSONArray maxTemps;
        JSONArray minTemps;
        String sunrise;
        JSONArray codes;
        String sunset;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        WeatherManager weatherManager = this;
        StringBuilder sb = new StringBuilder();
        String timezone = json.optString("timezone", "unknown");
        sb.append("=== Weather for (" + lat + ReadableCore.listSeparatorKey + lon + ") | Timezone: " + timezone + " ===").append('\n');
        sb.append('\n');
        JSONObject current = json.optJSONObject("current");
        if (current == null) {
            str = "wind_speed_10m";
        } else {
            JSONObject units = json.optJSONObject("current_units");
            String tempUnit = "°C";
            if (units != null && (strOptString4 = units.optString("temperature_2m", "°C")) != null) {
                tempUnit = strOptString4;
            }
            String windUnit = "km/h";
            if (units != null && (strOptString3 = units.optString("wind_speed_10m", "km/h")) != null) {
                windUnit = strOptString3;
            }
            sb.append("── Current Conditions ──").append('\n');
            sb.append("  Temperature: " + current.optDouble("temperature_2m") + tempUnit).append('\n');
            sb.append("  Feels like:  " + current.optDouble("apparent_temperature") + tempUnit).append('\n');
            sb.append("  Humidity:    " + current.optInt("relative_humidity_2m") + "%").append('\n');
            sb.append("  Precipitation: " + current.optDouble("precipitation") + " mm").append('\n');
            str = "wind_speed_10m";
            sb.append("  Wind:        " + current.optDouble(str) + StringUtils.SPACE + windUnit + " from " + current.optInt("wind_direction_10m") + "°").append('\n');
            sb.append("  Conditions:  " + weatherManager.weatherCodeToDescription(current.optInt("weather_code"))).append('\n');
            sb.append('\n');
        }
        JSONObject hourly = json.optJSONObject("hourly");
        String str4 = " | rain ";
        String str5 = " | ";
        String str6 = "  ";
        if (hourly != null) {
            JSONArray times = hourly.optJSONArray("time");
            JSONArray temps = hourly.optJSONArray("temperature_2m");
            JSONArray precips = hourly.optJSONArray("precipitation_probability");
            JSONArray codes2 = hourly.optJSONArray("weather_code");
            JSONArray winds = hourly.optJSONArray(str);
            if (times == null || times.length() <= 0) {
                str2 = " | ";
                str3 = "  ";
            } else {
                sb.append("── Hourly Forecast (every 3h) ──").append('\n');
                IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, times.length()), 3);
                int i = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if ((step > 0 && i <= last) || (step < 0 && last <= i)) {
                    while (true) {
                        String strOptString5 = times.optString(i, "");
                        JSONArray times2 = times;
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        String time = StringsKt.replace$default(strOptString5, ExifInterface.GPS_DIRECTION_TRUE, StringUtils.SPACE, false, 4, (Object) null);
                        double temp = temps != null ? temps.optDouble(i) : 0.0d;
                        int precip = precips != null ? precips.optInt(i) : 0;
                        int code = codes2 != null ? codes2.optInt(i) : 0;
                        double wind = winds != null ? winds.optDouble(i) : 0.0d;
                        JSONArray precips2 = precips;
                        JSONArray codes3 = codes2;
                        str2 = str5;
                        str3 = str6;
                        StringBuilder sbAppend = new StringBuilder().append(str6).append(time).append(str5).append(temp).append("° | ").append(weatherManager.weatherCodeToDescription(code)).append(" | rain ").append(precip).append("% | wind ");
                        JSONArray winds2 = winds;
                        sb.append(sbAppend.append(wind).append(" km/h").toString()).append('\n');
                        if (i == last) {
                            break;
                        }
                        i += step;
                        precips = precips2;
                        codes2 = codes3;
                        winds = winds2;
                        str5 = str2;
                        times = times2;
                        str6 = str3;
                    }
                } else {
                    str2 = " | ";
                    str3 = "  ";
                }
                sb.append('\n');
            }
        } else {
            str2 = " | ";
            str3 = "  ";
        }
        JSONObject daily = json.optJSONObject("daily");
        if (daily != null) {
            JSONArray times3 = daily.optJSONArray("time");
            JSONArray maxTemps2 = daily.optJSONArray("temperature_2m_max");
            JSONArray minTemps2 = daily.optJSONArray("temperature_2m_min");
            JSONArray codes4 = daily.optJSONArray("weather_code");
            JSONArray precipSum = daily.optJSONArray("precipitation_sum");
            JSONArray precipProb = daily.optJSONArray("precipitation_probability_max");
            JSONArray sunrises = daily.optJSONArray("sunrise");
            JSONArray sunsets = daily.optJSONArray("sunset");
            if (times3 != null && times3.length() > 0) {
                sb.append("── 10-Day Forecast ──").append('\n');
                int i2 = 0;
                int length = times3.length();
                while (i2 < length) {
                    int i3 = length;
                    String date = times3.optString(i2, "");
                    double hi = maxTemps2 != null ? maxTemps2.optDouble(i2) : 0.0d;
                    double lo = minTemps2 != null ? minTemps2.optDouble(i2) : 0.0d;
                    int code2 = codes4 != null ? codes4.optInt(i2) : 0;
                    double rain = precipSum != null ? precipSum.optDouble(i2) : 0.0d;
                    int rainProb = precipProb != null ? precipProb.optInt(i2) : 0;
                    JSONArray times4 = times3;
                    if (sunrises == null || (strOptString2 = sunrises.optString(i2, "")) == null) {
                        maxTemps = maxTemps2;
                        minTemps = minTemps2;
                    } else {
                        maxTemps = maxTemps2;
                        minTemps = minTemps2;
                        sunrise = StringsKt.substringAfter$default(strOptString2, ExifInterface.GPS_DIRECTION_TRUE, (String) null, 2, (Object) null);
                        if (sunrise == null) {
                        }
                        if (sunsets != null || (strOptString = sunsets.optString(i2, "")) == null) {
                            codes = codes4;
                        } else {
                            codes = codes4;
                            sunset = StringsKt.substringAfter$default(strOptString, ExifInterface.GPS_DIRECTION_TRUE, (String) null, 2, (Object) null);
                            if (sunset == null) {
                            }
                            sb.append(str3 + date + str2 + lo + "°–" + hi + "° | " + weatherManager.weatherCodeToDescription(code2) + str4 + rain + "mm (" + rainProb + "%) | sunrise " + sunrise + " sunset " + sunset).append('\n');
                            i2++;
                            weatherManager = this;
                            str4 = str4;
                            length = i3;
                            codes4 = codes;
                            precipSum = precipSum;
                            times3 = times4;
                            maxTemps2 = maxTemps;
                            minTemps2 = minTemps;
                        }
                        sunset = "";
                        sb.append(str3 + date + str2 + lo + "°–" + hi + "° | " + weatherManager.weatherCodeToDescription(code2) + str4 + rain + "mm (" + rainProb + "%) | sunrise " + sunrise + " sunset " + sunset).append('\n');
                        i2++;
                        weatherManager = this;
                        str4 = str4;
                        length = i3;
                        codes4 = codes;
                        precipSum = precipSum;
                        times3 = times4;
                        maxTemps2 = maxTemps;
                        minTemps2 = minTemps;
                    }
                    sunrise = "";
                    if (sunsets != null) {
                        codes = codes4;
                        sunset = "";
                    } else {
                        codes = codes4;
                        sunset = "";
                    }
                    sb.append(str3 + date + str2 + lo + "°–" + hi + "° | " + weatherManager.weatherCodeToDescription(code2) + str4 + rain + "mm (" + rainProb + "%) | sunrise " + sunrise + " sunset " + sunset).append('\n');
                    i2++;
                    weatherManager = this;
                    str4 = str4;
                    length = i3;
                    codes4 = codes;
                    precipSum = precipSum;
                    times3 = times4;
                    maxTemps2 = maxTemps;
                    minTemps2 = minTemps;
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.trimEnd((CharSequence) string).toString();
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
