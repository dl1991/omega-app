package com.mibot.core.selfcheck;

import com.mibot.core.observation.ObservationKt;
import com.openminis.app.ui.navigation.Routes;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: SelfCheck.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00000\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006 "}, d2 = {"Lcom/mibot/core/selfcheck/SelfCheck;", "", "key", "", "timeoutMs", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;J)V", "getKey", "()Ljava/lang/String;", "getTimeoutMs", "()J", "DEVICE", "PERMISSIONS", "HELPER", "VIRTUAL_DISPLAY", "APP_LAUNCH", "SCREEN_READING", "ACTIONS", "STAYS_ALIVE", "MAIN_SCREEN", "BROWSER", "SANDBOX", "APP_COPIES", "number", "", "getNumber", "()I", "needs", "", "getNeeds", "()Ljava/util/List;", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum SelfCheck {
    DEVICE("device", 5000),
    PERMISSIONS(Routes.PERMISSIONS, 5000),
    HELPER("helper", 15000),
    VIRTUAL_DISPLAY("virtual display", 10000),
    APP_LAUNCH("app launch", 20000),
    SCREEN_READING("screen reading", 10000),
    ACTIONS("actions", 20000),
    STAYS_ALIVE("stays alive", 25000),
    MAIN_SCREEN("main screen", 5000),
    BROWSER("browser", 15000),
    SANDBOX("sandbox", 20000),
    APP_COPIES("app copies", 10000);

    private final String key;
    private final long timeoutMs;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: compiled from: SelfCheck.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelfCheck.values().length];
            try {
                iArr[SelfCheck.DEVICE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[SelfCheck.PERMISSIONS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[SelfCheck.BROWSER.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[SelfCheck.SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[SelfCheck.HELPER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                iArr[SelfCheck.VIRTUAL_DISPLAY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr[SelfCheck.APP_LAUNCH.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr[SelfCheck.SCREEN_READING.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr[SelfCheck.ACTIONS.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr[SelfCheck.STAYS_ALIVE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr[SelfCheck.MAIN_SCREEN.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr[SelfCheck.APP_COPIES.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    SelfCheck(String key, long timeoutMs) {
        this.key = key;
        this.timeoutMs = timeoutMs;
    }

    public final String getKey() {
        return this.key;
    }

    public final long getTimeoutMs() {
        return this.timeoutMs;
    }

    public final int getNumber() {
        return ordinal() + 1;
    }

    public final List<SelfCheck> getNeeds() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                return CollectionsKt.emptyList();
            case 5:
                return CollectionsKt.listOf(DEVICE);
            case 6:
                return CollectionsKt.listOf(HELPER);
            case 7:
                return CollectionsKt.listOf((Object[]) new SelfCheck[]{PERMISSIONS, VIRTUAL_DISPLAY});
            case 8:
                return CollectionsKt.listOf(APP_LAUNCH);
            case 9:
                return CollectionsKt.listOf(SCREEN_READING);
            case 10:
                return CollectionsKt.listOf(SCREEN_READING);
            case 11:
                return CollectionsKt.listOf(VIRTUAL_DISPLAY);
            case 12:
                return CollectionsKt.listOf(HELPER);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static EnumEntries<SelfCheck> getEntries() {
        return $ENTRIES;
    }
}
