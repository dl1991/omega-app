package com.openminis.app.ui.browser;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import androidx.webkit.ProxyConfig;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.common.net.HttpHeaders;
import com.openminis.app.R;
import com.openminis.app.logging.AppLogger;
import com.openminis.app.ui.navigation.Routes;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: BrowserExternalSchemeHandler.kt */
/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\"\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\"\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0005H\u0002J\u0018\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/openminis/app/ui/browser/BrowserExternalSchemeHandler;", "", "<init>", "()V", "TAG", "", "INTERNAL_SCHEMES", "", "INTENT_SCHEME", "ANDROID_APP_SCHEME", "EXTERNAL_VIEW_SCHEMES", "route", "Lcom/openminis/app/ui/browser/BrowserExternalSchemeHandler$Route;", "scheme", HttpHeaders.ReferrerPolicyValues.ORIGIN, "Lcom/openminis/app/ui/browser/BrowserExternalSchemeHandler$Origin;", "route$app_githubDebug", "shouldHandleExternally", "", ImagesContract.URL, "handle", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "handleIntentScheme", "handleViewIntent", HttpHeaders.ORIGIN, "Route", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BrowserExternalSchemeHandler {
    private static final String TAG = "BrowserExternalScheme";
    public static final BrowserExternalSchemeHandler INSTANCE = new BrowserExternalSchemeHandler();
    private static final Set<String> INTERNAL_SCHEMES = SetsKt.setOf((Object[]) new String[]{ProxyConfig.MATCH_HTTP, ProxyConfig.MATCH_HTTPS, Routes.ABOUT, "file"});
    private static final String INTENT_SCHEME = "intent";
    private static final String ANDROID_APP_SCHEME = "android-app";
    private static final Set<String> EXTERNAL_VIEW_SCHEMES = SetsKt.setOf((Object[]) new String[]{"tel", "mailto", "sms", "smsto", "mms", "mmsto", "geo", "market", "whatsapp", "tg", "weixin"});
    public static final int $stable = 8;

    /* JADX INFO: compiled from: BrowserExternalSchemeHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Route.values().length];
            try {
                iArr[Route.PARSE_URI.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[Route.VIEW_INTENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[Route.LOAD_IN_WEBVIEW.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[Route.BLOCK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BrowserExternalSchemeHandler() {
    }

    /* JADX INFO: compiled from: BrowserExternalSchemeHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/openminis/app/ui/browser/BrowserExternalSchemeHandler$Origin;", "", "<init>", "(Ljava/lang/String;I)V", "USER_INITIATED", "AGENT_BACKGROUND", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Origin {
        USER_INITIATED,
        AGENT_BACKGROUND;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Origin> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: BrowserExternalSchemeHandler.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/openminis/app/ui/browser/BrowserExternalSchemeHandler$Route;", "", "<init>", "(Ljava/lang/String;I)V", "LOAD_IN_WEBVIEW", "PARSE_URI", "VIEW_INTENT", "BLOCK", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Route {
        LOAD_IN_WEBVIEW,
        PARSE_URI,
        VIEW_INTENT,
        BLOCK;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

        public static EnumEntries<Route> getEntries() {
            return $ENTRIES;
        }
    }

    public final Route route$app_githubDebug(String scheme, Origin origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (scheme != null) {
            String s = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(s, "toLowerCase(...)");
            if (s != null) {
                if (INTERNAL_SCHEMES.contains(s)) {
                    return Route.LOAD_IN_WEBVIEW;
                }
                if (Intrinsics.areEqual(s, INTENT_SCHEME) || Intrinsics.areEqual(s, ANDROID_APP_SCHEME)) {
                    return Route.PARSE_URI;
                }
                if (!EXTERNAL_VIEW_SCHEMES.contains(s) && origin != Origin.USER_INITIATED) {
                    return Route.BLOCK;
                }
                return Route.VIEW_INTENT;
            }
        }
        return Route.LOAD_IN_WEBVIEW;
    }

    public final boolean shouldHandleExternally(String url) {
        Object objM13175constructorimpl;
        String scheme;
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserExternalSchemeHandler browserExternalSchemeHandler = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Uri.parse(url));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Uri uri = (Uri) objM13175constructorimpl;
        if (uri != null && (scheme = uri.getScheme()) != null) {
            String scheme2 = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(scheme2, "toLowerCase(...)");
            if (scheme2 != null) {
                return true ^ INTERNAL_SCHEMES.contains(scheme2);
            }
        }
        return false;
    }

    public static /* synthetic */ boolean handle$default(BrowserExternalSchemeHandler browserExternalSchemeHandler, Context context, String str, Origin origin, int i, Object obj) {
        if ((i & 4) != 0) {
            origin = Origin.USER_INITIATED;
        }
        return browserExternalSchemeHandler.handle(context, str, origin);
    }

    public final boolean handle(Context context, String url, Origin origin) {
        Object objM13175constructorimpl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(origin, "origin");
        String str = url;
        if (str == null || StringsKt.isBlank(str)) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserExternalSchemeHandler browserExternalSchemeHandler = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Uri.parse(url));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        Uri uri = (Uri) objM13175constructorimpl;
        if (uri == null) {
            return false;
        }
        return handle(context, uri, origin);
    }

    public static /* synthetic */ boolean handle$default(BrowserExternalSchemeHandler browserExternalSchemeHandler, Context context, Uri uri, Origin origin, int i, Object obj) {
        if ((i & 4) != 0) {
            origin = Origin.USER_INITIATED;
        }
        return browserExternalSchemeHandler.handle(context, uri, origin);
    }

    public final boolean handle(Context context, Uri uri, Origin origin) {
        String scheme;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (uri != null && (scheme = uri.getScheme()) != null) {
            String scheme2 = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(scheme2, "toLowerCase(...)");
            if (scheme2 == null || INTERNAL_SCHEMES.contains(scheme2)) {
                return false;
            }
            switch (WhenMappings.$EnumSwitchMapping$0[route$app_githubDebug(scheme2, origin).ordinal()]) {
                case 1:
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return handleIntentScheme(context, string);
                case 2:
                    return handleViewIntent(context, uri);
                case 3:
                    return false;
                case 4:
                    AppLogger.INSTANCE.info(TAG, "blocked unknown scheme: " + scheme2 + " (uri=" + uri + ", origin=" + origin + ")");
                    Toast.makeText(context, context.getString(R.string.external_link_blocked, scheme2), 0).show();
                    return true;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final boolean handleIntentScheme(Context context, String url) {
        Object objM13175constructorimpl;
        String str;
        boolean z;
        boolean z2;
        try {
            Result.Companion companion = Result.INSTANCE;
            BrowserExternalSchemeHandler browserExternalSchemeHandler = this;
            objM13175constructorimpl = Result.m13175constructorimpl(Intent.parseUri(url, 1));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        Throwable it = Result.m13178exceptionOrNullimpl(objM13175constructorimpl);
        if (it != null) {
            AppLogger.INSTANCE.warning(TAG, "parseUri failed for " + url + ": " + it.getMessage());
            return true;
        }
        Intent intent = (Intent) objM13175constructorimpl;
        intent.setSelector(null);
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.addFlags(268435456);
        String fallback = intent.getStringExtra("browser_fallback_url");
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            AppLogger appLogger = AppLogger.INSTANCE;
            if (fallback != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            appLogger.info(TAG, "No app handles " + url + "; fallback=" + z2);
            str = fallback;
            if (str != null || StringsKt.isBlank(str)) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                try {
                    Intent $this$handleIntentScheme_u24lambda_u244 = new Intent("android.intent.action.VIEW", Uri.parse(fallback));
                    $this$handleIntentScheme_u24lambda_u244.addFlags(268435456);
                    context.startActivity($this$handleIntentScheme_u24lambda_u244);
                    return true;
                } catch (Exception e2) {
                    AppLogger.INSTANCE.warning(TAG, "fallback " + fallback + " failed: " + e2.getMessage());
                    Toast.makeText(context, context.getString(R.string.external_link_no_app), 0).show();
                    return true;
                }
            }
            Toast.makeText(context, context.getString(R.string.external_link_no_app), 0).show();
            return true;
        } catch (Exception e3) {
            AppLogger.INSTANCE.warning(TAG, "startActivity failed for " + url + ": " + e3.getMessage());
            str = fallback;
            if (str != null) {
                z = true;
            } else {
                z = true;
            }
            if (!z) {
                Intent $this$handleIntentScheme_u24lambda_u245 = new Intent("android.intent.action.VIEW", Uri.parse(fallback));
                $this$handleIntentScheme_u24lambda_u245.addFlags(268435456);
                context.startActivity($this$handleIntentScheme_u24lambda_u245);
                return true;
            }
            Toast.makeText(context, context.getString(R.string.external_link_no_app), 0).show();
            return true;
        }
    }

    private final boolean handleViewIntent(Context context, Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            Toast.makeText(context, context.getString(R.string.external_link_no_app), 0).show();
            return true;
        } catch (Exception e2) {
            AppLogger.INSTANCE.warning(TAG, "ACTION_VIEW failed for " + uri + ": " + e2.getMessage());
            return true;
        }
    }
}
