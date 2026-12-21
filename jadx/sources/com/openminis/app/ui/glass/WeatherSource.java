package com.openminis.app.ui.glass;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Location;
import android.location.LocationManager;
import androidx.core.content.ContextCompat;
import com.mibot.cap.phone.shell.MainScreenWatch;
import com.openminis.app.ui.navigation.Routes;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONObject;

/* JADX INFO: compiled from: WeatherSource.kt */
/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u001e\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/openminis/app/ui/glass/WeatherSource;", "", "<init>", "()V", "FILE", "", "TTL_MS", "", "current", "Lcom/openminis/app/ui/glass/WeatherKind;", "context", "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lastKnownLocation", "Lkotlin/Pair;", "", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WeatherSource {
    public static final int $stable = 0;
    private static final String FILE = "glass_ui_weather";
    public static final WeatherSource INSTANCE = new WeatherSource();
    private static final long TTL_MS = 3600000;

    private WeatherSource() {
    }

    /* JADX INFO: renamed from: com.openminis.app.ui.glass.WeatherSource$current$2, reason: invalid class name */
    /* JADX INFO: compiled from: WeatherSource.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/openminis/app/ui/glass/WeatherKind;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.openminis.app.ui.glass.WeatherSource$current$2", f = "WeatherSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super WeatherKind>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$context, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super WeatherKind> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM13175constructorimpl;
            Object objM13175constructorimpl2;
            WeatherKind weatherKindKindForWmo;
            String str = "";
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    SharedPreferences prefs = this.$context.getApplicationContext().getSharedPreferences(WeatherSource.FILE, 0);
                    long cachedAt = prefs.getLong(MainScreenWatch.KEY_AT, 0L);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        String string = prefs.getString("kind", "");
                        if (string != null) {
                            str = string;
                        }
                        objM13175constructorimpl = Result.m13175constructorimpl(WeatherKind.valueOf(str));
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                        objM13175constructorimpl = null;
                    }
                    WeatherKind cached = (WeatherKind) objM13175constructorimpl;
                    if (cached != null && System.currentTimeMillis() - cachedAt < 3600000) {
                        return cached;
                    }
                    Pair loc = WeatherSource.INSTANCE.lastKnownLocation(this.$context);
                    if (loc == null) {
                        return cached == null ? WeatherKind.UNKNOWN : cached;
                    }
                    double d = 10;
                    double lat = ((double) MathKt.roundToInt(((Number) loc.getFirst()).doubleValue() * d)) / 10.0d;
                    double lon = ((double) MathKt.roundToInt(((Number) loc.getSecond()).doubleValue() * d)) / 10.0d;
                    try {
                        Result.Companion companion3 = Result.INSTANCE;
                        URL url = new URL("https://api.open-meteo.com/v1/forecast?latitude=" + lat + "&longitude=" + lon + "&current=weather_code");
                        URLConnection uRLConnectionOpenConnection = url.openConnection();
                        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection conn = (HttpURLConnection) uRLConnectionOpenConnection;
                        conn.setConnectTimeout(8000);
                        conn.setReadTimeout(8000);
                        try {
                            if (conn.getResponseCode() != 200) {
                                conn.disconnect();
                                weatherKindKindForWmo = null;
                            } else {
                                InputStream inputStream = conn.getInputStream();
                                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                                Reader inputStreamReader = new InputStreamReader(inputStream, Charsets.UTF_8);
                                BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                                try {
                                    BufferedReader it = bufferedReader;
                                    String body = TextStreamsKt.readText(it);
                                    CloseableKt.closeFinally(bufferedReader, null);
                                    int code = new JSONObject(body).getJSONObject("current").getInt("weather_code");
                                    weatherKindKindForWmo = AmbientPalette.INSTANCE.kindForWmo(code);
                                    conn.disconnect();
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        CloseableKt.closeFinally(bufferedReader, th2);
                                        throw th3;
                                    }
                                }
                            }
                            objM13175constructorimpl2 = Result.m13175constructorimpl(weatherKindKindForWmo);
                            WeatherKind kind = (WeatherKind) (Result.m13181isFailureimpl(objM13175constructorimpl2) ? null : objM13175constructorimpl2);
                            if (kind == null) {
                                return cached == null ? WeatherKind.UNKNOWN : cached;
                            }
                            prefs.edit().putLong(MainScreenWatch.KEY_AT, System.currentTimeMillis()).putString("kind", kind.name()).apply();
                            return kind;
                        } catch (Throwable th4) {
                            conn.disconnect();
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        Result.Companion companion4 = Result.INSTANCE;
                        objM13175constructorimpl2 = Result.m13175constructorimpl(ResultKt.createFailure(th5));
                    }
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object current(Context context, Continuation<? super WeatherKind> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(context, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Pair<Double, Double> lastKnownLocation(Context context) {
        boolean granted;
        Object maxElem$iv;
        Object objM13175constructorimpl;
        Iterable $this$any$iv = CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"});
        if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
            Iterator it = $this$any$iv.iterator();
            while (true) {
                if (!it.hasNext()) {
                    granted = false;
                    break;
                }
                Object element$iv = it.next();
                String it2 = (String) element$iv;
                if (ContextCompat.checkSelfPermission(context, it2) == 0) {
                    granted = true;
                    break;
                }
            }
        } else {
            granted = false;
        }
        if (!granted) {
            return null;
        }
        Object systemService = context.getSystemService("location");
        LocationManager lm = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (lm == null) {
            return null;
        }
        try {
            Iterable $this$mapNotNull$iv = CollectionsKt.listOf((Object[]) new String[]{"passive", Routes.NETWORK, "gps"});
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String p = (String) element$iv$iv$iv;
                WeatherSource weatherSource = INSTANCE;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    try {
                        objM13175constructorimpl = Result.m13175constructorimpl(lm.getLastKnownLocation(p));
                    } catch (Throwable th) {
                        th = th;
                        Result.Companion companion2 = Result.INSTANCE;
                        objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
                    objM13175constructorimpl = null;
                }
                Location location = (Location) objM13175constructorimpl;
                if (location != null) {
                    destination$iv$iv.add(location);
                }
            }
            Iterable $this$maxByOrNull$iv = (List) destination$iv$iv;
            Iterator iterator$iv = $this$maxByOrNull$iv.iterator();
            if (iterator$iv.hasNext()) {
                maxElem$iv = iterator$iv.next();
                if (iterator$iv.hasNext()) {
                    Location it3 = (Location) maxElem$iv;
                    long maxValue$iv = it3.getTime();
                    do {
                        Object e$iv = iterator$iv.next();
                        Location it4 = (Location) e$iv;
                        long v$iv = it4.getTime();
                        if (maxValue$iv < v$iv) {
                            maxElem$iv = e$iv;
                            maxValue$iv = v$iv;
                        }
                    } while (iterator$iv.hasNext());
                }
            } else {
                maxElem$iv = null;
            }
            Location it5 = (Location) maxElem$iv;
            if (it5 != null) {
                return TuplesKt.to(Double.valueOf(it5.getLatitude()), Double.valueOf(it5.getLongitude()));
            }
            return null;
        } catch (SecurityException e) {
            return null;
        }
    }
}
