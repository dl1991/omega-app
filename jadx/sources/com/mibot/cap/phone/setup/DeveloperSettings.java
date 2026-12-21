package com.mibot.cap.phone.setup;

import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeveloperSettings.kt */
/* JADX INFO: loaded from: classes23.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015J\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010$\u001a\u00020\u0005H\u0002J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006&"}, d2 = {"Lcom/mibot/cap/phone/setup/DeveloperSettings;", "", "<init>", "()V", "ADB_WIFI_ENABLED", "", "WIRELESS_DEBUGGING_KEY", "USB_DEBUGGING_KEY", "EXTRA_FRAGMENT_ARG_KEY", "EXTRA_SHOW_FRAGMENT_ARGS", "developerOptionsUri", "Landroid/net/Uri;", "getDeveloperOptionsUri", "()Landroid/net/Uri;", "wirelessDebuggingUri", "getWirelessDebuggingUri", "usbDebuggingUri", "getUsbDebuggingUri", "developerOptions", "", "cr", "Landroid/content/ContentResolver;", "wirelessDebugging", "wirelessDebuggingMissing", "developerOptionsPageMissing", "pm", "Landroid/content/pm/PackageManager;", "turnOnWirelessDebugging", "usbDebugging", "aboutPhone", "", "Landroid/content/Intent;", "developerOptionsPage", "usbDebuggingPage", "wirelessDebuggingPage", "highlighted", "key", "wifiPage", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeveloperSettings {
    public static final int $stable;
    public static final String ADB_WIFI_ENABLED = "adb_wifi_enabled";
    private static final String EXTRA_FRAGMENT_ARG_KEY = ":settings:fragment_args_key";
    private static final String EXTRA_SHOW_FRAGMENT_ARGS = ":settings:show_fragment_args";
    public static final DeveloperSettings INSTANCE = new DeveloperSettings();
    private static final String USB_DEBUGGING_KEY = "enable_adb";
    private static final String WIRELESS_DEBUGGING_KEY = "toggle_adb_wireless";
    private static final Uri developerOptionsUri;
    private static final Uri usbDebuggingUri;
    private static final Uri wirelessDebuggingUri;

    private DeveloperSettings() {
    }

    static {
        Uri uriFor = Settings.Global.getUriFor("development_settings_enabled");
        Intrinsics.checkNotNullExpressionValue(uriFor, "getUriFor(...)");
        developerOptionsUri = uriFor;
        Uri uriFor2 = Settings.Global.getUriFor(ADB_WIFI_ENABLED);
        Intrinsics.checkNotNullExpressionValue(uriFor2, "getUriFor(...)");
        wirelessDebuggingUri = uriFor2;
        Uri uriFor3 = Settings.Global.getUriFor("adb_enabled");
        Intrinsics.checkNotNullExpressionValue(uriFor3, "getUriFor(...)");
        usbDebuggingUri = uriFor3;
        $stable = 8;
    }

    public final Uri getDeveloperOptionsUri() {
        return developerOptionsUri;
    }

    public final Uri getWirelessDebuggingUri() {
        return wirelessDebuggingUri;
    }

    public final Uri getUsbDebuggingUri() {
        return usbDebuggingUri;
    }

    public final boolean developerOptions(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return Settings.Global.getInt(cr, "development_settings_enabled", 0) == 1;
    }

    public final boolean wirelessDebugging(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return Settings.Global.getInt(cr, ADB_WIFI_ENABLED, 0) == 1;
    }

    public final boolean wirelessDebuggingMissing(ContentResolver cr) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(cr, "cr");
        try {
            Result.Companion companion = Result.INSTANCE;
            DeveloperSettings developerSettings = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Settings.Global.getString(cr, ADB_WIFI_ENABLED) == null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean developerOptionsPageMissing(PackageManager pm) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(pm, "pm");
        try {
            Result.Companion companion = Result.INSTANCE;
            DeveloperSettings developerSettings = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(pm.resolveActivity(new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"), 0) == null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean turnOnWirelessDebugging(ContentResolver cr) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(cr, "cr");
        try {
            Result.Companion companion = Result.INSTANCE;
            DeveloperSettings developerSettings = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Boolean.valueOf(Settings.Global.putInt(cr, ADB_WIFI_ENABLED, 1)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = false;
        }
        return ((Boolean) objM13175constructorimpl).booleanValue();
    }

    public final boolean usbDebugging(ContentResolver cr) {
        Intrinsics.checkNotNullParameter(cr, "cr");
        return Settings.Global.getInt(cr, "adb_enabled", 0) == 1;
    }

    public final List<Intent> aboutPhone() {
        return CollectionsKt.listOf((Object[]) new Intent[]{new Intent("android.settings.DEVICE_INFO_SETTINGS"), new Intent("android.settings.SETTINGS")});
    }

    public final List<Intent> developerOptionsPage() {
        return CollectionsKt.listOf((Object[]) new Intent[]{new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS"), new Intent("android.settings.SETTINGS")});
    }

    public final List<Intent> usbDebuggingPage() {
        return highlighted(USB_DEBUGGING_KEY);
    }

    public final List<Intent> wirelessDebuggingPage() {
        return highlighted(WIRELESS_DEBUGGING_KEY);
    }

    private final List<Intent> highlighted(String key) {
        Intent intentPutExtra = new Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS").putExtra(EXTRA_FRAGMENT_ARG_KEY, key);
        Bundle $this$highlighted_u24lambda_u243 = new Bundle();
        $this$highlighted_u24lambda_u243.putString(EXTRA_FRAGMENT_ARG_KEY, key);
        Unit unit = Unit.INSTANCE;
        Intent highlight = intentPutExtra.putExtra(EXTRA_SHOW_FRAGMENT_ARGS, $this$highlighted_u24lambda_u243);
        Intrinsics.checkNotNullExpressionValue(highlight, "putExtra(...)");
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(highlight), (Iterable) developerOptionsPage());
    }

    public final List<Intent> wifiPage() {
        return CollectionsKt.listOf((Object[]) new Intent[]{new Intent("android.settings.WIFI_SETTINGS"), new Intent("android.settings.SETTINGS")});
    }
}
