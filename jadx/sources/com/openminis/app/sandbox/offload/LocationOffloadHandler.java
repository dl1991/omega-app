package com.openminis.app.sandbox.offload;

import android.content.Context;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Looper;
import androidx.core.content.ContextCompat;
import com.google.android.gms.actions.SearchIntents;
import com.openminis.app.config.readable.ReadableCore;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.offload.OffloadPermissionManager;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import com.openminis.app.ui.navigation.Routes;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocationOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\b\u0010\u000f\u001a\u00020\u000eH\u0002J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\fH\u0002J(\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0013\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0019H\u0002J \u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/openminis/app/sandbox/offload/LocationOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "handleGeocode", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "hasPermission", "", "hasFinePermission", "enabledProviders", "", "", "lm", "Landroid/location/LocationManager;", "current", "timeoutSec", "", "requestFreshLocation", "Landroid/location/Location;", "enabled", "buildLocationJson", "loc", "geocode", "lat", "", "lon", "handleForward", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocationOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-location — current location, reverse + forward geocoding (mirrors apple-location)\n\nUsage:\n  android-location                  Same as `current` (default subcommand)\n  android-location current [--timeout SEC]\n                                    Last-known or fresh fix + address\n  android-location geocode --lat <lat> --lon <lon>\n                                    Reverse-geocode to an address\n  android-location forward --address \"<addr>\"\n                                    Forward-geocode address to lat/lon\n\nAliases:\n  geocode <lat> <lon>     Legacy positional form (kept for backwards compat)\n  --lng                   Alias for --lon (apple-location naming)\n\nRequires ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION. Default current\ntimeout 8s. Forward / reverse geocoding requires a geocoder backend\n(Google Play Services or OEM equivalent).\nErrors return JSON: {\"error\":\"...\",\"message\":\"...\",\"enabled_providers\":[...]}.\n";
    private static final String TAG = "LocationOffload";
    private final Context context;
    public static final int $stable = 8;
    private static final Executor DIRECT_EXECUTOR = new Executor() { // from class: com.openminis.app.sandbox.offload.LocationOffloadHandler$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    };
    private static final Regex CJK_REGEX = new Regex("[\\u4E00-\\u9FFF\\u3400-\\u4DBF\\uF900-\\uFAFF]");

    /* JADX INFO: compiled from: LocationOffloadHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OffloadPermissionManager.AndroidPermissionResult.values().length];
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[OffloadPermissionManager.AndroidPermissionResult.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LocationOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        NativeOffloadResult it = OffloadGate.INSTANCE.enforce("location", "android-location", args, request);
        if (it != null) {
            return it;
        }
        try {
            String sub = (String) CollectionsKt.firstOrNull((List) args.getPositional());
            if (sub == null) {
                sub = "current";
            }
            switch (sub.hashCode()) {
                case -677145915:
                    if (sub.equals("forward")) {
                        return handleForward(args);
                    }
                    break;
                case -79287106:
                    if (sub.equals("geocode")) {
                        return handleGeocode(args);
                    }
                    break;
                case 1126940025:
                    if (sub.equals("current")) {
                        Integer num = args.getInt("timeout");
                        return current(num != null ? num.intValue() : 8, args);
                    }
                    break;
            }
            return new NativeOffloadResult(2, "android-location: unknown subcommand '" + sub + "'\nandroid-location — current location, reverse + forward geocoding (mirrors apple-location)\n\nUsage:\n  android-location                  Same as `current` (default subcommand)\n  android-location current [--timeout SEC]\n                                    Last-known or fresh fix + address\n  android-location geocode --lat <lat> --lon <lon>\n                                    Reverse-geocode to an address\n  android-location forward --address \"<addr>\"\n                                    Forward-geocode address to lat/lon\n\nAliases:\n  geocode <lat> <lon>     Legacy positional form (kept for backwards compat)\n  --lng                   Alias for --lon (apple-location naming)\n\nRequires ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION. Default current\ntimeout 8s. Forward / reverse geocoding requires a geocoder backend\n(Google Play Services or OEM equivalent).\nErrors return JSON: {\"error\":\"...\",\"message\":\"...\",\"enabled_providers\":[...]}.\n");
        } catch (Throwable e) {
            AppLogger.INSTANCE.warning(TAG, "uncaught: " + e.getMessage());
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String message = e.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            return new NativeOffloadResult(1, offloadOutput.formatBody("android-location: " + message, args) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult handleGeocode(OffloadArgs args) {
        Double lat = args.getDouble("lat");
        Double doubleOrNull = null;
        if (lat == null) {
            String str = (String) CollectionsKt.getOrNull(args.getPositional(), 1);
            lat = str != null ? StringsKt.toDoubleOrNull(str) : null;
        }
        Double d = args.getDouble("lon", "lng");
        if (d == null) {
            String str2 = (String) CollectionsKt.getOrNull(args.getPositional(), 2);
            if (str2 != null) {
                doubleOrNull = StringsKt.toDoubleOrNull(str2);
            }
        } else {
            doubleOrNull = d;
        }
        Double lon = doubleOrNull;
        if (lat == null || lon == null) {
            return new NativeOffloadResult(2, "android-location geocode: --lat <lat> --lon <lon> required (positional <lat> <lon> also accepted)\n");
        }
        return geocode(lat.doubleValue(), lon.doubleValue(), args);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasPermission() {
        return ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_FINE_LOCATION") == 0 || ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    private final boolean hasFinePermission() {
        return ContextCompat.checkSelfPermission(this.context, "android.permission.ACCESS_FINE_LOCATION") == 0;
    }

    private final List<String> enabledProviders(LocationManager lm) {
        Object objM13175constructorimpl;
        try {
            Iterable allProviders = lm.getAllProviders();
            Intrinsics.checkNotNullExpressionValue(allProviders, "getAllProviders(...)");
            Iterable $this$filter$iv = allProviders;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                String it = (String) element$iv$iv;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    LocationOffloadHandler locationOffloadHandler = this;
                    objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(lm.isProviderEnabled(it)));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = false;
                }
                if (((Boolean) objM13175constructorimpl).booleanValue()) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            return (List) destination$iv$iv;
        } catch (Throwable th2) {
            return CollectionsKt.emptyList();
        }
    }

    private final NativeOffloadResult current(int timeoutSec, OffloadArgs args) {
        boolean zIsLocationEnabled;
        Object obj;
        Object objM13175constructorimpl;
        Collection destination$iv$iv;
        if (!hasPermission()) {
            AppLogger.INSTANCE.warning(TAG, "ACCESS_FINE/COARSE_LOCATION not granted — routing through permission flow");
            List permissions = CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
            OffloadPermissionManager.AndroidPermissionResult result = (OffloadPermissionManager.AndroidPermissionResult) BuildersKt__BuildersKt.runBlocking$default(null, new LocationOffloadHandler$current$result$1(permissions, this, null), 1, null);
            switch (WhenMappings.$EnumSwitchMapping$0[result.ordinal()]) {
                case 1:
                    break;
                case 2:
                    String body = new JSONObject().put("error", "permission_denied").put("message", "The user declined the location permission.").toString();
                    Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
                    return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
                case 3:
                    String body2 = new JSONObject().put("error", "timeout").put("message", "Timed out waiting for the user to grant location permission.").toString();
                    Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
                    return new NativeOffloadResult(77, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        Object systemService = this.context.getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody("{\"error\":\"service_unavailable\",\"message\":\"LocationManager not available on this device\"}", args) + StringUtils.LF);
        }
        LocationManager lm = locationManager;
        List<String> listEnabledProviders = enabledProviders(lm);
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                zIsLocationEnabled = lm.isLocationEnabled();
            } else {
                List<String> $this$any$iv = listEnabledProviders;
                if (($this$any$iv instanceof Collection) && $this$any$iv.isEmpty()) {
                    zIsLocationEnabled = false;
                } else {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object element$iv = it.next();
                            String it2 = (String) element$iv;
                            if (Intrinsics.areEqual(it2, "gps") || Intrinsics.areEqual(it2, Routes.NETWORK)) {
                                zIsLocationEnabled = true;
                            }
                        } else {
                            zIsLocationEnabled = false;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            zIsLocationEnabled = false;
        }
        boolean locationEnabled = zIsLocationEnabled;
        if (!locationEnabled || listEnabledProviders.isEmpty()) {
            String body3 = new JSONObject().put("error", "location_services_disabled").put("message", "Location services are off on this device. Ask the user to enable Location in system settings.").put("enabled_providers", new JSONArray((Collection) listEnabledProviders)).toString();
            Intrinsics.checkNotNullExpressionValue(body3, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body3, args) + StringUtils.LF);
        }
        List<String> $this$mapNotNull$iv = listEnabledProviders;
        Collection destination$iv$iv2 = new ArrayList();
        Collection destination$iv$iv3 = destination$iv$iv2;
        for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
            String it3 = (String) element$iv$iv$iv;
            try {
                Result.Companion companion = Result.INSTANCE;
                LocationOffloadHandler locationOffloadHandler = this;
                objM13175constructorimpl = Result.m13175constructorimpl(lm.getLastKnownLocation(it3));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                objM13175constructorimpl = null;
            }
            Location location = (Location) objM13175constructorimpl;
            if (location != null) {
                destination$iv$iv = destination$iv$iv3;
                destination$iv$iv.add(location);
            } else {
                destination$iv$iv = destination$iv$iv3;
            }
            destination$iv$iv3 = destination$iv$iv;
            locationEnabled = locationEnabled;
        }
        Iterable $this$maxByOrNull$iv = (List) destination$iv$iv3;
        Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
        if (iterator$iv.hasNext()) {
            Object maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                Location it4 = (Location) maxElem$iv;
                long maxValue$iv = it4.getTime();
                do {
                    Object e$iv = iterator$iv.next();
                    Location it5 = (Location) e$iv;
                    long v$iv = it5.getTime();
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
                obj = maxElem$iv;
            } else {
                obj = maxElem$iv;
            }
        } else {
            obj = null;
        }
        Location best = (Location) obj;
        if (best != null) {
            AppLogger.INSTANCE.debug(TAG, "last-known hit provider=" + best.getProvider() + " age=" + (System.currentTimeMillis() - best.getTime()) + "ms");
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(buildLocationJson(best), args) + StringUtils.LF);
        }
        AppLogger.INSTANCE.debug(TAG, "no last-known, requesting fresh fix (enabled=" + listEnabledProviders + ")");
        Location fresh = requestFreshLocation(lm, listEnabledProviders, timeoutSec);
        if (fresh != null) {
            AppLogger.INSTANCE.debug(TAG, "fresh fix provider=" + fresh.getProvider() + " accuracy=" + fresh.getAccuracy() + "m");
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(buildLocationJson(fresh), args) + StringUtils.LF);
        }
        String oemHint = (OsCompat.INSTANCE.isXiaomi() || OsCompat.INSTANCE.isHuawei() || StringsKt.equals(Build.MANUFACTURER, "OPPO", true) || StringsKt.equals(Build.MANUFACTURER, "OnePlus", true) || StringsKt.equals(Build.MANUFACTURER, "Vivo", true)) ? " On " + OsCompat.INSTANCE.oemLabel() + " devices, disable battery optimization and enable autostart for Omega so background location stays active." : "";
        String body4 = new JSONObject().put("error", "location_unavailable_stale").put("message", "No location fix available after " + timeoutSec + "s." + oemHint).put("enabled_providers", new JSONArray((Collection) listEnabledProviders)).put("has_fine_permission", hasFinePermission()).toString();
        Intrinsics.checkNotNullExpressionValue(body4, "toString(...)");
        return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body4, args) + StringUtils.LF);
    }

    private final Location requestFreshLocation(LocationManager lm, List<String> enabled, int timeoutSec) {
        char c = 0;
        int i = 1;
        Iterable $this$filter$iv = CollectionsKt.listOf((Object[]) new String[]{Routes.NETWORK, "fused", "gps"});
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            if (enabled.contains((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        List<String> ordered = (List) destination$iv$iv;
        boolean zIsEmpty = ordered.isEmpty();
        CancellationSignal cancellationSignal = null;
        if (zIsEmpty) {
            return null;
        }
        long perProvTimeoutMs = RangesKt.coerceAtLeast((((long) RangesKt.coerceAtLeast(timeoutSec, 1)) * 1000) / ((long) ordered.size()), 1500L);
        for (String provider : ordered) {
            final CountDownLatch latch = new CountDownLatch(i);
            final Location[] holder = new Location[i];
            CancellationSignal cancel = Build.VERSION.SDK_INT >= 30 ? new CancellationSignal() : cancellationSignal;
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    lm.getCurrentLocation(provider, cancel, DIRECT_EXECUTOR, new Consumer() { // from class: com.openminis.app.sandbox.offload.LocationOffloadHandler$$ExternalSyntheticLambda0
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj) {
                            LocationOffloadHandler.requestFreshLocation$lambda$8(holder, latch, (Location) obj);
                        }
                    });
                    if (latch.await(perProvTimeoutMs, TimeUnit.MILLISECONDS)) {
                        Location it = holder[c];
                        if (it != null) {
                            return it;
                        }
                    } else if (cancel != null) {
                        cancel.cancel();
                        Unit unit = Unit.INSTANCE;
                    }
                } else {
                    LocationListener locationListener = new LocationListener() { // from class: com.openminis.app.sandbox.offload.LocationOffloadHandler$requestFreshLocation$listener$1
                        @Override // android.location.LocationListener
                        public void onLocationChanged(Location location) {
                            Intrinsics.checkNotNullParameter(location, "location");
                            holder[0] = location;
                            latch.countDown();
                        }

                        @Override // android.location.LocationListener
                        public void onProviderDisabled(String p) {
                            Intrinsics.checkNotNullParameter(p, "p");
                            latch.countDown();
                        }

                        @Override // android.location.LocationListener
                        public void onProviderEnabled(String p) {
                            Intrinsics.checkNotNullParameter(p, "p");
                        }

                        @Override // android.location.LocationListener
                        public void onStatusChanged(String p, int status, Bundle extras) {
                        }
                    };
                    lm.requestSingleUpdate(provider, locationListener, Looper.getMainLooper());
                    try {
                        latch.await(perProvTimeoutMs, TimeUnit.MILLISECONDS);
                        try {
                            lm.removeUpdates(locationListener);
                        } catch (Throwable th) {
                        }
                        Location it2 = holder[c];
                        if (it2 != null) {
                            return it2;
                        }
                        i = 1;
                    } catch (Throwable th2) {
                        try {
                            lm.removeUpdates(locationListener);
                        } catch (Throwable th3) {
                        }
                        throw th2;
                    }
                }
            } catch (Throwable e) {
                AppLogger.INSTANCE.debug(TAG, "fresh fix via '" + provider + "' failed: " + e.getMessage());
                Unit unit2 = Unit.INSTANCE;
                c = 0;
                i = 1;
                cancellationSignal = null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFreshLocation$lambda$8(Location[] $holder, CountDownLatch $latch, Location loc) {
        $holder[0] = loc;
        $latch.countDown();
    }

    private final String buildLocationJson(Location loc) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("latitude", loc.getLatitude()).put("longitude", loc.getLongitude()).put("accuracy_meters", Float.valueOf(loc.getAccuracy())).put("altitude_meters", loc.getAltitude());
        String provider = loc.getProvider();
        if (provider == null) {
            provider = "unknown";
        }
        JSONObject json = jSONObjectPut.put("provider", provider).put("timestamp_ms", loc.getTime());
        try {
            try {
                Geocoder geocoder = new Geocoder(this.context, Locale.getDefault());
                List<Address> fromLocation = geocoder.getFromLocation(loc.getLatitude(), loc.getLongitude(), 1);
                Address addr = fromLocation != null ? (Address) CollectionsKt.firstOrNull((List) fromLocation) : null;
                if (addr != null) {
                    List parts = new ArrayList();
                    String it = addr.getThoroughfare();
                    if (it != null) {
                        if (StringsKt.isBlank(it)) {
                            it = null;
                        }
                        if (it != null) {
                            parts.add(it);
                        }
                    }
                    String it2 = addr.getSubLocality();
                    if (it2 != null) {
                        if (StringsKt.isBlank(it2)) {
                            it2 = null;
                        }
                        if (it2 != null) {
                            parts.add(it2);
                        }
                    }
                    String it3 = addr.getLocality();
                    if (it3 != null) {
                        if (StringsKt.isBlank(it3)) {
                            it3 = null;
                        }
                        if (it3 != null) {
                            parts.add(it3);
                        }
                    }
                    String it4 = addr.getAdminArea();
                    if (it4 != null) {
                        if (StringsKt.isBlank(it4)) {
                            it4 = null;
                        }
                        if (it4 != null) {
                            parts.add(it4);
                        }
                    }
                    String it5 = addr.getCountryName();
                    if (it5 != null) {
                        String it6 = StringsKt.isBlank(it5) ? null : it5;
                        if (it6 != null) {
                            parts.add(it6);
                        }
                    }
                    if (!parts.isEmpty()) {
                        json.put("address", CollectionsKt.joinToString$default(parts, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null));
                    }
                }
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
        }
        String string = json.toString(2);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final NativeOffloadResult geocode(double lat, double lon, OffloadArgs args) {
        Address addr;
        try {
            try {
                Geocoder geocoder = new Geocoder(this.context, Locale.getDefault());
                List<Address> fromLocation = geocoder.getFromLocation(lat, lon, 1);
                if (fromLocation != null && (addr = (Address) CollectionsKt.firstOrNull((List) fromLocation)) != null) {
                    Iterable $this$map$iv = new IntRange(0, addr.getMaxAddressLineIndex());
                    Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                    Iterator<Integer> it = $this$map$iv.iterator();
                    while (it.hasNext()) {
                        int item$iv$iv = ((IntIterator) it).nextInt();
                        destination$iv$iv.add(addr.getAddressLine(item$iv$iv));
                    }
                    List lines = (List) destination$iv$iv;
                    return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody(CollectionsKt.joinToString$default(lines, StringUtils.LF, null, null, 0, null, null, 62, null), args) + StringUtils.LF);
                }
                try {
                    try {
                        return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody("No address found for (" + lat + ReadableCore.listSeparatorKey + lon + ").", args) + StringUtils.LF);
                    } catch (Throwable th) {
                        e = th;
                        String body = "{\"error\":\"geocoder_unavailable\",\"message\":\"Reverse geocoding failed: " + e.getMessage() + ". This device may lack a geocoder backend.\"}";
                        return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
                    }
                } catch (Throwable th2) {
                    e = th2;
                    String body2 = "{\"error\":\"geocoder_unavailable\",\"message\":\"Reverse geocoding failed: " + e.getMessage() + ". This device may lack a geocoder backend.\"}";
                    return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
                }
            } catch (Throwable th3) {
                e = th3;
                String body3 = "{\"error\":\"geocoder_unavailable\",\"message\":\"Reverse geocoding failed: " + e.getMessage() + ". This device may lack a geocoder backend.\"}";
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body3, args) + StringUtils.LF);
            }
        } catch (Throwable th4) {
            e = th4;
        }
    }

    private final NativeOffloadResult handleForward(OffloadArgs args) {
        List<Address> fromLocationName;
        String address = args.get("address");
        String str = address;
        if (str == null || StringsKt.isBlank(str)) {
            return new NativeOffloadResult(2, "android-location forward: --address <addr> is required\n");
        }
        if (!Geocoder.isPresent()) {
            String body = new JSONObject().put("error", "geocoder_unavailable").put("message", "No geocoder backend is registered on this device. Common on Huawei HMS-only devices and some stripped China ROMs. Forward geocoding requires Google Play Services or an OEM-equivalent provider.").toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        }
        try {
            boolean containsCjk = CJK_REGEX.containsMatchIn(address);
            Geocoder geocoder = new Geocoder(this.context, Locale.getDefault());
            List<Address> fromLocationName2 = geocoder.getFromLocationName(address, 1);
            List<Address> list = fromLocationName2;
            if ((list == null || list.isEmpty()) && containsCjk) {
                AppLogger.INSTANCE.warning(TAG, "forward: empty result for CJK address '" + address + "' with locale " + Locale.getDefault() + " — retrying with Locale.CHINA");
                try {
                    fromLocationName = new Geocoder(this.context, Locale.CHINA).getFromLocationName(address, 1);
                } catch (Throwable e) {
                    AppLogger.INSTANCE.warning(TAG, "forward: Locale.CHINA retry threw: " + e.getMessage());
                    fromLocationName = null;
                }
                fromLocationName2 = fromLocationName;
            }
            Address addr = fromLocationName2 != null ? (Address) CollectionsKt.firstOrNull((List) fromLocationName2) : null;
            if (addr == null) {
                AppLogger.INSTANCE.warning(TAG, "forward: no_match for '" + address + "' (locale=" + Locale.getDefault() + ", cjkRetry=" + containsCjk + ")");
                String hint = containsCjk ? "The system geocoder may lack Chinese place-name coverage on this device (common without Google Play Services). Try the address in pinyin/English, pass coordinates directly (--lat/--lon via geocode), or check the spelling." : "Check the address spelling, or pass coordinates directly (--lat/--lon via geocode).";
                String body2 = new JSONObject().put("error", "no_match").put("message", "No coordinates found for address '" + address + "'. " + hint).put("address", address).toString();
                Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
                return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
            }
            AppLogger.INSTANCE.info(TAG, "forward: '" + address + "' → " + addr.getLatitude() + "," + addr.getLongitude());
            Iterable $this$map$iv = new IntRange(0, addr.getMaxAddressLineIndex());
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            Iterator<Integer> it = $this$map$iv.iterator();
            while (it.hasNext()) {
                int item$iv$iv = ((IntIterator) it).nextInt();
                destination$iv$iv.add(addr.getAddressLine(item$iv$iv));
                $this$map$iv = $this$map$iv;
            }
            List lines = (List) destination$iv$iv;
            JSONObject data = new JSONObject().put("latitude", addr.getLatitude()).put("longitude", addr.getLongitude()).put("address", CollectionsKt.joinToString$default(lines, ReadableCore.listSeparatorKey, null, null, 0, null, null, 62, null)).put(SearchIntents.EXTRA_QUERY, address);
            String it2 = addr.getLocality();
            if (it2 != null) {
                if (StringsKt.isBlank(it2)) {
                    it2 = null;
                }
                if (it2 != null) {
                    data.put("locality", it2);
                }
            }
            String it3 = addr.getAdminArea();
            if (it3 != null) {
                if (StringsKt.isBlank(it3)) {
                    it3 = null;
                }
                if (it3 != null) {
                    data.put("admin_area", it3);
                }
            }
            String it4 = addr.getCountryName();
            if (it4 != null) {
                if (StringsKt.isBlank(it4)) {
                    it4 = null;
                }
                if (it4 != null) {
                    data.put("country", it4);
                }
            }
            String it5 = addr.getPostalCode();
            if (it5 != null) {
                String it6 = StringsKt.isBlank(it5) ? null : it5;
                if (it6 != null) {
                    data.put("postal_code", it6);
                }
            }
            OffloadOutput offloadOutput = OffloadOutput.INSTANCE;
            String string = data.toString(2);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return new NativeOffloadResult(0, offloadOutput.formatBody(string, args) + StringUtils.LF);
        } catch (Throwable e2) {
            String body3 = new JSONObject().put("error", "geocoder_failed").put("message", "Forward geocoding failed: " + e2.getMessage()).put("address", address).toString();
            Intrinsics.checkNotNullExpressionValue(body3, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body3, args) + StringUtils.LF);
        }
    }
}
