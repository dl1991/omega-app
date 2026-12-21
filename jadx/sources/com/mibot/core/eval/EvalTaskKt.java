package com.mibot.core.eval;

import androidx.core.app.NotificationCompat;
import com.mibot.core.cap.web.WebToolKt;
import com.mibot.core.knowledge.KnowledgeIndex;
import com.mibot.core.observation.ObservationKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: EvalTask.kt */
/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"#\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"MAIN", "", "APP_CAPABILITIES", "", "", "Lcom/mibot/core/eval/AppIntent;", "getAPP_CAPABILITIES", "()Ljava/util/Map;", "CHANNEL_PREFIX", "getCHANNEL_PREFIX", "PROBE_ALLOWLIST", "getPROBE_ALLOWLIST", ObservationKt.CORE_SOURCE}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EvalTaskKt {
    private static final String MAIN = "android.intent.action.MAIN";
    private static final Map<String, List<AppIntent>> APP_CAPABILITIES = MapsKt.mapOf(TuplesKt.to(NotificationCompat.CATEGORY_ALARM, CollectionsKt.listOf((Object[]) new AppIntent[]{new AppIntent("android.intent.action.SET_ALARM", null, 2, null), new AppIntent("android.intent.action.SHOW_ALARMS", null, 2, null)})), TuplesKt.to("calendar", CollectionsKt.listOf(new AppIntent(MAIN, "android.intent.category.APP_CALENDAR"))), TuplesKt.to("calculator", CollectionsKt.listOf(new AppIntent(MAIN, "android.intent.category.APP_CALCULATOR"))), TuplesKt.to("contacts", CollectionsKt.listOf(new AppIntent(MAIN, "android.intent.category.APP_CONTACTS"))), TuplesKt.to("files", CollectionsKt.listOf((Object[]) new AppIntent[]{new AppIntent(MAIN, "android.intent.category.APP_FILES"), new AppIntent("android.intent.action.OPEN_DOCUMENT_TREE", null, 2, null)})), TuplesKt.to("weather", CollectionsKt.listOf(new AppIntent(MAIN, "android.intent.category.APP_WEATHER"))), TuplesKt.to("notes", CollectionsKt.emptyList()));
    private static final Map<String, String> CHANNEL_PREFIX = MapsKt.mapOf(TuplesKt.to(WebToolKt.WEB, "用网页"), TuplesKt.to(KnowledgeIndex.APP, "用 App"));
    private static final Map<String, String> PROBE_ALLOWLIST = MapsKt.mapOf(TuplesKt.to("android_release", "getprop ro.build.version.release"), TuplesKt.to("android_sdk", "getprop ro.build.version.sdk"), TuplesKt.to("device_model", "getprop ro.product.model"), TuplesKt.to("device_manufacturer", "getprop ro.product.manufacturer"), TuplesKt.to("timezone", "getprop persist.sys.timezone"), TuplesKt.to("date_today", "date +%Y-%m-%d"), TuplesKt.to("time_12_24", "settings get system time_12_24"), TuplesKt.to("font_scale", "settings get system font_scale"), TuplesKt.to("airplane_mode_on", "settings get global airplane_mode_on"), TuplesKt.to("wifi_on", "settings get global wifi_on"), TuplesKt.to("bluetooth_on", "settings get global bluetooth_on"), TuplesKt.to("auto_time", "settings get global auto_time"), TuplesKt.to("default_browser", "cmd package resolve-activity --brief -a android.intent.action.VIEW -d https://example.com"), TuplesKt.to("default_home", "cmd package resolve-activity --brief -a android.intent.action.MAIN -c android.intent.category.HOME"), TuplesKt.to("storage_root", "ls -1 /sdcard/"));

    public static final Map<String, List<AppIntent>> getAPP_CAPABILITIES() {
        return APP_CAPABILITIES;
    }

    public static final Map<String, String> getCHANNEL_PREFIX() {
        return CHANNEL_PREFIX;
    }

    public static final Map<String, String> getPROBE_ALLOWLIST() {
        return PROBE_ALLOWLIST;
    }
}
