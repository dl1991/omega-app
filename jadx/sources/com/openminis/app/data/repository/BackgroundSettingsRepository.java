package com.openminis.app.data.repository;

import android.content.Context;
import android.content.SharedPreferences;
import com.mibot.core.cap.phone.PhoneGroupKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: BackgroundSettingsRepository.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u001bJ\u001e\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001b\u0018\u00010#2\b\b\u0002\u0010$\u001a\u00020\nJ \u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b2\b\b\u0002\u0010$\u001a\u00020\nJ\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020)0#2\u0006\u0010$\u001a\u00020\nH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000eR\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/openminis/app/data/repository/BackgroundSettingsRepository;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "prefs", "Landroid/content/SharedPreferences;", "_taskNotificationsEnabled", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", BackgroundSettingsRepository.KEY_TASK_NOTIFICATIONS, "Lkotlinx/coroutines/flow/StateFlow;", "getTaskNotificationsEnabled", "()Lkotlinx/coroutines/flow/StateFlow;", "setTaskNotificationsEnabled", "", "value", "_backgroundOverlayEnabled", BackgroundSettingsRepository.KEY_BG_OVERLAY_ENABLED, "getBackgroundOverlayEnabled", "setBackgroundOverlayEnabled", "_dynamicIslandEnabled", BackgroundSettingsRepository.KEY_DYNAMIC_ISLAND_ENABLED, "getDynamicIslandEnabled", "setDynamicIslandEnabled", "_scheduledCountdownLead", "", BackgroundSettingsRepository.KEY_SCHEDULED_COUNTDOWN_LEAD, "getScheduledCountdownLead", "setScheduledCountdownLead", "index", "prefsListener", "Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;", "getOverlayPosition", "Lkotlin/Pair;", "landscape", "setOverlayPosition", "x", "y", "overlayKeys", "", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackgroundSettingsRepository {
    public static final int DEFAULT_SCHEDULED_COUNTDOWN_LEAD = 1;
    public static final boolean DEFAULT_TASK_NOTIFICATIONS = true;
    private static final String KEY_BG_OVERLAY_ENABLED = "backgroundOverlayEnabled";
    private static final String KEY_BG_OVERLAY_LAND_X = "backgroundOverlayLandscapeX";
    private static final String KEY_BG_OVERLAY_LAND_Y = "backgroundOverlayLandscapeY";
    private static final String KEY_BG_OVERLAY_X = "backgroundOverlayX";
    private static final String KEY_BG_OVERLAY_Y = "backgroundOverlayY";
    public static final String KEY_DYNAMIC_ISLAND_ENABLED = "dynamicIslandEnabled";
    public static final String KEY_SCHEDULED_COUNTDOWN_LEAD = "scheduledCountdownLead";
    public static final String KEY_TASK_NOTIFICATIONS = "taskNotificationsEnabled";
    public static final String PREFS_NAME = "background_settings";
    private final MutableStateFlow<Boolean> _backgroundOverlayEnabled;
    private final MutableStateFlow<Boolean> _dynamicIslandEnabled;
    private final MutableStateFlow<Integer> _scheduledCountdownLead;
    private final MutableStateFlow<Boolean> _taskNotificationsEnabled;
    private final StateFlow<Boolean> backgroundOverlayEnabled;
    private final StateFlow<Boolean> dynamicIslandEnabled;
    private final SharedPreferences prefs;
    private final SharedPreferences.OnSharedPreferenceChangeListener prefsListener;
    private final StateFlow<Integer> scheduledCountdownLead;
    private final StateFlow<Boolean> taskNotificationsEnabled;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final List<String> SCHEDULED_COUNTDOWN_CASES = CollectionsKt.listOf((Object[]) new String[]{"off", "1m", "5m", "15m", "always"});

    public BackgroundSettingsRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.prefs = sharedPreferences;
        this._taskNotificationsEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_TASK_NOTIFICATIONS, true)));
        this.taskNotificationsEnabled = FlowKt.asStateFlow(this._taskNotificationsEnabled);
        this._backgroundOverlayEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_BG_OVERLAY_ENABLED, false)));
        this.backgroundOverlayEnabled = FlowKt.asStateFlow(this._backgroundOverlayEnabled);
        this._dynamicIslandEnabled = StateFlowKt.MutableStateFlow(Boolean.valueOf(this.prefs.getBoolean(KEY_DYNAMIC_ISLAND_ENABLED, false)));
        this.dynamicIslandEnabled = FlowKt.asStateFlow(this._dynamicIslandEnabled);
        this._scheduledCountdownLead = StateFlowKt.MutableStateFlow(Integer.valueOf(INSTANCE.readScheduledCountdownLead$app_githubDebug(this.prefs)));
        this.scheduledCountdownLead = FlowKt.asStateFlow(this._scheduledCountdownLead);
        this.prefsListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.openminis.app.data.repository.BackgroundSettingsRepository$$ExternalSyntheticLambda0
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences2, String str) {
                BackgroundSettingsRepository.prefsListener$lambda$1(this.f$0, sharedPreferences2, str);
            }
        };
        this.prefs.registerOnSharedPreferenceChangeListener(this.prefsListener);
    }

    public final StateFlow<Boolean> getTaskNotificationsEnabled() {
        return this.taskNotificationsEnabled;
    }

    public final void setTaskNotificationsEnabled(boolean value) {
        this.prefs.edit().putBoolean(KEY_TASK_NOTIFICATIONS, value).apply();
        this._taskNotificationsEnabled.setValue(Boolean.valueOf(value));
    }

    public final StateFlow<Boolean> getBackgroundOverlayEnabled() {
        return this.backgroundOverlayEnabled;
    }

    public final void setBackgroundOverlayEnabled(boolean value) {
        this.prefs.edit().putBoolean(KEY_BG_OVERLAY_ENABLED, value).apply();
        this._backgroundOverlayEnabled.setValue(Boolean.valueOf(value));
    }

    public final StateFlow<Boolean> getDynamicIslandEnabled() {
        return this.dynamicIslandEnabled;
    }

    public final void setDynamicIslandEnabled(boolean value) {
        this.prefs.edit().putBoolean(KEY_DYNAMIC_ISLAND_ENABLED, value).apply();
        this._dynamicIslandEnabled.setValue(Boolean.valueOf(value));
    }

    public final StateFlow<Integer> getScheduledCountdownLead() {
        return this.scheduledCountdownLead;
    }

    public final void setScheduledCountdownLead(int index) {
        Integer numValueOf = Integer.valueOf(index);
        int it = numValueOf.intValue();
        boolean z = false;
        if (it >= 0 && it < SCHEDULED_COUNTDOWN_CASES.size()) {
            z = true;
        }
        if (!z) {
            numValueOf = null;
        }
        int safe = numValueOf != null ? numValueOf.intValue() : 1;
        this.prefs.edit().putInt(KEY_SCHEDULED_COUNTDOWN_LEAD, safe).apply();
        this._scheduledCountdownLead.setValue(Integer.valueOf(safe));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void prefsListener$lambda$1(BackgroundSettingsRepository this$0, SharedPreferences p, String key) {
        if (key != null) {
            switch (key.hashCode()) {
                case 447798687:
                    if (key.equals(KEY_BG_OVERLAY_ENABLED)) {
                        this$0._backgroundOverlayEnabled.setValue(Boolean.valueOf(p.getBoolean(key, false)));
                        break;
                    }
                    break;
                case 466224493:
                    if (key.equals(KEY_DYNAMIC_ISLAND_ENABLED)) {
                        this$0._dynamicIslandEnabled.setValue(Boolean.valueOf(p.getBoolean(key, false)));
                        break;
                    }
                    break;
                case 939142750:
                    if (key.equals(KEY_TASK_NOTIFICATIONS)) {
                        this$0._taskNotificationsEnabled.setValue(Boolean.valueOf(p.getBoolean(key, true)));
                        break;
                    }
                    break;
                case 1409390976:
                    if (key.equals(KEY_SCHEDULED_COUNTDOWN_LEAD)) {
                        MutableStateFlow<Integer> mutableStateFlow = this$0._scheduledCountdownLead;
                        Companion companion = INSTANCE;
                        Intrinsics.checkNotNull(p);
                        mutableStateFlow.setValue(Integer.valueOf(companion.readScheduledCountdownLead$app_githubDebug(p)));
                        break;
                    }
                    break;
            }
        }
    }

    public static /* synthetic */ Pair getOverlayPosition$default(BackgroundSettingsRepository backgroundSettingsRepository, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return backgroundSettingsRepository.getOverlayPosition(z);
    }

    public final Pair<Integer, Integer> getOverlayPosition(boolean landscape) {
        Pair<String, String> pairOverlayKeys = overlayKeys(landscape);
        String kx = pairOverlayKeys.component1();
        String ky = pairOverlayKeys.component2();
        if (!this.prefs.contains(kx) || !this.prefs.contains(ky)) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(this.prefs.getInt(kx, 0)), Integer.valueOf(this.prefs.getInt(ky, 0)));
    }

    public static /* synthetic */ void setOverlayPosition$default(BackgroundSettingsRepository backgroundSettingsRepository, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z = false;
        }
        backgroundSettingsRepository.setOverlayPosition(i, i2, z);
    }

    public final void setOverlayPosition(int x, int y, boolean landscape) {
        Pair<String, String> pairOverlayKeys = overlayKeys(landscape);
        String kx = pairOverlayKeys.component1();
        String ky = pairOverlayKeys.component2();
        this.prefs.edit().putInt(kx, x).putInt(ky, y).apply();
    }

    private final Pair<String, String> overlayKeys(boolean landscape) {
        String str;
        String str2;
        if (landscape) {
            str = KEY_BG_OVERLAY_LAND_X;
            str2 = KEY_BG_OVERLAY_LAND_Y;
        } else {
            str = KEY_BG_OVERLAY_X;
            str2 = KEY_BG_OVERLAY_Y;
        }
        return TuplesKt.to(str, str2);
    }

    /* JADX INFO: compiled from: BackgroundSettingsRepository.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0000¢\u0006\u0002\b\u0019J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/data/repository/BackgroundSettingsRepository$Companion;", "", "<init>", "()V", "PREFS_NAME", "", "KEY_TASK_NOTIFICATIONS", "DEFAULT_TASK_NOTIFICATIONS", "", "KEY_BG_OVERLAY_ENABLED", "KEY_BG_OVERLAY_X", "KEY_BG_OVERLAY_Y", "KEY_BG_OVERLAY_LAND_X", "KEY_BG_OVERLAY_LAND_Y", "KEY_DYNAMIC_ISLAND_ENABLED", "KEY_SCHEDULED_COUNTDOWN_LEAD", "SCHEDULED_COUNTDOWN_CASES", "", "getSCHEDULED_COUNTDOWN_CASES$app_githubDebug", "()Ljava/util/List;", "DEFAULT_SCHEDULED_COUNTDOWN_LEAD", "", "readScheduledCountdownLead", PhoneGroupKt.PHONE_SNAPSHOT_PREFIX, "Landroid/content/SharedPreferences;", "readScheduledCountdownLead$app_githubDebug", "scheduledCountdownLeadMs", "", "index", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<String> getSCHEDULED_COUNTDOWN_CASES$app_githubDebug() {
            return BackgroundSettingsRepository.SCHEDULED_COUNTDOWN_CASES;
        }

        public final int readScheduledCountdownLead$app_githubDebug(SharedPreferences p) {
            Intrinsics.checkNotNullParameter(p, "p");
            Integer numValueOf = Integer.valueOf(p.getInt(BackgroundSettingsRepository.KEY_SCHEDULED_COUNTDOWN_LEAD, 1));
            int it = numValueOf.intValue();
            boolean z = false;
            if (it >= 0 && it < BackgroundSettingsRepository.INSTANCE.getSCHEDULED_COUNTDOWN_CASES$app_githubDebug().size()) {
                z = true;
            }
            if (!z) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
            return 1;
        }

        public final long scheduledCountdownLeadMs(int index) {
            switch (index) {
                case 0:
                    return 0L;
                case 1:
                    return 60000L;
                case 2:
                    return 300000L;
                case 3:
                    return 900000L;
                default:
                    return Long.MAX_VALUE;
            }
        }
    }
}
