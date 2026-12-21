package com.mibot.core.selfcheck;

import com.mibot.core.observation.ObservationKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b3\b\u0086\b\u0018\u0000 A2\u00020\u0001:\u0001AB}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\u0010\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010#J\t\u0010:\u001a\u00020\u000fHÆ\u0003J\u009a\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u000fHÆ\u0001¢\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020\u000f2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0007HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010$\u001a\u0004\b'\u0010#R\u0011\u0010\u0013\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b+\u0010\u0017R\u0011\u0010,\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b-\u0010)¨\u0006B"}, d2 = {"Lcom/mibot/core/selfcheck/DeviceFacts;", "", "manufacturer", "", "model", "androidRelease", "sdk", "", "abis", "", "ramBytes", "", "screenWidth", "screenHeight", "wirelessDebugging", "", "appVersion", "appBuild", "developerOptionsPage", "phoneControlUnavailable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;JIILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "getManufacturer", "()Ljava/lang/String;", "getModel", "getAndroidRelease", "getSdk", "()I", "getAbis", "()Ljava/util/List;", "getRamBytes", "()J", "getScreenWidth", "getScreenHeight", "getWirelessDebugging", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAppVersion", "getAppBuild", "getDeveloperOptionsPage", "getPhoneControlUnavailable", "()Z", "modelName", "getModelName", "arm64", "getArm64", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;JIILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Lcom/mibot/core/selfcheck/DeviceFacts;", "equals", "other", "hashCode", "toString", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceFacts {
    public static final String ARM64 = "arm64-v8a";
    public static final int MIN_PHONE_SDK = 31;
    public static final int OWN_FOCUS_SDK = 34;
    private final List<String> abis;
    private final String androidRelease;
    private final String appBuild;
    private final String appVersion;
    private final Boolean developerOptionsPage;
    private final String manufacturer;
    private final String model;
    private final boolean phoneControlUnavailable;
    private final long ramBytes;
    private final int screenHeight;
    private final int screenWidth;
    private final int sdk;
    private final Boolean wirelessDebugging;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getManufacturer() {
        return this.manufacturer;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getAppBuild() {
        return this.appBuild;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Boolean getDeveloperOptionsPage() {
        return this.developerOptionsPage;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getPhoneControlUnavailable() {
        return this.phoneControlUnavailable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAndroidRelease() {
        return this.androidRelease;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSdk() {
        return this.sdk;
    }

    public final List<String> component5() {
        return this.abis;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getRamBytes() {
        return this.ramBytes;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getScreenWidth() {
        return this.screenWidth;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getScreenHeight() {
        return this.screenHeight;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    public final DeviceFacts copy(String manufacturer, String model, String androidRelease, int sdk, List<String> abis, long ramBytes, int screenWidth, int screenHeight, Boolean wirelessDebugging, String appVersion, String appBuild, Boolean developerOptionsPage, boolean phoneControlUnavailable) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
        Intrinsics.checkNotNullParameter(abis, "abis");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuild, "appBuild");
        return new DeviceFacts(manufacturer, model, androidRelease, sdk, abis, ramBytes, screenWidth, screenHeight, wirelessDebugging, appVersion, appBuild, developerOptionsPage, phoneControlUnavailable);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceFacts)) {
            return false;
        }
        DeviceFacts deviceFacts = (DeviceFacts) other;
        return Intrinsics.areEqual(this.manufacturer, deviceFacts.manufacturer) && Intrinsics.areEqual(this.model, deviceFacts.model) && Intrinsics.areEqual(this.androidRelease, deviceFacts.androidRelease) && this.sdk == deviceFacts.sdk && Intrinsics.areEqual(this.abis, deviceFacts.abis) && this.ramBytes == deviceFacts.ramBytes && this.screenWidth == deviceFacts.screenWidth && this.screenHeight == deviceFacts.screenHeight && Intrinsics.areEqual(this.wirelessDebugging, deviceFacts.wirelessDebugging) && Intrinsics.areEqual(this.appVersion, deviceFacts.appVersion) && Intrinsics.areEqual(this.appBuild, deviceFacts.appBuild) && Intrinsics.areEqual(this.developerOptionsPage, deviceFacts.developerOptionsPage) && this.phoneControlUnavailable == deviceFacts.phoneControlUnavailable;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.manufacturer.hashCode() * 31) + this.model.hashCode()) * 31) + this.androidRelease.hashCode()) * 31) + Integer.hashCode(this.sdk)) * 31) + this.abis.hashCode()) * 31) + Long.hashCode(this.ramBytes)) * 31) + Integer.hashCode(this.screenWidth)) * 31) + Integer.hashCode(this.screenHeight)) * 31) + (this.wirelessDebugging == null ? 0 : this.wirelessDebugging.hashCode())) * 31) + this.appVersion.hashCode()) * 31) + this.appBuild.hashCode()) * 31) + (this.developerOptionsPage != null ? this.developerOptionsPage.hashCode() : 0)) * 31) + Boolean.hashCode(this.phoneControlUnavailable);
    }

    public String toString() {
        return "DeviceFacts(manufacturer=" + this.manufacturer + ", model=" + this.model + ", androidRelease=" + this.androidRelease + ", sdk=" + this.sdk + ", abis=" + this.abis + ", ramBytes=" + this.ramBytes + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", wirelessDebugging=" + this.wirelessDebugging + ", appVersion=" + this.appVersion + ", appBuild=" + this.appBuild + ", developerOptionsPage=" + this.developerOptionsPage + ", phoneControlUnavailable=" + this.phoneControlUnavailable + ")";
    }

    public DeviceFacts(String manufacturer, String model, String androidRelease, int sdk, List<String> abis, long ramBytes, int screenWidth, int screenHeight, Boolean wirelessDebugging, String appVersion, String appBuild, Boolean developerOptionsPage, boolean phoneControlUnavailable) {
        Intrinsics.checkNotNullParameter(manufacturer, "manufacturer");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(androidRelease, "androidRelease");
        Intrinsics.checkNotNullParameter(abis, "abis");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuild, "appBuild");
        this.manufacturer = manufacturer;
        this.model = model;
        this.androidRelease = androidRelease;
        this.sdk = sdk;
        this.abis = abis;
        this.ramBytes = ramBytes;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.wirelessDebugging = wirelessDebugging;
        this.appVersion = appVersion;
        this.appBuild = appBuild;
        this.developerOptionsPage = developerOptionsPage;
        this.phoneControlUnavailable = phoneControlUnavailable;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DeviceFacts(String str, String str2, String str3, int i, List list, long j, int i2, int i3, Boolean bool, String str4, String str5, Boolean bool2, boolean z, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool3;
        boolean z2;
        if ((i4 & 2048) == 0) {
            bool3 = bool2;
        } else {
            bool3 = null;
        }
        if ((i4 & 4096) == 0) {
            z2 = z;
        } else {
            z2 = false;
        }
        this(str, str2, str3, i, list, j, i2, i3, bool, str4, str5, bool3, z2);
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getAndroidRelease() {
        return this.androidRelease;
    }

    public final int getSdk() {
        return this.sdk;
    }

    public final List<String> getAbis() {
        return this.abis;
    }

    public final long getRamBytes() {
        return this.ramBytes;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public final Boolean getWirelessDebugging() {
        return this.wirelessDebugging;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getAppBuild() {
        return this.appBuild;
    }

    public final Boolean getDeveloperOptionsPage() {
        return this.developerOptionsPage;
    }

    public final boolean getPhoneControlUnavailable() {
        return this.phoneControlUnavailable;
    }

    public final String getModelName() {
        String str;
        if (StringsKt.startsWith(this.model, this.manufacturer, true)) {
            str = this.model;
        } else {
            str = this.manufacturer + StringUtils.SPACE + this.model;
        }
        return StringsKt.trim((CharSequence) str).toString();
    }

    public final boolean getArm64() {
        return this.abis.contains(ARM64);
    }
}
