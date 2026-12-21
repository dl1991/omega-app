package com.openminis.app.browser;

import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: BrowserAction.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0011\u0010\r\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007R\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00108F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0015"}, d2 = {"Lcom/openminis/app/browser/UserAgentProfile;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MOBILE_CHROME", "DESKTOP_CHROME", "CUSTOM", "userAgentString", "getUserAgentString", "displayName", "getDisplayName", "viewportSize", "Lkotlin/Pair;", "", "getViewportSize", "()Lkotlin/Pair;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum UserAgentProfile {
    MOBILE_CHROME("mobile_chrome"),
    DESKTOP_CHROME("desktop_chrome"),
    CUSTOM("custom");

    private final String value;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: BrowserAction.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UserAgentProfile.values().length];
            try {
                iArr[UserAgentProfile.MOBILE_CHROME.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[UserAgentProfile.DESKTOP_CHROME.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[UserAgentProfile.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    UserAgentProfile(String value) {
        this.value = value;
    }

    public final String getValue() {
        return this.value;
    }

    public final String getUserAgentString() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Mobile Safari/537.36";
            case 2:
                return "Mozilla/5.0 (X11; Linux x86_64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/134.0.0.0 Safari/537.36";
            case 3:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final String getDisplayName() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
                return "Mobile Chrome";
            case 2:
                return "Desktop Chrome";
            case 3:
                return "Custom";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Pair<Integer, Integer> getViewportSize() {
        switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
            case 1:
            case 3:
                return TuplesKt.to(412, 915);
            case 2:
                return TuplesKt.to(1280, 800);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: compiled from: BrowserAction.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/openminis/app/browser/UserAgentProfile$Companion;", "", "<init>", "()V", "fromString", "Lcom/openminis/app/browser/UserAgentProfile;", "s", "", "parse", "raw", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final UserAgentProfile fromString(String s) {
            UserAgentProfile next;
            Intrinsics.checkNotNullParameter(s, "s");
            Iterator<UserAgentProfile> it = UserAgentProfile.getEntries().iterator();
            while (it.hasNext()) {
                next = it.next();
                UserAgentProfile it2 = next;
                if (Intrinsics.areEqual(it2.getValue(), s)) {
                    return next;
                }
            }
            next = null;
            return next;
        }

        public final UserAgentProfile parse(String raw) {
            String string;
            String s;
            if (raw == null || (string = StringsKt.trim((CharSequence) raw).toString()) == null) {
                return null;
            }
            String lowerCase = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || (s = StringsKt.replace$default(lowerCase, Soundex.SILENT_MARKER, '_', false, 4, (Object) null)) == null) {
                return null;
            }
            if (Intrinsics.areEqual(s, "desktop")) {
                return UserAgentProfile.DESKTOP_CHROME;
            }
            return Intrinsics.areEqual(s, "mobile") ? UserAgentProfile.MOBILE_CHROME : fromString(s);
        }
    }

    public static EnumEntries<UserAgentProfile> getEntries() {
        return $ENTRIES;
    }
}
