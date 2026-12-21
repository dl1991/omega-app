package com.openminis.app.sandbox.offload;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import androidx.core.net.MailTo;
import com.google.android.gms.common.internal.ImagesContract;
import com.openminis.app.sandbox.NativeOffloadHandler;
import com.openminis.app.sandbox.NativeOffloadRequest;
import com.openminis.app.sandbox.NativeOffloadResult;
import java.net.URISyntaxException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OpenOffloadHandler.kt */
/* JADX INFO: loaded from: classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J \u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/openminis/app/sandbox/offload/OpenOffloadHandler;", "Lcom/openminis/app/sandbox/NativeOffloadHandler;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "handle", "Lcom/openminis/app/sandbox/NativeOffloadResult;", "request", "Lcom/openminis/app/sandbox/NativeOffloadRequest;", "tryOpen", ImagesContract.URL, "", "args", "Lcom/openminis/app/sandbox/offload/OffloadArgs;", "maybeFallback", "original", "Landroid/content/ActivityNotFoundException;", "Companion", "app_githubDebug"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OpenOffloadHandler implements NativeOffloadHandler {
    private static final String HELP = "android-open — open a URL or URI with the system handler\n\nUsage:\n  android-open <url>\n  android-open --help\n\nSupports https://, tel:, mailto:, geo:, market:, intent:, and any other\nscheme a device app can handle. On Huawei devices without Play Store,\nmarket:// URLs automatically fall back to AppGallery.\nErrors are returned as JSON: {\"error\":\"no_handler\",\"message\":\"...\",\"url\":\"...\"}.\n";
    private static final String TAG = "OpenOffload";
    private final Context context;
    public static final int $stable = 8;

    public OpenOffloadHandler(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.openminis.app.sandbox.NativeOffloadHandler
    public NativeOffloadResult handle(NativeOffloadRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        boolean z = true;
        OffloadArgs args = new OffloadArgs(CollectionsKt.drop(request.getArgv(), 1), null, 2, null);
        if (args.hasFlag("h", "help")) {
            return new NativeOffloadResult(0, HELP);
        }
        String url = (String) CollectionsKt.firstOrNull((List) args.getPositional());
        String str = url;
        if (str != null && !StringsKt.isBlank(str)) {
            z = false;
        }
        if (z) {
            return new NativeOffloadResult(2, "android-open: missing <url>\nandroid-open — open a URL or URI with the system handler\n\nUsage:\n  android-open <url>\n  android-open --help\n\nSupports https://, tel:, mailto:, geo:, market:, intent:, and any other\nscheme a device app can handle. On Huawei devices without Play Store,\nmarket:// URLs automatically fall back to AppGallery.\nErrors are returned as JSON: {\"error\":\"no_handler\",\"message\":\"...\",\"url\":\"...\"}.\n");
        }
        return tryOpen(url, args);
    }

    private final NativeOffloadResult tryOpen(String url, OffloadArgs args) throws JSONException {
        Intent intent;
        try {
            if (StringsKt.startsWith$default(url, "intent:", false, 2, (Object) null) || StringsKt.startsWith$default(url, "android-app:", false, 2, (Object) null)) {
                intent = Intent.parseUri(url, 1);
                intent.addFlags(268435456);
                intent.setSelector(null);
                Intrinsics.checkNotNull(intent);
            } else {
                intent = new Intent("android.intent.action.VIEW", Uri.parse(url)).addFlags(268435456);
                Intrinsics.checkNotNull(intent);
            }
            ComponentName resolved = intent.resolveActivity(this.context.getPackageManager());
            Log.d(TAG, "startActivity url='" + url + "' action=" + intent.getAction() + " resolved=" + (resolved != null ? resolved.flattenToShortString() : null));
            this.context.startActivity(intent);
            return new NativeOffloadResult(0, OffloadOutput.INSTANCE.formatBody("Opened: " + url, args) + StringUtils.LF);
        } catch (ActivityNotFoundException e) {
            Log.w(TAG, "no handler for '" + url + "'");
            return maybeFallback(url, e, args);
        } catch (SecurityException e2) {
            String body = new JSONObject().put("error", "open_denied").put("message", "The system refused to open this URL: " + e2.getMessage()).put(ImagesContract.URL, url).toString();
            Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
        } catch (URISyntaxException e3) {
            Log.w(TAG, "parseUri failed for '" + url + "': " + e3.getMessage());
            String body2 = new JSONObject().put("error", "bad_intent_uri").put("message", "Malformed intent: URI: " + e3.getMessage()).put(ImagesContract.URL, url).toString();
            Intrinsics.checkNotNullExpressionValue(body2, "toString(...)");
            return new NativeOffloadResult(2, OffloadOutput.INSTANCE.formatBody(body2, args) + StringUtils.LF);
        } catch (Throwable e4) {
            Log.w(TAG, "uncaught: " + e4.getMessage(), e4);
            JSONObject jSONObjectPut = new JSONObject().put("error", "open_failed");
            String message = e4.getMessage();
            if (message == null) {
                message = "Failed to open URL.";
            }
            String body3 = jSONObjectPut.put("message", message).put(ImagesContract.URL, url).toString();
            Intrinsics.checkNotNullExpressionValue(body3, "toString(...)");
            return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body3, args) + StringUtils.LF);
        }
    }

    private final NativeOffloadResult maybeFallback(String url, ActivityNotFoundException original, OffloadArgs args) throws JSONException {
        String schemeHint;
        if (StringsKt.startsWith$default(url, "market://", false, 2, (Object) null) && OsCompat.INSTANCE.isHuawei()) {
            String pkg = Uri.parse(url).getQueryParameter("id");
            if (pkg == null) {
                pkg = StringsKt.substringBefore$default(StringsKt.substringAfter$default(url, "details?id=", (String) null, 2, (Object) null), Typography.amp, (String) null, 2, (Object) null);
            }
            if (!StringsKt.isBlank(pkg)) {
                String ag = "https://appgallery.huawei.com/app/" + pkg;
                Log.d(TAG, "market: redirect → AppGallery " + ag);
                return tryOpen(ag, args);
            }
        }
        if (StringsKt.startsWith$default(url, MailTo.MAILTO_SCHEME, false, 2, (Object) null)) {
            schemeHint = "no email app installed";
        } else if (StringsKt.startsWith$default(url, "tel:", false, 2, (Object) null)) {
            schemeHint = "no phone/dialer app installed";
        } else if (StringsKt.startsWith$default(url, "sms:", false, 2, (Object) null)) {
            schemeHint = "no SMS app installed";
        } else if (StringsKt.startsWith$default(url, "geo:", false, 2, (Object) null)) {
            schemeHint = "no maps app installed";
        } else if (StringsKt.startsWith$default(url, "market:", false, 2, (Object) null)) {
            schemeHint = "no app store installed";
        } else if (StringsKt.startsWith$default(url, "http:", false, 2, (Object) null) || StringsKt.startsWith$default(url, "https:", false, 2, (Object) null)) {
            schemeHint = "no browser installed";
        } else {
            schemeHint = "no app can handle this URI scheme";
        }
        JSONObject jSONObjectPut = new JSONObject().put("error", "no_handler").put("message", "Cannot open '" + url + "': " + schemeHint + ". Ask the user to install a compatible app.").put(ImagesContract.URL, url);
        String message = original.getMessage();
        if (message == null) {
            message = "ActivityNotFoundException";
        }
        String body = jSONObjectPut.put("detail", message).toString();
        Intrinsics.checkNotNullExpressionValue(body, "toString(...)");
        return new NativeOffloadResult(1, OffloadOutput.INSTANCE.formatBody(body, args) + StringUtils.LF);
    }
}
