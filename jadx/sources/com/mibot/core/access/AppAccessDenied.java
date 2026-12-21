package com.mibot.core.access;

import com.mibot.core.observation.ObservationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppAccess.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u000b2\u00060\u0001j\u0002`\u0002:\u0001\u000bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\f"}, d2 = {"Lcom/mibot/core/access/AppAccessDenied;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "code", "", "packageName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getPackageName", "Companion", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppAccessDenied extends RuntimeException {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String code;
    private final String packageName;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Illegal instructions before constructor call */
    public AppAccessDenied(String code, String packageName) {
        String str;
        Intrinsics.checkNotNullParameter(code, "code");
        switch (code) {
            case "app_blocked":
                str = "Application " + packageName + " is disabled by the user in Application access. Do not retry it, read it again, or try to bypass this with shell or another app. Reconsider the plan: if another app, screen, share target or web route can still achieve the user's goal, continue there. If this app is required, stop and tell the user plainly that this app is disabled in Settings > Application access and can be allowed there; do not repeat this error or show its code.";
                break;
            case "app_access_unavailable":
                str = "Application access settings are unavailable, so permission cannot be checked. Do not use phone tools. Tell the user to repair or reset Application access in Settings.";
                break;
            case "app_access_protected":
                str = "This is an authorization or screen-sharing interface that only the user may operate. Stop and ask the user to handle this step. Do not tap or type here.";
                break;
            default:
                str = "Cannot verify which application is in front. This operation was not performed and no permission was changed. Observe the screen again to identify the app; if it stays uncertain, stop and ask the user.";
                break;
        }
        super(str);
        this.code = code;
        this.packageName = packageName;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: compiled from: AppAccess.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/mibot/core/access/AppAccessDenied$Companion;", "", "<init>", "()V", "isAppAccessCode", "", "code", "", ObservationKt.CORE_SOURCE}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isAppAccessCode(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return Intrinsics.areEqual(code, "app_blocked") || StringsKt.startsWith$default(code, "app_access_", false, 2, (Object) null);
        }
    }
}
