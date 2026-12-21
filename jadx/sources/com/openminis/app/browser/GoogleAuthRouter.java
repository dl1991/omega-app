package com.openminis.app.browser;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.browser.customtabs.CustomTabsIntent;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.logging.AppLogger;
import java.net.URI;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GoogleAuthRouter.kt */
/* JADX INFO: loaded from: classes28.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/openminis/app/browser/GoogleAuthRouter;", "", "<init>", "()V", "TAG", "", "GOOGLE_AUTH_HOSTS", "", "shouldRouteExternally", "", ImagesContract.URL, "openInCustomTab", "", "context", "Landroid/content/Context;", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GoogleAuthRouter {
    private static final String TAG = "GoogleAuthRouter";
    public static final GoogleAuthRouter INSTANCE = new GoogleAuthRouter();
    private static final List<String> GOOGLE_AUTH_HOSTS = CollectionsKt.listOf((Object[]) new String[]{"accounts.google.com", "signin.google.com", "myaccount.google.com", "oauth2.googleapis.com", "accounts.youtube.com"});
    public static final int $stable = 8;

    private GoogleAuthRouter() {
    }

    public final boolean shouldRouteExternally(String url) {
        Object objM13175constructorimpl;
        String lowerCase;
        String str = url;
        if (str == null || str.length() == 0) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            GoogleAuthRouter googleAuthRouter = this;
            String host = new URI(url).getHost();
            if (host != null) {
                lowerCase = host.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            objM13175constructorimpl = Result.m13175constructorimpl(lowerCase);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM13175constructorimpl = Result.m13175constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m13181isFailureimpl(objM13175constructorimpl)) {
            objM13175constructorimpl = null;
        }
        String host2 = (String) objM13175constructorimpl;
        if (host2 == null) {
            return false;
        }
        Iterable $this$any$iv = GOOGLE_AUTH_HOSTS;
        if (($this$any$iv instanceof Collection) && ((Collection) $this$any$iv).isEmpty()) {
            return false;
        }
        for (Object element$iv : $this$any$iv) {
            String it = (String) element$iv;
            if (Intrinsics.areEqual(host2, it) || StringsKt.endsWith$default(host2, new StringBuilder().append(".").append(it).toString(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public final void openInCustomTab(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            new CustomTabsIntent.Builder().setShowTitle(true).setUrlBarHidingEnabled(false).build().launchUrl(context, Uri.parse(url));
            AppLogger.INSTANCE.info(TAG, "opened in Custom Tab: " + url);
        } catch (Throwable t) {
            AppLogger.INSTANCE.warning(TAG, "Custom Tab launch failed, falling back to ACTION_VIEW: " + t.getMessage());
            try {
                Result.Companion companion = Result.INSTANCE;
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
                intent.addFlags(268435456);
                context.startActivity(intent);
                Result.m13175constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m13175constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
